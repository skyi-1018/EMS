package com.songfu.pojo;

import com.baomidou.mybatisplus.annotation.*;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("biz_material_use")
public class BizMaterialUse {
    @TableId(type = IdType.AUTO)
    private Integer id;

    @NotNull(message = "月份不得为空")
    private LocalDate month;

    @NotNull(message = "材料不得为空")
    private Integer materialId;

    @NotNull(message = "单价不得为空")
    private Double unitPrice;

    @NotNull(message = "数量不得为空")
    private Double quantity;

    @NotNull(message = "金额不得为空")
    private Double amount;

    private String remark;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    // 封装材料名
    @TableField(exist = false)
    private String materialName;

    // 封装材料单位
    @TableField(exist = false)
    private String unit;
}
