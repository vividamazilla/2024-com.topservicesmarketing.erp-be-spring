package com.topservicesmarketing.erp.repository.xtras;

import com.topservicesmarketing.erp.repository.xtras.specifications.TsmXFieldRange;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;

import java.util.List;

@NoRepositoryBean
public interface TsmXJpaRangeRepository<T, ID> extends JpaRepository<T, ID> {
    Page<T> findByExampleAndRange(Example<T> example, List<TsmXFieldRange<? extends Comparable>> tsmXFieldRanges, Pageable pageable);

    List<T> findByExampleAndRange(Example<T> example, List<TsmXFieldRange<? extends Comparable>> tsmXFieldRanges);
}