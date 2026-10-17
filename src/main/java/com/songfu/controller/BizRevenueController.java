package com.songfu.controller;

import com.songfu.annotation.OperationLog;
import com.songfu.annotation.RequireRole;
import com.songfu.dto.RevenueListParam;
import com.songfu.pojo.BizRevenue;
import com.songfu.service.BizRevenueService;
import com.songfu.vo.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.YearMonth;

@RestController
@RequestMapping("/revenues")
@RequireRole(value = {2})
public class BizRevenueController {

    @Autowired
    private BizRevenueService bizRevenueService;

    /*
    * 条件分页查询
    * */
    @PostMapping("/list")
    public Result list(@RequestBody RevenueListParam param){
        return Result.success(bizRevenueService.list(param));
    }

    /*
    * 添加收入
    * */
    @OperationLog("添加收入")
    @PostMapping
    public Result add(@RequestBody BizRevenue revenue){
        bizRevenueService.add(revenue);
        return Result.success();
    }

    /*
    * 修改收入
    * */
    @OperationLog("修改收入")
    @PutMapping
    public Result update(@RequestBody BizRevenue revenue) {
        bizRevenueService.update(revenue);
        return Result.success();
    }

    /*
    * 根据id删除收入
    * */
    @OperationLog("根据id删除收入")
    @DeleteMapping("/{id}")
    public Result deleteById(@PathVariable Integer id) {
        bizRevenueService.deleteById(id);
        return Result.success();
    }

    /*
    * 计算收入
    * */
    @OperationLog("计算收入")
    @GetMapping("/calc")
    public Result calcRevenueByMonth(YearMonth month) {
        bizRevenueService.calcRevenueByMonth(month);
        return Result.success();
    }
}
