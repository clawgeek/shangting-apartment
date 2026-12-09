package com.shangting.lease.web.controller.app;

import com.shangting.lease.common.Result;
import com.shangting.lease.model.entity.BrowsingHistory;
import com.shangting.lease.web.service.BrowsingHistoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "移动端-浏览历史")
@RestController
@RequestMapping("/app/history")
public class AppHistoryController {

    private final BrowsingHistoryService browsingHistoryService;

    public AppHistoryController(BrowsingHistoryService browsingHistoryService) {
        this.browsingHistoryService = browsingHistoryService;
    }

    @Operation(summary = "记录浏览房间")
    @PostMapping("/{roomId}")
    public Result<Void> record(@PathVariable Long roomId, HttpServletRequest request) {
        browsingHistoryService.record((Long) request.getAttribute("loginUserId"), roomId);
        return Result.ok();
    }

    @Operation(summary = "浏览历史列表")
    @GetMapping("/list")
    public Result<List<BrowsingHistory>> list(HttpServletRequest request) {
        return Result.ok(browsingHistoryService.listByUserId((Long) request.getAttribute("loginUserId")));
    }
}
