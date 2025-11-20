package org.example;

import org.springaicommunity.mcp.annotation.McpTool;
import org.springaicommunity.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Service;

@Service
public class McpTools {

    @McpTool
    public String myTool(@McpToolParam McpRequest request) {
        return "Hello " + request.firstName + " " + request.lastName;
    }

    public record McpRequest(String firstName, String lastName) {
    }
}
