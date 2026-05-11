public class SLLMain {
    public static void main(String[] args) {
        SingleLinkedList sll = new SingleLinkedList();

        Student01 std1 = new Student01("001", "Student 1", "TI-1I", 3.89);
        Student01 std2 = new Student01("002", "Student 2", "TI-1I", 3.45);
        Student01 std3 = new Student01("003", "Student 3", "TI-1I", 3.20);
        Student01 std4 = new Student01("004", "Student 4", "TI-1I", 3.00);

        sll.print();                        // ➜ LinkedList is empty!!
        sll.addFirst(std4);
        sll.print();                        // ➜ 004
        sll.addLast(std1);
        sll.print();                        // ➜ 004 → 001
        sll.insertAfter(std3, "Student 4"); // ➜ 004 → 003 → 001
        sll.insertAt(2, std2);              // ➜ 004 → 003 → 002 → 001
        sll.print();
    }
}