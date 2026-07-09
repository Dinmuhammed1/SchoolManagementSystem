public class Student {
    private int id;
    private String name;
    private double gpa;

    public Student(int id, String name, double gpa) {
        this.id = id;
        this.name = name;
        this.gpa = gpa;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getGpa() { return gpa; }

    public void setGpa(double gpa) { 
        if (gpa >= 0.0 && gpa <= 4.0) this.gpa = gpa; 
    }

    public void displayInfo() {
        System.out.println("Студент [ID: " + id + ", Имя: " + name + ", GPA: " + gpa + "]");
    }
}
