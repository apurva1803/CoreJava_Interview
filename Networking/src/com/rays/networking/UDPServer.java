package com.rays.networking;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;

public class UDPServer {
	
	public static void main(String[] args) throws IOException {

		
		DatagramSocket socket = new DatagramSocket(1212);

		byte[] b = new byte[256];

		DatagramPacket packet = new DatagramPacket(b, b.length);

		socket.receive(packet);

		String receive = new String(packet.getData(), packet.getLength());

		System.out.println("Receive = " + receive);

		String response = "Hello from UDP Server";

		b = response.getBytes();

		packet = new DatagramPacket(b, b.length, packet.getAddress(), packet.getPort());

		socket.send(packet);

		socket.close();

	}
}
