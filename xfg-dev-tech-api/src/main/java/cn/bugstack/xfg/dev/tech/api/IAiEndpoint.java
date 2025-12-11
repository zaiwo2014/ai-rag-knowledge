package cn.bugstack.xfg.dev.tech.api;


import org.springframework.ai.chat.ChatResponse;
import reactor.core.publisher.Flux;

/**
 * @author 丨一
 * @version 1.0
 * @title IAiService
 * @description:
 * @date 2025/11/5 下午3:36
 */
public interface IAiEndpoint {

    ChatResponse generate(String model, String message,String ragTag);


    Flux<ChatResponse> generateStream(String model, String message,String ragTag);

}
