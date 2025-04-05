package fr.tours.univ.etu.principalapplication.Server;

import fr.tours.univ.etu.principalapplication.Settings.SettingsModel;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {

    private ServerSocket serverSocket;
    private Socket clientSocket;

    private BufferedInputStream bufferedInputStream;
    private BufferedOutputStream bufferedOutputStream;

    public Server(SettingsModel settings) {

        try{

            serverSocket = new ServerSocket(settings.getPort());

            System.out.println("Server listening on port .... " + settings.getPort());

            clientSocket = serverSocket.accept();

            System.out.println("Client connected");
            bufferedInputStream = new BufferedInputStream(clientSocket.getInputStream());
            bufferedOutputStream = new BufferedOutputStream(clientSocket.getOutputStream());


        }catch(IOException e){
            System.err.println("Error initiating ServerSocket : " + e.getMessage() + " : " + e.getCause());
        }

    }
}
