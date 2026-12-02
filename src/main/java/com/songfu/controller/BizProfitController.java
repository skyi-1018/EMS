package com.songfu.controller;

import com.songfu.annotation.OperationLog;
import com.songfu.annotation.RequireRole;
import com.songfu.dto.ProfitListParam;
import com.songfu.service.BizProfitService;
import com.songfu.vo.Result;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.io.OutputStream;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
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

    /*
    * 根据月份获取报表
    * */
    @OperationLog("根据月份获取报表")
    @GetMapping("/export")
    public void exportMonthlyReport(
            YearMonth month,
            HttpServletResponse response
    ) throws IOException {
        byte[] downloadBytes = bizProfitService.exportMonthlyReport(month);
        String downloadFileName = month.toString() + "月报表.xlsx";
        String contentType = "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";
        // 设置response下载头
        String encodeName = URLEncoder.encode(downloadFileName, StandardCharsets.UTF_8);
        response.setContentType(contentType);
        response.setHeader("Content-Disposition", "attachment;filename*=UTF-8''" + encodeName);

        // 输出二进制流给浏览器下载
        try (OutputStream os = response.getOutputStream()) {
            os.write(downloadBytes);
            os.flush();
        }
    }
}
