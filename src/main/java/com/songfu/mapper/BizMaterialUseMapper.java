package com.songfu.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.songfu.dto.MaterialUseListParam;
import com.songfu.pojo.BizMaterialUse;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.YearMonth;
import java.util.List;

@Mapper
public interface BizMaterialUseMapper extends BaseMapper<BizMaterialUse> {

    /*
    * 批量插入用料
    * */
    void batchAdd(List<BizMaterialUse> list);

    /*
    * 条件分页查询
    * */
    IPage<BizMaterialUse> list(IPage<BizMaterialUse> page, @Param("param")MaterialUseListParam param);

    /*
    * 根据月份删除
    * */
    @Delete("delete from biz_material_use where DATE_FORMAT(month, '%Y-%m') = #{month}")
    void deleteByMonth(YearMonth month);

    /*
    * 根据月份获取用料金额列表
    * */
    List<BizMaterialUse> listByMonth(YearMonth month);

    /*
    * 根据月份与材料ID删除
    * */
    @Delete("delete from biz_material_use where DATE_FORMAT(month, '%Y-%m') = #{month} and material_id = #{materialId}")
    void deleteByMonthAndMaterialId(YearMonth month, Integer materialId);
}
