package com.songfu.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.songfu.dto.ExpenditureListParam;
import com.songfu.pojo.BizExpenditure;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.time.YearMonth;
import java.util.List;

@Mapper
public interface BizExpenditureMapper extends BaseMapper<BizExpenditure> {
    /*
    * 分页条件查询
    * */
    IPage<BizExpenditure> list(IPage<BizExpenditure> page, @Param("param") ExpenditureListParam param);

    /*
    * 根据月份删除
    * */
    @Delete("delete from biz_expenditure where DATE_FORMAT(month, '%Y-%m') = #{month}")
    void deleteByMonth(YearMonth month);

    /*
    * 批量新增支出
    * */
    void batchAdd(List<BizExpenditure> expenditureList);

    /*
    * 根据月份获取总支出
    * */
    @Select("select round(sum(amount), 2) from biz_expenditure where DATE_FORMAT(month, '%Y-%m') = #{month}")
    Double getTotalByMonth(YearMonth month);

    /*
    * 根据月份查询
    * */
    @Select("select id, month, name, amount, remark, create_time, update_time" +
            " from biz_expenditure where DATE_FORMAT(month, '%Y-%m') = #{month}")
    List<BizExpenditure> listByMonth(YearMonth month);
}
