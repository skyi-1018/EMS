package com.songfu.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.songfu.dto.FilmUseListParam;
import com.songfu.pojo.BizFilmUse;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.YearMonth;
import java.util.List;

@Mapper
public interface BizFilmUseMapper extends BaseMapper<BizFilmUse> {
    /*
    * 膜用料条件列表查询
    * */
    IPage<BizFilmUse> list(IPage<BizFilmUse> page, @Param("param") FilmUseListParam param);

    /*
    * 膜用料批量添加
    * */
    void batchAdd(List<BizFilmUse> list);

    /*
    * 按月份删除膜用料
    * */
    @Delete("delete from biz_film_use where DATE_FORMAT(month, '%Y-%m') = #{month}")
    void deleteByMonth(YearMonth month);

    /*
    * 按月份查询用料列表
    * */
    List<BizFilmUse> listByMonth(YearMonth month);
}
