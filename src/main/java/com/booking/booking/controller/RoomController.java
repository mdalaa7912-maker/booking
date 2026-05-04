package com.booking.booking.controller;

import com.booking.booking.dto.Dtos.RoomResponse;
import com.booking.booking.service.RoomService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/rooms")
@RequiredArgsConstructor
@Tag(name = "Rooms", description = "Room listing and schedule")
public class RoomController {

    private final RoomService roomService;

    @GetMapping
    @Operation(
            summary = "Get all rooms with their booking schedule",
            description = """
                    Returns all rooms along with their complete list of booked time slots.
                    Clients can use the `bookedSlots` array to determine availability for any
                    desired window — e.g., filter rooms where no slot overlaps 09:00–10:00.
                    This avoids repeated API calls when the user changes the time range in the UI.
                    """
    )
    @ApiResponse(responseCode = "200", description = "List of rooms with booking schedules",
            content = @Content(array = @ArraySchema(schema = @Schema(implementation = RoomResponse.class))))
    public ResponseEntity<List<RoomResponse>> getRooms() {
        return ResponseEntity.ok(roomService.getAllRoomsWithSchedule());
    }
}
