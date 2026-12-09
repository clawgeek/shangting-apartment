package com.shangting.lease.web.controller.admin;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shangting.lease.common.Result;
import com.shangting.lease.model.entity.RoomInfo;
import com.shangting.lease.model.enums.ReleaseStatus;
import com.shangting.lease.model.vo.RoomDetailVo;
import com.shangting.lease.model.vo.RoomSubmitVo;
import com.shangting.lease.web.service.RoomService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "后台管理-房间管理")
@RestController
@RequestMapping("/admin/room")
public class RoomController {

    private final RoomService roomService;

    public RoomController(RoomService roomService) {
        this.roomService = roomService;
    }

    @Operation(summary = "分页查询房间")
    @GetMapping("/page")
    public Result<Page<RoomInfo>> page(@RequestParam(defaultValue = "1") Integer pageNum,
                                       @RequestParam(defaultValue = "10") Integer pageSize,
                                       @RequestParam(required = false) String roomNumber,
                                       @RequestParam(required = false) Long apartmentId,
                                       @RequestParam(required = false) Integer isRelease) {
        ReleaseStatus status = isRelease == null ? null : ReleaseStatus.fromCode(isRelease);
        return Result.ok(roomService.pageQuery(roomNumber, apartmentId, status, pageNum, pageSize));
    }

    @Operation(summary = "房间详情")
    @GetMapping("/detail/{id}")
    public Result<RoomDetailVo> detail(@PathVariable Long id) {
        return Result.ok(roomService.getDetailById(id));
    }

    @Operation(summary = "保存或更新房间")
    @PostMapping("/saveOrUpdate")
    public Result<Void> saveOrUpdate(@RequestBody RoomSubmitVo submitVo) {
        roomService.saveOrUpdateRoom(submitVo);
        return Result.ok();
    }

    @Operation(summary = "删除房间")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        roomService.removeRoom(id);
        return Result.ok();
    }

    @Operation(summary = "修改房间发布状态")
    @PutMapping("/release/{id}/{status}")
    public Result<Void> updateRelease(@PathVariable Long id, @PathVariable Integer status) {
        roomService.updateReleaseStatus(id, ReleaseStatus.fromCode(status));
        return Result.ok();
    }

    @Operation(summary = "查询公寓下房间列表")
    @GetMapping("/list/{apartmentId}")
    public Result<List<RoomInfo>> listByApartment(@PathVariable Long apartmentId) {
        return Result.ok(roomService.listByApartmentId(apartmentId));
    }
}
