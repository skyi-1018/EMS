package com.songfu.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.songfu.dto.FilmInListParam;
import com.songfu.pojo.BizFilmIn;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.time.YearMonth;
import java.util.List;

@Mapper
public interface BizFilmInMapper extends BaseMapper<BizFilmIn> {
    /*
    * 膜进料信息条件分页查询
    * */
    IPage<BizFilmIn> list(IPage<BizFilmIn> page, @Param("param") FilmInListParam param);

    /*
    * 膜进料批量添加
    * */
    void batchAdd(List<BizFilmIn> filmInList);

    /*
    * 根据月份获取各膜的平均进料单价
    * */
    List<BizFilmIn> getFilmUnitPriceByMonth(YearMonth month);


    /*
    * 根据月份获取进料列表
    * */
    List<BizFilmIn> listByMonth(YearMonth month);
}
