package com.songfu.pojo;

import com.baomidou.mybatisplus.annotation.*;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("biz_material")
public class BizMaterial {
    @TableId(type = IdType.AUTO)
    private Integer id;

    @NotNull(message = "材料名称不得为空")
    private String name;

    @NotNull(message = "材料单位不得为空")
    private String unit;

    @NotNull(message = "材料单价不得为空")
    private Double unitPrice;

    private String remark;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}
