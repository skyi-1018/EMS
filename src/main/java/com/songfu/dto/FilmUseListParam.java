package com.songfu.dto;

import lombok.Data;

import java.time.YearMonth;

@Data
public class FilmUseListParam {
    private Integer filmId;
    private YearMonth month;
    private Integer pageNum;
    private Integer pageSize;
}
