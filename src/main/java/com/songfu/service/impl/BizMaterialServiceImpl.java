package com.songfu.service.impl;

import com.songfu.mapper.BizMaterialMapper;
import com.songfu.pojo.BizMaterial;
import com.songfu.service.BizMaterialService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BizMaterialServiceImpl implements BizMaterialService {

    @Autowired
    private BizMaterialMapper bizMaterialMapper;

    @Override
    public List<BizMaterial> list(String name) {
        return bizMaterialMapper.list(name);
    }

    @Override
    public void add(BizMaterial material) {
        bizMaterialMapper.insert(material);
    }

    @Override
    public void update(BizMaterial material) {
        bizMaterialMapper.updateById(material);
    }

    @Override
    public void deleteById(Integer id) {
        bizMaterialMapper.deleteById(id);
    }
}
