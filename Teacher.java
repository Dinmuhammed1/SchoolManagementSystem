public class Teacher {
    private int id;
    private String name;
    private String subject;

    public Teacher(int id, String name, String subject) {
        this.id = id;
        this.name = name;
        this.subject = subject;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getSubject() { return subject; }

    public void displayInfo() {
        System.out.println("Учитель [ID: " + id + ", Имя: " + name + ", Предмет: " + subject + "]");
    }
}
