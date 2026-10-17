package com.songfu.service;


import com.songfu.dto.ExpenditureListParam;
import com.songfu.pojo.BizExpenditure;
import com.songfu.vo.PageResult;

import java.time.Year;
import java.time.YearMonth;

public interface BizExpenditureService {
    /*
    * 分页条件列表查询
    * */
    PageResult<BizExpenditure> list(ExpenditureListParam param);

    /*
    * 支出插入
    * */
    void add(BizExpenditure expenditure);

    /*
    * 支出修改
    * */
    void update(BizExpenditure expenditure);

    /*
    * 根据id删除支出
    * */
    void deleteById(Integer id);

    /*
    * 根据月份计算支出
    * */
    void calcExpenditureByMonth(YearMonth month);
}
