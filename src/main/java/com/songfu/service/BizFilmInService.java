package com.songfu.service;

import com.songfu.dto.FilmInListParam;
import com.songfu.pojo.BizFilmIn;
import com.songfu.vo.PageResult;

import java.util.List;

public interface BizFilmInService {
    /*
    * 膜进料列表查询
    * */
    PageResult<BizFilmIn> list(FilmInListParam param);

    /*
    * 膜进料批量添加
    * */
    void batchAdd(List<BizFilmIn> filmInList);

    /*
    * 膜进料修改
    * */
    void update(BizFilmIn filmIn);

    /*
    * 膜进料删除
    * */
    void deleteById(Integer id);
}
