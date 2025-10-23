import java.net.*;
import java.io.*;
import java.util.Random;

public class UdpServer {
    private static final int PORT = 1717; // Using 1717 instead of 17 (needs admin rights)
    private static final String[] quotes = {
        
    };
    
    public static void main(String[] argv) {
        System.out.println("RFC 865 UDP Server starting on port " + PORT);
        
        // 1. Open UDP socket at well-known port
        DatagramSocket socket;
        try {
            socket = new DatagramSocket(PORT);
            System.out.println("Server is listening on port " + PORT);
        } catch (SocketException e) {
            System.err.println("Error creating socket: " + e.getMessage());
            return;
        }
        
        Random random = new Random();
        
        while (true) {
            try {
                // 2. Listen for UDP request from client
                byte[] buffer = new byte[1024];
                DatagramPacket request = new DatagramPacket(buffer, buffer.length);
                socket.receive(request);
                
                // Extract client information
                String clientMessage = new String(request.getData(), 0, request.getLength());
                System.out.println("Received request from " + request.getAddress() + 
                                 ":" + request.getPort() + " - " + clientMessage);
                
                // 3. Send UDP reply to client
                String quote = quotes[random.nextInt(quotes.length)];
                byte[] replyData = quote.getBytes();
                
                DatagramPacket reply = new DatagramPacket(
                    replyData, 
                    replyData.length, 
                    request.getAddress(), 
                    request.getPort()
                );
                
                socket.send(reply);
                System.out.println("Sent quote: " + quote);
                
            } catch (IOException e) {
                System.err.println("Error handling request: " + e.getMessage());
            }
        }
    }
}
