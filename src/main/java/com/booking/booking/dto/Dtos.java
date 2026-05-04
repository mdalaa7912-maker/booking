package com.booking.booking.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

public class Dtos {


    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    @Schema(name = "CreateUserRequest", description = "Payload to register a new user")
    public static class CreateUserRequest {
        @NotBlank(message = "Name is required")
        @Schema(example = "Ahmed Hassan")
        private String name;

        @Email(message = "Must be a valid email")
        @NotBlank(message = "Email is required")
        @Schema(example = "ahmed@example.com")
        private String email;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    @Schema(name = "UserResponse")
    public static class UserResponse {
        private Long id;
        private String name;
        private String email;
        @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
        private LocalDateTime createdAt;
    }


    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    @Schema(name = "BookingSlot", description = "A time slot when the room is booked")
    public static class BookingSlot {
        private Long bookingId;
        @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
        private LocalDateTime startTime;
        @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
        private LocalDateTime endTime;
        private String bookedBy;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    @Schema(name = "RoomResponse", description = "Room details with full booking schedule")
    public static class RoomResponse {
        private Long id;
        private String name;
        private Integer capacity;
        private String location;
        @Schema(description = "All existing bookings for this room — client can derive availability from these slots")
        private List<BookingSlot> bookedSlots;
    }


    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    @Schema(name = "BookRoomRequest", description = "Payload to book a room")
    public static class BookRoomRequest {
        @NotNull(message = "userId is required")
        @Schema(example = "1")
        private Long userId;

        @NotNull(message = "roomId is required")
        @Schema(example = "2")
        private Long roomId;

        @NotNull(message = "startTime is required")
        @Future(message = "startTime must be in the future")
        @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
        @Schema(type = "string", example = "2026-05-10T09:00:00")
        private LocalDateTime startTime;

        @NotNull(message = "endTime is required")
        @Future(message = "endTime must be in the future")
        @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
        @Schema(type = "string", example = "2026-05-10T10:00:00")
        private LocalDateTime endTime;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    @Schema(name = "BookingResponse")
    public static class BookingResponse {
        private Long bookingId;
        private Long roomId;
        private String roomName;
        private Long userId;
        private String userName;
        @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
        private LocalDateTime startTime;
        @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
        private LocalDateTime endTime;
        @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
        private LocalDateTime createdAt;
    }


    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    @Schema(name = "ErrorResponse")
    public static class ErrorResponse {
        private int status;
        private String error;
        private String message;
        @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
        private LocalDateTime timestamp;
    }
}
