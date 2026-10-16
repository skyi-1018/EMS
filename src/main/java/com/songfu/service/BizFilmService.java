package com.songfu.service;

import com.songfu.pojo.BizFilm;

import java.util.List;

public interface BizFilmService {
    /*
    * 膜列表查询
    * */
    List<BizFilm> list();

    /*
    * 膜添加
    * */
    void add(BizFilm film);

    /*
    * 膜更新
    * */
    void update(BizFilm film);

    /*
    * 膜删除
    * */
    void deleteById(Integer id);
}
