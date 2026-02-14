package com.ppoms.controller;

import com.ppoms.common.R;
import com.ppoms.entity.AiConfig;
import com.ppoms.service.IAiConfigService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/ai")
@RequiredArgsConstructor
public class AiController {

    private final IAiConfigService aiConfigService;

    @GetMapping("/config/list")
    public R<List<AiConfig>> listConfig() {
        return R.ok(aiConfigService.list());
    }

    @PostMapping("/config")
    public R<Boolean> saveConfig(@RequestBody AiConfig aiConfig) {
        return R.ok(aiConfigService.saveOrUpdate(aiConfig));
    }

    @PostMapping("/chat")
    public R<String> chat(@RequestBody Map<String, String> body) {
        String message = body.get("message");
        return R.ok(aiConfigService.chat(message));
    }
}
