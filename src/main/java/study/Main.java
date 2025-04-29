package study;

import java.io.IOException;

import study.core.Server;

public class Main {
    public static void main(String[] args) throws IOException {
        Server server = new Server();
        server.start();
    }
}