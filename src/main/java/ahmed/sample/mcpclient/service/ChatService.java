package ahmed.sample.mcpclient.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.mcp.SyncMcpToolCallback;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChatService {

    private  final ChatClient chatClient;

    public ChatService(ChatClient.Builder builder, List<SyncMcpToolCallback> mcpTools) {
        this.chatClient = builder
                .defaultSystem("You are a helpful assistant.")
                .defaultToolCallbacks(mcpTools.toArray(new ToolCallback[0]))
                .build();
    }

    public String chat(String userMessage) {
        return chatClient.prompt()
                .user(userMessage)
                .call()
                .content();
    }
}
