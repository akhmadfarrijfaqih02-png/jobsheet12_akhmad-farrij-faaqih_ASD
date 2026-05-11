public class MainQueue {
    public static void main(String[] args) {
        StudentQueue queue = new StudentQueue();

        // Mendaftarkan mahasiswa [cite: 296, 298]
        queue.enqueue(new Student("101", "Alice", "TI-1A", 3.8));
        queue.enqueue(new Student("102", "Bob", "TI-1A", 3.5));
        queue.enqueue(new Student("103", "Charlie", "TI-1B", 3.2));

        queue.displaySize(); // Menampilkan total antrean [cite: 301]
        queue.peek();        // Menampilkan front & rear [cite: 300]
        
        System.out.println("--- Processing ---");
        queue.dequeue();     // Memanggil mahasiswa [cite: 299]
        queue.displaySize();
        
        queue.clear();       // Mengosongkan antrean 
    }
}