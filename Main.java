public class Main {

    public static void main(String[] args) {

        Invoice invoice1 =
                new Invoice("Beras", 2, 70000);

        Invoice invoice2 =
                new Invoice("Minyak", 1, 25000);

        Invoice invoice3 =
                new Invoice("Gula", 3, 15000);

        Invoice[] invoices = {
                invoice1,
                invoice2,
                invoice3
        };

        Employee emp =
                new Employee(
                        12345,
                        "Daffa",
                        3000000,
                        invoices
                );

        emp.display();

    }
}