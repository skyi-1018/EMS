package com.songfu.dto;

import lombok.Data;

import java.time.LocalDate;
import java.time.Month;

@Data
public class MaterialInListParam {
    private Integer materialId;
    private LocalDate startDate;
    private LocalDate endDate;
    private Integer pageNum = 1;
    private Integer pageSize = 10;
}
