package com.topservicesmarketing.erp.repository.xtras;

import com.topservicesmarketing.erp.jpa.entity.xtras.TsmXExceptionEntity;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

/**
 * Created by Tree.Yip on 06/09/2023 16:22:18.
 */
public interface TsmXExceptionRepository extends TsmXJpaRangeRepository<TsmXExceptionEntity, Integer> {

    @Query("SELECT COUNT(1) FROM TsmXExceptionEntity WHERE purged IS NULL") Integer countAll();

    TsmXExceptionEntity findByReference(String reference);

    List<TsmXExceptionEntity> findAllByPurgedIsNullOrderByIdDesc();

    List<TsmXExceptionEntity> findAllByPurgedIsNullOrderByIdDesc(Pageable pageable);
}
