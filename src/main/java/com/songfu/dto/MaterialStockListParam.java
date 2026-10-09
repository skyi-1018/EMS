package com.songfu.dto;

import lombok.Data;

import java.time.YearMonth;

@Data
public class MaterialStockListParam {
    private Integer materialId;
    private YearMonth month;
    private Integer pageNum;
    private Integer pageSize;
}
