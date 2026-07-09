public class Main {
    public static void main(String[] args) {
        Teacher teacher = new Teacher(1, "Александр Сергеевич Пушкин", "ООП");
        teacher.displayInfo();

        Student student1 = new Student(101, "Димаш", 3.8);
        Student student2 = new Student(102, "Санжар", 3.5);
        Student student3 = new Student(103, "Ануар", 3.8);

        student1.displayInfo();
        student2.displayInfo();

        System.out.println("\n=== Сравнение студентов по GPA ===");
        if (student1.getGpa() > student2.getGpa()) {
            System.out.println(student1.getName() + " учится лучше, чем " + student2.getName());
        }

        System.out.println("\n=== Сравнение ссылок объектов ===");
        if (student1 == student3) {
            System.out.println("Один объект");
        } else {
            System.out.println("Разные объекты в Heap (памяти), хотя данные одинаковые!");
        }
    }
}
