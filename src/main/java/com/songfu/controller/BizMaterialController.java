package com.songfu.controller;

import com.songfu.annotation.OperationLog;
import com.songfu.pojo.BizMaterial;
import com.songfu.service.BizMaterialService;
import com.songfu.vo.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/materials")
public class BizMaterialController {

    @Autowired
    private BizMaterialService bizMaterialService;

    /*
    * 材料信息条件查询
    * */
    @GetMapping
    public Result list(@RequestParam String name){
        return Result.success(bizMaterialService.list(name));
    }

    /*
    * 新增材料
    * */
    @OperationLog("新增材料")
    @PostMapping
    public Result add(@RequestBody BizMaterial material){
        bizMaterialService.add(material);
        return Result.success();
    }

    /*
    * 修改材料
    * */
    @OperationLog("修改材料")
    @PutMapping
    public Result update(@RequestBody BizMaterial material){
        bizMaterialService.update(material);
        return Result.success();
    }

    /*
    * 删除材料
    * */
    @OperationLog("删除材料")
    @DeleteMapping("/{id}")
    public Result deleteById(@PathVariable Integer id){
        bizMaterialService.deleteById(id);
        return Result.success();
    }
}
