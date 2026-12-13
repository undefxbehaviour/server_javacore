
package com.ecommerce.product;

import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;

public class ProductServer {

    public static void main(String[] args) throws IOException {

        // Create an HTTP server on port 8081
        HttpServer server = HttpServer.create(
            new InetSocketAddress(8081), 0
        );

        server.createContext("/products", exchange -> {
            String response = "Welcome to Product Service!";
                 exchange.getResponseHeaders().set(
                "Content-Type", "text/plain"
            );

            exchange.sendResponseHeaders(
                200, response.getBytes().length
            );

            // Send the response to the client
            OutputStream output = exchange.getResponseBody();
            output.write(response.getBytes());
            output.close();
        });

        // Start the server
        server.start();

        System.out.println(
            "Product Service running at http://localhost:8081"
        );
    }
}
