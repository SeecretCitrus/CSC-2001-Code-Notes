public record IntNode(int value, IntNode left, IntNode right) {
    /** Insert the given value into the given IntBST. */
    public static IntNode insert(IntNode tree, int newValue) {
        switch (tree) {
            case null:
                return new IntNode(newValue, null, null);
            case IntNode(int v, IntNode l, IntNode r):
                if (newValue < v) {
                    return new IntNode(v, insert(l, newValue), r);
                } else if (newValue > v) {
                    return new IntNode(v, l, insert(r, newValue));
                } else {// ignores trying to input duplicates
                    return tree;
                }
        }
    }









    static void main() {
        IntNode tree = null;
        tree = insert(tree, 10);
        tree = insert(tree, 20);
        tree = insert(tree, 0);
        tree = insert(tree, 100);
        tree = insert(tree, 7);

//        System.out.println(tree);

        IO.println("a".compareTo("b"));
        IO.println("b".compareTo("a"));
        IO.println("a".compareTo("a"));

    }




}
