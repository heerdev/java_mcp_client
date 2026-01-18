package ahmed.sample.mcpclient.mcp;

import io.modelcontextprotocol.client.McpClient;
import io.modelcontextprotocol.client.McpSyncClient;
import io.modelcontextprotocol.client.transport.HttpClientSseClientTransport;

import io.modelcontextprotocol.spec.McpSchema;

import java.time.Duration;
import java.util.Map;

public class McpClientAI {
    McpSyncClient client;
    public McpClientAI(){

        var transport = HttpClientSseClientTransport.builder("http://localhost:6274/sse")
                .build();

        client = McpClient.sync(transport)
                .requestTimeout(Duration.ofSeconds(60)) // Set to 1 minute
                .build();
        client.initialize();
    }

    public String listToolList(){
        McpSchema.ListToolsResult tools = client.listTools();
        return tools.toString();
    }

    public String callTool(String toolName, Map<String, Object> parameters){

        McpSchema.CallToolResult result = client.callTool(
                new McpSchema.CallToolRequest(toolName, parameters)
        );
        return result.toString();
    }

    public static void main(String[] args) {
        McpClientAI ai = new McpClientAI();
        System.out.println(ai.listToolList());
        //System.out.println(ai.callTool("echo", Map.of("message", "Hello, MCP!")));
    }

}
