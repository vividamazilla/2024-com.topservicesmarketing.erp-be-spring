package com.topservicesmarketing.erp.service.kernal;

import com.topservicesmarketing.erp.dto.kernal.TsmKMerchantStorePhotoDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKMerchantStorePhotoEntity;
import org.springframework.data.domain.Page;

import java.text.ParseException;
import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 24/04/2024 06:08:40.
 */
public interface TsmKMerchantStorePhotoService {

      TsmKMerchantStorePhotoDto save(TsmKMerchantStorePhotoDto dto);

      TsmKMerchantStorePhotoDto remove(Integer id);

      TsmKMerchantStorePhotoDto remove(String reference);

      TsmKMerchantStorePhotoDto remove(TsmKMerchantStorePhotoDto dto);

      TsmKMerchantStorePhotoDto find(Integer id);

      TsmKMerchantStorePhotoDto find(String reference);

      List<TsmKMerchantStorePhotoDto> save(List<TsmKMerchantStorePhotoDto> dto);

      List<TsmKMerchantStorePhotoDto> remove(List<TsmKMerchantStorePhotoDto> dto);

      List<TsmKMerchantStorePhotoDto> findByIdInOrderByIdDesc(Set<Integer> set);

      List<TsmKMerchantStorePhotoDto> findByReferenceInOrderByIdDesc(Set<String> set);

      Page<TsmKMerchantStorePhotoDto> findAllByPurgedIsNullOrderByIdDesc(Integer page, Integer size);

      Page<TsmKMerchantStorePhotoDto> findByExampleOrderByIdDesc(TsmKMerchantStorePhotoDto tsmKMerchantStorePhotoDto, Integer page, Integer size);

      Page<TsmKMerchantStorePhotoDto> findByExampleOrderByIdDesc(TsmKMerchantStorePhotoDto tsmKMerchantStorePhotoDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException;

      List<TsmKMerchantStorePhotoDto> map(List<TsmKMerchantStorePhotoEntity> source);

      Page<TsmKMerchantStorePhotoDto> map(Page<TsmKMerchantStorePhotoEntity> source);

      List<TsmKMerchantStorePhotoEntity> mapReversed(List<TsmKMerchantStorePhotoDto> source);

      Page<TsmKMerchantStorePhotoEntity> mapReversed(Page<TsmKMerchantStorePhotoDto> source);

}