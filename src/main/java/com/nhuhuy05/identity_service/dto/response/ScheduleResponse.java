package com.nhuhuy05.identity_service.dto.response;

import com.nhuhuy05.identity_service.entity.Room;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ScheduleResponse {
     int id;
     LocalDateTime startDateTime;
     double price;
     String movieName;
     String branchName;
     Room room;
}
