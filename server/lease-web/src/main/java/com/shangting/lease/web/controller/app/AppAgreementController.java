package com.shangting.lease.web.controller.app;

import com.shangting.lease.common.Result;
import com.shangting.lease.model.vo.AgreementVo;
import com.shangting.lease.web.service.AgreementService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Tag(name = "移动端-我的租约")
@RestController
@RequestMapping("/app/agreement")
public class AppAgreementController {

    private final AgreementService agreementService;

    public AppAgreementController(AgreementService agreementService) {
        this.agreementService = agreementService;
    }

    @Operation(summary = "我的租约列表")
    @GetMapping("/list")
    public Result<List<AgreementVo>> list(HttpServletRequest request) {
        String phone = (String) request.getAttribute("loginUsername");
        return Result.ok(agreementService.listByPhone(phone));
    }

    @Operation(summary = "租约详情")
    @GetMapping("/detail/{id}")
    public Result<AgreementVo> detail(@PathVariable Long id) {
        return Result.ok(agreementService.getVoById(id));
    }
}
