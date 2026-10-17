package com.songfu.service;


import com.songfu.dto.ProfitListParam;
import com.songfu.dto.RevenueListParam;
import com.songfu.pojo.BizProfit;
import com.songfu.pojo.BizRevenue;
import com.songfu.vo.PageResult;

import java.time.YearMonth;

public interface BizProfitService {
    /*
    * 分页条件列表查询
    * */
    PageResult<BizProfit> list(ProfitListParam param);

    /*
    * 根据id删除利润
    * */
    void deleteById(Integer id);

    /*
    * 利润计算
    * */
    void calcProfitByMonth(YearMonth month);
}
