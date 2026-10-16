package com.songfu.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.songfu.dto.FilmUseListParam;
import com.songfu.mapper.BizFilmInMapper;
import com.songfu.mapper.BizFilmMapper;
import com.songfu.mapper.BizFilmUseMapper;
import com.songfu.mapper.BizOrderMapper;
import com.songfu.pojo.BizFilm;
import com.songfu.pojo.BizFilmIn;
import com.songfu.pojo.BizFilmUse;
import com.songfu.pojo.BizOrder;
import com.songfu.service.BizFilmUseService;
import com.songfu.vo.PageResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class BizFilmUseServiceImpl implements BizFilmUseService {

    @Autowired
    private BizFilmUseMapper bizFilmUseMapper;

    @Autowired
    private BizFilmMapper bizFilmMapper;

    @Autowired
    private BizFilmInMapper bizFilmInMapper;

    @Autowired
    private BizOrderMapper bizOrderMapper;

    @Override
    public PageResult<BizFilmUse> list(FilmUseListParam param) {
        // 1.构造分页对象
        Page<BizFilmUse> page = new Page<>(param.getPageNum(), param.getPageSize());

        // 2.查询
        bizFilmUseMapper.list(page, param);

        // 3.返回结果
        return new PageResult<>(page.getTotal(), page.getRecords());
    }

    @Override
    public void batchAdd(List<BizFilmUse> filmUseList) {
        bizFilmUseMapper.batchAdd(filmUseList);
    }

    @Override
    public void add(BizFilmUse filmUse) {
        bizFilmUseMapper.insert(filmUse);
    }

    @Override
    public void update(BizFilmUse filmUse) {
        bizFilmUseMapper.updateById(filmUse);
    }

    @Override
    public void deleteById(Integer id) {
        bizFilmUseMapper.deleteById(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void calcFilmUse(YearMonth month) {
        // 删除此月的膜用料记录
        bizFilmUseMapper.deleteByMonth(month);

        // 获取膜类型列表
        List<BizFilm> filmList = bizFilmMapper.selectList(null);
        // 获取各膜月产量
        List<BizFilmUse> filmProductionList = bizOrderMapper.getFilmProductionByMonth(month);
        // 获取各膜当月的平均进料单价
        List<BizFilmIn> filmUnitPriceList = bizFilmInMapper.getFilmUnitPriceByMonth(month);

        // 各膜月产量Map
        Map<Integer, Integer> filmProductionMap = filmProductionList.stream().collect(Collectors.toMap(BizFilmUse::getFilmId, BizFilmUse::getQuantity));
        // 各膜月均单价Map
        Map<Integer, Double> filmUnitPriceMap = filmUnitPriceList.stream().collect(Collectors.toMap(BizFilmIn::getFilmId, BizFilmIn::getUnitPrice));

        // 膜用料对象列表
        List<BizFilmUse> filmUseList = new ArrayList<>();
        // 循环膜类型列表
        for (BizFilm film : filmList) {
            BizFilmUse filmUse = new BizFilmUse();
            filmUse.setMonth(month.atDay(1));
            filmUse.setFilmId(film.getId());
            Double unitPrice = filmUnitPriceMap.getOrDefault(film.getId(), 0.0) * film.getScale().doubleValue() / 100;
            filmUse.setUnitPrice(unitPrice);
            Integer quantity = filmProductionMap.getOrDefault(film.getId(), 0);
            filmUse.setQuantity(quantity);
            filmUse.setAmount(quantity * unitPrice);
            filmUseList.add(filmUse);
        }

        // 插入数据库
        bizFilmUseMapper.batchAdd(filmUseList);
    }
}
