import java.io.*;
import java.nio.file.*;
import java.util.*;
public class Example_2 {
    public static void main(String[] args) {
        createJsonFile();

        List<Student> bookList = readStudentsFromFile();

        if (bookList.isEmpty()) {
            System.out.println("Не удалось прочитать файл, используем тестовые данные");
            bookList = createStudents();
        }

//            System.out.println("=== Один стрим ===\n");

        bookList.stream()
                .peek(System.out::println)
                .map(Student::getBooks)
                .flatMap(List::stream)
                .sorted(Comparator.comparingInt(Book::getPages))
                .distinct()
                .filter(book -> book.getYear() > 2000)
                .limit(3)
                .map(Book::getYear)
                .findFirst()
                .ifPresentOrElse(
                        y -> System.out.println("\nГод: " + y),
                        () -> System.out.println("\nНет книг")
                );
    }

    private static void createJsonFile() {
        String json = """
                    {
                        "Students": [
                          {
                            "name": "Иван Иванов",
                            "age": 20,
                            "course": 3,
                            "books": [
                              { "title": "Совершенный код",  "author": "Стив Макконелл", "pages": 1488 ,"year": 2021 },
                              { "title": "Алгоритмы. Построение и анализ", "author": "Томас Кормен", "pages": 1328, "year": 2020 },
                              { "title": "Spring в действии", "author": "Крейг Уоллс", "pages": 624, "year": 2023 },
                              { "title": "Высшая математика", "author": "А. Н. Колмогоров", "pages": 584,"year": 2019 },
                              { "title": "Чистый код", "author": "Роберт Мартин", "pages": 464, "year": 2021 }
                            ]
                          },
                          {
                            "name": "Павел Павлов",
                            "age": 20,
                            "course": 4,
                            "books": [
                              { "title": "Математический анализ", "author": "В. А. Зорич", "pages": 792, "year": 2020 },
                              { "title": "Дифференциальные уравнения", "author": "Л. С. Портнягин", "pages": 400, "year":2018 },
                              { "title": "Теория вероятностей", "author": "А. Н. Ширяев", "pages": 672, "year": 2021 },
                              { "title": "Численные методы", "author": "Н. С. Бахвалов", "pages": 640, "year":2020 },
                              { "title": "Алгоритмы. Построение и анализ", "author": "Томас Кормен", "pages": 1328, "year": 2020 }
                            ]
                          },
                          {
                            "name": "Максим Максимов",
                            "age": 19,
                            "course": 2,
                            "books": [
                              { "title": "Общая физика", "author": "Д. В. Сивухин", "pages":670, "year":2019 },
                              { "title": "Квантовая механика", "author": "Л. Д. Ландау", "pages": 504, "year": 2018 },
                              { "title": "Электродинамика", "author": "И. Е. Тамм", "pages": 504, "year": 2018 },
                              { "title": "Термодинамика", "author": "Р. Фейнман", "pages": 320, "year": 2021 },
                              { "title": "Физика твёрдого тела", "author": "Ч. Киттель", "pages": 720,"year": 2020}
                            ]
                          },
                          {
                            "title": "Кирилл Кириллов",
                            "age": 19,
                            "course": 3,
                            "books": [
                              { "title": "Экономика","author": "К. Р. Макконнелл", "pages": 1152, "year": 2021},
                              { "title": "Микроэкономика", "author": "Н. Г. Мэнкью", "pages": 729,"year": 2020 },
                              { "title": "Финансовый менеджмент", "author": "Ю. Бригхем", "pages": 1024, "year": 2019 },
                              { "title": "Бухгалтерсикй учёт", "author": "Я. В. Соколов", "pages": 768, "year": 2020 },
                              { "title": "Микроэкономика", "author": "Н. Г. Мэнкью", "pages": 896, "year": 2022}
                            ]
                          },
                          {
                            "name": "Петрова Александра",
                            "age": 21,
                            "course": 4,
                            "books": [
                              { "title": "Криптография", "author": "Б. Шнайнер", "pages": 816, "year": 2021},
                              { "title": "Сетевая безопасность", "author": "У. Столлингс", "pages": 850, "year": 2020},
                              {"title": "Защита информации","author": "В. А. Герасименко","pages": 544, "year": 2019},
                              { "title": "Основы ИБ", "author": "А. А. Малюк","pages": 600 ,"year": 2022},
                              { "title": "Этика хакера", "author": "С. Леви", "pages": 336 ,"year": 2018 }
                            ]
                          }
                        ]
                      }
        """;

        try {
            Files.writeString(Paths.get("lesson_2/src/bookList.json"), json);
            System.out.println("JSON файл создан\n");
        } catch (IOException e) {
            System.out.println("Ошибка создания файла: " + e.getMessage());
        }
    }

    private static List<Student> readStudentsFromFile() {
        List<Student> students = new ArrayList<>();

        try {
            String content = Files.readString(Paths.get("lesson_2/src/bookList.json"));


            String[] parts = content.split("\"name\":\"");
            for (int i = 1; i < parts.length; i++) {
                String part = parts[i];

                String name = part.split("\"")[0];
                int age = Integer.parseInt(part.split("\"age\":")[1].split(",")[0]);
                int course = Integer.parseInt(part.split("\"course\":\"")[1].split("\"")[0]);

                List<Book> books = new ArrayList<>();
                String booksPart = part.split("\"books\":\\[")[1].split("]")[0];

                String[] bookEntries = booksPart.split("},\\{");
                for (String bookEntry : bookEntries) {
                    bookEntry = bookEntry.replace("{", "").replace("}", "");
                    String title = bookEntry.split("\"title\":\"")[1].split("\"")[0];
                    String author = bookEntry.split("\"author\":\"")[1].split("\"")[0];
                    int pages = Integer.parseInt(bookEntry.split("\"pages\":")[1].split(",")[0]);
                    int year = Integer.parseInt(bookEntry.split("\"year\":")[1]);

                    books.add(new Book(title, author, pages, year));
                }

                students.add(new Student(name, age, course, books));
            }

            System.out.println("Прочитано студентов: " + students.size());

        } catch (Exception e) {
            System.out.println("Ошибка чтения: " + e.getMessage());
            return new ArrayList<>();
        }

        return students;
    }

    private static List<Student> createStudents() {
        List<Student> students = new ArrayList<>();
        students.add(new Student("Тест", 20, 3,
                Arrays.asList(new Book("Test", "Author", 100, 2005))));
        students.add(new Student("Иванов Иван", 20, 3, Arrays.asList(new Book("Азбука", "Народная", 33, 2001))));
        return students;
    }

}