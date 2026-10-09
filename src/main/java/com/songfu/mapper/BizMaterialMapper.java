package com.songfu.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.songfu.pojo.BizMaterial;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface BizMaterialMapper extends BaseMapper<BizMaterial> {
    /*
    * 材料信息条件查询
    * */
    List<BizMaterial> list(String name);
}
