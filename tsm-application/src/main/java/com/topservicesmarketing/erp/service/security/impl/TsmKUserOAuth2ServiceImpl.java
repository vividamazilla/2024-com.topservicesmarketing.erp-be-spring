package com.topservicesmarketing.erp.service.security.impl;

import com.topservicesmarketing.erp.dto.kernal.TsmKUserDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKUserEntity;
import com.topservicesmarketing.erp.jpa.entity.security.TsmKUserVisitable;
import com.topservicesmarketing.erp.jpa.entity.security.TsmKUserVisitor;
import com.topservicesmarketing.erp.repository.kernal.TsmKUserRepository;
import com.topservicesmarketing.erp.service.security.TsmVerifyService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.oauth2.common.exceptions.InvalidGrantException;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.inject.Named;
import javax.servlet.http.HttpServletRequest;

/**
 * Created by Tree.Yip on 06/09/2023 16:22:18.
 */
@Service("TsmKUserOAuth2Service")
public class TsmKUserOAuth2ServiceImpl implements UserDetailsService {

    @Autowired
    @Named("TsmKUserOAuth2Visitor")
    private TsmKUserVisitor<User, RuntimeException> tsmKUserVisitor;

    @Autowired
    private TsmVerifyService tsmVerifyService;

    @Autowired
    private TsmKUserRepository tsmKUserRepository;

    @Override
    public UserDetails loadUserByUsername(String identifier) throws UsernameNotFoundException {
//        HttpServletRequest request  = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
//        String sms = request.getHeader("Sms-Authorization");
//        TsmKUserVisitable visitable = tsmKUserRepository.findByIdentifier(identifier);
//        if (visitable == null) {
//            throw new UsernameNotFoundException(identifier);
//        }
//        if (sms != null) {
//            // Check sms
//            TsmKUserEntity userEntity = (TsmKUserEntity) visitable;
//            TsmKUserDto userDto = new TsmKUserDto();
//            ModelMapper mapper = new ModelMapper();
//            mapper.map(userEntity,userDto);
//            boolean sms_valid = tsmVerifyService.checkVerificationCodeByIdentifier(userDto, userDto.getIdentifier(), sms);
//            if (!sms_valid) {
//                throw new InvalidGrantException("Bad credentials SMS");
//            }
//        }
//        return visitable.accept(tsmKUserVisitor);

        return null;
    }

}
