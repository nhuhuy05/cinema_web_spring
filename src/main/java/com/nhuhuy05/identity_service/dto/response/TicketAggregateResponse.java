package com.nhuhuy05.identity_service.dto.response;

import com.nhuhuy05.identity_service.entity.Bill;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TicketAggregateResponse {
     int totalTickets; // Tổng số vé
     double totalPrice;
     double totalComboPrice;
     double totalAmount;
     List<TicketResponse> tickets;
     List<ComboResponse> combos;
     Bill bill;

}
