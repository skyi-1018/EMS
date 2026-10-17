package com.songfu.service;


import com.songfu.dto.RevenueListParam;
import com.songfu.pojo.BizRevenue;
import com.songfu.vo.PageResult;

import java.time.YearMonth;

public interface BizRevenueService {
    /*
    * 分页条件列表查询
    * */
    PageResult<BizRevenue> list(RevenueListParam param);

    /*
    * 收入插入
    * */
    void add(BizRevenue revenue);

    /*
    * 收入修改
    * */
    void update(BizRevenue revenue);

    /*
    * 根据id删除收入
    * */
    void deleteById(Integer id);

    /*
    * 根据月份计算收入
    * */
    void calcRevenueByMonth(YearMonth month);
}
