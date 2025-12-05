package com.mai.codegengood.controller;

import com.mai.codegengood.common.BaseResponse;
import com.mai.codegengood.common.ResultUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/health")
@Tag(name = "健康检查", description = "系统健康检查相关接口")
public class HealthController {

    @GetMapping("/")
    @Operation(summary = "健康检查", description = "检查系统是否正常运行")
    public BaseResponse<String> healthCheck() {
        return ResultUtils.success("OK");
    }
}