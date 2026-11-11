import java.util.Comparator;

public record GenNode2<T>(T value, GenNode2<T> left, GenNode2<T> right) {
    /** Insert the given value into the given GenBST. */
    public static <T> GenNode2<T> insert(GenNode2<T> tree, T newValue, Comparator<T> comparator) {
        switch (tree) {
            case null:
                return new GenNode2<>(newValue, null, null);
            case GenNode2(T v, GenNode2<T> l, GenNode2<T> r):
//                int cmp = newValue.compareTo(v);
                int cmp = comparator.compare(newValue, v);

                if (cmp < 0) {
                    return new GenNode2<>(v, insert(l, newValue, comparator), r);
                } else if (cmp > 0) {
                    return new GenNode2<>(v, l, insert(r, newValue, comparator));
                } else {// ignores trying to input duplicates
                    return tree;
                }
        }
    }









    static void main() {
        GenNode2<Student> tree = null;
        Comparator<Student> byName = (s1, s2) -> s1.name().compareTo(s2.name());
        Comparator<Student> byId = (s1, s2) -> s1.id() - s2.id();


        tree = insert(tree, new Student(1, "Brian"), byId);
        tree = insert(tree, new Student(2, "John"), byId);
        tree = insert(tree, new Student(3, "A"), byId);

        IO.println(tree);

    }




}
