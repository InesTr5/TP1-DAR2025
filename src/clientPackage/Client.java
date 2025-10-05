package clientPackage;

import java.io.IOException;
import java.net.Socket;
import java.net.UnknownHostException;

public class Client {
    public static void main(String[] args) {
        try {
            // La première étape :
            System.out.println("Je suis un client pas encore connecté...");

            // Connexion au serveur local (localhost) sur le port 1234
            Socket socket = new Socket("localhost", 1234);

            System.out.println("Je suis un client connecté au serveur !");

            // La dernière étape :
            socket.close();
            System.out.println("Connexion fermée côté client.");

        } catch (UnknownHostException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
