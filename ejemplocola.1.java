import java.util.queue;
import java.util.LinkedList;

public class ejemplocolas{
    public static void main(String[] args) {
        queue<String> cola = new LinkedList<>();
        
        fila.offer("cliente1");
        fila.offer("cliente2"); 
        fila.offer("cliente3");

        system.out.println("Primer cliente en la fila: " + fila.peek());
        
        String atendido= fila.poll();
        system.out.println("Cliente atendido: " + atendido);
        system.out.println("siguiente cliente: " + fila.peek());
    }
}