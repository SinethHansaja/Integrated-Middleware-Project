package com.example.wms_mock;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

@SpringBootApplication
public class WmsMockApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(WmsMockApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		int port = 9090;
		try (ServerSocket serverSocket = new ServerSocket(port)) {
			System.out.println("WMS TCP mock listening on " + port);
			while (true) {
				Socket client = serverSocket.accept();
				handle(client);
			}
		}
	}

	private void handle(Socket client) {
		new Thread(() -> {
			try (Socket socket = client;
				 BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
				 PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {
				String line = in.readLine();
				if (line != null && !line.isBlank()) {
					out.println(line + ":READY");
				}
			} catch (IOException ignored) { }
		}).start();
	}
}


