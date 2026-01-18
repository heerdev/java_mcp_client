package ahmed.sample.mcpclient.controller;

import ahmed.sample.mcpclient.service.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AiController {

    @Autowired
   private ChatService chatService;

    // Inject the ChatClient using constructor injection
/*
    public AiController(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder
                .defaultSystem("You are a helpful assistant.")
                .defaultfunctions(mcpTools.toArray(new SyncMcpToolCallback[0]))
                .build();
    }
*/

    @GetMapping("/ask")
    public String askAi(@RequestParam(value = "prompt", defaultValue = "Tell me a joke") String prompt) {
        // Use the ChatClient to send the prompt and get the content of the response

        return chatService.chat(prompt);
    }

    @GetMapping("/test")
    public String index() {
        return "Hello";
    }
}
