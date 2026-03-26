package com.socialnet.plain;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Plain Java version of SocialNet application
 * This demonstrates how to run without Spring Boot
 * 
 * Note: This is a simplified example and would need significant
 * development to be fully functional.
 */
public class SocialNetPlainApp {
    
    private static final int PORT = 8080;
    private static final int THREAD_POOL_SIZE = 10;
    
    public static void main(String[] args) {
        System.out.println("Starting SocialNet Plain Java Application...");
        System.out.println("Server will start on port: " + PORT);
        System.out.println();
        System.out.println("⚠️  WARNING: This is a demonstration only!");
        System.out.println("   Spring Boot provides much more functionality.");
        System.out.println("   This plain Java version would require:");
        System.out.println("   - Manual HTTP request parsing");
        System.out.println("   - Manual response generation");
        System.out.println("   - Manual session management");
        System.out.println("   - Manual database setup");
        System.out.println("   - Manual template processing");
        System.out.println();
        
        try {
            startServer();
        } catch (IOException e) {
            System.err.println("Failed to start server: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private static void startServer() throws IOException {
        ServerSocket serverSocket = new ServerSocket(PORT);
        ExecutorService threadPool = Executors.newFixedThreadPool(THREAD_POOL_SIZE);
        
        System.out.println("✅ Server started successfully!");
        System.out.println("🌐 Access the application at: http://localhost:" + PORT);
        System.out.println("⏹️  Press Ctrl+C to stop the server");
        System.out.println();
        
        try {
            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("📨 New connection from: " + clientSocket.getInetAddress());
                
                // Handle each request in a separate thread
                threadPool.submit(() -> handleRequest(clientSocket));
            }
        } catch (IOException e) {
            System.err.println("Server error: " + e.getMessage());
        } finally {
            threadPool.shutdown();
            serverSocket.close();
        }
    }
    
    private static void handleRequest(Socket clientSocket) {
        try {
            // This is where you would implement:
            // 1. HTTP request parsing
            // 2. Route matching
            // 3. Controller logic
            // 4. Template processing
            // 5. Response generation
            
            // For demonstration, just send a simple response
            String response = "HTTP/1.1 200 OK\r\n" +
                            "Content-Type: text/html\r\n" +
                            "Content-Length: " + getDemoResponse().length() + "\r\n" +
                            "\r\n" +
                            getDemoResponse();
            
            clientSocket.getOutputStream().write(response.getBytes());
            clientSocket.getOutputStream().flush();
            
        } catch (IOException e) {
            System.err.println("Error handling request: " + e.getMessage());
        } finally {
            try {
                clientSocket.close();
            } catch (IOException e) {
                // Ignore close errors
            }
        }
    }
    
    private static String getDemoResponse() {
        return """
            <!DOCTYPE html>
            <html>
            <head>
                <title>SocialNet - Plain Java Version</title>
                <style>
                    body { font-family: Arial, sans-serif; margin: 40px; }
                    .container { max-width: 800px; margin: 0 auto; }
                    .warning { background: #fff3cd; border: 1px solid #ffeaa7; padding: 15px; border-radius: 5px; }
                    .info { background: #d1ecf1; border: 1px solid #bee5eb; padding: 15px; border-radius: 5px; }
                    .code { background: #f8f9fa; padding: 10px; border-radius: 3px; font-family: monospace; }
                </style>
            </head>
            <body>
                <div class="container">
                    <h1>🚀 SocialNet - Plain Java Version</h1>
                    
                    <div class="warning">
                        <h3>⚠️ This is a demonstration only!</h3>
                        <p>This shows how the application would look without Spring Boot. 
                        In practice, you would need to implement:</p>
                        <ul>
                            <li>HTTP request parsing</li>
                            <li>Route matching</li>
                            <li>Session management</li>
                            <li>Database connections</li>
                            <li>Template processing</li>
                            <li>Error handling</li>
                        </ul>
                    </div>
                    
                    <div class="info">
                        <h3>📋 What Spring Boot Provides</h3>
                        <p>Spring Boot automatically handles:</p>
                        <ul>
                            <li>Web server (Tomcat/Undertow)</li>
                            <li>Dependency injection</li>
                            <li>Request mapping</li>
                            <li>Parameter binding</li>
                            <li>Template engine integration</li>
                            <li>Database integration</li>
                            <li>Session management</li>
                            <li>Error handling</li>
                        </ul>
                    </div>
                    
                    <h3>🎯 Recommendation</h3>
                    <p>Keep using Spring Boot! It provides:</p>
                    <ul>
                        <li>✅ Faster development</li>
                        <li>✅ Less boilerplate code</li>
                        <li>✅ Production-ready features</li>
                        <li>✅ Better maintainability</li>
                        <li>✅ Extensive documentation</li>
                    </ul>
                    
                    <h3>🔧 To Run the Full Spring Boot Version</h3>
                    <div class="code">
                        # Install Maven first<br>
                        install-maven.bat<br><br>
                        
                        # Then build and run<br>
                        mvn clean compile<br>
                        mvn spring-boot:run<br><br>
                        
                        # Access at<br>
                        http://localhost:8080
                    </div>
                </div>
            </body>
            </html>
            """;
    }
} 