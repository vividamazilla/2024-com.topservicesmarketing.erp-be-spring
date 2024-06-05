package com.topservicesmarketing.erp.service.security;

import com.topservicesmarketing.erp.dto.kernal.TsmKUserDto;

/**
 * Created by Tree.Yip on 03/05/2022 10:46:03.
 */
public interface TsmVerifyService {
      void sendVerificationCode(TsmKUserDto TsmKUserDto, Integer tpn, Long number);
      boolean checkVerificationCode(TsmKUserDto TsmKUserDto, Integer tpn, Long number, String code);
      boolean checkVerificationCodeByIdentifier(TsmKUserDto TsmKUserDto, String identifier, String code);
}