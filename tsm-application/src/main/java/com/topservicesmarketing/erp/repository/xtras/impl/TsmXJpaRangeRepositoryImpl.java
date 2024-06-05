package com.topservicesmarketing.erp.repository.xtras.impl;

import com.topservicesmarketing.erp.repository.xtras.TsmXJpaRangeRepository;
import com.topservicesmarketing.erp.repository.xtras.specifications.TsmXExampleSpecification;
import com.topservicesmarketing.erp.repository.xtras.specifications.TsmXFieldRange;
import com.topservicesmarketing.erp.repository.xtras.specifications.TsmXFieldRangeSpecification;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.support.JpaEntityInformation;
import org.springframework.data.jpa.repository.support.SimpleJpaRepository;

import javax.persistence.EntityManager;
import java.util.ArrayList;
import java.util.List;

import static org.springframework.data.jpa.domain.Specification.where;

public class TsmXJpaRangeRepositoryImpl<T, ID> extends SimpleJpaRepository<T, ID> implements TsmXJpaRangeRepository<T, ID> { //NOSONAR

    public TsmXJpaRangeRepositoryImpl(JpaEntityInformation<T, ?> entityInformation, EntityManager entityManager) {
        super(entityInformation, entityManager);
    }

    @Override
    public Page<T> findByExampleAndRange(Example<T> example, List<TsmXFieldRange<? extends Comparable>> tsmXFieldRanges, Pageable pageable) {
        return findAll(specifications(example, tsmXFieldRanges), pageable);
    }

    @Override
    public List<T> findByExampleAndRange(Example<T> example, List<TsmXFieldRange<? extends Comparable>> tsmXFieldRanges) {
        return findAll(specifications(example, tsmXFieldRanges));
    }

    private Specification<T> specifications(Example<T> example, List<TsmXFieldRange<? extends Comparable>> tsmXFieldRanges) {
        boolean allMatching = example.getMatcher().isAllMatching();
        Specification<T> byExample = new TsmXExampleSpecification<>(example);
        List<Specification<T>> byRanges = getRangeSpecifications(tsmXFieldRanges);
        return conjunction(byExample, byRanges, allMatching);
    }

    private List<Specification<T>> getRangeSpecifications(List<TsmXFieldRange<? extends Comparable>> tsmXFieldRanges) {
        List<Specification<T>> rangeSpecifications = new ArrayList<>();
        for (TsmXFieldRange tsmXFieldRange : tsmXFieldRanges) {
            rangeSpecifications.add(new TsmXFieldRangeSpecification<>(tsmXFieldRange));
        }
        return rangeSpecifications;
    }

    private Specification<T> conjunction(Specification<T> byExample, List<Specification<T>> byRanges, boolean allMatching) {
        Specification<T> specification = where(byExample);
        for (Specification<T> rangeSpecification : byRanges) {
            if (allMatching) {
                specification = specification.and(rangeSpecification);
            } else {
                specification = specification.or(rangeSpecification);
            }
        }
        return specification;
    }
}