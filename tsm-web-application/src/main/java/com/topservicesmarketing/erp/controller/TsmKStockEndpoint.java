package com.topservicesmarketing.erp.controller;

import com.topservicesmarketing.erp.dto.kernal.*;
import com.topservicesmarketing.erp.exception.TsmErrors;
import com.topservicesmarketing.erp.exception.TsmException;
import com.topservicesmarketing.erp.service.kernal.*;
import com.topservicesmarketing.erp.service.kernal.user.TsmKUserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

/**
 * Created by Tree.Yip on 20/06/2024 04:10:28.
 */
@RestController
@RequestMapping("/stock")
@Api(value = "TsmKWarehouse API Endpoint", description = "TsmKWarehouse API Endpoint")
public class TsmKStockEndpoint {

    @Autowired
    TsmKProductService tsmKProductService;

    @Autowired
    TsmKWarehouseService tsmKWarehouseService;

    @Autowired
    TsmKWarehouseLocatorService tsmKWarehouseLocatorService;

    @Autowired
    TsmKWarehouseMovementService tsmKWarehouseMovementService;

    @Autowired
    TsmKWarehouseMovementLineService tsmKWarehouseMovementLineService;

    @Autowired
    TsmKWarehouseReceiptService tsmKWarehouseReceiptService;

    @Autowired
    TsmKWarehouseReceiptLineService tsmKWarehouseReceiptLineService;

    @Autowired
    TsmKWarehouseShipmentService tsmKWarehouseShipmentService;

    @Autowired
    TsmKWarehouseShipmentLineService tsmKWarehouseShipmentLineService;

    @Autowired
    TsmKWarehouseStocktakeService tsmKWarehouseStocktakeService;

    @Autowired
    TsmKWarehouseStocktakeLineService tsmKWarehouseStocktakeLineService;

    @Autowired
    TsmKWarehouseStockService tsmKWarehouseStockService;

    @Autowired
    TsmKUserService tsmKUserService;

    @Autowired
    TsmKStoreService tsmKStoreService;

    @Autowired
    TsmKClientService tsmKClientService;

    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN', 'TSM_ROLE_STAFF', 'TSM_ROLE_DRIVER', 'TSM_ROLE_WAREHOUSE')")
    @RequestMapping(value = "/products", method = RequestMethod.GET)
    @ApiOperation("Find all the TsmKProduct")
    public List<TsmKProductDto> findProducts(@RequestParam String keyword) {
        if (keyword != null && keyword.length() > 0) {
            return tsmKProductService.findByReNameOrInformationOrderByNameAsc(keyword, keyword);
        }
        return tsmKProductService.findAllOrderByNameAsc();
    }

    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN', 'TSM_ROLE_STAFF', 'TSM_ROLE_DRIVER', 'TSM_ROLE_WAREHOUSE')")
    @RequestMapping(value = "/locators", method = RequestMethod.GET)
    @ApiOperation("Find all the TsmKWarehouseLocator")
    public List<TsmKWarehouseLocatorDto> findLocators() {
        return tsmKWarehouseLocatorService.findAll();
    }

    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN', 'TSM_ROLE_STAFF', 'TSM_ROLE_DRIVER', 'TSM_ROLE_WAREHOUSE')")
    @RequestMapping(value = "/receipts", method = RequestMethod.POST)
    @ApiOperation("Find all the TsmKReceipt")
    public List<TsmKWarehouseReceiptDto> findReceipts(@RequestParam String date_from, @RequestParam String date_to, @RequestBody TsmKWarehouseReceiptDto receiptDto) throws ParseException {
        if (date_from != null && date_from.length() == 0) {
            date_from = null;
        }
        if (date_to != null && date_to.length() == 0) {
            date_to = null;
        }
        List<TsmKWarehouseReceiptDto> dtoList = tsmKWarehouseReceiptService.findAllByDocumentNumberClient_NameReceiptDateBetween(receiptDto, date_from, date_to);
        List<TsmKWarehouseReceiptDto> rtnList = new ArrayList<>();
        for (TsmKWarehouseReceiptDto dto: dtoList) {
            dto.setClient(null);
            dto.setUser(null);
            if(dto.getComplete().equals(receiptDto.getComplete()))
                rtnList.add(dto);
        }
        return rtnList;
    }

    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN', 'TSM_ROLE_STAFF', 'TSM_ROLE_DRIVER', 'TSM_ROLE_WAREHOUSE')")
    @RequestMapping(value = "/receipt/{reference}/lines", method = RequestMethod.GET)
    @ApiOperation("Find all the TsmKWarehouseReceiptLine")
    public List<TsmKWarehouseReceiptLineDto> findReceiptLines(@PathVariable String reference) {
        TsmKWarehouseReceiptDto receiptDto = tsmKWarehouseReceiptService.find(reference);
        if (receiptDto == null) {
            throw new TsmException(TsmErrors.TSM_K_RECEIPT_NOT_EXISTS);
        }
        List<TsmKWarehouseReceiptLineDto> dtoList = tsmKWarehouseReceiptLineService.findAllByReceipt(receiptDto);
        List<TsmKWarehouseReceiptLineDto> rtnList = new ArrayList<>();
        for (TsmKWarehouseReceiptLineDto line: dtoList) {
            line.setReceipt(null);
            rtnList.add(line);
        }
        return rtnList;
    }

    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN', 'TSM_ROLE_STAFF', 'TSM_ROLE_DRIVER', 'TSM_ROLE_WAREHOUSE')")
    @RequestMapping(value = "/receipt", method = RequestMethod.POST)
    @ApiOperation("Save the TsmKWarehouseReceipt")
    public TsmKWarehouseReceiptDto saveReceipt(@RequestBody TsmKWarehouseReceiptDto receipt) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        TsmKUserDto kUserDto = tsmKUserService.findByIdentifier(auth.getName());

        if (receipt == null || receipt.getReference() == null) {
            throw new TsmException(TsmErrors.TSM_K_RECEIPT_NOT_EXISTS);
        }

        TsmKWarehouseReceiptDto receiptDto = tsmKWarehouseReceiptService.find(receipt.getReference());
        if (receiptDto == null) {
            throw new TsmException(TsmErrors.TSM_K_RECEIPT_NOT_EXISTS);
        }

        //set up the receipt to be saved
        TsmKClientDto clientDto = tsmKClientService.find(receiptDto.getClient().getId());
        if (clientDto == null){
            throw new TsmException(TsmErrors.TSM_K_CLIENT_NOT_EXISTS); // Client not exists
        }

        receiptDto.setClient(clientDto);
        receiptDto.setClient_Name(clientDto.getName());
        receiptDto.setUser(kUserDto.getId());
        receiptDto.setDocumentNumber(receipt.getDocumentNumber() != null ? receipt.getDocumentNumber() : "");
        receiptDto.setReceiptDate(receipt.getReceiptDate()); // set as present at default
        receiptDto.setLineCount(receipt.getLineCount());
        receiptDto.setLines(receipt.getLines());
//        receiptDto.setComplete(receipt.getComplete() != null ? receipt.getComplete() : 0);
//        receiptDto.setActive(1);
//        receiptDto.setMade(receipt.getMade());

        List<TsmKWarehouseReceiptLineDto> newList = new ArrayList<>();
        for (TsmKWarehouseReceiptLineDto lineDto: receiptDto.getLines()) {
            TsmKWarehouseReceiptLineDto tmp = tsmKWarehouseReceiptLineService.find(lineDto.getReference());
            if(tmp == null){
                tmp = new TsmKWarehouseReceiptLineDto();
            }
            new ModelMapper().map(lineDto, tmp);
            newList.add(tmp);
            TsmKProductDto productDto = tsmKProductService.find(lineDto.getProduct().getReference());
            tmp.setProduct(productDto);
            tmp.setProduct_Name(productDto.getName());
            TsmKWarehouseLocatorDto locatorDto = tsmKWarehouseLocatorService.find(lineDto.getLocator().getReference());
            tmp.setLocator(locatorDto);
        }
        receiptDto.setLines(null);
        tsmKWarehouseReceiptService.save(receiptDto);
        tsmKWarehouseReceiptLineService.save(newList);
        return tsmKWarehouseReceiptService.find(receiptDto.getReference());
    }

    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN', 'TSM_ROLE_STAFF', 'TSM_ROLE_DRIVER', 'TSM_ROLE_WAREHOUSE')")
    @RequestMapping(value = "/receipt/{reference}/complete", method = RequestMethod.PUT)
    @ApiOperation("Complete the TsmKWarehouseReceipt")
    public void completeReceipt(@PathVariable String reference) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        TsmKUserDto kUserDto = tsmKUserService.findByIdentifier(auth.getName());

        TsmKWarehouseReceiptDto receiptDto = tsmKWarehouseReceiptService.find(reference);
        if (receiptDto == null) {
            throw new TsmException(TsmErrors.TSM_K_RECEIPT_NOT_EXISTS);
        }
        if (receiptDto.getComplete() == 1) {
            throw new TsmException(TsmErrors.TSM_K_RECEIPT_ALREADY_COMPLETED);
        }

        List<TsmKWarehouseReceiptLineDto> receiptLineDtoList = tsmKWarehouseReceiptLineService.findAllByReceipt(receiptDto);

        List<TsmKWarehouseReceiptLineDto> newList = new ArrayList<>();
        for(TsmKWarehouseReceiptLineDto lineDto: receiptLineDtoList) {

            TsmKWarehouseReceiptLineDto tmp = tsmKWarehouseReceiptLineService.find(lineDto.getReference());
            new ModelMapper().map(lineDto, tmp);
            newList.add(tmp);
            TsmKProductDto productDto = tsmKProductService.find(lineDto.getProduct().getReference());
            tmp.setProduct(productDto);
            tmp.setProduct_Name(productDto.getName());
            TsmKWarehouseLocatorDto locatorDto = tsmKWarehouseLocatorService.find(lineDto.getLocator().getReference());
            tmp.setLocator(locatorDto);

            TsmKWarehouseStockDto stockDto = new TsmKWarehouseStockDto();
            stockDto.setLocator(tmp.getLocator());
            stockDto.setProduct(tmp.getProduct());
            stockDto.setProduct_Name(tmp.getProduct_Name());
            stockDto.setQuantity(tmp.getQuantityScanned() != null ? tmp.getQuantityScanned():tmp.getQuantityExpected()); // QuantityScanned
            stockDto.setActive(1);
            tsmKWarehouseStockService.save(stockDto);
        }

        receiptDto.setLines(null);
        receiptDto.setComplete(1);
        tsmKWarehouseReceiptService.save(receiptDto);
        tsmKWarehouseReceiptLineService.save(newList);
    }

    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN', 'TSM_ROLE_STAFF', 'TSM_ROLE_DRIVER', 'TSM_ROLE_WAREHOUSE')")
    @RequestMapping(value = "/shipments", method = RequestMethod.POST)
    @ApiOperation("Find all the TsmKWarehouseShipment")
    public List<TsmKWarehouseShipmentDto> findShipments(@RequestParam String date_from, @RequestParam String date_to, @RequestBody TsmKWarehouseShipmentDto shipmentDto) throws ParseException {
        if (date_from != null && date_from.length() == 0) {
            date_from = null;
        }
        if (date_to != null && date_to.length() == 0) {
            date_to = null;
        }
        List<TsmKWarehouseShipmentDto> dtoList = tsmKWarehouseShipmentService.findAllByDocumentNumberStore_NameShipmentDateBetween(shipmentDto, date_from, date_to);
        List<TsmKWarehouseShipmentDto> rtnList = new ArrayList<>();
        for (TsmKWarehouseShipmentDto dto: dtoList) {
            dto.getStore().setMerchant(null);
            dto.setUser(null);
            if(dto.getComplete().equals(shipmentDto.getComplete()))
                rtnList.add(dto);
        }
        return rtnList;
    }

    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN', 'TSM_ROLE_STAFF', 'TSM_ROLE_DRIVER', 'TSM_ROLE_WAREHOUSE')")
    @RequestMapping(value = "/shipment/{reference}/lines", method = RequestMethod.GET)
    @ApiOperation("Find all the TsmKWarehouseShipmentLine")
    public List<TsmKWarehouseShipmentLineDto> findShipmentLines(@PathVariable String reference) {
        TsmKWarehouseShipmentDto shipmentDto = tsmKWarehouseShipmentService.find(reference);
        if (shipmentDto == null) {
            throw new TsmException(TsmErrors.TSM_K_SHIPMENT_NOT_EXISTS);
        }
        List<TsmKWarehouseShipmentLineDto> dtoList = tsmKWarehouseShipmentLineService.findAllByShipment(shipmentDto);
        List<TsmKWarehouseShipmentLineDto> rtnList = new ArrayList<>();
        for (TsmKWarehouseShipmentLineDto line: dtoList) {
            line.setShipment(null);
            line.getProduct().setClient(null);
            line.getProduct().setClientAgent(null);
            rtnList.add(line);
        }
        return rtnList;
    }

    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN', 'TSM_ROLE_STAFF', 'TSM_ROLE_DRIVER', 'TSM_ROLE_WAREHOUSE')")
    @RequestMapping(value = "/shipment", method = RequestMethod.POST)
    @ApiOperation("Save the TsmKWarehouseShipment")
    public TsmKWarehouseShipmentDto saveShipment(@RequestBody TsmKWarehouseShipmentDto shipment) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        TsmKUserDto kUserDto = tsmKUserService.findByIdentifier(auth.getName());

        if (shipment == null || shipment.getReference() == null){
            throw new TsmException(TsmErrors.TSM_K_SHIPMENT_NOT_EXISTS);
        }

        TsmKWarehouseShipmentDto shipmentDto = tsmKWarehouseShipmentService.find(shipment.getReference()); // get store from service by reference or id
        if (shipmentDto == null) {
            throw new TsmException(TsmErrors.TSM_K_SHIPMENT_NOT_EXISTS); // should be TsmKStore not exists
        }

        TsmKStoreDto storeDto = tsmKStoreService.find(shipment.getStore().getId());
        if (storeDto == null) {
            throw new TsmException(TsmErrors.TSM_K_STORE_NOT_EXISTS);
        }

        shipmentDto.setStore(storeDto);
        shipmentDto.setStore_Name(storeDto.getName());
        shipmentDto.setUser(kUserDto.getId());
        shipmentDto.setDocumentNumber(shipment.getDocumentNumber() != null ? shipment.getDocumentNumber() : "");
        shipmentDto.setShipmentDate(shipment.getShipmentDate()); // set as present at default
        shipmentDto.setLineCount(shipment.getLineCount());
        shipmentDto.setLines(shipment.getLines());
//        shipmentDto.setComplete(shipment.getComplete() != null ? shipment.getComplete() : 0);
//        shipmentDto.setActive(1);
//        shipmentDto.setMade(shipment.getMade() != null ? shipment.getMade() : 0);

        List<TsmKWarehouseShipmentLineDto> newList = new ArrayList<>();
        for (TsmKWarehouseShipmentLineDto lineDto: shipmentDto.getLines()) {
            TsmKWarehouseShipmentLineDto tmp = tsmKWarehouseShipmentLineService.find(lineDto.getReference());
            if(tmp == null){
                tmp = new TsmKWarehouseShipmentLineDto();
            }
            new ModelMapper().map(lineDto, tmp);
            newList.add(tmp);
            TsmKProductDto productDto = tsmKProductService.find(lineDto.getProduct().getReference());
            tmp.setProduct(productDto);
            tmp.setProduct_Name(productDto.getName());
            TsmKWarehouseLocatorDto locatorDto = tsmKWarehouseLocatorService.find(lineDto.getLocator().getReference());
            tmp.setLocator(locatorDto);
        }
        shipmentDto.setLines(null);
        tsmKWarehouseShipmentService.save(shipmentDto);
        tsmKWarehouseShipmentLineService.save(newList);

        return tsmKWarehouseShipmentService.find(shipmentDto.getReference());
    }

    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN', 'TSM_ROLE_STAFF', 'TSM_ROLE_DRIVER', 'TSM_ROLE_WAREHOUSE')")
    @RequestMapping(value = "/shipment/{reference}/complete", method = RequestMethod.PUT)
    @ApiOperation("Complete the TsmKWarehouseShipment")
    public void completeShipment(@PathVariable String reference) {
        TsmKWarehouseShipmentDto shipmentDto = tsmKWarehouseShipmentService.find(reference);
        if (shipmentDto == null) {
            throw new TsmException(TsmErrors.TSM_K_SHIPMENT_NOT_EXISTS);
        }
        if (shipmentDto.getComplete() == 1) {
            throw new TsmException(TsmErrors.TSM_K_SHIPMENT_ALREADY_COMPLETED);
        }

        //update the quantity in the stock table
        List<TsmKWarehouseShipmentLineDto> shipmentLineDtoList = tsmKWarehouseShipmentLineService.findAllByShipment(shipmentDto);
        if (shipmentLineDtoList.size() == 0){
            throw new TsmException(TsmErrors.TSM_K_SHIPMENT_NOT_EXISTS);
        }

        List<TsmKWarehouseShipmentLineDto> newList = new ArrayList<>();
        for (TsmKWarehouseShipmentLineDto lineDto: shipmentLineDtoList) {

            TsmKWarehouseShipmentLineDto tmp = tsmKWarehouseShipmentLineService.find(lineDto.getReference());
            new ModelMapper().map(lineDto, tmp);
            newList.add(tmp);
            TsmKProductDto productDto = tsmKProductService.find(lineDto.getProduct().getReference());
            tmp.setProduct(productDto);
            tmp.setProduct_Name(productDto.getName());
            TsmKWarehouseLocatorDto locatorDto = tsmKWarehouseLocatorService.find(lineDto.getLocator().getReference());
            tmp.setLocator(locatorDto);

            TsmKWarehouseStockDto stockDto = new TsmKWarehouseStockDto();
            stockDto.setLocator(tmp.getLocator());
            stockDto.setProduct(tmp.getProduct());
            stockDto.setProduct_Name(tmp.getProduct_Name());
            stockDto.setQuantity(tmp.getQuantityScanned() != null ? -tmp.getQuantityScanned(): -tmp.getQuantityExcepted()); // QuantityScanned
            stockDto.setActive(1);
            tsmKWarehouseStockService.save(stockDto);
        }

        shipmentDto.setLines(null);
        shipmentDto.setComplete(1);
        tsmKWarehouseShipmentService.save(shipmentDto);
        tsmKWarehouseShipmentLineService.save(newList);
    }

    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN', 'TSM_ROLE_STAFF', 'TSM_ROLE_DRIVER', 'TSM_ROLE_WAREHOUSE')")
    @RequestMapping(value = "/movements", method = RequestMethod.POST)
    @ApiOperation("Find all the TsmKWarehouseMovement")
    public List<TsmKWarehouseMovementDto> findMovements(@RequestParam String date_from, @RequestParam String date_to, @RequestBody TsmKWarehouseMovementDto movementDto) throws ParseException {
        if (date_from != null && date_from.length() == 0) {
            date_from = null;
        }
        if (date_to != null && date_to.length() == 0) {
            date_to = null;
        }
        List<TsmKWarehouseMovementDto> dtoList = tsmKWarehouseMovementService.findAllByDocumentNumberMovementDateBetween(movementDto, date_from, date_to);
        List<TsmKWarehouseMovementDto> rtnList = new ArrayList<>();
        for (TsmKWarehouseMovementDto dto: dtoList) {
            dto.setUser(null);
            if(dto.getComplete().equals(movementDto.getComplete()))
                rtnList.add(dto);
        }
        return rtnList;
    }

    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN', 'TSM_ROLE_STAFF', 'TSM_ROLE_DRIVER', 'TSM_ROLE_WAREHOUSE')")
    @RequestMapping(value = "/movement/{reference}/lines", method = RequestMethod.GET)
    @ApiOperation("Find all the TsmKWarehouseMovementLine")
    public TsmKWarehouseMovementDto findMovementLines(@PathVariable String reference) {
        TsmKWarehouseMovementDto movementDto = tsmKWarehouseMovementService.find(reference);
        if (movementDto == null) {
            throw new TsmException(TsmErrors.TSM_K_MOVEMENT_NOT_EXISTS);
        }
//        List<TsmKWarehouseMovementLineDto> dtoList = tsmKWarehouseMovementLineService.findAllByMovementOrderByIdDesc(movementDto);
//        List<TsmKWarehouseMovementLineDto> rtnList = new ArrayList<>();
        for (TsmKWarehouseMovementLineDto line: movementDto.getLines()) {
            line.getProduct().setClient(null);
            line.getProduct().setClientAgent(null);
        }
        for (TsmKWarehouseMovementLineDto line: movementDto.getInLines()) {
            line.getProduct().setClient(null);
            line.getProduct().setClientAgent(null);
        }
        for (TsmKWarehouseMovementLineDto line: movementDto.getOutLines()) {
            line.getProduct().setClient(null);
            line.getProduct().setClientAgent(null);
        }
        return movementDto;
    }

    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN', 'TSM_ROLE_STAFF', 'TSM_ROLE_DRIVER', 'TSM_ROLE_WAREHOUSE')")
    @RequestMapping(value = "/movement/date/{movement_date}", method = RequestMethod.POST)
    @ApiOperation("Create the TsmKWarehouseMovement")
    public TsmKWarehouseMovementDto createMovement(@PathVariable String movement_date) throws ParseException {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        TsmKUserDto kUserDto = tsmKUserService.findByIdentifier(auth.getName());

        TsmKWarehouseMovementDto movementDto = new TsmKWarehouseMovementDto();
        movementDto.setDocumentNumber("");
        movementDto.setMovementDate(new java.sql.Date(
                new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(movement_date + " 00:00:00").getTime()));
        movementDto.setComplete(0);
        movementDto.setUser(kUserDto.getId());
        movementDto.setActive(1);
        movementDto = tsmKWarehouseMovementService.save(movementDto);
        movementDto = tsmKWarehouseMovementService.find(movementDto.getId());
        return movementDto;
    }

    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN', 'TSM_ROLE_STAFF', 'TSM_ROLE_DRIVER', 'TSM_ROLE_WAREHOUSE')")
    @RequestMapping(value = "/movement", method = RequestMethod.POST)
    @ApiOperation("Save the TsmKWarehouseMovement")
    public TsmKWarehouseMovementDto saveMovement(@RequestBody TsmKWarehouseMovementDto movement) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        TsmKUserDto kUserDto = tsmKUserService.findByIdentifier(auth.getName());

        if (movement == null || movement.getReference() == null) {
            throw new TsmException(TsmErrors.TSM_K_MOVEMENT_NOT_EXISTS); // invalid input
        }

        TsmKWarehouseMovementDto movementDto = tsmKWarehouseMovementService.find(movement.getReference());
        if (movementDto == null) {
            throw new TsmException(TsmErrors.TSM_K_MOVEMENT_NOT_EXISTS);
        }

        movementDto.setUser(kUserDto.getId());
        movementDto.setLineCount(movement.getLineCount());
        movementDto.setLines(movement.getLines());
//        movementDto.setInLines(movement.getInLines());
//        movementDto.setOutLines(movement.getOutLines());
//        movementDto.setComplete(movement.getComplete() != null ? movement.getComplete() : 0);
//        movementDto.setActive(1);

        List<TsmKWarehouseMovementLineDto> newList = new ArrayList<>();
        for (TsmKWarehouseMovementLineDto lineDto: movementDto.getLines()) {
            TsmKWarehouseMovementLineDto tmp = tsmKWarehouseMovementLineService.find(lineDto.getReference());
            if(tmp == null){
                tmp = new TsmKWarehouseMovementLineDto();
            }
            new ModelMapper().map(lineDto, tmp);
            newList.add(tmp);
            TsmKProductDto productDto = tsmKProductService.find(lineDto.getProduct().getReference());
            tmp.setProduct(productDto);
            tmp.setProduct_Name(productDto.getName());
            if (lineDto.getLocator() != null) {
                TsmKWarehouseLocatorDto locatorDto = tsmKWarehouseLocatorService.find(lineDto.getLocator().getReference());
                tmp.setLocator(locatorDto);
                tmp.setLocator_Name(locatorDto.getName());
            }else{
                TsmKWarehouseLocatorDto locatorToDto = tsmKWarehouseLocatorService.find(lineDto.getLocatorTo().getReference());
                tmp.setLocatorTo(locatorToDto);
                tmp.setLocatorTo_Name(locatorToDto.getName());
            }
        }
        movementDto.setLines(null);
        movementDto.setInLines(null);
        movementDto.setOutLines(null);
        tsmKWarehouseMovementService.save(movementDto);
        tsmKWarehouseMovementLineService.save(newList);

        return tsmKWarehouseMovementService.find(movementDto.getReference());
    }

    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN', 'TSM_ROLE_STAFF', 'TSM_ROLE_DRIVER', 'TSM_ROLE_WAREHOUSE')")
    @RequestMapping(value = "/movement/{reference}/complete", method = RequestMethod.PUT)
    @ApiOperation("Complete the TsmKWarehouseMovement")
    public void completeMovement(@PathVariable String reference) {
        TsmKWarehouseMovementDto movementDto = tsmKWarehouseMovementService.find(reference);
        if (movementDto == null) {
            throw new TsmException(TsmErrors.TSM_K_MOVEMENT_NOT_EXISTS);
        }
        if (movementDto.getComplete() == 1) {
            throw new TsmException(TsmErrors.TSM_K_MOVEMENT_ALREADY_COMPLETED);
        }

        for(TsmKWarehouseMovementLineDto inlineDto: movementDto.getInLines()) {
            // To be added: consider the case of invalid input and throw an exception
            TsmKWarehouseStockDto stockDto = new TsmKWarehouseStockDto();
            stockDto.setLocator(inlineDto.getLocatorTo());
            stockDto.setProduct(inlineDto.getProduct());
            stockDto.setProduct_Name(inlineDto.getProduct_Name());
            stockDto.setQuantity(inlineDto.getQuantityIn()); // QuantityScanned
            stockDto.setActive(1);
            tsmKWarehouseStockService.save(stockDto);
        }

        for(TsmKWarehouseMovementLineDto outlineDto: movementDto.getOutLines()) {
            // To be added: consider the case of invalid input and throw an exception
            TsmKWarehouseStockDto stockDto = new TsmKWarehouseStockDto();
            stockDto.setLocator(outlineDto.getLocator());
            stockDto.setProduct(outlineDto.getProduct());
            stockDto.setProduct_Name(outlineDto.getProduct_Name());
            stockDto.setQuantity(-outlineDto.getQuantityOut()); // QuantityScanned
            stockDto.setActive(1);
            tsmKWarehouseStockService.save(stockDto);
        }

        List<TsmKWarehouseMovementLineDto> newList = new ArrayList<>();
        for (TsmKWarehouseMovementLineDto lineDto: movementDto.getLines()) {
            TsmKWarehouseMovementLineDto tmp = tsmKWarehouseMovementLineService.find(lineDto.getReference());
            new ModelMapper().map(lineDto, tmp);
            newList.add(tmp);
            TsmKProductDto productDto = tsmKProductService.find(lineDto.getProduct().getReference());
            tmp.setProduct(productDto);
            tmp.setProduct_Name(productDto.getName());
            if (lineDto.getLocator() != null) {
                TsmKWarehouseLocatorDto locatorDto = tsmKWarehouseLocatorService.find(lineDto.getLocator().getReference());
                tmp.setLocator(locatorDto);
                tmp.setLocator_Name(locatorDto.getName());
            }else{
                TsmKWarehouseLocatorDto locatorToDto = tsmKWarehouseLocatorService.find(lineDto.getLocatorTo().getReference());
                tmp.setLocatorTo(locatorToDto);
                tmp.setLocatorTo_Name(locatorToDto.getName());
            }
        }

        movementDto.setLines(null);
        movementDto.setInLines(null);
        movementDto.setOutLines(null);
        movementDto.setComplete(1);
        tsmKWarehouseMovementService.save(movementDto);
        tsmKWarehouseMovementLineService.save(newList);
    }

    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN', 'TSM_ROLE_STAFF', 'TSM_ROLE_DRIVER', 'TSM_ROLE_WAREHOUSE')")
    @RequestMapping(value = "/stocktakes", method = RequestMethod.POST)
    @ApiOperation("Find all the TsmKWarehouseStocktake")
    public List<TsmKWarehouseStocktakeDto> findStocktakes(@RequestParam String date_from, @RequestParam String date_to, @RequestBody TsmKWarehouseStocktakeDto stocktakeDto) throws ParseException {
        if (date_from != null && date_from.length() == 0) {
            date_from = null;
        }
        if (date_to != null && date_to.length() == 0) {
            date_to = null;
        }
        List<TsmKWarehouseStocktakeDto> dtoList = tsmKWarehouseStocktakeService.findAllByDocumentNumberWarehouse_NameStocktakeDateBetween(stocktakeDto, date_from, date_to);
        List<TsmKWarehouseStocktakeDto> rtnList = new ArrayList<>();
        for (TsmKWarehouseStocktakeDto dto: dtoList) {
            dto.setUser(null);
            if(dto.getComplete().equals(stocktakeDto.getComplete()))
                rtnList.add(dto);
        }
        return rtnList;
    }

    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN', 'TSM_ROLE_STAFF', 'TSM_ROLE_DRIVER', 'TSM_ROLE_WAREHOUSE')")
    @RequestMapping(value = "/stocktake/{reference}/lines", method = RequestMethod.GET)
    @ApiOperation("Find all the TsmKWarehouseStocktakeLine")
    public List<TsmKWarehouseStocktakeLineDto> findStocktakeLines(@PathVariable String reference) {
        TsmKWarehouseStocktakeDto stocktakeDto = tsmKWarehouseStocktakeService.find(reference);
        if (stocktakeDto == null) {
            throw new TsmException(TsmErrors.TSM_K_STOCKTAKE_NOT_EXISTS);
        }

        List<TsmKWarehouseStocktakeLineDto> dtoList = tsmKWarehouseStocktakeLineService.findByStocktakeOrderByIdDesc(stocktakeDto);
        List<TsmKWarehouseStocktakeLineDto> rtnList = new ArrayList<>();
        for (TsmKWarehouseStocktakeLineDto dto: dtoList) {
            dto.getProduct().setClient(null);
            dto.getProduct().setClientAgent(null);
            rtnList.add(dto);
        }
        return rtnList;
    }

    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN', 'TSM_ROLE_STAFF', 'TSM_ROLE_DRIVER', 'TSM_ROLE_WAREHOUSE')")
    @RequestMapping(value = "/stocktake/date/{stocktake_date}", method = RequestMethod.POST)
    @ApiOperation("Create the TsmKWarehouseStocktake")
    public TsmKWarehouseStocktakeDto createStocktake(@PathVariable String stocktake_date) throws ParseException {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        TsmKUserDto kUserDto = tsmKUserService.findByIdentifier(auth.getName());

        TsmKWarehouseDto warehouseDto = tsmKWarehouseService.find(1);

        TsmKWarehouseStocktakeDto stocktakeDto = new TsmKWarehouseStocktakeDto();
        stocktakeDto.setStocktakeDate(new java.sql.Date(
                new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(stocktake_date + " 00:00:00").getTime()));
        stocktakeDto.setLineCount(tsmKWarehouseStockService.countByActivePurgedIsNull(1).intValue());
        stocktakeDto.setWarehouse(warehouseDto);
        stocktakeDto.setWarehouse_Name(warehouseDto.getName());
        stocktakeDto.setDocumentNumber("");
        stocktakeDto.setComplete(0);
        stocktakeDto.setUser(kUserDto.getId());
        stocktakeDto.setActive(1);
        stocktakeDto = tsmKWarehouseStocktakeService.save(stocktakeDto);
        stocktakeDto = tsmKWarehouseStocktakeService.find(stocktakeDto.getId());
        List<TsmKWarehouseStockDto> stockDtoList = tsmKWarehouseStockService.findByActivePurgedIsNullOrderByIdAsc(1);
        List<TsmKWarehouseStocktakeLineDto> stocktakeLineDtoList = new ArrayList<>();
        int index = 1;
        for (TsmKWarehouseStockDto stockDto: stockDtoList) {
            TsmKWarehouseStocktakeLineDto lineDto = new TsmKWarehouseStocktakeLineDto();
            new ModelMapper().map(stockDto, lineDto);
            lineDto.setId(null);
            lineDto.setStocktake(stocktakeDto.getId());
            lineDto.setLineNumber(index);
            lineDto.setActive(1);
            lineDto.setMade(null);
            lineDto.setRevised(null);
            stocktakeLineDtoList.add(lineDto);
            index++;
        }
        tsmKWarehouseStocktakeLineService.save(stocktakeLineDtoList);
        return stocktakeDto;
    }

    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN', 'TSM_ROLE_STAFF', 'TSM_ROLE_DRIVER', 'TSM_ROLE_WAREHOUSE')")
    @RequestMapping(value = "/stocktake", method = RequestMethod.POST)
    @ApiOperation("Save the TsmKWarehouseStocktake")
    public TsmKWarehouseStocktakeDto saveStocktake(@RequestBody TsmKWarehouseStocktakeDto stocktake) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        TsmKUserDto kUserDto = tsmKUserService.findByIdentifier(auth.getName());

        if (stocktake == null || stocktake.getReference() == null) {
            throw new TsmException(TsmErrors.TSM_K_STOCKTAKE_NOT_EXISTS);
        }
        TsmKWarehouseStocktakeDto stocktakeDto = tsmKWarehouseStocktakeService.find(stocktake.getReference());
        if (stocktakeDto == null) {
            throw new TsmException(TsmErrors.TSM_K_STOCKTAKE_NOT_EXISTS);
        }

        // save the stocktakeDto
        TsmKWarehouseDto warehouseDto = tsmKWarehouseService.find(stocktakeDto.getWarehouse().getId());
        if (warehouseDto == null) {
//            throw new TsmException(TsmErrors.TSM_K_WAREHOUSE_NOT_EXISTS);
        }

        stocktakeDto.setWarehouse(warehouseDto);
        stocktakeDto.setWarehouse_Name(warehouseDto.getName());
        stocktakeDto.setDocumentNumber(stocktakeDto.getDocumentNumber() != null ? stocktakeDto.getDocumentNumber() : "");
        stocktakeDto.setLineCount(stocktakeDto.getLineCount() != null ? stocktakeDto.getLineCount() : 0);
        stocktakeDto.setLines(stocktake.getLines());
//        stocktakeDto.setComplete(stocktakeDto.getComplete() != null ? stocktakeDto.getComplete() : 0);
        stocktakeDto.setUser(kUserDto.getId());
//        stocktakeDto.setActive(1);

        List<TsmKWarehouseStocktakeLineDto> newList = new ArrayList<>();
        for (TsmKWarehouseStocktakeLineDto lineDto: stocktakeDto.getLines()) {
            TsmKWarehouseStocktakeLineDto tmp = tsmKWarehouseStocktakeLineService.find(lineDto.getReference());
            if(tmp == null) {
                tmp = new TsmKWarehouseStocktakeLineDto();
            }
            new ModelMapper().map(lineDto, tmp);
            newList.add(tmp);
            TsmKProductDto productDto = tsmKProductService.find(lineDto.getProduct().getReference());
            tmp.setProduct(productDto);
            tmp.setProduct_Name(productDto.getName());
            TsmKWarehouseLocatorDto locatorDto = tsmKWarehouseLocatorService.find(lineDto.getLocator().getReference());
            tmp.setLocator(locatorDto);
        }
        stocktakeDto.setLines(null);
        tsmKWarehouseStocktakeService.save(stocktakeDto);
        tsmKWarehouseStocktakeLineService.save(newList);

        return tsmKWarehouseStocktakeService.find(stocktakeDto.getReference());
    }

    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN', 'TSM_ROLE_STAFF', 'TSM_ROLE_DRIVER', 'TSM_ROLE_WAREHOUSE')")
    @RequestMapping(value = "/stocktake/{reference}/complete", method = RequestMethod.PUT)
    @ApiOperation("Complete the TsmKWarehouseStocktake")
    public void completeStocktake(@PathVariable String reference) {
        TsmKWarehouseStocktakeDto stocktakeDto = tsmKWarehouseStocktakeService.find(reference);
        if (stocktakeDto == null) {
            throw new TsmException(TsmErrors.TSM_K_STOCKTAKE_NOT_EXISTS);
        }
        if (stocktakeDto.getComplete() == 1) {
            throw new TsmException(TsmErrors.TSM_K_STOCKTAKE_ALREADY_COMPLETED);
        }

        List<TsmKWarehouseStocktakeLineDto> newList = new ArrayList<>();
        for (TsmKWarehouseStocktakeLineDto lineDto: stocktakeDto.getLines()) {
            TsmKWarehouseStocktakeLineDto tmp = tsmKWarehouseStocktakeLineService.find(lineDto.getReference());
            new ModelMapper().map(lineDto, tmp);
            newList.add(tmp);
            TsmKProductDto productDto = tsmKProductService.find(lineDto.getProduct().getReference());
            tmp.setProduct(productDto);
            tmp.setProduct_Name(productDto.getName());
            TsmKWarehouseLocatorDto locatorDto = tsmKWarehouseLocatorService.find(lineDto.getLocator().getReference());
            tmp.setLocator(locatorDto);
        }
        stocktakeDto.setLines(null);
        stocktakeDto.setComplete(1);
        tsmKWarehouseStocktakeService.save(stocktakeDto);
        tsmKWarehouseStocktakeLineService.save(newList);
    }
}