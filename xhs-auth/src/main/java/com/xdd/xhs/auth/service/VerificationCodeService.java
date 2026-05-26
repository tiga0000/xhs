package com.xdd.xhs.auth.service;


import com.xdd.xhs.auth.modal.vo.verificationcode.SendVerificationCodeReqVO;
import com.xdd.xhs.framwwork.common.response.Response;

public interface VerificationCodeService {

    /**
     * 发送短信验证码
     *
     * @param sendVerificationCodeReqVO
     * @return
     */
    Response<?> send(SendVerificationCodeReqVO sendVerificationCodeReqVO);
}