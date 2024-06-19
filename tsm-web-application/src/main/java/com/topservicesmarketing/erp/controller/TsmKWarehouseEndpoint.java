package com.topservicesmarketing.erp.controller;

import com.topservicesmarketing.erp.dto.kernal.*;
import com.topservicesmarketing.erp.exception.TsmErrors;
import com.topservicesmarketing.erp.exception.TsmException;
import com.topservicesmarketing.erp.service.kernal.*;
import com.topservicesmarketing.erp.service.kernal.user.TsmKUserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by Tree.Yip on 20/06/2024 04:10:28.
 */
@RestController
@RequestMapping("/warehouse")
@Api(value = "TsmKWarehouse API Endpoint", description = "TsmKWarehouse API Endpoint")
public class TsmKWarehouseEndpoint {

    @Autowired
    TsmKWarehouseStockService tsmKWarehouseStockService;

    @RequestMapping(value = "/stock", method = RequestMethod.GET)
    public Page<TsmKWarehouseStockDto> find() {
        return tsmKWarehouseStockService.findByActivePurgedIsNullOrderByIdDesc(1, 0, 505);
    }


}