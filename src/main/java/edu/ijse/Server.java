package edu.ijse;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class Server {

    private final static List<Socket> clients = new ArrayList<>();

    public static void main (String[] args){

        try {
            ServerSocket serverSocket = new ServerSocket(6000);

            System.out.println("Auction Server is Started");
            System.out.println("Item: Vintage Watch | Starting Price : LKR 5000");

            while (true){
                Socket socket = serverSocket.accept();
                clients.add(socket);
                System.out.println("Client Connected : ");

                new Thread(()->{
                    handleClients(socket);
                }).start();

            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    private static void handleClients(Socket socket){
        try {
            DataInputStream dataInputStream = new DataInputStream(socket.getInputStream());
            String message = dataInputStream.readUTF();
            System.out.println(message);
            brodCast(message);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private static void brodCast(String message){
        for (Socket socket : clients){
            try {
                DataOutputStream dataOutputStream = new DataOutputStream(socket.getOutputStream());
                dataOutputStream.writeUTF(message);
                dataOutputStream.flush();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

}
