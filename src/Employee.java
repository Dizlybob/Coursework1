public class Employee {
    private String name;
    private String surname;
    private String middleName;
    private int department;
    private int salary;
    private static int idCounter = 0;
    private final int id;

    public Employee(String name, String surname, String middleName, int department, int salary) {
        this.name = name;
        this.surname = surname;
        this.middleName = middleName;
        this.department = department;
        this.salary = salary;
        id = ++idCounter;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public String getMiddleName() {
        return middleName;
    }

    public int getDepartment() {
        return department;
    }

    public int getSalary() {
        return salary;
    }

    public int getId() {
        return id;
    }

    public void setDepartment(int department) {
        this.department = department;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || this.getClass() != other.getClass()) {
            return false;
        }
        return this.salary == ((Employee) other).salary;
    }

    @Override
    public String toString() {
        return "ID:" + id + " Ф.И.О Сотрудника: " + surname + " " + name + " " + middleName + "; Отдел: " + department + "; Зарплата: " + salary + "р.";
    }

    public void printShortInfo() {
        System.out.println("Сотрудник " + name + " - " + salary + "р.");
    }
}
