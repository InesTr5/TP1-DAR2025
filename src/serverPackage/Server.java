package serverPackage;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    public static void main(String[] args) {
        try {
            // La première étape :
            ServerSocket serverSocket = new ServerSocket(1234); // port 1234
            System.out.println("Je suis un serveur en attente de la connexion d'un client...");

            // La deuxième étape :
            Socket socket = serverSocket.accept(); // attente connexion client
            System.out.println("Un client est connecté !");

            // La dernière étape : Fermer le socket
            socket.close();
            serverSocket.close();
            System.out.println("Connexion fermée, serveur arrêté.");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
