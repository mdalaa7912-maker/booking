package com.booking.booking.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Room Booking API")
                        .description("""
                                REST API for managing room reservations.
                                
                                **Key features:**
                                - Register users
                                - Browse all rooms with their current booking schedules
                                - Book a room — enforces no-overlap constraint with a JPQL range query
                                
                                **Overlap prevention logic:**
                                A new booking is rejected if any existing booking satisfies:
                                `existingStart < newEnd  AND  existingEnd > newStart`
                                """)
                        .version("1.0.0")
                );
    }
}
