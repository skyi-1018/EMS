package com.songfu.controller;

import com.songfu.annotation.OperationLog;
import com.songfu.annotation.RequireRole;
import com.songfu.dto.FilmUseListParam;
import com.songfu.pojo.BizFilm;
import com.songfu.pojo.BizFilmUse;
import com.songfu.service.BizFilmUseService;
import com.songfu.vo.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.YearMonth;
import java.util.List;

@RequireRole(value = {2})
@RestController
@RequestMapping("/film-uses")
public class BizFilmUseController {

    @Autowired
    private BizFilmUseService bizFilmUseService;

    @PostMapping("/list")
    public Result list(@RequestBody FilmUseListParam param) {
        return Result.success(bizFilmUseService.list(param));
    }

    @OperationLog("批量添加膜用料")
    @PostMapping("/batch-add")
    public Result batchAdd(@RequestBody List<BizFilmUse> list) {
        bizFilmUseService.batchAdd(list);
        return Result.success();
    }

    @OperationLog("添加膜用料")
    @PostMapping
    public Result add(@RequestBody BizFilmUse use) {
        bizFilmUseService.add(use);
        return Result.success();
    }

    @OperationLog("修改膜用料")
    @PutMapping
    public Result update(@RequestBody BizFilmUse use) {
        bizFilmUseService.update(use);
        return Result.success();
    }

    @OperationLog("删除膜用料")
    @DeleteMapping("/{id}")
    public Result deleteById(@PathVariable Integer id) {
        bizFilmUseService.deleteById(id);
        return Result.success();
    }

    /*
     * 用料计算
     * 传入月份，计算该月份各材料用量、成本，并插入到数据库
     * */
    @OperationLog("膜用料计算")
    @GetMapping("/calc")
    public Result calcFilmUse(YearMonth month) {
        bizFilmUseService.calcFilmUse(month);
        return Result.success();
    }
}
