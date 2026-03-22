import java.util.List;

public class Student {
    private String name;
    private int age;
    private int course;
    private List<Book> books;

    public Student(String name, int age, int course, List<Book> books) {
        this.name = name;
        this.age = age;
        this.course = course;
        this.books = books;
    }

    public String getName() { return name; }
    public int getAge() { return age; }
    public int getCourse() { return course; }
    public List<Book> getBooks() { return books; }

    @Override
    public String toString() {
        return String.format("Студент: %s, %d лет, курс %s (книг: %d)",
                name, age, course, books.size());
    }
}
