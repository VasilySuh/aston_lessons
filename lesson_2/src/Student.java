import java.util.List;

final class Student {
    private List bookList;
    private String name;
    private int age;

    public Student(String name, int age, List bookList){
        this.name = name;
        this.age = age;
        this.bookList = bookList;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public List getBookList() {
        return bookList;
    }
}
