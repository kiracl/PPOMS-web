package com.ppoms.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ppoms.entity.AiConfig;

public interface IAiConfigService extends IService<AiConfig> {
    String chat(String message);
}
