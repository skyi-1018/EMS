package com.songfu.controller;

import com.songfu.annotation.OperationLog;
import com.songfu.dto.MaterialInListParam;
import com.songfu.pojo.BizMaterialIn;
import com.songfu.service.BizMaterialInService;
import com.songfu.vo.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("material-ins")
public class BizMaterialInController {

    @Autowired
    private BizMaterialInService materialInService;

    /*
    * 普通材料进料条件分页查询
    * */
    @PostMapping("/list")
    public Result list(@RequestBody MaterialInListParam param){
        return Result.success(materialInService.list(param));
    }

    /*
    * 普通材料进料批量添加
    * */
    @OperationLog("普通材料进料批量添加")
    @PostMapping("/batch-add")
    public Result batchAdd(@RequestBody List<BizMaterialIn> list){
        materialInService.batchAdd(list);
        return Result.success();
    }

    /*
    * 普通材料进料修改
    * */
    @OperationLog("普通材料进料修改")
    @PutMapping
    public Result update(@RequestBody BizMaterialIn materialIn){
        materialInService.update(materialIn);
        return Result.success();
    }

    /*
    * 普通材料进料删除
    * */
    @OperationLog("普通材料进料删除")
    @DeleteMapping("/{id}")
    public Result deleteById(@PathVariable Integer id){
        materialInService.deleteById(id);
        return Result.success();
    }
}
