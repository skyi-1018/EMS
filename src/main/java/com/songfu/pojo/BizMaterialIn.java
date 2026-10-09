package com.songfu.pojo;

import com.baomidou.mybatisplus.annotation.*;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("biz_material_in")
public class BizMaterialIn {
    @TableId(type = IdType.AUTO)
    private Integer id;

    @NotNull(message = "材料不得为空")
    private Integer materialId;

    @NotNull(message = "数量不得为空")
    private Double quantity;

    private String remark;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    //封装材料名
    @TableField(exist = false)
    private String materialName;

    //封装单位
    @TableField(exist = false)
    private String unit;
}
