package com.songfu.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.songfu.dto.ProfitListParam;
import com.songfu.pojo.BizProfit;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.YearMonth;

@Mapper
public interface BizProfitMapper extends BaseMapper<BizProfit> {
    /*
    * 分页条件查询
    * */
    IPage<BizProfit> list(IPage<BizProfit> page, @Param("param") ProfitListParam param);

    /*
     * 根据月份删除
     * */
    @Delete("delete from biz_profit where DATE_FORMAT(month, '%Y-%m') = #{month}")
    void deleteByMonth(YearMonth month);
}
