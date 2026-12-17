package com.rays.networking;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.net.UnknownHostException;


//Command: java com.rays.networking.TCPClient

public class TCPClient {
	
	public static void main(String[] args) throws UnknownHostException, IOException {

		Socket client = new Socket("localhost", 1234);

		DataInputStream in = new DataInputStream(client.getInputStream());

		DataOutputStream out = new DataOutputStream(client.getOutputStream());

		out.writeBytes("Hello Server\n");

		String s = in.readLine();

		System.out.println(s);

		client.close();
	}
}
