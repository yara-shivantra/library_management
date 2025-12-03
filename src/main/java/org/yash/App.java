package org.yash;

import org.jboss.resteasy.plugins.server.undertow.UndertowJaxrsServer;
import io.undertow.Undertow;

public class App {

    public static void main(String[] args) {
        UndertowJaxrsServer server = new UndertowJaxrsServer();
        
        server.start(
                Undertow.builder()
                        .addHttpListener(8087, "localhost")
        );
        
        server.deploy(RestApplication.class);

        System.out.println("📚 Books    → http://localhost:8087/api/api/books");
        System.out.println("👤 Authors  → http://localhost:8087/api/api/authors\n");
    }
}
