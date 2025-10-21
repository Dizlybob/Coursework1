public class Main {
    public static void main(String[] args) {
        System.out.println("11 вызов метода addEmployee()");
        EmployeeBook employeeBook = new EmployeeBook();
        System.out.println(employeeBook.addEmployee(new Employee("Павел", "Ропанов", "Александрович", 1, 80000)));
        System.out.println(employeeBook.addEmployee(new Employee("Александра", "Малышева", "Анатольевна", 2, 70000)));
        System.out.println(employeeBook.addEmployee(new Employee("Наталья", "Ермекова", "Генадьевна", 3, 150000)));
        System.out.println(employeeBook.addEmployee(new Employee("Евгений", "Каприлов", "Кириллович", 4, 300000)));
        System.out.println(employeeBook.addEmployee(new Employee("Анастасия", "Каприлова", "Кирилловича", 5, 210000)));
        System.out.println(employeeBook.addEmployee(new Employee("Владимир", "Сиднев", "Иванович", 1, 180000)));
        System.out.println(employeeBook.addEmployee(new Employee("Николай", "Прорешкин", "Александрович", 2, 100000)));
        System.out.println(employeeBook.addEmployee(new Employee("Лев", "Мирнов", "Богданович", 3, 130000)));
        System.out.println(employeeBook.addEmployee(new Employee("Дмитрий", "Архипов", "Константинович", 4, 420000)));
        System.out.println(employeeBook.addEmployee(new Employee("Ольга", "Ермекова", "Генадьевна", 5, 95000)));
        System.out.println(employeeBook.addEmployee(new Employee("Ольга", "Ермекова", "Генадьевна", 5, 95000)));
        System.out.println(" ");

        employeeBook.listAllEmployees();

        System.out.println(" ");

        System.out.println("Средняя ЗП сотрудников: " + employeeBook.averageSalary());

        System.out.println(" ");

        //схемы счета: "PROPORTIONAL" и "PROGRESSIVE"
        System.out.println(employeeBook.calculateTax(5, "PROGRESSIVE"));

        employeeBook.increaseDepartmentSalary(5, 20);

        System.out.println(" ");

        employeeBook.listAllEmployees();

        System.out.println(" ");

        employeeBook.findOneHigherSalary(2,90000);

        System.out.println(" ");

        employeeBook.findLowerSalary(150000,5);

        System.out.println(" ");

        System.out.println(employeeBook.equalsSalaryAmongEmployees(5));

        System.out.println(" ");

        employeeBook.findIdEmployee(9);
    }
}