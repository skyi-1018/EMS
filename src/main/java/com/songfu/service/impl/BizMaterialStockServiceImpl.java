package com.songfu.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.songfu.dto.MaterialStockListParam;
import com.songfu.mapper.BizMaterialStockMapper;
import com.songfu.pojo.BizMaterialStock;
import com.songfu.service.BizMaterialStockService;
import com.songfu.vo.PageResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BizMaterialStockServiceImpl implements BizMaterialStockService {

    @Autowired
    private BizMaterialStockMapper bizMaterialStockMapper;

    @Override
    public PageResult<BizMaterialStock> list(MaterialStockListParam param) {
        // 1.构造分页对象
        Page<BizMaterialStock> page = new Page<>(param.getPageNum(), param.getPageSize());

        // 2.执行查询，把page作为第一个参数传给Mapper,查询结果直接写进page
        bizMaterialStockMapper.list(page, param);

        // 3.解析结果并返回
        return new PageResult<>(page.getTotal(), page.getRecords());
    }

    @Override
    public void batchAdd(List<BizMaterialStock> list) {
        bizMaterialStockMapper.batchAdd(list);
    }

    @Override
    public void update(BizMaterialStock materialStock) {
        bizMaterialStockMapper.updateById(materialStock);
    }

    @Override
    public void deleteById(Integer id) {
        bizMaterialStockMapper.deleteById(id);
    }
}
