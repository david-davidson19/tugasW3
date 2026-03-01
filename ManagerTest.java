package No3;

public class ManagerTest {
    public static void main(String[] args) {
        // Mendeklarasikan dan mengalokasikan array untuk 3 objek Employee
        // Menggunakan tipe Employee agar bisa menampung Manager (Polimorfisme)
        Employee[] staff = new Employee[3];

        // Mengisi array dengan kombinasi Employee dan Manager
        staff[0] = new Employee("Antonio Rossi", 2000000, 1, 10, 1989);
        staff[1] = new Manager("Maria Bianchi", 2500000, 1, 12, 1991);
        staff[2] = new Employee("Isabel Vidal", 3000000, 1, 11, 1993);

        // Menaikkan gaji semua staf sebesar 5%
        for (int i = 0; i < 3; i++) {
            staff[i].raiseSalary(5);
        }

        // Mencetak data setiap staf
        for (int i = 0; i < 3; i++) {
            staff[i].print();
        }

        // Contoh penggunaan metode compare yang diwarisi dari Employee
        int result = staff[1].compare(staff[2]);
        System.out.println("\nHasil perbandingan gaji Manager (staff[1]) dan Employee (staff[2]): " + result);
    }
}