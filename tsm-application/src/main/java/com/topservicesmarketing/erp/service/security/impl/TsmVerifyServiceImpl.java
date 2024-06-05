package com.topservicesmarketing.erp.service.security.impl;

import com.topservicesmarketing.erp.dto.kernal.TsmKUserDto;
import com.topservicesmarketing.erp.service.security.TsmVerifyService;
import com.twilio.Twilio;
import com.twilio.rest.verify.v2.Service;
import com.twilio.rest.verify.v2.service.Verification;
import com.twilio.rest.verify.v2.service.VerificationCheck;
import org.apache.http.client.RedirectStrategy;
import org.apache.http.impl.client.DefaultRedirectStrategy;

/**
 * Created by Tree.Yip on 03/05/2022 10:47:02.
 */
@org.springframework.stereotype.Service
public class TsmVerifyServiceImpl implements TsmVerifyService {

//    @Autowired
//    @Value("#{tsmTwilioAccountSid}")
    private String tsmTwilioAccountSid;

//    @Autowired
//    @Value("#{tsmTwilioAuthToken}")
    private String tsmTwilioAuthToken;

//    @Autowired
//    @Value("#{tsmTwilioServiceSid}")
    private String tsmTwilioServiceSid;

    private RedirectStrategy redirectStrategy = new DefaultRedirectStrategy(new String[0]);

    @Override
    public void sendVerificationCode(TsmKUserDto tsmKUserDto, Integer tpn, Long number) {
        Twilio.init(tsmTwilioAccountSid, tsmTwilioAuthToken);
        Verification verification = Verification.creator(tsmTwilioServiceSid, "+" + tpn.toString() + number.toString(), "sms").create();
    }

    @Override
    public boolean checkVerificationCode(TsmKUserDto TsmKUserDto, Integer tpn, Long number, String code) {
        Twilio.init(tsmTwilioAccountSid, tsmTwilioAuthToken);
        Service service = Service.fetcher(tsmTwilioServiceSid).fetch();
        if (code.length() != service.getCodeLength()) return false;
        VerificationCheck verificationCheck = // VerificationCheck.creator(ecmTwilioServiceSid).setCode(code).setTo("+" + tpn + number).create();
                VerificationCheck.creator(tsmTwilioServiceSid, code).setTo("+" + tpn.toString() + number.toString()).create();
        return verificationCheck.getStatus().equalsIgnoreCase("approved");
    }

    @Override
    public boolean checkVerificationCodeByIdentifier(TsmKUserDto TsmKUserDto, String identifier, String code) {
        Twilio.init(tsmTwilioAccountSid, tsmTwilioAuthToken);
        Service service = Service.fetcher(tsmTwilioServiceSid).fetch();
        if (code.length() != service.getCodeLength()) return false;
        VerificationCheck verificationCheck = // VerificationCheck.creator(ecmTwilioServiceSid).setCode(code).setTo("+" + tpn + number).create();
                VerificationCheck.creator(tsmTwilioServiceSid, code).setTo("+" + identifier).create();
        return verificationCheck.getStatus().equalsIgnoreCase("approved");
    }
}