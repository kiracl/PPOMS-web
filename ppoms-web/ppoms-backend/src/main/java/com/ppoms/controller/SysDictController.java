package com.ppoms.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ppoms.common.R;
import com.ppoms.entity.SysDictData;
import com.ppoms.entity.SysDictType;
import com.ppoms.service.ISysDictDataService;
import com.ppoms.service.ISysDictTypeService;
import lombok.RequiredArgsConstructor;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/system/dict")
@RequiredArgsConstructor
public class SysDictController {

    private final ISysDictTypeService sysDictTypeService;
    private final ISysDictDataService sysDictDataService;

    // --- Dict Type ---

    @GetMapping("/type/page")
    public R<IPage<SysDictType>> pageType(@RequestParam(defaultValue = "1") Integer pageNum,
                                          @RequestParam(defaultValue = "10") Integer pageSize,
                                          @RequestParam(required = false) String dictName,
                                          @RequestParam(required = false) String dictType) {
        Page<SysDictType> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<SysDictType> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.like(StringUtils.hasText(dictName), SysDictType::getDictName, dictName);
        queryWrapper.like(StringUtils.hasText(dictType), SysDictType::getDictType, dictType);
        queryWrapper.orderByDesc(SysDictType::getCreateTime);
        return R.ok(sysDictTypeService.page(page, queryWrapper));
    }

    @PostMapping("/type")
    public R<Boolean> saveType(@RequestBody SysDictType dictType) {
        return R.ok(sysDictTypeService.save(dictType));
    }

    @PutMapping("/type")
    public R<Boolean> updateType(@RequestBody SysDictType dictType) {
        return R.ok(sysDictTypeService.updateById(dictType));
    }

    @DeleteMapping("/type/{id}")
    public R<Boolean> removeType(@PathVariable Long id) {
        return R.ok(sysDictTypeService.removeById(id));
    }
    
    @GetMapping("/type/list")
    public R<List<SysDictType>> listType() {
        return R.ok(sysDictTypeService.list());
    }

    // --- Dict Data ---

    @GetMapping("/data/page")
    public R<IPage<SysDictData>> pageData(@RequestParam(defaultValue = "1") Integer pageNum,
                                          @RequestParam(defaultValue = "10") Integer pageSize,
                                          @RequestParam(required = false) String dictType,
                                          @RequestParam(required = false) String dictLabel) {
        Page<SysDictData> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<SysDictData> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(StringUtils.hasText(dictType), SysDictData::getDictType, dictType);
        queryWrapper.like(StringUtils.hasText(dictLabel), SysDictData::getDictLabel, dictLabel);
        queryWrapper.orderByAsc(SysDictData::getDictSort);
        return R.ok(sysDictDataService.page(page, queryWrapper));
    }
    
    @GetMapping("/data/type/{dictType}")
    public R<List<SysDictData>> getDataByType(@PathVariable String dictType) {
        LambdaQueryWrapper<SysDictData> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(SysDictData::getDictType, dictType);
        queryWrapper.eq(SysDictData::getStatus, "0"); // Normal status
        queryWrapper.orderByAsc(SysDictData::getDictSort);
        return R.ok(sysDictDataService.list(queryWrapper));
    }

    @PostMapping("/data")
    public R<Boolean> saveData(@RequestBody SysDictData dictData) {
        return R.ok(sysDictDataService.save(dictData));
    }

    @PutMapping("/data")
    public R<Boolean> updateData(@RequestBody SysDictData dictData) {
        return R.ok(sysDictDataService.updateById(dictData));
    }

    @DeleteMapping("/data/{id}")
    public R<Boolean> removeData(@PathVariable Long id) {
        return R.ok(sysDictDataService.removeById(id));
    }
}
