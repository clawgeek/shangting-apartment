package com.shangting.lease.web.controller.admin;

import com.shangting.lease.common.Result;
import com.shangting.lease.model.entity.FeeKey;
import com.shangting.lease.model.entity.FeeValue;
import com.shangting.lease.web.service.FeeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "后台管理-杂费管理")
@RestController
@RequestMapping("/admin/fee")
public class FeeController {

    private final FeeService feeService;

    public FeeController(FeeService feeService) {
        this.feeService = feeService;
    }

    @Operation(summary = "杂费名列表")
    @GetMapping("/key/list")
    public Result<List<FeeKey>> keyList() {
        return Result.ok(feeService.keyList());
    }

    @Operation(summary = "保存或更新杂费名")
    @PostMapping("/key/saveOrUpdate")
    public Result<Void> saveOrUpdateKey(@RequestBody FeeKey feeKey) {
        feeService.saveOrUpdate(feeKey);
        return Result.ok();
    }

    @Operation(summary = "删除杂费名（同时删除杂费值）")
    @DeleteMapping("/key/{id}")
    public Result<Void> removeKey(@PathVariable Long id) {
        feeService.removeKey(id);
        return Result.ok();
    }

    @Operation(summary = "杂费值列表")
    @GetMapping("/value/list")
    public Result<List<FeeValue>> valueList(@RequestParam(required = false) Long keyId) {
        return Result.ok(feeService.valueList(keyId));
    }

    @Operation(summary = "保存或更新杂费值")
    @PostMapping("/value/saveOrUpdate")
    public Result<Void> saveOrUpdateValue(@RequestBody FeeValue feeValue) {
        feeService.saveOrUpdateValue(feeValue);
        return Result.ok();
    }

    @Operation(summary = "删除杂费值")
    @DeleteMapping("/value/{id}")
    public Result<Void> removeValue(@PathVariable Long id) {
        feeService.removeValue(id);
        return Result.ok();
    }
}
