package com.songfu.service;

import com.songfu.pojo.BizMaterial;

import java.util.List;

public interface BizMaterialService {

    /*
    * 材料信息条件查询
    * */
    List<BizMaterial> list(String name);

    /*
    * 新增材料
    * */
    void add(BizMaterial material);

    /*
    * 修改材料
    * */
    void update(BizMaterial material);

    /*
    * 删除材料
    * */
    void deleteById(Integer id);
}
