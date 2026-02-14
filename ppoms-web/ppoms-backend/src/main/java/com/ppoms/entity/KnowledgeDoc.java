package com.ppoms.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
@TableName("knowledge_docs")
public class KnowledgeDoc extends BaseEntity {
    private String filename;
    private String filepath;
    private String docType;
    private LocalDateTime uploadTime;
    private Integer chunkCount;
}
