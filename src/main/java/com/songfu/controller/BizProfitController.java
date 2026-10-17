package com.songfu.controller;

import com.songfu.annotation.OperationLog;
import com.songfu.annotation.RequireRole;
import com.songfu.dto.ProfitListParam;
import com.songfu.pojo.BizProfit;
import com.songfu.service.BizProfitService;
import com.songfu.vo.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.YearMonth;

@RestController
@RequestMapping("/profits")
@RequireRole(value = {2})
public class BizProfitController {

    @Autowired
    private BizProfitService bizProfitService;

    /*
    * 条件分页查询
    * */
    @PostMapping("/list")
    public Result list(@RequestBody ProfitListParam param){
        return Result.success(bizProfitService.list(param));
    }


    /*
    * 根据id删除利润
    * */
    @OperationLog("根据id删除利润")
    @DeleteMapping("/{id}")
    public Result deleteById(@PathVariable Integer id) {
        bizProfitService.deleteById(id);
        return Result.success();
    }

    /*
    * 根据月份计算利润
    * */
    @OperationLog("根据月份计算利润")
    @GetMapping("/calc")
    public Result calcProfitByMonth(YearMonth month) {
        bizProfitService.calcProfitByMonth(month);
        return Result.success();
    }
}
