package com.songfu.controller;

import com.songfu.annotation.OperationLog;
import com.songfu.dto.FilmInListParam;
import com.songfu.pojo.BizFilmIn;
import com.songfu.service.BizFilmInService;
import com.songfu.vo.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/film-ins")
public class BizFilmInController {

    @Autowired
    private BizFilmInService bizFilmInService;

    /*
    * 膜进料分页条件查询
    * */
    @PostMapping("/list")
    public Result list(@RequestBody FilmInListParam param) {
        return Result.success(bizFilmInService.list(param));
    }

    /*
    * 膜进料批量添加
    * */
    @OperationLog("膜进料批量添加")
    @PostMapping("/batch-add")
    public Result batchAdd(@RequestBody List<BizFilmIn> filmInList) {
        bizFilmInService.batchAdd(filmInList);
        return Result.success();
    }

    /*
    * 膜进料修改
    * */
    @OperationLog("膜进料修改")
    @PutMapping
    public Result update(@RequestBody BizFilmIn filmIn) {
        bizFilmInService.update(filmIn);
        return Result.success();
    }

    /*
    * 膜进料删除
    * */
    @OperationLog("膜进料删除")
    @DeleteMapping("/{id}")
    public Result deleteById(@PathVariable Integer id) {
        bizFilmInService.deleteById(id);
        return Result.success();
    }
}
