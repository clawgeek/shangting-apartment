package com.shangting.lease.web.controller.admin;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shangting.lease.common.Result;
import com.shangting.lease.model.entity.FacilityInfo;
import com.shangting.lease.model.enums.ItemType;
import com.shangting.lease.web.service.FacilityService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "后台管理-配套管理")
@RestController
@RequestMapping("/admin/facility")
public class FacilityController {

    private final FacilityService facilityService;

    public FacilityController(FacilityService facilityService) {
        this.facilityService = facilityService;
    }

    @Operation(summary = "配套列表")
    @GetMapping("/list")
    public Result<List<FacilityInfo>> list(@RequestParam(required = false) ItemType type) {
        return Result.ok(facilityService.list(new LambdaQueryWrapper<FacilityInfo>()
                .eq(type != null, FacilityInfo::getType, type)
                .orderByAsc(FacilityInfo::getId)));
    }

    @Operation(summary = "保存或更新配套")
    @PostMapping("/saveOrUpdate")
    public Result<Void> saveOrUpdate(@RequestBody FacilityInfo facility) {
        facilityService.saveOrUpdate(facility);
        return Result.ok();
    }

    @Operation(summary = "删除配套")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        facilityService.removeById(id);
        return Result.ok();
    }
}
