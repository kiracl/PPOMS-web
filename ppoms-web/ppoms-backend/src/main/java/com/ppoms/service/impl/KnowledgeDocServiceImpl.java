package com.ppoms.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ppoms.entity.KnowledgeDoc;
import com.ppoms.mapper.KnowledgeDocMapper;
import com.ppoms.service.IKnowledgeDocService;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class KnowledgeDocServiceImpl extends ServiceImpl<KnowledgeDocMapper, KnowledgeDoc> implements IKnowledgeDocService {

    private final String UPLOAD_DIR = "uploads/knowledge/";

    @Override
    public void upload(MultipartFile file) {
        String originalFilename = file.getOriginalFilename();
        String ext = originalFilename.substring(originalFilename.lastIndexOf("."));
        String newFilename = UUID.randomUUID().toString() + ext;
        
        File dir = new File(UPLOAD_DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        
        File dest = new File(dir, newFilename);
        try {
            file.transferTo(dest);
            
            KnowledgeDoc doc = new KnowledgeDoc();
            doc.setFilename(originalFilename);
            doc.setFilepath(dest.getAbsolutePath());
            doc.setDocType(ext);
            doc.setUploadTime(LocalDateTime.now());
            doc.setChunkCount(0); // Mock
            
            this.save(doc);
        } catch (IOException e) {
            throw new RuntimeException("File upload failed", e);
        }
    }
}
