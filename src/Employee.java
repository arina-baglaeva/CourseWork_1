public class Employee {
    private String name;
    private String surname;
    private String lastName;
    private int otdel;
    private int salary;
    private static int count = 1;
    private int id;

    public Employee(String name, String surname, String lastName, int otdel, int salary) {
        this.name = name;
        this.surname = surname;
        this.lastName = lastName;
        this.otdel = otdel;
        this.salary = salary;
        this.id = count++;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public int getSalary() {
        return salary;
    }

    public int getId() {
        return id;
    }

    public String getLastName() {
        return lastName;
    }

    public int getOtdel() {
        return otdel;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public void setOtdel(int otdel) {
        this.otdel = otdel;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this.getClass() != obj.getClass())
            return false;
        Employee other = (Employee) obj;
        return salary == other.salary;
    }

    public void printShortInfo() {
        System.out.println(" ФИО сотрудника: " + name + surname + lastName + ", зарплата: " + salary);
    }

    @Override
    public String toString() {
        return " Имя: " + name + ", Фамилия: " + surname + ", Отчество: " + lastName + ", Отдел: " + otdel + ", Зарплата сотрудника: " + salary + ", ID: " + id;
    }

}

