package com.topservicesmarketing.erp.controller;

import com.topservicesmarketing.erp.dto.miscellaneous.*;
import com.topservicesmarketing.erp.dto.xtras.TsmXReferenceDto;
import com.topservicesmarketing.erp.exception.TsmErrors;
import com.topservicesmarketing.erp.exception.TsmException;
import com.topservicesmarketing.erp.service.miscellaneous.*;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.io.IOUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.http.MediaType;
import org.springframework.util.FileCopyUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

/**
 * Created by Tree.Yip on 11/06/2024 08:44:49.
 */
@RestController
@RequestMapping("/misc")
@Api(value = "TsmL API Endpoint", description = "TsmL API Endpoint")
public class TsmLMiscellaneousEndpoint {

    @Autowired
    TsmLCountryService tsmLCountryService;

    @Autowired
    TsmLDeliverStatusService tsmLDeliverStatusService;

    @Autowired
    TsmLMerchantGradeService tsmLMerchantGradeService;

    @Autowired
    TsmLPaymentStatusService tsmLPaymentStatusService;

    @Autowired
    TsmLProductTypeService tsmLProductTypeService;

    @Autowired
    TsmLRegionService tsmLRegionService;

    @Autowired
    TsmLStoreGradeService tsmLStoreGradeService;

    @Autowired
    @Value("#{tsmPathAsset}")
    private String tsmPathAsset;

    @RequestMapping(value = "/country", method = RequestMethod.GET)
    @ApiOperation("Fetch the TsmLCountry list")
    public List<TsmLCountryDto> fetchCountry() {
        List<TsmLCountryDto> dtoList = tsmLCountryService.findByActivePurgedIsNullOrderByIdDesc(1);
        return dtoList;
    }

    @RequestMapping(value = "/status/deliver", method = RequestMethod.GET)
    @ApiOperation("Fetch the TsmLDeliverStatus list")
    public List<TsmLDeliverStatusDto> fetchDeliverStatus() {
        List<TsmLDeliverStatusDto> dtoPage = tsmLDeliverStatusService.findByActivePurgedIsNullOrderByIdDesc(1);
        return dtoPage;
    }

    @RequestMapping(value = "/grade/merchant", method = RequestMethod.GET)
    @ApiOperation("Fetch the TsmLMerchantGrade list")
    public List<TsmLMerchantGradeDto> fetch() {
        List<TsmLMerchantGradeDto> dtoList = tsmLMerchantGradeService.findByActivePurgedIsNullOrderByIdDesc(1);
        return dtoList;
    }

    @RequestMapping(value = "/status/payment", method = RequestMethod.GET)
    @ApiOperation("Fetch the TsmLPaymentStatus list")
    public List<TsmLPaymentStatusDto> fetchPaymentStatus() {
        List<TsmLPaymentStatusDto> dtoList = tsmLPaymentStatusService.findByActivePurgedIsNullOrderByIdDesc(1);
        return dtoList;
    }

    @RequestMapping(value = "/type/product", method = RequestMethod.GET)
    @ApiOperation("Find the TsmLProductType")
    public List<TsmLProductTypeDto> fetchProductType() {
        List<TsmLProductTypeDto> dtoList = tsmLProductTypeService.findByActivePurgedIsNullOrderByIdDesc(1);
      return dtoList;
    }

    @RequestMapping(value = "/region", method = RequestMethod.GET)
    @ApiOperation("Fetch the TsmLRegion list")
    public List<TsmLRegionDto> fetchRegion() {
        List<TsmLRegionDto> dtoList = tsmLRegionService.findByActivePurgedIsNullOrderByIdDesc(1);
        return dtoList;
    }

    @RequestMapping(value = "/grade/store", method = RequestMethod.GET)
    @ApiOperation("Fetch the TsmLStoreGrade list")
    public List<TsmLStoreGradeDto> fetchStoreGrade() {
        List<TsmLStoreGradeDto> dtoList = tsmLStoreGradeService.findByActivePurgedIsNullOrderByIdDesc(1);
        return dtoList;
    }

    @RequestMapping(value = "/extern/asset/retain", method = RequestMethod.POST)
    @ApiOperation("Retain digital asset")
    public TsmXReferenceDto retainAsset(@RequestParam("file") MultipartFile file) throws IOException {

        if (file.isEmpty()) {
            throw new TsmException(TsmErrors.TSM_K_ASSET_RETAIN_FAILURE_FILE_EMPTY);
        }

        String hash = processRetainAsset(file, null, null);
        return new TsmXReferenceDto(hash);
    }

    private String processRetainAsset(MultipartFile file, String note, String type) throws IOException {
        File tmp = File.createTempFile(tsmPathAsset + File.separator + new SimpleDateFormat("yyyyMMdd").format(new Date()), ".tmp");
        BufferedOutputStream stream = new BufferedOutputStream(new FileOutputStream(tmp));
        FileCopyUtils.copy(file.getInputStream(), stream);
        stream.close();

        FileInputStream fis = new FileInputStream(tmp);
        String hash = org.apache.commons.codec.digest.DigestUtils.md5Hex(fis);
        fis.close();

        Files.move(Paths.get(tmp.getCanonicalPath()), Paths.get(tsmPathAsset).resolve(hash), StandardCopyOption.REPLACE_EXISTING);
        return hash;
    }

    @RequestMapping(value = "/extern/asset/{reference}", method = RequestMethod.GET, produces = MediaType.APPLICATION_OCTET_STREAM_VALUE)
    @ApiOperation("Fetch digital asset")
    public byte[] fetchAsset(@PathVariable String reference) throws IOException {
        String target = tsmPathAsset + File.separator + reference;
        if (!new File(target).getCanonicalFile().exists()) {
            throw new TsmException(TsmErrors.TSM_K_ASSET_FETCH_FAILURE_FILE_UNAVAILABLE);
        }
        InputStream in = new FileInputStream(new File(target).getCanonicalFile());
        return IOUtils.toByteArray(in);
    }

    @RequestMapping(value = "/extern/asset/{reference}/thumb/{size}", method = RequestMethod.GET, produces = MediaType.IMAGE_JPEG_VALUE)
    @ApiOperation("Fetch digital asset in thumbnail")
    public byte[] fetchAssetThumbnail(@PathVariable String reference, @PathVariable int size) throws IOException {
        String target = tsmPathAsset + File.separator + reference;

        if (!new File(target).getCanonicalFile().exists()) {
            throw new TsmException(TsmErrors.TSM_K_ASSET_FETCH_FAILURE_FILE_UNAVAILABLE);
        }

        InputStream in = new FileInputStream(new File(target).getCanonicalFile());
        BufferedImage bufferedImage = null;

        try {
            bufferedImage = ImageIO.read(in);
        } catch (javax.imageio.IIOException e) {}


        if (bufferedImage == null) {
            byte[] bytes = new byte[1];
            Arrays.fill(bytes, (byte) 1);
            return bytes;
        }

        boolean portrait = bufferedImage.getHeight() / size > bufferedImage.getWidth() / size;
        float targetWidth = portrait ? size * bufferedImage.getWidth() / bufferedImage.getHeight() : size;
        float targetHeight = portrait ? size : size * bufferedImage.getHeight() / bufferedImage.getWidth();

        BufferedImage thumbImage = new BufferedImage((int)targetWidth, (int)targetHeight, BufferedImage.TYPE_INT_RGB);
        // Graphics2D g2d = thumbImage.createGraphics();
        // g2d.drawImage(bufferedImage.getScaledInstance(targetWidth, targetHeight, Image.SCALE_SMOOTH), 0, 0, targetWidth, targetHeight, null);
        // g2d.dispose();
        Graphics2D g = thumbImage.createGraphics();
        AffineTransform at = AffineTransform.getScaleInstance(targetWidth/bufferedImage.getWidth(), targetHeight/bufferedImage.getHeight());
        g.drawRenderedImage(bufferedImage, at);

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ImageIO.write(thumbImage, "jpg", baos);
        baos.flush();
        byte[] imageInByte = baos.toByteArray();
        baos.close();

        return imageInByte;
    }

}