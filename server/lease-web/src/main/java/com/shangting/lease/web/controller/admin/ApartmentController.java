package com.shangting.lease.web.controller.admin;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shangting.lease.common.Result;
import com.shangting.lease.model.entity.ApartmentInfo;
import com.shangting.lease.model.enums.ReleaseStatus;
import com.shangting.lease.model.vo.ApartmentDetailVo;
import com.shangting.lease.model.vo.ApartmentSubmitVo;
import com.shangting.lease.web.service.ApartmentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

@Tag(name = "后台管理-公寓管理")
@RestController
@RequestMapping("/admin/apartment")
public class ApartmentController {

    private final ApartmentService apartmentService;

    public ApartmentController(ApartmentService apartmentService) {
        this.apartmentService = apartmentService;
    }

    @Operation(summary = "分页查询公寓")
    @GetMapping("/page")
    public Result<Page<ApartmentInfo>> page(@RequestParam(defaultValue = "1") Integer pageNum,
                                            @RequestParam(defaultValue = "10") Integer pageSize,
                                            @RequestParam(required = false) String name,
                                            @RequestParam(required = false) Long districtId,
                                            @RequestParam(required = false) Integer isRelease) {
        ReleaseStatus status = isRelease == null ? null : ReleaseStatus.fromCode(isRelease);
        return Result.ok(apartmentService.pageQuery(pageNum, pageSize, name, districtId, status));
    }

    @Operation(summary = "公寓详情")
    @GetMapping("/detail/{id}")
    public Result<ApartmentDetailVo> detail(@PathVariable Long id) {
        return Result.ok(apartmentService.getDetailById(id));
    }

    @Operation(summary = "保存或更新公寓")
    @PostMapping("/saveOrUpdate")
    public Result<Void> saveOrUpdate(@RequestBody ApartmentSubmitVo submitVo) {
        apartmentService.saveOrUpdateApartment(submitVo);
        return Result.ok();
    }

    @Operation(summary = "删除公寓")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        apartmentService.removeApartment(id);
        return Result.ok();
    }

    @Operation(summary = "修改公寓发布状态")
    @PutMapping("/release/{id}/{status}")
    public Result<Void> updateRelease(@PathVariable Long id, @PathVariable Integer status) {
        apartmentService.updateReleaseStatus(id, ReleaseStatus.fromCode(status));
        return Result.ok();
    }
}
