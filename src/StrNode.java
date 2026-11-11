public record StrNode(String value, StrNode left, StrNode right) {
    /** Insert the given value into the given StrBST. */
    public static StrNode insert(StrNode tree, String newValue) {
        switch (tree) {
            case null:
                return new StrNode(newValue, null, null);
            case StrNode(String v, StrNode l, StrNode r):
                int cmp = newValue.compareTo(v);

                if (cmp < 0) {
                    return new StrNode(v, insert(l, newValue), r);
                } else if (cmp > 0) {
                    return new StrNode(v, l, insert(r, newValue));
                } else {// ignores trying to input duplicates
                    return tree;
                }
        }
    }









    static void main() {
        StrNode tree = null;
        tree = insert(tree, "A");
        tree = insert(tree, "F");
        tree = insert(tree, "BRUH");
        tree = insert(tree, "100");
        tree = insert(tree, "23");

//        System.out.println(tree);

        IO.println("a".compareTo("b"));
        IO.println("b".compareTo("a"));
        IO.println("a".compareTo("a"));

    }




}
