package com.game.common.util;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.Data;

import java.util.List;

public class PageUtils {

    @Data
    public static class PageResult<T> {
        private long total;
        private long pages;
        private long current;
        private long size;
        private List<T> records;

        public static <T> PageResult<T> of(Page<T> page) {
            PageResult<T> result = new PageResult<>();
            result.setTotal(page.getTotal());
            result.setPages(page.getPages());
            result.setCurrent(page.getCurrent());
            result.setSize(page.getSize());
            result.setRecords(page.getRecords());
            return result;
        }
    }

    public static <T> Page<T> buildPage(long current, long size) {
        return new Page<>(current, Math.min(size, 200));
    }
}
