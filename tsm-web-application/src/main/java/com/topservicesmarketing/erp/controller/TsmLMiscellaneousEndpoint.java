package com.topservicesmarketing.erp.controller;

import com.topservicesmarketing.erp.dto.miscellaneous.*;
import com.topservicesmarketing.erp.exception.TsmErrors;
import com.topservicesmarketing.erp.exception.TsmException;
import com.topservicesmarketing.erp.service.miscellaneous.*;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;
import java.util.List;

/**
 * Created by Tree.Yip on 24/04/2024 06:10:28.
 */
@RestController
@RequestMapping("/miscellaneous")
@Api(value = "Miscellaneous API Endpoint", description = "Miscellaneous API Endpoint")
public class TsmLMiscellaneousEndpoint {

    @Autowired
    TsmLCountryService tsmLCountryService;

    @Autowired
    TsmLDeliverStatusService tsmLDeliverStatusService;

    @Autowired
    TsmLMerchantGradeService tsmLMerchantGradeService;

//    @Autowired
//    TsmLMerchantStoreGradeService tsmLMerchantStoreGradeService;

    @Autowired
    TsmLPaymentStatusService tsmLPaymentStatusService;

    @Autowired
    TsmLProductTypeService tsmLProductTypeService;

    @Autowired
    TsmLProductVendorService tsmLProductVendorService;

    @Autowired
    TsmLRegionService tsmLRegionService;

    @RequestMapping(value = "/country", method = RequestMethod.POST)
    @ApiOperation("Find the TsmLCountry")
    public TsmLCountryDto findCountry(@RequestBody TsmLCountryDto dto) {
      if (dto.getId() != null) {
          TsmLCountryDto that = tsmLCountryService.find(dto.getId());
          if (that == null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
          return that;
      }
      if (dto.getReference() != null) {
          TsmLCountryDto that = tsmLCountryService.find(dto.getReference());
          if (that == null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
          return that;
      }
      throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
    }

    @RequestMapping(value = "/country/{page}/{size}", method = RequestMethod.GET)
    @ApiOperation("Fetch the TsmLCountry list")
    public Page<TsmLCountryDto> fetchCountry(@PathVariable Integer page, @PathVariable Integer size) {
      Page<TsmLCountryDto> dtoPage = tsmLCountryService.findByActivePurgedIsNullOrderByIdDesc(1, page, size);
      return dtoPage;
    }

    @RequestMapping(value = "/deliver/status", method = RequestMethod.POST)
    @ApiOperation("Find the TsmLDeliverStatus")
    public TsmLDeliverStatusDto findDeliverStatus(@RequestBody TsmLDeliverStatusDto dto) {
        if (dto.getId() != null) {
            TsmLDeliverStatusDto that = tsmLDeliverStatusService.find(dto.getId());
            if (that == null) {
                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
            }
            return that;
        }
        if (dto.getReference() != null) {
            TsmLDeliverStatusDto that = tsmLDeliverStatusService.find(dto.getReference());
            if (that == null) {
                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
            }
            return that;
        }
        throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
    }

    @RequestMapping(value = "/deliver/status/{page}/{size}", method = RequestMethod.GET)
    @ApiOperation("Fetch the TsmLDeliverStatus list")
    public Page<TsmLDeliverStatusDto> fetchDeliverStatus(@PathVariable Integer page, @PathVariable Integer size) {
        Page<TsmLDeliverStatusDto> dtoPage = tsmLDeliverStatusService.findByActivePurgedIsNullOrderByIdDesc(1, page, size);
        return dtoPage;
    }

    @RequestMapping(value = "/merchant/grade", method = RequestMethod.POST)
    @ApiOperation("Find the TsmLMerchantGrade")
    public TsmLMerchantGradeDto findMerchantGrade(@RequestBody TsmLMerchantGradeDto dto) {
        if (dto.getId() != null) {
            TsmLMerchantGradeDto that = tsmLMerchantGradeService.find(dto.getId());
            if (that == null) {
                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
            }
            return that;
        }
        if (dto.getReference() != null) {
            TsmLMerchantGradeDto that = tsmLMerchantGradeService.find(dto.getReference());
            if (that == null) {
                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
            }
            return that;
        }
        throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
    }

    @RequestMapping(value = "/merchant/grade/{page}/{size}", method = RequestMethod.GET)
    @ApiOperation("Fetch the TsmLMerchantGrade list")
    public Page<TsmLMerchantGradeDto> fetchMerchantGrade(@PathVariable Integer page, @PathVariable Integer size) {
        Page<TsmLMerchantGradeDto> dtoPage = tsmLMerchantGradeService.findByActivePurgedIsNullOrderByIdDesc(1, page, size);
        return dtoPage;
    }

//    @RequestMapping(value = "/merchant/store/grade", method = RequestMethod.POST)
//    @ApiOperation("Find the TsmLMerchantStoreGrade")
//    public TsmLMerchantStoreGradeDto findMerchantStoreGrade(@RequestBody TsmLMerchantStoreGradeDto dto) {
//        if (dto.getId() != null) {
//            TsmLMerchantStoreGradeDto that = tsmLMerchantStoreGradeService.find(dto.getId());
//            if (that == null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//            return that;
//        }
//        if (dto.getReference() != null) {
//            TsmLMerchantStoreGradeDto that = tsmLMerchantStoreGradeService.find(dto.getReference());
//            if (that == null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//            return that;
//        }
//        throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//    }

//    @RequestMapping(value = "/merchant/store/grade/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmLMerchantStoreGrade list")
//    public Page<TsmLMerchantStoreGradeDto> fetchMerchantStoreGrade(@PathVariable Integer page, @PathVariable Integer size) {
//        Page<TsmLMerchantStoreGradeDto> dtoPage = tsmLMerchantStoreGradeService.findByActivePurgedIsNullOrderByIdDesc(1, page, size);
//        return dtoPage;
//    }

    @RequestMapping(value = "/payment/status", method = RequestMethod.POST)
    @ApiOperation("Find the TsmLPaymentStatus")
    public TsmLPaymentStatusDto findPaymentStatus(@RequestBody TsmLPaymentStatusDto dto) {
        if (dto.getId() != null) {
            TsmLPaymentStatusDto that = tsmLPaymentStatusService.find(dto.getId());
            if (that == null) {
                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
            }
            return that;
        }
        if (dto.getReference() != null) {
            TsmLPaymentStatusDto that = tsmLPaymentStatusService.find(dto.getReference());
            if (that == null) {
                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
            }
            return that;
        }
        throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
    }

    @RequestMapping(value = "/payment/status/{page}/{size}", method = RequestMethod.GET)
    @ApiOperation("Fetch the TsmLPaymentStatus list")
    public Page<TsmLPaymentStatusDto> fetchPaymentStatus(@PathVariable Integer page, @PathVariable Integer size) {
        Page<TsmLPaymentStatusDto> dtoPage = tsmLPaymentStatusService.findByActivePurgedIsNullOrderByIdDesc(1, page, size);
        return dtoPage;
    }

    @RequestMapping(value = "/product/type", method = RequestMethod.POST)
    @ApiOperation("Find the TsmLProductType")
    public TsmLProductTypeDto findProductType(@RequestBody TsmLProductTypeDto dto) {
        if (dto.getId() != null) {
            TsmLProductTypeDto that = tsmLProductTypeService.find(dto.getId());
            if (that == null) {
                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
            }
            return that;
        }
        if (dto.getReference() != null) {
            TsmLProductTypeDto that = tsmLProductTypeService.find(dto.getReference());
            if (that == null) {
                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
            }
            return that;
        }
        throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
    }

    @RequestMapping(value = "/product/type/{page}/{size}", method = RequestMethod.GET)
    @ApiOperation("Fetch the TsmLProductType list")
    public Page<TsmLProductTypeDto> fetchProductType(@PathVariable Integer page, @PathVariable Integer size) {
        Page<TsmLProductTypeDto> dtoPage = tsmLProductTypeService.findByActivePurgedIsNullOrderByIdDesc(1, page, size);
        return dtoPage;
    }

    @RequestMapping(value = "/product/vVendor", method = RequestMethod.POST)
    @ApiOperation("Find the TsmLProductVendor")
    public TsmLProductVendorDto findProductVendor(@RequestBody TsmLProductVendorDto dto) {
        if (dto.getId() != null) {
            TsmLProductVendorDto that = tsmLProductVendorService.find(dto.getId());
            if (that == null) {
                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
            }
            return that;
        }
        if (dto.getReference() != null) {
            TsmLProductVendorDto that = tsmLProductVendorService.find(dto.getReference());
            if (that == null) {
                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
            }
            return that;
        }
        throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
    }

    @RequestMapping(value = "/product/vVendor/{page}/{size}", method = RequestMethod.GET)
    @ApiOperation("Fetch the TsmLProductVendor list")
    public Page<TsmLProductVendorDto> fetchProductVendor(@PathVariable Integer page, @PathVariable Integer size) {
        Page<TsmLProductVendorDto> dtoPage = tsmLProductVendorService.findByActivePurgedIsNullOrderByIdDesc(1, page, size);
        return dtoPage;
    }

    @RequestMapping(value = "/region", method = RequestMethod.POST)
    @ApiOperation("Find the TsmLRegion")
    public TsmLRegionDto findRegion(@RequestBody TsmLRegionDto dto) {
        if (dto.getId() != null) {
            TsmLRegionDto that = tsmLRegionService.find(dto.getId());
            if (that == null) {
                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
            }
            return that;
        }
        if (dto.getReference() != null) {
            TsmLRegionDto that = tsmLRegionService.find(dto.getReference());
            if (that == null) {
                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
            }
            return that;
        }
        throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
    }

    @RequestMapping(value = "/region/{page}/{size}", method = RequestMethod.GET)
    @ApiOperation("Fetch the TsmLRegion list")
    public Page<TsmLRegionDto> fetchRegion(@PathVariable Integer page, @PathVariable Integer size) {
        Page<TsmLRegionDto> dtoPage = tsmLRegionService.findByActivePurgedIsNullOrderByIdDesc(1, page, size);
        return dtoPage;
    }
}