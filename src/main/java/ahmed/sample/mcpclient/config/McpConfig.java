package ahmed.sample.mcpclient.config;

import io.modelcontextprotocol.client.McpClient;
import io.modelcontextprotocol.client.McpSyncClient;
import io.modelcontextprotocol.client.transport.HttpClientSseClientTransport;
import org.springframework.ai.mcp.SyncMcpToolCallback;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.ai.tool.ToolCallback;

import java.util.List;

@Configuration
public class McpConfig {

    @Bean
    public McpSyncClient mcpClient() {
        var transport = HttpClientSseClientTransport.builder("http://localhost:6274/sse")
                .build();
        // Point to your Python server's SSE endpoint
        var client = McpClient.sync(transport).build();
        client.initialize();
        return client;
    }


    @Bean
    public List<SyncMcpToolCallback>  mcpTools(McpSyncClient mcpClient) {
        // Fetch tools from your Python server and wrap them for Spring AI
        return mcpClient.listTools()
                .tools()
                .stream()
                .map(tool -> new SyncMcpToolCallback(mcpClient, tool))
                .toList();
    }
}