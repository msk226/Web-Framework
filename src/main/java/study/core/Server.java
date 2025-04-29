package study.core;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Server {

	private static final int PORT = 8080;
	private static final Logger log = LoggerFactory.getLogger(Server.class);

	public void start() throws IOException {

		ServerSocket serverSocket = new ServerSocket(PORT);
		log.info("Server is started.");

		Socket accepted = serverSocket.accept();
		BufferedReader reader = new BufferedReader(new InputStreamReader(accepted.getInputStream()));
		PrintWriter writer = new PrintWriter(accepted.getOutputStream(), true);

		parseRequestLine(reader);
		parseRequestHeader(reader);

		// HTTP 응답 보내기
		writer.println("HTTP/1.1 200 OK");
		writer.println("Content-Type: text/plain");
		writer.println();
		writer.println("Hello, World!");

		// 소켓 닫기
		writer.close();
		reader.close();
		accepted.close();


	}

	private void parseRequestLine(BufferedReader reader) throws IOException {
		String requestLine = reader.readLine();
		log.info("Request Line : " + requestLine);
	}

	private void parseRequestHeader(BufferedReader reader) throws IOException {
		String line;
		while (!(line = reader.readLine()).isEmpty()) {
			log.info("Request Header : " + line);
		}
	}

}
