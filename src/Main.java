
public class Main {
    public static void main(String[] args) {
        EmployeeBook book = new EmployeeBook();
        Employee worker1 = new Employee("Иван", "Иванов", "Иванович", 1, 200);
        boolean result = book.FillEmployeeBook(worker1);
        System.out.println("Сотрудник 1 добавлен: " + result);

        Employee worker2 = new Employee("Петр", "Петров", "Петрович", 2, 150);
        result = book.FillEmployeeBook(worker2);
        System.out.println("Сотрудник 2 добавлен: " + result);

        Employee worker3 = new Employee("Мария", "Сидорова", "Алексеевна", 3, 300);
        result = book.FillEmployeeBook(worker3);
        System.out.println("Сотрудник 3 добавлен: " + result);

        Employee worker4 = new Employee("Анна", "Смирнова", "Владимировна", 4, 250);
        result = book.FillEmployeeBook(worker4);
        System.out.println("Сотрудник 4 добавлен: " + result);

        Employee worker5 = new Employee("Сергей", "Кузнецов", "Дмитриевич", 5, 180);
        result = book.FillEmployeeBook(worker5);
        System.out.println("Сотрудник 5 добавлен: " + result);

        Employee worker6 = new Employee("Ольга", "Попова", "Сергеевна", 1, 400);
        result = book.FillEmployeeBook(worker6);
        System.out.println("Сотрудник 6 добавлен: " + result);

        Employee worker7 = new Employee("Дмитрий", "Васильев", "Игоревич", 2, 220);
        result = book.FillEmployeeBook(worker7);
        System.out.println("Сотрудник 7 добавлен: " + result);

        Employee worker8 = new Employee("Елена", "Новикова", "Павловна", 3, 280);
        result = book.FillEmployeeBook(worker8);
        System.out.println("Сотрудник 8 добавлен: " + result);

        Employee worker9 = new Employee("Алексей", "Морозов", "Андреевич", 4, 320);
        result = book.FillEmployeeBook(worker9);
        System.out.println("Сотрудник 9 добавлен: " + result);

        Employee worker10 = new Employee("Наталья", "Волкова", "Викторовна", 5, 190);
        result = book.FillEmployeeBook(worker10);
        System.out.println("Сотрудник 10 добавлен: " + result);

        Employee worker11 = new Employee("Андрей", "Лебедев", "Николаевич", 1, 270);
        result = book.FillEmployeeBook(worker11);
        System.out.println("Сотрудник 11 добавлен: " + result);

        book.ListOfAllEmployees();
        System.out.println("Средняя зарплата: " + book.AverageSalaryValue());
        System.out.println("Налог PROPORTIONAL 100: " + book.TaxValueOutput("PROPORTIONAL", 100));
        System.out.println("Налог PROPORTIONAL 200: " + book.TaxValueOutput("PROPORTIONAL", 200));
        System.out.println("Налог PROPORTIONAL 400: " + book.TaxValueOutput("PROPORTIONAL", 400));

        System.out.println("Налог PROGRESSIVE 100: " + book.TaxValueOutput("PROGRESSIVE", 100));
        System.out.println("Налог PROGRESSIVE 151: " + book.TaxValueOutput("PROGRESSIVE", 151));
        System.out.println("Налог PROGRESSIVE 351: " + book.TaxValueOutput("PROGRESSIVE", 351));

        book.ChangeSalary(1, 10);
        book.ChangeSalary(3, 25);
        book.ChangeSalary(5, 50);
        book.ChangeSalary(6, 5);
        book.ChangeSalary(2, 0);

        book.PrintBigSalary(1, 250);
        book.PrintBigSalary(2, 200);
        book.PrintBigSalary(5, 500);

        book.PrintLessSalary(250, 3);
        book.PrintLessSalary(300, 5);
        book.PrintLessSalary(100, 2);

        Employee test1 = new Employee("T", "T", "T", 2, 200);
        Employee test2 = new Employee("F", "F", "F", 2, 100);
        System.out.println("Существует ли сотрудник с зарплатой 200: "+ book.ExistWorker(test1));
        System.out.println("Существует ли сотрудник с зарплатой 100: "+ book.ExistWorker(test2));

        System.out.println("Сотрудник с ID 11: "+ book.FindOnId(11));
        System.out.println("Сотрудник с ID 12: "+ book.FindOnId(12));
    }
}