package com.songfu.service.impl;

import com.songfu.mapper.BizFilmMapper;
import com.songfu.pojo.BizFilm;
import com.songfu.service.BizFilmService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BizFilmServiceImpl implements BizFilmService
{

    @Autowired
    private BizFilmMapper bizFilmMapper;

    @Override
    public List<BizFilm> list() {
        return bizFilmMapper.selectList(null);
    }

    @Override
    public void add(BizFilm film) {
        bizFilmMapper.insert(film);
    }

    @Override
    public void update(BizFilm film) {
        bizFilmMapper.updateById(film);
    }

    @Override
    public void deleteById(Integer id) {
        bizFilmMapper.deleteById(id);
    }
}
