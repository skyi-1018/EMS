package com.songfu.service;

import com.songfu.dto.FilmUseListParam;
import com.songfu.pojo.BizFilmUse;
import com.songfu.vo.PageResult;

import java.time.YearMonth;
import java.util.List;

public interface BizFilmUseService {
    /*
    * 膜用料条件分页查询
    * */
    PageResult<BizFilmUse> list(FilmUseListParam param);

    /*
    * 膜用料批量添加
    * */
    void batchAdd(List<BizFilmUse> filmUseList);

    /*
    * 膜用料单独添加
    * */
    void add(BizFilmUse filmUse);

    /*
    * 膜用料修改
    * */
    void update(BizFilmUse filmUse);

    /*
    * 膜用料删除
    * */
    void deleteById(Integer id);

    /*
    * 膜用料计算
    * */
    void calcFilmUse(YearMonth month);
}
