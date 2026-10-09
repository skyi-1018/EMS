package com.songfu.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.songfu.dto.MaterialInListParam;
import com.songfu.mapper.BizMaterialInMapper;
import com.songfu.pojo.BizMaterialIn;
import com.songfu.service.BizMaterialInService;
import com.songfu.vo.PageResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BizMaterialInServiceImpl implements BizMaterialInService {

    @Autowired
    private BizMaterialInMapper bizMaterialInMapper;

    @Override
    public PageResult<BizMaterialIn> list(MaterialInListParam param) {
        // 1.构造分页对象
        Page<BizMaterialIn> page = new Page<>(param.getPageNum(), param.getPageSize());

        // 2.执行查询，把page作为第一个参数传给Mapper,查询结果直接写进page
        bizMaterialInMapper.list(page, param);

        // 3.解析结果并返回
        return new PageResult<>(page.getTotal(), page.getRecords());
    }

    @Override
    public void batchAdd(List<BizMaterialIn> list) {
        bizMaterialInMapper.batchAdd(list);
    }

    @Override
    public void update(BizMaterialIn materialIn) {
        bizMaterialInMapper.updateById(materialIn);
    }

    @Override
    public void deleteById(Integer id) {
        bizMaterialInMapper.deleteById(id);
    }
}
