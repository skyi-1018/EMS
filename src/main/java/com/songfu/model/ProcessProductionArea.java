package com.songfu.model;

import lombok.Data;

/*
* 工艺生产面积
* */
@Data
public class ProcessProductionArea {
    private String processName; // 工艺名
    private Double area; // 面积
    private Double amount; // 金额
}
