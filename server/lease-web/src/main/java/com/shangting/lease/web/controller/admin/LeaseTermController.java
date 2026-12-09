package com.shangting.lease.web.controller.admin;

import com.shangting.lease.common.Result;
import com.shangting.lease.model.entity.LeaseTerm;
import com.shangting.lease.web.service.LeaseTermService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "后台管理-租期管理")
@RestController
@RequestMapping("/admin/term")
public class LeaseTermController {

    private final LeaseTermService leaseTermService;

    public LeaseTermController(LeaseTermService leaseTermService) {
        this.leaseTermService = leaseTermService;
    }

    @Operation(summary = "租期列表")
    @GetMapping("/list")
    public Result<List<LeaseTerm>> list() {
        return Result.ok(leaseTermService.list());
    }

    @Operation(summary = "保存或更新租期")
    @PostMapping("/saveOrUpdate")
    public Result<Void> saveOrUpdate(@RequestBody LeaseTerm leaseTerm) {
        leaseTermService.saveOrUpdate(leaseTerm);
        return Result.ok();
    }

    @Operation(summary = "删除租期")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        leaseTermService.removeById(id);
        return Result.ok();
    }
}
