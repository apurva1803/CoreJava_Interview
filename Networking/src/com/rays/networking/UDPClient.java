package com.rays.networking;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class UDPClient {

	public static void main(String[] args) throws IOException {

		DatagramSocket socket = new DatagramSocket();

		byte[] b = "Hello from UDP client".getBytes();

		InetAddress address = InetAddress.getByName("127.0.0.1");

		DatagramPacket packet = new DatagramPacket(b, b.length, address, 1212);

		socket.send(packet);

		b = new byte[256];

		packet = new DatagramPacket(b, b.length);

		socket.receive(packet);

		String receive = new String(packet.getData(), 0, packet.getLength());

		System.out.println("Receive: " + receive);
	}
}
