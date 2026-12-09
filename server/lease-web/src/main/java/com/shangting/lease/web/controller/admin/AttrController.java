package com.shangting.lease.web.controller.admin;

import com.shangting.lease.common.Result;
import com.shangting.lease.model.entity.AttrKey;
import com.shangting.lease.model.entity.AttrValue;
import com.shangting.lease.web.service.AttrService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "后台管理-房间属性管理")
@RestController
@RequestMapping("/admin/attr")
public class AttrController {

    private final AttrService attrService;

    public AttrController(AttrService attrService) {
        this.attrService = attrService;
    }

    @Operation(summary = "属性名列表")
    @GetMapping("/key/list")
    public Result<List<AttrKey>> keyList() {
        return Result.ok(attrService.keyList());
    }

    @Operation(summary = "保存或更新属性名")
    @PostMapping("/key/saveOrUpdate")
    public Result<Void> saveOrUpdateKey(@RequestBody AttrKey attrKey) {
        attrService.saveOrUpdate(attrKey);
        return Result.ok();
    }

    @Operation(summary = "删除属性名（同时删除属性值）")
    @DeleteMapping("/key/{id}")
    public Result<Void> removeKey(@PathVariable Long id) {
        attrService.removeKey(id);
        return Result.ok();
    }

    @Operation(summary = "属性值列表")
    @GetMapping("/value/list")
    public Result<List<AttrValue>> valueList(@RequestParam(required = false) Long keyId) {
        return Result.ok(attrService.valueList(keyId));
    }

    @Operation(summary = "保存或更新属性值")
    @PostMapping("/value/saveOrUpdate")
    public Result<Void> saveOrUpdateValue(@RequestBody AttrValue attrValue) {
        attrService.saveOrUpdateValue(attrValue);
        return Result.ok();
    }

    @Operation(summary = "删除属性值")
    @DeleteMapping("/value/{id}")
    public Result<Void> removeValue(@PathVariable Long id) {
        attrService.removeValue(id);
        return Result.ok();
    }
}
