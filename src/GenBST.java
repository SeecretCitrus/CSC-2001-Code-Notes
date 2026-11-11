import java.util.Comparator;

public record GenBST<T>(GenNode2<T> root, Comparator<T> comparator) {
    public GenBST<T> insert(T newValue) {
        return new GenBST<>(GenNode2.insert(this.root, newValue, this.comparator), this.comparator);
    }





    static void main() {
        GenBST<Student> tree = new GenBST<>(null, (s1, s2) -> s1.name().compareTo(s2.name()));

        /*
        GenBST<Student> tree = new GenBST<>(
         null, (s1, s2) -> {
             int cmp =
             if (val == 0) {
                 return s1.id() -
             }
        });*/
//        Comparator<Student> byName = (s1, s2) -> s1.name().compareTo(s2.name());
//        Comparator<Student> byId = (s1, s2) -> s1.id() - s2.id();


        tree = tree.insert(new Student(1, "Brian"));
        tree = tree.insert(new Student(2, "John"));
        tree = tree.insert(new Student(3, "A"));

        IO.println(tree);

    }



}
