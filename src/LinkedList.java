public class LinkedList<T> implements List<T> {

    private Node<T> head;

    public LinkedList(Node<T> head) {
        this.head = head;

    }

    public void addToEnd(T value) {
        this.head = Node.addToEnd(this.head, value);
    }

    public String toString() {
        return "LinkedList[head=" + this.head + "]";
    }

    public static void addThreeThings(List<Integer> lst) {
        lst.addToEnd(10);
        lst.addToEnd(20);
        lst.addToEnd(30);

    }

    static void main() {
        LinkedList<Integer> lst = new LinkedList<>(null);

        lst.addThreeThings(lst);
        lst.addToEnd(40);



    }



}
