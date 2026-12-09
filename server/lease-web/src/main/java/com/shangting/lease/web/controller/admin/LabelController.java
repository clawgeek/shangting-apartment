package com.shangting.lease.web.controller.admin;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shangting.lease.common.Result;
import com.shangting.lease.model.entity.LabelInfo;
import com.shangting.lease.model.enums.LabelType;
import com.shangting.lease.web.service.LabelService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "后台管理-标签管理")
@RestController
@RequestMapping("/admin/label")
public class LabelController {

    private final LabelService labelService;

    public LabelController(LabelService labelService) {
        this.labelService = labelService;
    }

    @Operation(summary = "标签列表")
    @GetMapping("/list")
    public Result<List<LabelInfo>> list(@RequestParam(required = false) LabelType type) {
        return Result.ok(labelService.list(new LambdaQueryWrapper<LabelInfo>()
                .eq(type != null, LabelInfo::getType, type)
                .orderByAsc(LabelInfo::getId)));
    }

    @Operation(summary = "保存或更新标签")
    @PostMapping("/saveOrUpdate")
    public Result<Void> saveOrUpdate(@RequestBody LabelInfo label) {
        labelService.saveOrUpdate(label);
        return Result.ok();
    }

    @Operation(summary = "删除标签")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        labelService.removeById(id);
        return Result.ok();
    }
}
