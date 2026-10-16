package com.songfu.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.songfu.dto.FilmInListParam;
import com.songfu.mapper.BizFilmInMapper;
import com.songfu.pojo.BizFilmIn;
import com.songfu.service.BizFilmInService;
import com.songfu.vo.PageResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BizFilmInServiceImpl implements BizFilmInService {

    @Autowired
    private BizFilmInMapper bizFilmInMapper;

    @Override
    public PageResult<BizFilmIn> list(FilmInListParam param) {
        // 1.构造分页对象
        Page<BizFilmIn> page = new Page<>(param.getPageNum(), param.getPageSize());

        // 2.执行分页查询
        bizFilmInMapper.list(page, param);

        // 3.解析结果并返回
        return new PageResult<>(page.getTotal(), page.getRecords());
    }

    @Override
    public void batchAdd(List<BizFilmIn> filmInList) {
        bizFilmInMapper.batchAdd(filmInList);
    }

    @Override
    public void update(BizFilmIn filmIn) {
        bizFilmInMapper.updateById(filmIn);
    }

    @Override
    public void deleteById(Integer id) {
        bizFilmInMapper.deleteById(id);
    }
}
