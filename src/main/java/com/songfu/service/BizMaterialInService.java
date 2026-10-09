package com.songfu.service;

import com.songfu.dto.MaterialInListParam;
import com.songfu.pojo.BizMaterial;
import com.songfu.pojo.BizMaterialIn;
import com.songfu.vo.PageResult;

import java.util.List;

public interface BizMaterialInService {

    /*
    * 普通材料进料条件分页查询
    * */
    PageResult<BizMaterialIn> list(MaterialInListParam param);

    /*
    * 批量新增进料
    * */
    void batchAdd(List<BizMaterialIn> list);

    /*
    * 修改进料
    * */
    void update(BizMaterialIn materialIn);

    /*
    * 删除进料
    * */
    void deleteById(Integer id);
}
