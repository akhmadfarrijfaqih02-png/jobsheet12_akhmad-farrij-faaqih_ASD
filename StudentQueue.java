public class StudentQueue {
    Node02 front;
    Node02 rear;
    int size;

    public StudentQueue() {
        front = null;
        rear = null;
        size = 0;
    }

    // Cek apakah antrean kosong 
    public boolean isEmpty() {
        return front == null;
    }

    // Menambah mahasiswa ke antrean (Enqueue) [cite: 298]
    public void enqueue(Student std) {
        Node02 newNode = new Node02(std, null);
        if (isEmpty()) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        size++;
    }

    // Memanggil mahasiswa selanjutnya (Dequeue) [cite: 299]
    public void dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty!");
        } else {
            System.out.print("Calling student: ");
            front.data.print();
            front = front.next;
            if (front == null) {
                rear = null;
            }
            size--;
        }
    }

    // Menampilkan mahasiswa paling depan dan paling belakang [cite: 300]
    public void peek() {
        if (!isEmpty()) {
            System.out.print("Front: ");
            front.data.print();
            System.out.print("Rear: ");
            rear.data.print();
        } else {
            System.out.println("Queue is empty!");
        }
    }

    // Menampilkan jumlah mahasiswa dalam antrean [cite: 301]
    public void displaySize() {
        System.out.println("Total students in queue: " + size);
    }

    // Mengosongkan antrean 
    public void clear() {
        front = rear = null;
        size = 0;
        System.out.println("Queue cleared.");
    }
}
