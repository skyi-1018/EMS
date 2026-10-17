package com.songfu.pojo;

import com.baomidou.mybatisplus.annotation.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("biz_profit")
@NoArgsConstructor
@AllArgsConstructor
public class BizProfit {
    @TableId(type = IdType.AUTO)
    private Integer id;

    @NotNull(message = "月份不能为空")
    private LocalDate month;

    @NotNull(message = "收入不能为空")
    private Double revenue;

    @NotNull(message = "支出不能为空")
    private Double expenditure;

    @NotNull(message = "利润不能为空")
    private Double profit;

    private String remark;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}
