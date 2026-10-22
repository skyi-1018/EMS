package com.songfu.service;

import com.songfu.dto.MaterialUseListParam;
import com.songfu.pojo.BizMaterialUse;
import com.songfu.vo.PageResult;

import java.time.Year;
import java.time.YearMonth;

public interface BizMaterialUseService {

    /*
    * 用料计算
    * */
    void calcMaterialUse(Integer mode, YearMonth month, Integer materialId);

    /*
    * 用料列表条件分页查询
    * */
    PageResult<BizMaterialUse> list(MaterialUseListParam param);

    /*
    * 用料修改
    * */
    void update(BizMaterialUse bizMaterialUse);

    /*
    * 根据id删除用料
    * */
    void deleteById(Integer id);

    /*
    * 单条添加用料
    * */
    void add(BizMaterialUse bizMaterialUse);
}
