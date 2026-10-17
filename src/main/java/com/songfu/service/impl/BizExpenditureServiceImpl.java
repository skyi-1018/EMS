package com.songfu.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.songfu.dto.ExpenditureListParam;
import com.songfu.mapper.BizExpenditureMapper;
import com.songfu.mapper.BizFilmUseMapper;
import com.songfu.mapper.BizMaterialUseMapper;
import com.songfu.pojo.BizExpenditure;
import com.songfu.pojo.BizFilmUse;
import com.songfu.pojo.BizMaterialUse;
import com.songfu.service.BizExpenditureService;
import com.songfu.vo.PageResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;

@Service
public class BizExpenditureServiceImpl implements BizExpenditureService {

    @Autowired
    private BizExpenditureMapper bizExpenditureMapper;

    @Autowired
    private BizMaterialUseMapper bizMaterialUseMapper;

    @Autowired
    private BizFilmUseMapper bizFilmUseMapper;

    @Override
    public PageResult<BizExpenditure> list(ExpenditureListParam param) {
        // 1.构造分页对象
        Page<BizExpenditure> page = new Page<>(param.getPageNum(), param.getPageSize());

        // 2.执行查询
        bizExpenditureMapper.list(page, param);

        // 3.解析结果并返回
        return new PageResult<>(page.getTotal(), page.getRecords());
    }

    @Override
    public void add(BizExpenditure expenditure) {
        bizExpenditureMapper.insert(expenditure);
    }

    @Override
    public void update(BizExpenditure expenditure) {
        bizExpenditureMapper.updateById(expenditure);
    }

    @Override
    public void deleteById(Integer id) {
        bizExpenditureMapper.deleteById(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void calcExpenditureByMonth(YearMonth month) {
        // 先删除此月份的所有支出数据
        bizExpenditureMapper.deleteByMonth(month);

        // 普通材料支出列表
        List<BizMaterialUse> materialUseList = bizMaterialUseMapper.listByMonth(month);
        // 膜材料支出列表
        List<BizFilmUse> filmUseList = bizFilmUseMapper.listByMonth(month);

        // 支出对象列表
        List<BizExpenditure> expenditureList = new ArrayList<>();

        for (BizMaterialUse materialUse : materialUseList) {
            BizExpenditure expenditure = new BizExpenditure();
            expenditure.setMonth(month.atDay(1));
            expenditure.setName(materialUse.getMaterialName());
            expenditure.setAmount(materialUse.getAmount());
            expenditureList.add(expenditure);
        }

        for (BizFilmUse filmUse : filmUseList) {
            BizExpenditure expenditure = new BizExpenditure();
            expenditure.setMonth(month.atDay(1));
            expenditure.setName(filmUse.getFilmName());
            expenditure.setAmount(filmUse.getAmount());
            expenditureList.add(expenditure);
        }

        if (expenditureList.isEmpty()) {
            throw new RuntimeException("该月无支出数据");
        } else {
            bizExpenditureMapper.batchAdd(expenditureList);
        }
    }
}
