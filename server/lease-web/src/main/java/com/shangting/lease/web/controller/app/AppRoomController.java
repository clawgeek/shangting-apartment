package com.shangting.lease.web.controller.app;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shangting.lease.common.Result;
import com.shangting.lease.model.vo.RoomDetailVo;
import com.shangting.lease.model.vo.RoomItemVo;
import com.shangting.lease.web.service.RoomService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@Tag(name = "移动端-房源")
@RestController
@RequestMapping("/app/room")
public class AppRoomController {

    private final RoomService roomService;

    public AppRoomController(RoomService roomService) {
        this.roomService = roomService;
    }

    @Operation(summary = "房源列表（按区域、租金、关键词筛选）")
    @GetMapping("/list")
    public Result<Page<RoomItemVo>> list(@RequestParam(required = false) Long districtId,
                                        @RequestParam(required = false) BigDecimal minRent,
                                        @RequestParam(required = false) BigDecimal maxRent,
                                        @RequestParam(required = false) String keyword,
                                        @RequestParam(defaultValue = "1") Integer pageNum,
                                        @RequestParam(defaultValue = "10") Integer pageSize) {
        return Result.ok(roomService.appPage(districtId, minRent, maxRent, keyword, pageNum, pageSize));
    }

    @Operation(summary = "房间详情")
    @GetMapping("/detail/{id}")
    public Result<RoomDetailVo> detail(@PathVariable Long id) {
        return Result.ok(roomService.getDetailById(id));
    }
}
