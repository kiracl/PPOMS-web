package com.ppoms.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ppoms.entity.KnowledgeDoc;
import org.springframework.web.multipart.MultipartFile;

public interface IKnowledgeDocService extends IService<KnowledgeDoc> {
    void upload(MultipartFile file);
}
