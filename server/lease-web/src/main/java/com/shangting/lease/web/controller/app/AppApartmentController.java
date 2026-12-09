package com.shangting.lease.web.controller.app;

import com.shangting.lease.common.Result;
import com.shangting.lease.model.entity.ApartmentInfo;
import com.shangting.lease.model.vo.ApartmentDetailVo;
import com.shangting.lease.web.service.ApartmentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Tag(name = "移动端-找房")
@RestController
@RequestMapping("/app/apartment")
public class AppApartmentController {

    private final ApartmentService apartmentService;

    public AppApartmentController(ApartmentService apartmentService) {
        this.apartmentService = apartmentService;
    }

    @Operation(summary = "已发布公寓列表")
    @GetMapping("/list")
    public Result<List<ApartmentInfo>> list() {
        return Result.ok(apartmentService.listReleased());
    }

    @Operation(summary = "公寓详情")
    @GetMapping("/detail/{id}")
    public Result<ApartmentDetailVo> detail(@PathVariable Long id) {
        return Result.ok(apartmentService.getDetailById(id));
    }
}
