package com.songfu.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.songfu.dto.RevenueListParam;
import com.songfu.mapper.BizOrderMapper;
import com.songfu.mapper.BizRevenueMapper;
import com.songfu.pojo.BizOrder;
import com.songfu.pojo.BizRevenue;
import com.songfu.service.BizRevenueService;
import com.songfu.vo.PageResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;

@Service
public class BizRevenueServiceImpl implements BizRevenueService {

    @Autowired
    private BizRevenueMapper bizRevenueMapper;

    @Autowired
    private BizOrderMapper bizOrderMapper;

    @Override
    public PageResult<BizRevenue> list(RevenueListParam param) {
        // 1.构造分页对象
        Page<BizRevenue> page = new Page<>(param.getPageNum(), param.getPageSize());

        // 2.执行查询
        bizRevenueMapper.list(page, param);

        // 3.解析结果并返回
        return new PageResult<>(page.getTotal(), page.getRecords());
    }

    @Override
    public void add(BizRevenue revenue) {
        bizRevenueMapper.insert(revenue);
    }

    @Override
    public void update(BizRevenue revenue) {
        bizRevenueMapper.updateById(revenue);
    }

    @Override
    public void deleteById(Integer id) {
        bizRevenueMapper.deleteById(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void calcRevenueByMonth(YearMonth month) {
        // 先删除该月份的数据
        bizRevenueMapper.deleteByMonth(month);

        // 该月客户产值列表
        List<BizOrder> customerAmountList = bizOrderMapper.listByMonth(month);

        // 收入对象列表
        List<BizRevenue> revenueList = new ArrayList<>();

        for (BizOrder customer : customerAmountList) {
            BizRevenue revenue = new BizRevenue();
            revenue.setMonth(month.atDay(1));
            revenue.setName(customer.getCustomerName());
            revenue.setAmount(customer.getAmount().doubleValue());
            revenueList.add(revenue);
        }

        if (revenueList.isEmpty()) {
            throw new RuntimeException("该月无收入数据");
        } else {
            bizRevenueMapper.batchAdd(revenueList);
        }
    }
}
