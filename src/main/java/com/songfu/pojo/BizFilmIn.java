package com.songfu.pojo;

import com.baomidou.mybatisplus.annotation.*;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("biz_film_in")
public class BizFilmIn {
    @TableId(type = IdType.AUTO)
    private Integer id;

    @NotNull(message = "入库日期不能为空")
    private LocalDate inDate;

    @NotNull(message = "膜类型不能为空")
    private Integer filmId;

    private Integer thickness;

    @NotNull(message = "规格不能为空")
    private Double spec;

    @NotNull(message = "重量不能为空")
    private Double weight;

    @NotNull(message = "单价不能为空")
    private Double unitPrice;

    @NotNull(message = "金额不能为空")
    private Double amount;

    private String remark;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    // 封装膜名
    @TableField(exist = false)
    private String filmName;
}
