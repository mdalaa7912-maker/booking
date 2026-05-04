package com.booking.booking.service;

import com.booking.booking.dto.Dtos.BookRoomRequest;
import com.booking.booking.dto.Dtos.BookingResponse;
import com.booking.booking.exception.BookingConflictException;
import com.booking.booking.exception.ResourceNotFoundException;
import com.booking.booking.model.Booking;
import com.booking.booking.model.Room;
import com.booking.booking.model.User;
import com.booking.booking.repository.BookingRepository;
import com.booking.booking.repository.RoomRepository;
import com.booking.booking.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final RoomRepository roomRepository;

    @Transactional
    public BookingResponse bookRoom(BookRoomRequest request) {
        if (!request.getEndTime().isAfter(request.getStartTime())) {
            throw new IllegalArgumentException("endTime must be after startTime.");
        }

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + request.getUserId()));

        Room room = roomRepository.findById(request.getRoomId())
                .orElseThrow(() -> new ResourceNotFoundException("Room not found with id: " + request.getRoomId()));

        List<Booking> conflicts = bookingRepository.findOverlappingBookings(
                room.getId(), request.getStartTime(), request.getEndTime()
        );

        if (!conflicts.isEmpty()) {
            Booking conflict = conflicts.get(0);
            throw new BookingConflictException(
                    String.format(
                            "Room '%s' is already booked from %s to %s. Please choose a different time.",
                            room.getName(),
                            conflict.getStartTime(),
                            conflict.getEndTime()
                    )
            );
        }

        Booking booking = Booking.builder()
                .user(user)
                .room(room)
                .startTime(request.getStartTime())
                .endTime(request.getEndTime())
                .build();

        Booking saved = bookingRepository.save(booking);
        return toResponse(saved);
    }

    private BookingResponse toResponse(Booking b) {
        return BookingResponse.builder()
                .bookingId(b.getId())
                .roomId(b.getRoom().getId())
                .roomName(b.getRoom().getName())
                .userId(b.getUser().getId())
                .userName(b.getUser().getName())
                .startTime(b.getStartTime())
                .endTime(b.getEndTime())
                .createdAt(b.getCreatedAt())
                .build();
    }
}
