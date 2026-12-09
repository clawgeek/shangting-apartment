package com.shangting.lease.web.controller.admin;

import com.shangting.lease.common.Result;
import com.shangting.lease.model.entity.CityInfo;
import com.shangting.lease.model.entity.DistrictInfo;
import com.shangting.lease.model.entity.ProvinceInfo;
import com.shangting.lease.web.service.RegionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Tag(name = "地区信息")
@RestController
@RequestMapping
public class RegionController {

    private final RegionService regionService;

    public RegionController(RegionService regionService) {
        this.regionService = regionService;
    }

    @Operation(summary = "省份列表")
    @GetMapping({"/admin/region/provinces", "/app/region/provinces"})
    public Result<List<ProvinceInfo>> provinces() {
        return Result.ok(regionService.listProvinces());
    }

    @Operation(summary = "城市列表")
    @GetMapping({"/admin/region/cities", "/app/region/cities"})
    public Result<List<CityInfo>> cities(@RequestParam(required = false) Long provinceId) {
        return Result.ok(regionService.listCities(provinceId));
    }

    @Operation(summary = "区域列表")
    @GetMapping({"/admin/region/districts", "/app/region/districts"})
    public Result<List<DistrictInfo>> districts(@RequestParam(required = false) Long cityId) {
        return Result.ok(regionService.listDistricts(cityId));
    }
}
