public class Main {
    public static void main(String[] args) {
        ArrayQueue<Customer> customerQueue = new ArrayQueue<>();

        customerQueue.enqueue(new Customer(1, "Ana"));
        customerQueue.enqueue(new Customer(2, "Luis"));
        customerQueue.enqueue(new Customer(3, "Maya"));
        customerQueue.enqueue(new Customer(4, "Carlos"));
        customerQueue.enqueue(new Customer(5, "Sofia"));
        customerQueue.enqueue(new Customer(6, "Diego"));

        System.out.println("Antes de invertir:");
        System.out.println(customerQueue);
        int elementosAntes = customerQueue.size();
        System.out.println("Elementos antes = " + elementosAntes);

        System.out.println("\n--- Realizando inversión ---");

        ArrayQueue<Customer> reversedQueue = customerQueue.reverse();

        System.out.println("Después de invertir:");
        System.out.println(reversedQueue);
        int elementosDespues = reversedQueue.size();
        System.out.println("Elementos después = " + elementosDespues);

        System.out.println("\nVerificación:");
        System.out.println("¿Mismo número de elementos? " + (elementosAntes == elementosDespues));
        System.out.println("Elementos antes = " + elementosAntes + ", elementos después = " + elementosDespues);
    }
}