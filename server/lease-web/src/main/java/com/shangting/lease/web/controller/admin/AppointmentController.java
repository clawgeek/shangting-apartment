package com.shangting.lease.web.controller.admin;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shangting.lease.common.Result;
import com.shangting.lease.model.enums.AppointmentStatus;
import com.shangting.lease.model.vo.AppointmentVo;
import com.shangting.lease.web.service.AppointmentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

@Tag(name = "后台管理-看房预约管理")
@RestController
@RequestMapping("/admin/appointment")
public class AppointmentController {

    private final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @Operation(summary = "分页查询预约")
    @GetMapping("/page")
    public Result<Page<AppointmentVo>> page(@RequestParam(defaultValue = "1") Integer pageNum,
                                            @RequestParam(defaultValue = "10") Integer pageSize,
                                            @RequestParam(required = false) Integer status,
                                            @RequestParam(required = false) String name) {
        AppointmentStatus appointmentStatus = status == null ? null : AppointmentStatus.fromCode(status);
        return Result.ok(appointmentService.pageQuery(appointmentStatus, name, pageNum, pageSize));
    }

    @Operation(summary = "预约详情")
    @GetMapping("/detail/{id}")
    public Result<AppointmentVo> detail(@PathVariable Long id) {
        return Result.ok(appointmentService.getVoById(id));
    }

    @Operation(summary = "修改预约状态")
    @PutMapping("/status/{id}/{status}")
    public Result<Void> updateStatus(@PathVariable Long id, @PathVariable Integer status) {
        appointmentService.updateStatus(id, AppointmentStatus.fromCode(status));
        return Result.ok();
    }
}
