
    //an IntTree is either:
    // - null, or
    // - TreeNode<T>(T, Tree<T>, Tree<T>)

public record TreeNode<T>(T value, TreeNode<T> left, TreeNode<T> right) {

    /** return true if tree contains target, false otherwise */
    public static <T> boolean contains(TreeNode<T> tree, T target) {
        return switch (tree) {
            case null -> false;
            case TreeNode(T v, TreeNode<T> l, TreeNode<T> r) ->
                 v.equals(target) || contains(l, target) || contains(r, target);

        };
    }

    //return the sum of the values int the tree
    public static int sum(TreeNode<Integer> tree) {//ONLY works on tree nodes of integers
        return switch (tree) {
            case null -> 0;
            case TreeNode(Integer v, TreeNode<Integer> l, TreeNode<Integer> r) -> v + sum(l) + sum(r);
        };
    }

    public static <T> Node<T> preorder(TreeNode<T> tree) {
        return null;
    }





    static void main () {
        TreeNode<Integer> exampleTree = new TreeNode<>(//can let java figure out what type the data is itself
                4,
                new TreeNode<>(
                        -12,
                        new TreeNode<>(19, null, null),
                        new TreeNode<>(
                                2,
                                new TreeNode<>(21, null, null),
                                null
                        )
                ),
                new TreeNode<>(
                        2,
                        null,
                        new TreeNode<>(-9,null, null)
                )
        );




        IO.println(exampleTree);
        IO.println(sum(exampleTree));


    }


}
