package fr.tours.univ.etu.principalapplication.Server;

import fr.tours.univ.etu.principalapplication.PrincipalUtility.SettingsUtil;
import fr.tours.univ.etu.principalapplication.Settings.SettingsModel;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;

public class Server {

    private ServerSocket serverSocket;
    private Socket clientSocket;

    private BufferedReader bufferedReader;
    private BufferedWriter bufferedWriter;


    public Server(SettingsModel settings) {

        try{

            serverSocket = new ServerSocket(settings.getPort());

            System.out.println("Server listening on port .... " + settings.getPort());

            clientSocket = serverSocket.accept();

            System.out.println("Client connected");
            bufferedReader = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            bufferedWriter = new BufferedWriter(new OutputStreamWriter(clientSocket.getOutputStream()));


        }catch(IOException e){
            System.err.println("Error initiating ServerSocket : " + e.getMessage() + " : " + e.getCause());
        }

    }

    public void sendMessageToClient(String message) {
        try{
            bufferedWriter.write(message);
            bufferedWriter.newLine();
            bufferedWriter.flush();
        } catch (IOException e) {
            closeConnexion();
        }
    }


    public void receiveMessageFromClient() {

        new Thread(new Runnable() {
            @Override
            public void run() {

                if(clientSocket.isConnected()){

                    String message;
                    try{

                        while((message = bufferedReader.readLine()) != null){
                            System.out.println("Server received: " + message);
                            if (message.contains("{") && message.contains("}") && message.contains("=")) {
                                ArrayList<String> list = SettingsUtil.parseEmployeePointing(message);
                                System.out.println("Settings My list : " + list);
                            }
                        }

                    } catch (IOException e) {
                        closeConnexion();
                    }
                }

            }
        }).start();

    }

    public boolean isConnected() {
        return clientSocket.isConnected();
    }

    public void closeConnexion(){
        try{

            bufferedWriter.close();
            bufferedReader.close();
            clientSocket.close();
            serverSocket.close();

        } catch (IOException e) {
            System.err.println("Error while closing connection : " + e.getMessage() + " : " + e.getCause());
        }
    }

}
