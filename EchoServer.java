import java.net.*;
import java.util.Scanner;

/*
Code modified by: Andre Tolentino / N01633111
*/

public class EchoServer {
    public static void main (String[] args) throws Exception {
    // Step A: Create a socket to listen on port 5000
    DatagramSocket socket = new DatagramSocket( 5000 );
    
    byte[] buffer = new byte[ 1024 ];

    System.out.println( "Server is listening on port 5000..." );

    while (true) {

        // Task 2:
        // DatagramPacket packet = new DatagramPacket(buffer, buffer.length);

        // // Ensures the packet receives data/text from ncat
        // socket.receive(packet);

        // String received = new String(packet.getData(), 0, packet.getLength());
        // System.out.println( "My favorite manhwa is Omniscient Reader's Viewpoint: " + received);

        // // Send packet back to ncat
        // socket.send(packet);

        DatagramPacket packet = new DatagramPacket(buffer, buffer.length);

        socket.receive(packet);

        String received = new String(packet.getData(), 0, packet.getLength());

        /*
            Receives JSON string from API via URL stream
            & Fetches incoming data
            Then closes to ensure no more additional data is received to continue
        */
        Scanner s = new Scanner(new URL("http://api.quotable.io/random?tags=technology").openStream());
        String webData = s.useDelimiter("\\A").next(); 

        s.close();
v
        // Stores bytes of JSON string into an array of bytes
        byte[] quote = webData.getBytes();
        // Creates quotePacket with info from the packet
        DatagramPacket quotePacket = new DatagramPacket(
            quote,
            quote.length,
            packet.getAddress(),
            packet.getPort()
        );

        socket.send(quotePacket);
}
}
}