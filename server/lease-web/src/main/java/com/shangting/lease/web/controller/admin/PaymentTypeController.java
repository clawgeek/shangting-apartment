package com.shangting.lease.web.controller.admin;

import com.shangting.lease.common.Result;
import com.shangting.lease.model.entity.PaymentType;
import com.shangting.lease.web.service.PaymentTypeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "后台管理-支付方式管理")
@RestController
@RequestMapping("/admin/payment")
public class PaymentTypeController {

    private final PaymentTypeService paymentTypeService;

    public PaymentTypeController(PaymentTypeService paymentTypeService) {
        this.paymentTypeService = paymentTypeService;
    }

    @Operation(summary = "支付方式列表")
    @GetMapping("/list")
    public Result<List<PaymentType>> list() {
        return Result.ok(paymentTypeService.list());
    }

    @Operation(summary = "保存或更新支付方式")
    @PostMapping("/saveOrUpdate")
    public Result<Void> saveOrUpdate(@RequestBody PaymentType paymentType) {
        paymentTypeService.saveOrUpdate(paymentType);
        return Result.ok();
    }

    @Operation(summary = "删除支付方式")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        paymentTypeService.removeById(id);
        return Result.ok();
    }
}
