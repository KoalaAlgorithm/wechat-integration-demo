package com.example.agent.controller;

// 引入聊天记录 DTO。
import com.example.agent.dto.ChatRecordDto;
// 引入转发业务服务。
import com.example.agent.service.JsonForwardService;
// 引入参数校验注解。
import jakarta.validation.Valid;
// 引入类级别校验激活注解。
import org.springframework.validation.annotation.Validated;
// 引入 GET 映射注解。
import org.springframework.web.bind.annotation.GetMapping;
// 引入 POST 映射注解。
import org.springframework.web.bind.annotation.PostMapping;
// 引入请求体注解。
import org.springframework.web.bind.annotation.RequestBody;
// 引入类级路径映射注解。
import org.springframework.web.bind.annotation.RequestMapping;
// 引入 REST 控制器注解。
import org.springframework.web.bind.annotation.RestController;

// 引入 List 集合。
import java.util.List;
// 引入 Map 集合。
import java.util.Map;

// 开启当前控制器参数校验。
@Validated
// 声明当前类为 REST 控制器。
@RestController
// 设置控制器基础路径为 /assistant。
@RequestMapping("/assistant")
public class AssistantController {

    // 转发业务服务对象。
    private final JsonForwardService jsonForwardService;

    // 构造器注入业务服务。
    public AssistantController(JsonForwardService jsonForwardService) {
        this.jsonForwardService = jsonForwardService;
    }

    // 查询当前转发目标地址。
    @GetMapping("/target")
    public Map<String, String> target() {
        // 返回当前目标 URL 信息。
        return jsonForwardService.currentTarget();
    }

    // 接收外部 JSON，并转发给后端服务。
    @PostMapping("/forward")
    public Object forward(@Valid @RequestBody List<@Valid ChatRecordDto> records) {
        // 调用服务执行转发。
        return jsonForwardService.forward(records);
    }

    // 一键发送样例 JSON 到后端。
    @PostMapping("/push-sample")
    public Object pushSample() {
        // 先构造样例，再执行转发。
        return jsonForwardService.forward(jsonForwardService.buildSampleData());
    }
}
