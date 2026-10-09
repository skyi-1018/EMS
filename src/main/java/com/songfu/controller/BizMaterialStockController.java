package com.songfu.controller;

import com.songfu.annotation.OperationLog;
import com.songfu.dto.MaterialStockListParam;
import com.songfu.pojo.BizMaterialStock;
import com.songfu.service.BizMaterialStockService;
import com.songfu.vo.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("material-stocks")
public class BizMaterialStockController {

    @Autowired
    private BizMaterialStockService materialStockService;

    /*
    * 普通材料月初库存条件分页查询
    * */
    @PostMapping("/list")
    public Result list(@RequestBody MaterialStockListParam param){
        return Result.success(materialStockService.list(param));
    }

    /*
    * 普通材料月初库存批量添加
    * */
    @OperationLog("普通材料月初库存批量添加")
    @PostMapping("/batch-add")
    public Result batchAdd(@RequestBody List<BizMaterialStock> list){
        materialStockService.batchAdd(list);
        return Result.success();
    }

    /*
    * 普通材料月初库存修改
    * */
    @OperationLog("普通材料月初库存修改")
    @PutMapping
    public Result update(@RequestBody BizMaterialStock materialStock){
        materialStockService.update(materialStock);
        return Result.success();
    }

    /*
    * 普通材料月初库存删除
    * */
    @OperationLog("普通材料月初库存删除")
    @DeleteMapping("/{id}")
    public Result deleteById(@PathVariable Integer id){
        materialStockService.deleteById(id);
        return Result.success();
    }
}
