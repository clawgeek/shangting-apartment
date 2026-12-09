package com.shangting.lease.web.controller.admin;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shangting.lease.common.Result;
import com.shangting.lease.model.entity.LeaseAgreement;
import com.shangting.lease.model.enums.LeaseStatus;
import com.shangting.lease.model.vo.AgreementVo;
import com.shangting.lease.web.service.AgreementService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

@Tag(name = "后台管理-租约管理")
@RestController
@RequestMapping("/admin/agreement")
public class AgreementController {

    private final AgreementService agreementService;

    public AgreementController(AgreementService agreementService) {
        this.agreementService = agreementService;
    }

    @Operation(summary = "分页查询租约")
    @GetMapping("/page")
    public Result<Page<AgreementVo>> page(@RequestParam(defaultValue = "1") Integer pageNum,
                                          @RequestParam(defaultValue = "10") Integer pageSize,
                                          @RequestParam(required = false) Integer status,
                                          @RequestParam(required = false) String phone) {
        LeaseStatus leaseStatus = status == null ? null : LeaseStatus.fromCode(status);
        return Result.ok(agreementService.pageQuery(leaseStatus, phone, pageNum, pageSize));
    }

    @Operation(summary = "租约详情")
    @GetMapping("/detail/{id}")
    public Result<AgreementVo> detail(@PathVariable Long id) {
        return Result.ok(agreementService.getVoById(id));
    }

    @Operation(summary = "保存或更新租约")
    @PostMapping("/saveOrUpdate")
    public Result<Void> saveOrUpdate(@RequestBody LeaseAgreement agreement) {
        agreementService.saveAgreement(agreement);
        return Result.ok();
    }

    @Operation(summary = "修改租约状态")
    @PutMapping("/status/{id}/{status}")
    public Result<Void> updateStatus(@PathVariable Long id, @PathVariable Integer status) {
        agreementService.updateStatus(id, LeaseStatus.fromCode(status));
        return Result.ok();
    }

    @Operation(summary = "删除租约")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        agreementService.removeById(id);
        return Result.ok();
    }
}
