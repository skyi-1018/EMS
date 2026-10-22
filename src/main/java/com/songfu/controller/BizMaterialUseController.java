package com.songfu.controller;

import com.songfu.annotation.OperationLog;
import com.songfu.annotation.RequireRole;
import com.songfu.dto.MaterialUseListParam;
import com.songfu.pojo.BizMaterialUse;
import com.songfu.service.BizMaterialUseService;
import com.songfu.vo.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.YearMonth;

@RequireRole(value = {2})
@RestController
@RequestMapping("/material-uses")
public class BizMaterialUseController {

    @Autowired
    private BizMaterialUseService bizMaterialUseService;

    /*
    * 用料计算
    * 传入月份，计算该月份各材料用量、成本，并插入到数据库
    * @param mode 1:所有材料 2:单个材料
    * */
    @OperationLog("用料计算")
    @GetMapping("/calc")
    public Result calcMaterialUse(Integer mode, YearMonth month, Integer materialId) {
        bizMaterialUseService.calcMaterialUse(mode, month, materialId);
        return Result.success();
    }

    /*
    * 用料列表条件分页查询
    * */
    @PostMapping("/list")
    public Result list(@RequestBody MaterialUseListParam param) {
        return Result.success(bizMaterialUseService.list(param));
    }

    /*
    * 修改用料
    * */
    @OperationLog("修改用料")
    @PutMapping
    public Result update(@RequestBody BizMaterialUse bizMaterialUse) {
        bizMaterialUseService.update(bizMaterialUse);
        return Result.success();
    }

    /*
    * 根据id删除用料
    * */
    @OperationLog("删除用料")
    @DeleteMapping("/{id}")
    public Result deleteById(@PathVariable Integer id) {
        bizMaterialUseService.deleteById(id);
        return Result.success();
    }

    /*
    * 单条添加用料
    * */
    @OperationLog("添加用料")
    @PostMapping
    public Result add(@RequestBody BizMaterialUse bizMaterialUse) {
        bizMaterialUseService.add(bizMaterialUse);
        return Result.success();
    }
}
