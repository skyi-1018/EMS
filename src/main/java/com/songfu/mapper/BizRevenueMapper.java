package com.songfu.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.songfu.dto.RevenueListParam;
import com.songfu.pojo.BizRevenue;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.time.YearMonth;
import java.util.List;

@Mapper
public interface BizRevenueMapper extends BaseMapper<BizRevenue> {
    /*
    * 分页条件查询
    * */
    IPage<BizRevenue> list(IPage<BizRevenue> page, @Param("param") RevenueListParam param);

    /*
     * 根据月份删除
     * */
    @Delete("delete from biz_revenue where DATE_FORMAT(month, '%Y-%m') = #{month}")
    void deleteByMonth(YearMonth month);

    /*
    * 批量添加
    * */
    void batchAdd(List<BizRevenue> list);

    /*
     * 根据月份获取总收入
     * */
    @Select("select round(sum(amount), 2) from biz_revenue where DATE_FORMAT(month, '%Y-%m') = #{month}")
    Double getTotalByMonth(YearMonth month);


    /*
    * 根据月份获取收入列表
    * */
    @Select("select id, month, name, amount, remark, create_time, update_time from biz_revenue where DATE_FORMAT(month, '%Y-%m') = #{month}")
    List<BizRevenue> listByMonth(YearMonth month);
}
