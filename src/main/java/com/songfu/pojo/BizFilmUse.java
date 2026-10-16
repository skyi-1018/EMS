package com.songfu.pojo;

import com.baomidou.mybatisplus.annotation.*;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("biz_film_use")
public class BizFilmUse {
    @TableId(type = IdType.AUTO)
    private Integer id;

    @NotNull(message = "月份不能为空")
    private LocalDate month;

    @NotNull(message = "膜类型不能为空")
    private Integer filmId;

    @NotNull(message = "单价不能为空")
    private Double unitPrice;

    @NotNull(message = "数量不能为空")
    private Integer quantity;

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
