package com.shangting.lease.web.controller.admin;

import com.shangting.lease.common.Result;
import com.shangting.lease.model.entity.SystemPost;
import com.shangting.lease.web.service.PostService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "后台管理-岗位管理")
@RestController
@RequestMapping("/admin/system/post")
public class PostController {

    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    @Operation(summary = "岗位列表")
    @GetMapping("/list")
    public Result<List<SystemPost>> list() {
        return Result.ok(postService.list());
    }

    @Operation(summary = "保存或更新岗位")
    @PostMapping("/saveOrUpdate")
    public Result<Void> saveOrUpdate(@RequestBody SystemPost post) {
        postService.saveOrUpdate(post);
        return Result.ok();
    }

    @Operation(summary = "删除岗位")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        postService.removeById(id);
        return Result.ok();
    }
}
