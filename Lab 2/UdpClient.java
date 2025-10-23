import java.net.*;
import java.io.*;

/*
Name: Nikhil Madeti
Group: SCSI
IP Address: 10.96.188.77 (Lab Comp)
*/

public class UdpClient {
    private static final String SERVER_HOST = "10.96.189.98"; // Lab server IP
    private static final int SERVER_PORT = 17; // Standard RFC 865 port
    
    public static void main(String[] argv) {
        System.out.println("UDP Client starting...");
        
        //Open UDP socket
        DatagramSocket socket;
        try {
            socket = new DatagramSocket();
            System.out.println("Client socket created. Local address: " + 
                             InetAddress.getLocalHost().getHostAddress());
        } catch (SocketException | UnknownHostException e) {
            System.err.println("Error creating socket: " + e.getMessage());
            return;
        }
        
        try {
            String clientInfo = "Nikhil Madeti, SCSI, " + 
                              InetAddress.getLocalHost().getHostAddress();
            
            //Send UDP request to server
            byte[] requestData = clientInfo.getBytes();
            InetAddress serverAddress = InetAddress.getByName(SERVER_HOST);
            
            DatagramPacket request = new DatagramPacket(
                requestData, 
                requestData.length, 
                serverAddress, 
                SERVER_PORT
            );
            
            System.out.println("Sending request to " + SERVER_HOST + ":" + SERVER_PORT);
            System.out.println("Request data: " + clientInfo);
            socket.send(request);
            
            //Receive UDP reply from server
            byte[] buffer = new byte[1024];
            DatagramPacket reply = new DatagramPacket(buffer, buffer.length);
            socket.receive(reply);
            
            String quote = new String(reply.getData(), 0, reply.getLength());
            System.out.println("\n=== Quote of the Day ===");
            System.out.println(quote);
            System.out.println("========================");
            
        } catch (IOException e) {
            System.err.println("Error communicating with server: " + e.getMessage());
        } finally {
            socket.close();
        }
    }
}