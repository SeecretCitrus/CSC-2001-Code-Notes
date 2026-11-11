public record Student(int id, String name) implements Comparable<Student> {//makes it so you can only compare to Student
    public int compareTo(Student other) {
        return this.name.compareTo(other.name);
    }




}
