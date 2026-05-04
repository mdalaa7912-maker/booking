package com.booking.booking.service;

import com.booking.booking.dto.Dtos.BookingSlot;
import com.booking.booking.dto.Dtos.RoomResponse;
import com.booking.booking.model.Room;
import com.booking.booking.repository.BookingRepository;
import com.booking.booking.repository.RoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoomService {

    private final RoomRepository roomRepository;
    private final BookingRepository bookingRepository;

    @Transactional(readOnly = true)
    public List<RoomResponse> getAllRoomsWithSchedule() {
        return roomRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    private RoomResponse toResponse(Room room) {
        List<BookingSlot> slots = bookingRepository
                .findByRoomIdOrderByStartTimeAsc(room.getId())
                .stream()
                .map(b -> BookingSlot.builder()
                        .bookingId(b.getId())
                        .startTime(b.getStartTime())
                        .endTime(b.getEndTime())
                        .bookedBy(b.getUser().getName())
                        .build())
                .toList();

        return RoomResponse.builder()
                .id(room.getId())
                .name(room.getName())
                .capacity(room.getCapacity())
                .location(room.getLocation())
                .bookedSlots(slots)
                .build();
    }
}
