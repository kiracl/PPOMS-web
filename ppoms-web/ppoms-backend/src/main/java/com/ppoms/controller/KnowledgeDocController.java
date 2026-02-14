package com.ppoms.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ppoms.common.R;
import com.ppoms.entity.KnowledgeDoc;
import com.ppoms.service.IKnowledgeDocService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/knowledge")
@RequiredArgsConstructor
public class KnowledgeDocController {

    private final IKnowledgeDocService knowledgeDocService;

    @GetMapping("/page")
    public R<IPage<KnowledgeDoc>> page(@RequestParam(defaultValue = "1") Integer pageNum,
                                       @RequestParam(defaultValue = "10") Integer pageSize) {
        Page<KnowledgeDoc> page = new Page<>(pageNum, pageSize);
        return R.ok(knowledgeDocService.page(page));
    }

    @PostMapping("/upload")
    public R<Void> upload(@RequestParam("file") MultipartFile file) {
        knowledgeDocService.upload(file);
        return R.ok();
    }

    @DeleteMapping("/{id}")
    public R<Boolean> remove(@PathVariable Long id) {
        return R.ok(knowledgeDocService.removeById(id));
    }
}
