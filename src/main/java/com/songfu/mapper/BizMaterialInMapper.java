package com.songfu.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.songfu.dto.MaterialInListParam;
import com.songfu.pojo.BizMaterialIn;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.time.YearMonth;
import java.util.List;

@Mapper
public interface BizMaterialInMapper extends BaseMapper<BizMaterialIn> {
    /*
    * 普通材料进料条件分页查询
    * */
    IPage<BizMaterialIn> list(IPage<BizMaterialIn> page, @Param("param")MaterialInListParam param);

    /*
    * 普通材料进料批量插入
    * */
    void batchAdd(List<BizMaterialIn> list);

    /*
    * 进料列表按月份查询，还需按材料分组
    * */
    List<BizMaterialIn> listByMonth(YearMonth month);

    /*
    * 获取材料最近一次进料的单价列表
    * */
    List<BizMaterialIn> getUnitPriceList();

    /*
    * 根据月份获取进料数据
    * */
    List<BizMaterialIn> listByMonthForReport(YearMonth month);
}
