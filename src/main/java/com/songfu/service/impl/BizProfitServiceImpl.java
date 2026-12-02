package com.songfu.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.songfu.dto.ProfitListParam;
import com.songfu.mapper.*;
import com.songfu.model.ProcessProductionArea;
import com.songfu.pojo.*;
import com.songfu.service.BizProfitService;
import com.songfu.utils.MonthlyReportExportUtil;
import com.songfu.vo.PageResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;

@Service
public class BizProfitServiceImpl implements BizProfitService {

    @Autowired
    private BizProfitMapper bizProfitMapper;

    @Autowired
    private BizExpenditureMapper bizExpenditureMapper;

    @Autowired
    private BizRevenueMapper bizRevenueMapper;

    @Autowired
    private BizOrderMapper bizOrderMapper;

    @Autowired
    private BizMaterialInMapper bizMaterialInMapper;

    @Autowired
    private BizFilmInMapper bizFilmInMapper;

    @Autowired
    private MonthlyReportExportUtil monthlyReportExportUtil;

    @Autowired
    private BizMaterialUseMapper bizMaterialUseMapper;

    @Autowired
    private BizFilmUseMapper bizFilmUseMapper;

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

    @Override
    public byte[] exportMonthlyReport(YearMonth month) throws IOException {
        // 获取开始日期与结束日期
        LocalDate startDate = month.atDay(1);
        LocalDate endDate = month.atEndOfMonth();

        // 1.获取支出列表
        List<BizExpenditure> expenditureList = bizExpenditureMapper.listByMonth(month);

        // 2.获取收入列表
        List<BizRevenue> revenueList = bizRevenueMapper.listByMonth(month);

        // 3.获取普通材料进料列表
        List<BizMaterialIn> materialInList = bizMaterialInMapper.listByMonthForReport(month);

        // 4.获取膜进料列表
        List<BizFilmIn> filmInList = bizFilmInMapper.listByMonth(month);

        // 5.根据月份获取订单列表
        List<BizOrder> orderList = bizOrderMapper.listForExcel(startDate, endDate, null);

        // 6.获取普通用料列表
        List<BizMaterialUse> materialUseList = bizMaterialUseMapper.listByMonth(month);

        // 7.获取膜用料列表
        List<BizFilmUse> filmUseList = bizFilmUseMapper.listByMonth(month);

        // 8.获取各工艺生产面积列表
        List<ProcessProductionArea> processProductionAreaList = bizOrderMapper.getProcessProductionAndValueByMonth(month);

        // 获取报表
        return monthlyReportExportUtil.buildBytes(monthlyReportExportUtil.exportMonthlyReport(
                expenditureList, revenueList, materialInList, filmInList, orderList, materialUseList, filmUseList, processProductionAreaList
        ));
    }
}
