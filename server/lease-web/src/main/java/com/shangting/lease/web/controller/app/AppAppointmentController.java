package com.shangting.lease.web.controller.app;

import com.shangting.lease.common.Result;
import com.shangting.lease.model.entity.ViewAppointment;
import com.shangting.lease.model.vo.AppointmentVo;
import com.shangting.lease.web.service.AppointmentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "移动端-看房预约")
@RestController
@RequestMapping("/app/appointment")
public class AppAppointmentController {

    private final AppointmentService appointmentService;

    public AppAppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @Operation(summary = "提交看房预约")
    @PostMapping("/submit")
    public Result<Void> submit(@RequestBody ViewAppointment appointment, HttpServletRequest request) {
        appointmentService.submit(appointment, (Long) request.getAttribute("loginUserId"));
        return Result.ok();
    }

    @Operation(summary = "我的预约列表")
    @GetMapping("/list")
    public Result<List<AppointmentVo>> list(HttpServletRequest request) {
        return Result.ok(appointmentService.listByUserId((Long) request.getAttribute("loginUserId")));
    }

    @Operation(summary = "取消预约")
    @PutMapping("/cancel/{id}")
    public Result<Void> cancel(@PathVariable Long id, HttpServletRequest request) {
        appointmentService.cancel(id, (Long) request.getAttribute("loginUserId"));
        return Result.ok();
    }
}
