package fr.tours.univ.etu.principalapplication.Controller.Server;

import fr.tours.univ.etu.principalapplication.Controller.ControllerPrincipal;
import fr.tours.univ.etu.principalapplication.View.PrincipalViewUtility.SettingsViewUtil;
import fr.tours.univ.etu.principalapplication.Model.Settings.ModelSettings;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;

/**
 * Class representing a <code><b>Sever</b></code> which will be use to<br>
 * connect to <i>Pointing Application</i>.
 *
 * @author SUPER CODEURS
 * @author Mamadou Djiguissemin COULIBALY
 * @author El hatri Ayoub
 * @author Hachelef Mohamed
 * @author Atouf Yahya
 * @author Guenang Nkinndi Yvan Junior
 *
 * @version 1.0
 * */

public class Server {

    /**
     * ServerSocket.
     * */
    private ServerSocket serverSocket;

    /**
     * Socket representing <i>Client socket</i>.
     * */
    private Socket clientSocket;

    /**
     * Read <i>InputStream</i> from <code>clientSocket.</code>
     * */
    private BufferedReader bufferedReader;

    /**
     * Write into <code>clientSocket</code> <i>OutputStream.</i>
     * */
    private BufferedWriter bufferedWriter;


    /**
     * Comfort constructor.
     * @param settings Parameter representing a SettingsModel: SettingsModel.
     * */
    public Server(ModelSettings settings) {

        try{

            serverSocket = new ServerSocket(settings.getPort());

            System.out.println("Server listening on port .... " + settings.getPort());

            /*Wait for client connexion and accept connexion when a client is connected.*/
            clientSocket = serverSocket.accept();

            System.out.println("Client connected");
            bufferedReader = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            bufferedWriter = new BufferedWriter(new OutputStreamWriter(clientSocket.getOutputStream()));


        }catch(IOException e){
            System.err.println("Error initiating ServerSocket : " + e.getMessage() + " : " + e.getCause());
        }

    }

    /**
     * Method used to send message to client socket in <i>Pointing Application</i>.
     * @param message : String.
     * */
    public void sendMessageToClient(String message) {
        try{
            bufferedWriter.write(message);
            bufferedWriter.newLine();
            bufferedWriter.flush();
        } catch (IOException e) {
            closeConnexion();
        }
    }

    /**
     * Method to receive message from client socket. i.e(Employee Pointing from <i>Pointing Application</i>).<br>
     * This method use a <i>Thread</i> to run this action in parallel with the <i>Principal Application</i>.
     * */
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
                                ArrayList<String> list = SettingsViewUtil.parseEmployeePointing(message);
                                System.out.println("Settings My list : " + list);
                                ControllerPrincipal.fillCheckInOutTableView(list);
                            }
                        }

                    } catch (IOException e) {
                        closeConnexion();
                    }
                }

            }
        }).start();

    }

    /**
     * Method used to check if server is connected with client socket.
     * */
    public boolean isConnected() {
        if (clientSocket != null){
            return clientSocket.isConnected();
        }
        return false;
    }

    /**
     * Close connexion with client.
     * */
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
