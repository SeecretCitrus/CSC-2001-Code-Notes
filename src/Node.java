public record Node<T>(T first, Node<T> rest) {//parameter only works with non-primitive types.
    // Make wrapper or use wrapper (e.g. Integer,
    public static <T> int length(Node<T> lst) {
        return switch (lst) {
            case null -> 0;
            case Node(T f, Node<T> r) -> 1 + length(r);
        };
    }

    public static <T> Node<T> addToEnd(Node<T> lst, T value) {
        return switch (lst) {
            case null -> new Node<T>(value, null);
            case Node(T f, Node<T> r) -> new Node<T>(f, addToEnd(r, value));
        };
    }

    public static int sum(Node<Integer> lst ) {
        return switch (lst) {
            case null -> 0;
            case Node(Integer f, Node<Integer> r) -> f + sum(r);
        };
    }

    public static int sumV2(Node<Integer> lst) {
        return sumAcc(lst, 0);
    }

    public static int sumAcc(Node<Integer> cur, int result) {
        return switch (cur) {
            case null -> result;
            case Node(Integer f, Node<Integer> r) -> sumAcc(r, result+f);
        };
    }

    public int sumLoop(Node<Integer> lst) {//same as sumAcc (kinda ish not really)
        int result = 0;

        for(Node<Integer> cur = lst; cur != null; cur = cur.rest) {
            result =+ cur.first;
        }
        return result;
    }

    public static <T> Node<T> reverse(Node<T> lst) {
        return reverseAcc(lst, null);
    }

    public static <T> Node<T> reverseAcc(Node<T> cur, Node<T> result) {
        return switch (cur) {
            case null -> result;
            case Node(T f, Node<T> r) -> reverseAcc(r, new Node<>(f, result));
        };
    }

    public static <T> Node<T> reverseLoop(Node<T> lst) {
        Node<T> result = null;

        for(Node<T> cur = lst; cur != null; cur = cur.rest) {
            result = new Node<>(cur.first, result);
        }
        return result;
    }


    static void main() {
        Node<String> strs = new Node<String>("4", new Node<String>("world", null));

        Node<Integer> nums = new Node<Integer>(4, null);//autoboxing
        Integer firstInteger = nums.first;
        int firstInt = nums.first;//autoUNboxing





    }

}
