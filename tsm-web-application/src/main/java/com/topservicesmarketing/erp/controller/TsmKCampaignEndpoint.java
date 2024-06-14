package com.topservicesmarketing.erp.controller;

import com.topservicesmarketing.erp.dto.kernal.*;
import com.topservicesmarketing.erp.dto.miscellaneous.TsmLRegionDto;
import com.topservicesmarketing.erp.exception.TsmErrors;
import com.topservicesmarketing.erp.exception.TsmException;
import com.topservicesmarketing.erp.service.kernal.*;
import com.topservicesmarketing.erp.service.miscellaneous.*;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;
import java.util.List;

/**
 * Created by Tree.Yip on 24/04/2024 06:10:28.
 */
@RestController
@RequestMapping("/campaign")
@Api(value = "TsmKCampaign API Endpoint", description = "TsmKCampaign API Endpoint")
public class TsmKCampaignEndpoint {

    @Autowired
    TsmKCampaignService tsmKCampaignService;

    @Autowired
    TsmKProductService tsmKProductService;

    @Autowired
    TsmKClientService tsmKClientService;

    @Autowired
    TsmKMerchantService tsmKMerchantService;

    @Autowired
    TsmLRegionService tsmLRegionService;

    @RequestMapping(value = "/create", method = RequestMethod.POST)
    @ApiOperation("Create the TsmKCampaign")
    public List<TsmKCampaignDto> create(@RequestBody List<TsmKCampaignDto> dto) {
        for (TsmKCampaignDto i:dto) {
            if (i.getId() != null) {
                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
            }
            if (i.getReference() != null) {
                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
            }
        }
        dto = tsmKCampaignService.save(dto);
        return dto;
    }

    @RequestMapping(value = "/update", method = RequestMethod.PUT)
    @ApiOperation("Update the TsmKCampaign")
    public List<TsmKCampaignDto> update(@RequestBody List<TsmKCampaignDto> dto) {
        for (TsmKCampaignDto i:dto) {
            if (i.getReference() == null) {
                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
            }
            if (tsmKCampaignService.find(i.getReference()) == null) {
                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
            }
        }
        dto = tsmKCampaignService.save(dto);
        return dto;
    }

    @RequestMapping(value = "/delete", method = RequestMethod.DELETE)
    @ApiOperation("Delete the TsmKCampaign")
    public List<TsmKCampaignDto> delete(@RequestBody List<TsmKCampaignDto> dto) {
        for (TsmKCampaignDto i:dto) {
            if (i.getId() == null) {
                if (i.getReference() == null) {
                    throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
                }
                i = tsmKCampaignService.find(i.getReference());
            }
            i = tsmKCampaignService.find(i.getId());
        }
        dto = tsmKCampaignService.remove(dto);
        return dto;
    }

    @RequestMapping(value = "", method = RequestMethod.GET)
    @ApiOperation("Find the TsmKCampaign")
    public TsmKCampaignDto find(@RequestBody TsmKCampaignDto dto) {
        if (dto.getId() != null) {
            TsmKCampaignDto that = tsmKCampaignService.find(dto.getId());
            if (that == null) {
                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
            }
            return that;
        }
        if (dto.getReference() != null) {
            TsmKCampaignDto that = tsmKCampaignService.find(dto.getReference());
            if (that == null) {
                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
            }
            return that;
        }
        throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
    }

    @RequestMapping(value = "/{page}/{size}", method = RequestMethod.GET)
    @ApiOperation("Fetch the TsmKCampaign list")
    public Page<TsmKCampaignDto> fetch(@PathVariable Integer page, @PathVariable Integer size) {
        Page<TsmKCampaignDto> dtoPage = tsmKCampaignService.findByActivePurgedIsNullOrderByIdDesc(1, page, size);
        return dtoPage;
    }

    @RequestMapping(value = "/search/product/{page}/{size}", method = RequestMethod.GET)
    @ApiOperation("Fetch the TsmKCampaign list")
    public Page<TsmKCampaignDto> fetchProduct(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKProductDto product) {
        if (product.getId() != null) {
            TsmKProductDto that = tsmKProductService.find(product.getId());
            if (that != null) {
                product = that;
            }
        } else if (product.getReference() != null) {
            TsmKProductDto that = tsmKProductService.find(product.getReference());
            if (that != null) {
                product = that;
            }
        }
        Page<TsmKCampaignDto> dtoPage = tsmKCampaignService.findByProductActivePurgedIsNullOrderByIdDesc(product, 1, page, size);
        return dtoPage;
    }

//    @RequestMapping(value = "/search/client/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKCampaign list")
//    public Page<TsmKCampaignDto> fetchClient(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKClientDto client) {
//        if (client.getId() != null) {
//            TsmKClientDto that = tsmKClientService.find(client.getId());
//            if (that != null) {
//                client = that;
//            }
//        } else if (client.getReference() != null) {
//            TsmKClientDto that = tsmKClientService.find(client.getReference());
//            if (that != null) {
//                client = that;
//            }
//        }
//        Page<TsmKCampaignDto> dtoPage = tsmKCampaignService.findByClientActivePurgedIsNullOrderByIdDesc(client, 1, page, size);
//        return dtoPage;
//    }

    @RequestMapping(value = "/search/client/{client}/{page}/{size}", method = RequestMethod.GET)
    @ApiOperation("Fetch the TsmKCampaign list")
    public Page<TsmKCampaignDto> fetchClient(@PathVariable Integer page, @PathVariable Integer size, @PathVariable Integer client) {
        Page<TsmKCampaignDto> dtoPage = tsmKCampaignService.findByClientActivePurgedIsNullOrderByIdDesc(client, 1, page, size);
        return dtoPage;
    }

//    @RequestMapping(value = "/search/clientAgent/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKCampaign list")
//    public Page<TsmKCampaignDto> fetchClientAgent(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKClientDto clientAgent) {
//        if (clientAgent.getId() != null) {
//            TsmKClientDto that = tsmKClientService.find(clientAgent.getId());
//            if (that != null) {
//                clientAgent = that;
//            }
//        } else if (clientAgent.getReference() != null) {
//            TsmKClientDto that = tsmKClientService.find(clientAgent.getReference());
//            if (that != null) {
//                clientAgent = that;
//            }
//        }
//        Page<TsmKCampaignDto> dtoPage = tsmKCampaignService.findByClientAgentActivePurgedIsNullOrderByIdDesc(clientAgent, 1, page, size);
//        return dtoPage;
//    }

    @RequestMapping(value = "/search/clientAgent/{clientAgent}/{page}/{size}", method = RequestMethod.GET)
    @ApiOperation("Fetch the TsmKCampaign list")
    public Page<TsmKCampaignDto> fetchClientAgent(@PathVariable Integer page, @PathVariable Integer size, @PathVariable Integer clientAgent) {
        Page<TsmKCampaignDto> dtoPage = tsmKCampaignService.findByClientAgentActivePurgedIsNullOrderByIdDesc(clientAgent, 1, page, size);
        return dtoPage;
    }

    @RequestMapping(value = "/search/merchant/{page}/{size}", method = RequestMethod.GET)
    @ApiOperation("Fetch the TsmKCampaign list")
    public Page<TsmKCampaignDto> fetchMerchant(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKMerchantDto merchant) {
        if (merchant.getId() != null) {
            TsmKMerchantDto that = tsmKMerchantService.find(merchant.getId());
            if (that != null) {
                merchant = that;
            }
        } else if (merchant.getReference() != null) {
            TsmKMerchantDto that = tsmKMerchantService.find(merchant.getReference());
            if (that != null) {
                merchant = that;
            }
        }
        Page<TsmKCampaignDto> dtoPage = tsmKCampaignService.findByMerchantActivePurgedIsNullOrderByIdDesc(merchant, 1, page, size);
        return dtoPage;
    }

    @RequestMapping(value = "/search/targetRegion/{page}/{size}", method = RequestMethod.GET)
    @ApiOperation("Fetch the TsmKCampaign list")
    public Page<TsmKCampaignDto> fetchTargetRegion(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmLRegionDto targetRegion) {
        if (targetRegion.getId() != null) {
            TsmLRegionDto that = tsmLRegionService.find(targetRegion.getId());
            if (that != null) {
                targetRegion = that;
            }
        } else if (targetRegion.getReference() != null) {
            TsmLRegionDto that = tsmLRegionService.find(targetRegion.getReference());
            if (that != null) {
                targetRegion = that;
            }
        }
        Page<TsmKCampaignDto> dtoPage = tsmKCampaignService.findByTargetRegionActivePurgedIsNullOrderByIdDesc(targetRegion, 1, page, size);
        return dtoPage;
    }

    @RequestMapping(value = "/search/example/{page}/{size}", method = RequestMethod.GET)
    @ApiOperation("Fetch the TsmKCampaign list")
    public Page<TsmKCampaignDto> fetchDeliveredBy(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKCampaignDto TsmKCampaignDto) {
        Page<TsmKCampaignDto> dtoPage = tsmKCampaignService.findByExampleOrderByIdDesc(TsmKCampaignDto, page, size);
        return dtoPage;
    }

    @RequestMapping(value = "/search/example/{dateFrom}/{dateTo}/{page}/{size}", method = RequestMethod.GET)
    @ApiOperation("Fetch the TsmKCampaign list")
    public Page<TsmKCampaignDto> fetchDeliveredBy(@PathVariable String dateFrom, @PathVariable String dateTo,
                                                  @PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKCampaignDto TsmKCampaignDto) throws ParseException {
        Page<TsmKCampaignDto> dtoPage = tsmKCampaignService.findByExampleOrderByIdDesc(TsmKCampaignDto, dateFrom, dateTo, page, size);
        return dtoPage;
    }
}