public class Employee implements Payable {

    int registrationNumber;
    String name;
    int salaryPerMonth;
    Invoice[] invoices;

    public Employee(int registrationNumber,
                    String name,
                    int salaryPerMonth,
                    Invoice[] invoices) {

        this.registrationNumber = registrationNumber;
        this.name = name;
        this.salaryPerMonth = salaryPerMonth;
        this.invoices = invoices;

    }

    public int getPayableAmount() {

        int totalBelanja = 0;

        for (Invoice invoice : invoices) {

            totalBelanja += invoice.getPayableAmount();

        }

        return salaryPerMonth - totalBelanja;

    }

    public void display() {

        System.out.println("No Registrasi : " + registrationNumber);
        System.out.println("Nama          : " + name);
        System.out.println("Gaji Bulanan  : " + salaryPerMonth);

        System.out.println("\nDetail Belanja:");

        for (Invoice invoice : invoices) {

            invoice.display();
            System.out.println();

        }

        System.out.println("Sisa Gaji : " + getPayableAmount());

    }
}