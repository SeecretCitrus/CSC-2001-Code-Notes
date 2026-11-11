public record GenNode<T>(T value, GenNode<T> left, GenNode<T> right) {
    /** Insert the given value into the given GenBST. */
    public static <T extends Comparable<T>> GenNode<T> insert(GenNode<T> tree, T newValue) {
        switch (tree) {
            case null:
                return new GenNode<>(newValue, null, null);
            case GenNode(T v, GenNode<T> l, GenNode<T> r):
                int cmp = newValue.compareTo(v);

                if (cmp < 0) {
                    return new GenNode<>(v, insert(l, newValue), r);
                } else if (cmp > 0) {
                    return new GenNode<>(v, l, insert(r, newValue));
                } else {// ignores trying to input duplicates
                    return tree;
                }
        }
    }









    static void main() {
        GenNode<Student> tree = null;

        tree = insert(tree, new Student(1, "Brian"));
        tree = insert(tree, new Student(2, "John"));
        tree = insert(tree, new Student(3, "A"));

        IO.println(tree);

    }




}
