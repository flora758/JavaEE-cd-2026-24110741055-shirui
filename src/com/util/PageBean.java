package com.util;

import java.util.ArrayList;
import java.util.List;

/**
 * 通用分页对象
 */
public class PageBean<T> {

    private int pageNo = 1;
    private int pageSize = 10;
    private int totalCount;
    private List<T> data = new ArrayList<T>();

    public int getPageNo() {
        return pageNo;
    }

    public void setPageNo(int pageNo) {
        this.pageNo = pageNo < 1 ? 1 : pageNo;
    }

    public int getPageSize() {
        return pageSize;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize < 1 ? 10 : pageSize;
    }

    public int getTotalCount() {
        return totalCount;
    }

    public void setTotalCount(int totalCount) {
        this.totalCount = totalCount;
    }

    public List<T> getData() {
        return data;
    }

    public void setData(List<T> data) {
        this.data = data == null ? new ArrayList<T>() : data;
    }

    /** 总页数 */
    public int getTotalPage() {
        if (totalCount == 0) {
            return 1;
        }
        return (totalCount + pageSize - 1) / pageSize;
    }

    /** 起始行（用于 LIMIT） */
    public int getStartIndex() {
        return (pageNo - 1) * pageSize;
    }

    public boolean isHasPrev() {
        return pageNo > 1;
    }

    public boolean isHasNext() {
        return pageNo < getTotalPage();
    }
}
