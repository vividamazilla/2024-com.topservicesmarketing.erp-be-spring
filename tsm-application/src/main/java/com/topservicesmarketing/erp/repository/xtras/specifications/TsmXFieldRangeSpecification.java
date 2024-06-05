package com.topservicesmarketing.erp.repository.xtras.specifications;

import org.springframework.data.jpa.domain.Specification;

import javax.persistence.criteria.*;
import java.util.Optional;

public class TsmXFieldRangeSpecification<T, E extends Comparable<E>> implements Specification<T> {
    private TsmXFieldRange<E> tsmXFieldRange;

    public TsmXFieldRangeSpecification(TsmXFieldRange<E> tsmXFieldRange) {
        this.tsmXFieldRange = tsmXFieldRange;
    }

    @Override
    public Predicate toPredicate(Root<T> root, CriteriaQuery<?> query, CriteriaBuilder builder) {
        Optional<E> lower = tsmXFieldRange.getRange().getLowerBound().getValue();
        Optional<E> upper = tsmXFieldRange.getRange().getUpperBound().getValue();
        Path<E> path = root.get(tsmXFieldRange.getField());

        if (lower.isPresent() && upper.isPresent()) {
            return builder.between(path, lower.get(), upper.get());
        }

        if (lower.isPresent()) {
            return builder.greaterThanOrEqualTo(path, lower.get());
        }

        if (upper.isPresent()) {
            return builder.lessThanOrEqualTo(path, upper.get());
        }

        return null;
    }
}