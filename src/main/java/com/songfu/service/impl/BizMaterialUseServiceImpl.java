package com.songfu.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.songfu.dto.MaterialUseListParam;
import com.songfu.mapper.BizMaterialInMapper;
import com.songfu.mapper.BizMaterialMapper;
import com.songfu.mapper.BizMaterialStockMapper;
import com.songfu.mapper.BizMaterialUseMapper;
import com.songfu.pojo.BizMaterial;
import com.songfu.pojo.BizMaterialIn;
import com.songfu.pojo.BizMaterialStock;
import com.songfu.pojo.BizMaterialUse;
import com.songfu.service.BizMaterialUseService;
import com.songfu.vo.PageResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class BizMaterialUseServiceImpl implements BizMaterialUseService {

    @Autowired
    private BizMaterialUseMapper bizMaterialUseMapper;

    @Autowired
    private BizMaterialMapper bizMaterialMapper;

    @Autowired
    private BizMaterialInMapper bizMaterialInMapper;

    @Autowired
    private BizMaterialStockMapper bizMaterialStockMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void calcMaterialUse(Integer mode, YearMonth month, Integer materialId) {
        // 先删除用料记录
        if (mode == 1) {
            bizMaterialUseMapper.deleteByMonth(month);
        } else if (mode == 2) {
            bizMaterialUseMapper.deleteByMonthAndMaterialId(month, materialId);
        }

        // 获取材料列表
        List<BizMaterial> materialList = bizMaterialMapper.selectList(null);
        // 获取当月的月初库存列表
        List<BizMaterialStock> materialStockList = bizMaterialStockMapper.listByMonth(month);
        // 获取下个月月初库存列表
        List<BizMaterialStock> materialStockList1 = bizMaterialStockMapper.listByMonth(month.plusMonths(1));
        // 获取当月的进料列表
        List<BizMaterialIn> materialInList = bizMaterialInMapper.listByMonth(month);
        // 获取材料最近一次进料单价列表
        List<BizMaterialIn> materialUnitPriceList = bizMaterialInMapper.getUnitPriceList();


        // 进料Map
        Map<Integer, Double> materialInMap = materialInList.stream().collect(Collectors.toMap(BizMaterialIn::getMaterialId, BizMaterialIn::getQuantity));
        // 当月库存Map
        Map<Integer, Double> materialStockMap = materialStockList.stream().collect(Collectors.toMap(BizMaterialStock::getMaterialId, BizMaterialStock::getQuantity));
        // 下个月库存Map
        Map<Integer, Double> materialStockMap1 = materialStockList1.stream().collect(Collectors.toMap(BizMaterialStock::getMaterialId, BizMaterialStock::getQuantity));
        // 单价Map
        Map<Integer, Double> materialUnitPriceMap = materialUnitPriceList.stream().collect(Collectors.toMap(BizMaterialIn::getMaterialId, BizMaterialIn::getUnitPrice));


        if (mode == 1) {
            // 各材料用料对象列表
            List<BizMaterialUse> materialUseList = new ArrayList<>();
            // 循环材料列表，获取各材料用料
            for (BizMaterial material : materialList) {
                BizMaterialUse materialUse = new BizMaterialUse();
                materialUse.setMonth(month.atDay(1));
                materialUse.setMaterialId(material.getId());
                Double unitPrice = materialUnitPriceMap.getOrDefault(material.getId(), 0.0);
                materialUse.setUnitPrice(unitPrice);
                Double quantity = materialStockMap.getOrDefault(material.getId(), 0.0) + materialInMap.getOrDefault(material.getId(), 0.0) - materialStockMap1.getOrDefault(material.getId(), 0.0);
                materialUse.setQuantity(quantity);
                materialUse.setAmount(quantity * unitPrice);
                materialUseList.add(materialUse);
            }

            // 插入数据库
            bizMaterialUseMapper.batchAdd(materialUseList);
        } else if (mode == 2) {
            BizMaterialUse materialUse = new BizMaterialUse();
            materialUse.setMonth(month.atDay(1));
            materialUse.setMaterialId(materialId);
            Double unitPrice = materialUnitPriceMap.getOrDefault(materialId, 0.0);
            materialUse.setUnitPrice(unitPrice);
            Double quantity = materialStockMap.getOrDefault(materialId, 0.0) + materialInMap.getOrDefault(materialId, 0.0) - materialStockMap1.getOrDefault(materialId, 0.0);
            materialUse.setQuantity(quantity);
            materialUse.setAmount(quantity * unitPrice);
            bizMaterialUseMapper.insert(materialUse);
        }
    }

    @Override
    public PageResult<BizMaterialUse> list(MaterialUseListParam param) {
        // 1.构造分页对象
        Page<BizMaterialUse> page = new Page<>(param.getPageNum(), param.getPageSize());

        // 2.执行分页查询
        bizMaterialUseMapper.list(page, param);

        // 3.解析结果并返回
        return new PageResult<>(page.getTotal(), page.getRecords());
    }

    @Override
    public void update(BizMaterialUse bizMaterialUse) {
        bizMaterialUseMapper.updateById(bizMaterialUse);
    }

    @Override
    public void deleteById(Integer id) {
        bizMaterialUseMapper.deleteById(id);
    }

    @Override
    public void add(BizMaterialUse bizMaterialUse) {
        bizMaterialUseMapper.insert(bizMaterialUse);
    }
}
