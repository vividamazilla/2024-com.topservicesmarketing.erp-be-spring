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
    public void saveReceipt(@RequestBody TsmKWarehouseReceiptDto receipt) {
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
        receiptDto.setComplete(receipt.getComplete() != null ? receipt.getComplete() : 0);
        receiptDto.setActive(1);
        receiptDto.setMade(receipt.getMade());

        /// Debugging: Log the values before saving
        System.out.println("The receiptDto to be saved:");
        System.out.println("ID: " + receiptDto.getId());
        System.out.println("Reference: " + receiptDto.getReference());
        System.out.println("Document Number: " + receiptDto.getDocumentNumber());
        System.out.println("Receipt Date: " + receiptDto.getReceiptDate());
        System.out.println("Line Count: " + receiptDto.getLineCount());
        System.out.println("Client: " + receiptDto.getClient().getId() + " - " + receiptDto.getClient().getName());
        System.out.println("User ID: " + receiptDto.getUser());
        System.out.println("Client Name: " + receiptDto.getClient_Name());
        System.out.println("Active: " + receiptDto.getActive());
        System.out.println("Lines: " + receiptDto.getLines());

        for (TsmKWarehouseReceiptLineDto line : receiptDto.getLines()) {
            System.out.println("Line ID: " + line.getId());
            System.out.println("Line Reference: " + line.getReference());
            System.out.println("Receipt ID: " + line.getReceipt());
            System.out.println("Product: " + line.getProduct().getId() + " - " + line.getProduct().getName());
            System.out.println("Locator: " + line.getLocator().getId() + " - " + line.getLocator().getName());
            System.out.println("Quantity Expected: " + line.getQuantityExpected());
            System.out.println("Quantity Scanned: " + line.getQuantityScanned());
            System.out.println("Line number: " + line.getLineNumber());
        }

        receiptDto = tsmKWarehouseReceiptService.save(receipt);
        // return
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

        for(TsmKWarehouseReceiptLineDto lineDto: receiptLineDtoList) {
            // To be added: consider the case of invalid input and throw an exception
            TsmKWarehouseStockDto stockDto = new TsmKWarehouseStockDto();
            stockDto.setLocator(lineDto.getLocator());
            stockDto.setProduct(lineDto.getProduct());
            stockDto.setProduct_Name(lineDto.getProduct_Name());
            stockDto.setQuantity(lineDto.getQuantityScanned() != null ? lineDto.getQuantityScanned():lineDto.getQuantityExpected()); // QuantityScanned
            stockDto.setActive(lineDto.getActive());
            tsmKWarehouseStockService.save(stockDto);
        }

        receiptDto.setComplete(1);
        tsmKWarehouseReceiptService.save(receiptDto);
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
        List<TsmKWarehouseShipmentDto> dtoList = tsmKWarehouseShipmentService.findAllByDocumentNumberStore_NameReceiptDateBetween(shipmentDto, date_from, date_to);
        List<TsmKWarehouseShipmentDto> rtnList = new ArrayList<>();
        for (TsmKWarehouseShipmentDto dto: dtoList) {
            dto.getStore().setMerchant(null);
            dto.setUser(null);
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
    public void saveShipment(@RequestBody TsmKWarehouseShipmentDto shipment) {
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
        shipmentDto.setComplete(shipment.getComplete() != null ? shipment.getComplete() : 0);
        shipmentDto.setActive(1);
        shipmentDto.setMade(shipment.getMade() != null ? shipment.getMade() : 0);

        shipmentDto = tsmKWarehouseShipmentService.save(shipmentDto);
        // return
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

        for (TsmKWarehouseShipmentLineDto lineDto: shipmentLineDtoList) {
            TsmKWarehouseStockDto stockDto = new TsmKWarehouseStockDto();
            stockDto.setLocator(lineDto.getLocator());
            stockDto.setProduct(lineDto.getProduct());
            stockDto.setProduct_Name(lineDto.getProduct_Name());
            stockDto.setQuantity(-lineDto.getQuantityExcepted()); // QuantityScanned
            stockDto.setActive(lineDto.getActive());
            tsmKWarehouseStockService.save(stockDto);
        }


        shipmentDto.setComplete(1);
        tsmKWarehouseShipmentService.save(shipmentDto);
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
    public void saveMovement(@RequestBody TsmKWarehouseMovementDto movement) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        TsmKUserDto kUserDto = tsmKUserService.findByIdentifier(auth.getName());

        if (movement == null || movement.getReference() == null) {
            throw new TsmException(TsmErrors.TSM_K_MOVEMENT_NOT_EXISTS); // invalid input
        }

        TsmKWarehouseMovementDto movementDto = tsmKWarehouseMovementService.find(movement.getReference());
        if (movementDto == null) {
            throw new TsmException(TsmErrors.TSM_K_MOVEMENT_NOT_EXISTS);
        }

        movementDto.setDocumentNumber(movement.getDocumentNumber() != null ? movement.getDocumentNumber() : "");
        if (movementDto.getMovementDate() == null) {
            throw new TsmException(TsmErrors.TSM_INPUT_INVALID);
        }

        movementDto.setUser(kUserDto.getId());
        movementDto.setLineCount(movement.getLineCount());
        movementDto.setLines(movement.getLines());
        movementDto.setInLines(movement.getInLines());
        movementDto.setOutLines(movement.getOutLines());
        movementDto.setComplete(movement.getComplete() != null ? movement.getComplete() : 0);
        movementDto.setActive(1);

        movementDto = tsmKWarehouseMovementService.save(movementDto);
        // return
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
        movementDto.setComplete(1);
        tsmKWarehouseMovementService.save(movementDto);
    }

    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN', 'TSM_ROLE_STAFF', 'TSM_ROLE_DRIVER', 'TSM_ROLE_WAREHOUSE')")
    @RequestMapping(value = "/stocktakes", method = RequestMethod.POST)
    @ApiOperation("Find all the TsmKWarehouseStocktake")
    public List<TsmKWarehouseStocktakeDto> findMovements(@RequestParam String date_from, @RequestParam String date_to, @RequestBody TsmKWarehouseStocktakeDto stocktakeDto) throws ParseException {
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
    public void saveStocktake(@RequestBody TsmKWarehouseStocktakeDto stocktake) {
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
//            throw new TsmException(TsmErrors.TSM_K_Warehouse_NOT_EXISTS);
        }
//        stocktakeDto.setWarehouse(warehouseDto);
//        stocktakeDto.setWarehouse_Name(warehouseDto.getName());
//        stocktakeDto.setDocumentNumber(stocktakeDto.getDocumentNumber() != null ? stocktakeDto.getDocumentNumber() : "");
        stocktakeDto.setLineCount(stocktakeDto.getLineCount() != null ? stocktakeDto.getLineCount() : 0);
        stocktakeDto.setLines(stocktake.getLines());
        stocktakeDto.setComplete(stocktakeDto.getComplete() != null ? stocktakeDto.getComplete() : 0);
        stocktakeDto.setUser(kUserDto.getId());
        stocktakeDto.setActive(1);

        stocktakeDto = tsmKWarehouseStocktakeService.save(stocktakeDto);
        // return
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
        stocktakeDto.setComplete(1);
        tsmKWarehouseStocktakeService.save(stocktakeDto);
    }
}