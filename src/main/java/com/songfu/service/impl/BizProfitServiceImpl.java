package com.songfu.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.songfu.dto.ProfitListParam;
import com.songfu.mapper.BizExpenditureMapper;
import com.songfu.mapper.BizProfitMapper;
import com.songfu.mapper.BizRevenueMapper;
import com.songfu.pojo.BizProfit;
import com.songfu.pojo.BizRevenue;
import com.songfu.service.BizProfitService;
import com.songfu.vo.PageResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.YearMonth;

@Service
public class BizProfitServiceImpl implements BizProfitService {

    @Autowired
    private BizProfitMapper bizProfitMapper;

    @Autowired
    private BizExpenditureMapper bizExpenditureMapper;

    @Autowired
    private BizRevenueMapper bizRevenueMapper;

    @Override
    public PageResult<BizProfit> list(ProfitListParam param) {
        // 1.构造分页对象
        Page<BizProfit> page = new Page<>(param.getPageNum(), param.getPageSize());

        // 2.执行查询
        bizProfitMapper.list(page, param);

        // 3.解析结果并返回
        return new PageResult<>(page.getTotal(), page.getRecords());
    }

    @Override
    public void deleteById(Integer id) {
        bizProfitMapper.deleteById(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void calcProfitByMonth(YearMonth month) {
        bizProfitMapper.deleteByMonth(month);

        Double totalRevenue = bizRevenueMapper.getTotalByMonth(month);
        if (totalRevenue == null) throw new RuntimeException("该月无收入");
        Double totalExpenditure = bizExpenditureMapper.getTotalByMonth(month);
        if (totalExpenditure == null) throw new RuntimeException("该月无支出");
        BizProfit profit = new BizProfit();
        profit.setMonth(month.atDay(1));
        profit.setRevenue(totalRevenue);
        profit.setExpenditure(totalExpenditure);
        profit.setProfit(totalRevenue - totalExpenditure);
        bizProfitMapper.insert(profit);
    }
}
