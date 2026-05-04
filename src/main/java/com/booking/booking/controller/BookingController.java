package com.booking.booking.controller;

import com.booking.booking.dto.Dtos.BookRoomRequest;
import com.booking.booking.dto.Dtos.BookingResponse;
import com.booking.booking.dto.Dtos.ErrorResponse;
import com.booking.booking.service.BookingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
@Tag(name = "Bookings", description = "Room booking with overlap prevention")
public class BookingController {

    private final BookingService bookingService;

    @PostMapping
    @Operation(
            summary = "Book a room",
            description = """
                    Books a room for the given user in the requested time window.
                    The system checks for any overlapping reservations using the condition:
                    `existingStart < requestedEnd AND existingEnd > requestedStart`.
                    If a conflict is found, a 409 Conflict is returned with details of the blocking booking.
                    """
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Room booked successfully",
                    content = @Content(schema = @Schema(implementation = BookingResponse.class))),
            @ApiResponse(responseCode = "400", description = "Invalid request (bad dates, missing fields)",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "User or Room not found",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "Room already booked for this time slot",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<BookingResponse> bookRoom(@Valid @RequestBody BookRoomRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(bookingService.bookRoom(request));
    }
}
