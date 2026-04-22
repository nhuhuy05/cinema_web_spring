package com.nhuhuy05.identity_service.controller;

import com.nhuhuy05.identity_service.dto.request.ApiResponse;
import com.nhuhuy05.identity_service.dto.response.ScheduleSeatResponse;
import com.nhuhuy05.identity_service.service.ScheduleSeatService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/schedule_seat")
@RequiredArgsConstructor
public class ScheduleSeatController {
    private final ScheduleSeatService scheduleSeatService;

    @GetMapping("/schedule/{scheduleId}")
    public ApiResponse<List<ScheduleSeatResponse>> getTicketsByBillId(@PathVariable Integer scheduleId) {
        List<ScheduleSeatResponse> scheduleSeatResponses = scheduleSeatService.getScheduleSeatForIdSchedule(scheduleId);
        return ApiResponse.<List<ScheduleSeatResponse>>builder().result(scheduleSeatResponses).build();
    }
}
