package com.songfu.controller;

import com.songfu.annotation.OperationLog;
import com.songfu.pojo.BizFilm;
import com.songfu.service.BizFilmService;
import com.songfu.vo.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/films")
public class BizFilmController {

    @Autowired
    private BizFilmService bizFilmService;

    /*
    * 膜列表查询
    * */
    @GetMapping
    public Result list() {
        return Result.success(bizFilmService.list());
    }

    /*
    * 膜添加
    * */
    @OperationLog("添加膜")
    @PostMapping
    public Result add(@RequestBody BizFilm film) {
        bizFilmService.add(film);
        return Result.success();
    }

    /*
    * 膜更新
    * */
    @OperationLog("更新膜")
    @PutMapping
    public Result update(@RequestBody BizFilm film) {
        bizFilmService.update(film);
        return Result.success();
    }

    /*
    * 根据id删除膜
    * */
    @OperationLog("删除膜")
    @DeleteMapping("/{id}")
    public Result deleteById(@PathVariable Integer id) {
        bizFilmService.deleteById(id);
        return Result.success();
    }
}
