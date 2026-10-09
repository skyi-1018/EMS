package com.songfu.service;

import com.songfu.dto.MaterialStockListParam;
import com.songfu.pojo.BizMaterialStock;
import com.songfu.vo.PageResult;

import java.util.List;

public interface BizMaterialStockService {

    /*
    * 普通材料库存条件分页查询
    * */
    PageResult<BizMaterialStock> list(MaterialStockListParam param);

    /*
    * 批量新增库存
    * */
    void batchAdd(List<BizMaterialStock> list);

    /*
    * 修改库存
    * */
    void update(BizMaterialStock materialStock);

    /*
    * 删除库存
    * */
    void deleteById(Integer id);
}
