package com.songfu.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.songfu.dto.MaterialStockListParam;
import com.songfu.pojo.BizMaterialStock;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.YearMonth;
import java.util.List;

@Mapper
public interface BizMaterialStockMapper extends BaseMapper<BizMaterialStock> {
    /*
     * 普通材料月初库存条件分页查询
     * */
    IPage<BizMaterialStock> list(IPage<BizMaterialStock> page, @Param("param") MaterialStockListParam param);

    /*
     * 普通材料月初库存批量插入
     * */
    void batchAdd(List<BizMaterialStock> list);

    /*
    * 库存列表按月份查询
    * */
    List<BizMaterialStock> listByMonth(YearMonth month);
}
