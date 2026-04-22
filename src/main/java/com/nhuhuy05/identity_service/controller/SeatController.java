package com.nhuhuy05.identity_service.controller;

import com.nhuhuy05.identity_service.dto.request.ApiResponse;
import com.nhuhuy05.identity_service.dto.request.SeatRequest;
import com.nhuhuy05.identity_service.dto.response.SeatResponse;
import com.nhuhuy05.identity_service.service.SeatService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/seats")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE,makeFinal = true)
public class SeatController {
    @Autowired
    SeatService seatService;
    // Lấy thông tin về ghế dựa trên schedule và seat
    @GetMapping("schedule/{scheduleId}")
    public ApiResponse<List<SeatResponse>> getSeatsForSchedule(@PathVariable int scheduleId) {
        // Lấy ghế cho lịch chiếu từ bảng ScheduleSeat
        return ApiResponse.<List<SeatResponse>>builder()
                .result(seatService.getSeatsForSchedule(scheduleId))
                .message("lấy ghế thành công")
                .build();
    }
    @PutMapping("/{seatId}")
    public ApiResponse<SeatResponse> updateSeat(@RequestBody SeatRequest seatRequest,@PathVariable int seatId){
        SeatResponse seatResponse =seatService.updateSeat(seatRequest,seatId);
        return ApiResponse.<SeatResponse>builder()
                .result(seatResponse)
                .build();
    }
}
