package com.example.backend.service;

// 引入接收请求 DTO。
import com.example.backend.dto.ChatRecordRequest;
// 引入响应 DTO。
import com.example.backend.dto.IngestResponse;
// 引入解析后 DTO。
import com.example.backend.dto.ParsedChatRecord;
// 引入服务注解。
import org.springframework.stereotype.Service;

// 引入 List 集合。
import java.util.List;

// 声明为业务服务组件。
@Service
public class ChatRecordParseService {

    // 执行批量解析，并封装响应。
    public IngestResponse parse(List<ChatRecordRequest> requests) {
        // 将每条请求记录映射成解析后的对象。
        List<ParsedChatRecord> parsed = requests.stream()
                .map(this::toParsedRecord)
                .toList();

        // 返回解析成功信息、数量以及明细。
        return new IngestResponse("JSON received and parsed successfully", parsed.size(), parsed);
    }

    // 将单条请求记录转换为解析结果对象。
    private ParsedChatRecord toParsedRecord(ChatRecordRequest request) {
        // 按既定规则将 key1~key6 映射到语义化字段。
        return new ParsedChatRecord(
                request.key1(),
                request.key2(),
                request.key3(),
                request.key4(),
                request.key5(),
                request.key6()
        );
    }
}
