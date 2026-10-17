package com.songfu.controller;

import com.songfu.annotation.OperationLog;
import com.songfu.annotation.RequireRole;
import com.songfu.dto.ExpenditureListParam;
import com.songfu.pojo.BizExpenditure;
import com.songfu.service.BizExpenditureService;
import com.songfu.vo.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.YearMonth;

@RestController
@RequestMapping("/expenditures")
@RequireRole(value = {2})
public class BizExpenditureController {

    @Autowired
    private BizExpenditureService bizExpenditureService;

    /*
    * 条件分页查询
    * */
    @PostMapping("/list")
    public Result list(@RequestBody ExpenditureListParam param){
        return Result.success(bizExpenditureService.list(param));
    }

    /*
    * 添加支出
    * */
    @OperationLog("添加支出")
    @PostMapping
    public Result add(@RequestBody BizExpenditure expenditure){
        bizExpenditureService.add(expenditure);
        return Result.success();
    }

    /*
    * 修改支出
    * */
    @PutMapping
    @OperationLog("修改支出")
    public Result update(@RequestBody BizExpenditure expenditure) {
        bizExpenditureService.update(expenditure);
        return Result.success();
    }

    /*
    * 根据id删除支出
    * */
    @OperationLog("根据id删除支出")
    @DeleteMapping("/{id}")
    public Result deleteById(@PathVariable Integer id) {
        bizExpenditureService.deleteById(id);
        return Result.success();
    }

    /*
    * 根据月份计算支出
    * */
    @OperationLog("根据月份计算支出")
    @GetMapping("/calc")
    public Result calcExpenditureByMonth(YearMonth month) {
        bizExpenditureService.calcExpenditureByMonth(month);
        return Result.success();
    }
}
