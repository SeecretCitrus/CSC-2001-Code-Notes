// a LinkedQueue is:
// - LinkedQueue(IntList front, IntList end)
public record LinkedQueue(Node front, Node end) {
    // add the given value to the end of the queue
    public LinkedQueue enqueue(int value) {
//        switch (this.front) {//same as if statements shown below
//            case null -> new LinkedQueue(new Node(value,null), null);
//            case Node f -> new LinkedQueue(f, new Node(value, this.end));
//        }
        if (this.front == null) {//checks if front is null, and if it is, the end is also null.
            return new LinkedQueue(new Node(value, null), null);
        } else {
            return new LinkedQueue(this.front, new Node(value, this.end));
        }

    }

    public static LinkedQueue empty() {
        return new LinkedQueue(null, null);
    }


    static void main () {
        LinkedQueue queue = new LinkedQueue(null, null);
        System.out.println(queue.enqueue(10));
        System.out.println(queue.enqueue(10).enqueue(20).enqueue(30));

        IO.println(queue);

    }





}
