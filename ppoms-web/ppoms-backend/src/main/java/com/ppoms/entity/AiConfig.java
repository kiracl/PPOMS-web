package com.ppoms.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;

@Data
@Accessors(chain = true)
@TableName("ai_config")
public class AiConfig implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId
    private String configKey;
    private String provider;
    private String baseUrl;
    private String apiKey;
    private String modelName;
    private String systemPrompt;
}
