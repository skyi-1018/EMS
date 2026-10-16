package com.songfu.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class FilmInListParam {
    private Integer filmId;
    private Integer thickness; // 厚度(μm)
    private Double spec; // 规格(cm)
    private LocalDate startDate; // 开始日期
    private LocalDate endDate; // 结束日期
    private Integer pageNum = 1;
    private Integer pageSize = 10;
}
