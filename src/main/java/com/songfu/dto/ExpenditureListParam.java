package com.songfu.dto;

import lombok.Data;

import java.time.YearMonth;

@Data
public class ExpenditureListParam {
    private YearMonth month;
    private String name;
    private Integer pageNum;
    private Integer pageSize;
}
