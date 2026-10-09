package com.songfu.dto;

import lombok.Data;

import java.time.YearMonth;

@Data
public class MaterialUseListParam {
    private Integer materialId;
    private YearMonth month;
    private Integer pageNum;
    private Integer pageSize;
}
