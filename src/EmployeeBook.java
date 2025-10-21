public class EmployeeBook {
    private static final Employee[] employees = new Employee[10];

    public boolean addEmployee(Employee newEmployee) {
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] == null) {
                employees[i] = newEmployee;
                return true;
            }
        }
        return false;
    }

    public void listAllEmployees() {
        for (Employee employee : employees) {
            if (employee != null) {
                System.out.println(employee.toString());
            }
        }
    }

    public int averageSalary() {
        int allSalary = 0;
        int amountEmployees = 0;
        for (int i = 0; i < employees.length; i++) {
            amountEmployees++;
            if (employees[i] == null) {
                break;
            } else {
                allSalary = allSalary + employees[i].getSalary();
            }
        }
        return allSalary / amountEmployees;
    }

    public int calculateTax(int employee, String taxFormula) {
        int tax = 0;
        switch (taxFormula) {
            case "PROPORTIONAL":
                tax = (employees[employee].getSalary() * 13) / 100;
                break;
            case "PROGRESSIVE":
                if (employees[employee].getSalary() < 150000) {
                    tax = (employees[employee].getSalary() * 13) / 100;
                    break;
                } else if (employees[employee].getSalary() < 350000) {
                    tax = (employees[employee].getSalary() * 17) / 100;
                    break;
                } else {
                    tax = (employees[employee].getSalary() * 21) / 100;
                    break;
                }
            default:
                break;
        }
        return tax;
    }

    public void increaseDepartmentSalary(int idDepartment, int increasePercent) {
        for (Employee employee : employees) {
            if (employee.getDepartment() == idDepartment) {
                int employeeSalary = employee.getSalary() + ((employee.getSalary()*increasePercent)/100);
                employee.setSalary(employeeSalary);
            }
        }
    }

    public void findOneHigherSalary(int idDepartment, int salary) {
        for (Employee employee : employees) {
            if (employee.getDepartment() == idDepartment && employee.getSalary() > salary) {
                System.out.print("ID:" + employee.getId() + " ");
                employee.printShortInfo();
                break;
            }
        }
    }

    public void findLowerSalary(int wage, int employeeNumber) {
        int countEmployees = 0;
        int i = 0;
        while (countEmployees < employeeNumber) {
            if (employees[i].getSalary() < wage) {
                System.out.println(employees[i].toString());
                countEmployees++;
            }
            i++;
            if (i == employees.length) {
                break;
            }
        }
    }

    public boolean equalsSalaryAmongEmployees(int employee) {
        for (Employee employee1 : employees) {
            boolean equalsSalary = employees[employee].equals(employee1);
            if (equalsSalary) {
                return true;
            }
        }
        return false;
    }

    public void findIdEmployee(int id) {
        for (Employee employee : employees) {
            if (id == employee.getId()) {
                employee.printShortInfo();
                break;
            }
        }
    }
}


