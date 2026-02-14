package com.ppoms.controller;

import com.ppoms.common.R;
import com.ppoms.entity.SysDept;
import com.ppoms.service.ISysDeptService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/system/depts")
@RequiredArgsConstructor
public class SysDeptController {

    private final ISysDeptService sysDeptService;

    @GetMapping
    public R<List<SysDept>> list() {
        return R.ok(sysDeptService.list());
    }

    @PostMapping
    public R<Boolean> save(@RequestBody SysDept sysDept) {
        return R.ok(sysDeptService.save(sysDept));
    }

    @PutMapping("/{id}")
    public R<Boolean> update(@PathVariable Long id, @RequestBody SysDept sysDept) {
        sysDept.setId(id);
        return R.ok(sysDeptService.updateById(sysDept));
    }

    @DeleteMapping("/{id}")
    public R<Boolean> remove(@PathVariable Long id) {
        return R.ok(sysDeptService.removeById(id));
    }
}
