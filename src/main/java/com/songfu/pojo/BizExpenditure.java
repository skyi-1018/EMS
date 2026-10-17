package com.songfu.pojo;

import com.baomidou.mybatisplus.annotation.*;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("biz_expenditure")
public class BizExpenditure {
    @TableId(type = IdType.AUTO)
    private Integer id;

    @NotNull(message = "月份不能为空")
    private LocalDate month;

    @NotNull(message = "项目名不能为空")
    private String name;

    @NotNull(message = "金额不能为空")
    private Double amount;

    private String remark;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}
