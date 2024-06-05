package com.topservicesmarketing.erp.common.util;

import java.time.LocalDate;
import java.util.Iterator;
import java.util.NoSuchElementException;

//當地時間範圍
public class TsmLocalDateRange implements Iterable<LocalDate> {

    private final LocalDate start;
    private final LocalDate end;
    private long daysToAdd;

    public TsmLocalDateRange(LocalDate start, LocalDate end, long daysToAdd) {
        this.start = start;
        this.end = end;
        this.daysToAdd = daysToAdd;
    }

    public Iterator<LocalDate> iterator() {
        return new LocalDateRangeIterator(start, end, daysToAdd);
    }


    //迭代start 到 end時間段 可以有幾個 daysToAdd周期
    private static class LocalDateRangeIterator implements Iterator<LocalDate> {

        private LocalDate current;
        private final LocalDate end;
        private long daysToAdd;

        private LocalDateRangeIterator(LocalDate start, LocalDate end, long daysToAdd) {
            this.current = start;
            this.end = end;
            this.daysToAdd = daysToAdd;
        }

        public boolean hasNext() {
            return current != null;
        }

        public LocalDate next() {
            if (current == null) {
                throw new NoSuchElementException();
            }
            LocalDate ret = current;
            current = current.plusDays(daysToAdd);
            if (current.compareTo(end) > 0) {
                current = null;
            }
            return ret;
        }

        public void remove() {
            throw new UnsupportedOperationException();
        }
    }
}
