package com.xdd.xhs.auth.controller;

import com.xdd.xhs.auth.domain.User;
import com.xdd.xhs.framework.biz.operationlog.aspect.ApiOperationLog;
import com.xdd.xhs.framwwork.common.response.Response;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

/**
 * @author: 犬小哈
 * @url: www.quanxiaoha.com
 * @date: 2024/5/4 12:53
 * @description: TODO
 **/
@RestController
public class TestController {

    @GetMapping("/test")
    @ApiOperationLog(description = "测试接口")
    public Response<String> test() {
        return Response.success("Hello, 犬小哈专栏");
    }

    @GetMapping("/test2")
    @ApiOperationLog(description = "测试接口2")
    public Response<TestUser> test2() {
        return Response.success(TestUser.builder()
                        .nickName("犬小哈")
                        .createTime(LocalDateTime.now())
                        .build());
    }


    @PostMapping("/test3")
    @ApiOperationLog(description = "测试接口3")
    public Response<TestUser> test3(@RequestBody TestUser user) {
        return Response.success(user);
    }
}
