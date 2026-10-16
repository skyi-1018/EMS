package com.songfu.pojo;

import com.baomidou.mybatisplus.annotation.*;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("biz_film")
public class BizFilm {
    @TableId(type = IdType.AUTO)
    private Integer id;

    @NotNull(message = "关联工艺不能为空")
    private Integer processId;

    @NotNull(message = "名称不能为空")
    private String name;

    @NotNull(message = "系数不能为空")
    private BigDecimal scale;

    private String remark;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}
