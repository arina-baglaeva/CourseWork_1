import java.nio.file.SecureDirectoryStream;

public class EmployeeBook {
    private Employee[] storage = new Employee[10];

    public void ListOfAllEmployees() {

        for (Employee i : this.storage) {
            if (i != null) {
                System.out.println(i);
            }
        }
    }

    public double AverageSalaryValue() {
        double sum = 0;
        int count = 0;
        for (Employee i : this.storage) {
            if (i != null) {
                sum += i.getSalary();
                count++;
            }
        }
        return count > 0 ? sum / count : 0;
    }

    public double TaxValueOutput(String scheme, int salary) {
        switch (scheme) {
            case "PROPORTIONAL":
                return salary * 0.13;
            case "PROGRESSIVE":
                if (salary <= 150)
                    return salary * 0.13;
                else if (salary <= 350)
                    return salary * 0.17;
                else {
                    return salary * 0.21;
                }
            default:
                return 0;
        }
    }

    public void ChangeSalary(int otdel, int percent) {
        double count = 0;
        for (Employee i : this.storage) {
            if (i != null && i.getOtdel() == otdel) {
                count = i.getSalary() * (1 + percent / 100.0);
                i.setSalary((int) count);
            }
            continue;
        }
    }

    public void PrintBigSalary(int otdel, int money) {
        for (int i = 0; i < 10; i++) {
            if (storage[i] != null) {
                if (storage[i].getSalary() > money && storage[i].getOtdel() == otdel) {
                    storage[i].printShortInfo();
                    System.out.println(" Порядковый номер в списке: " + (i + 1));
                    break;
                }
            }
        }
    }

    public void PrintLessSalary(int wage, int employeeNumber) {
        int i = 0;
        while (employeeNumber > 0 && i < 10) {
            if (storage[i] != null && storage[i].getSalary() < wage) {
                storage[i].printShortInfo();
                employeeNumber--;
            }
            i++;
        }
    }

    public boolean ExistWorker(Employee worker) {
        for (int i = 0; i < 10; i++) {
            if (storage[i] != null && storage[i].equals(worker)) {
                return true;
            }
        }
        return false;
    }

    public boolean FillEmployeeBook(Employee obj) {
        for (int i = 0; i < 10; i++) {
            if (storage[i] == null) {
                storage[i] = obj;
                return true;
            }
        }
        return false;
    }

    public Employee FindOnId(int id) {
        for (int i = 0; i < 10; i++) {

            if (storage[i] != null && storage[i].getId() == id)
                return storage[i];
        }
        return null;
    }

}

