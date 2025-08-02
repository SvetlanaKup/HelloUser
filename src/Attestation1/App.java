package Attestation1;
import java.util.*;
/*1. Создать классы Покупатель (Person) и Продукт (Product). Характеристики Покупателя: имя, сумма денег и пакет
с продуктами (массив объектов типа Продукт). Имя не может быть пустой строкой и не может быть короче 3 символов.
Деньги не могут быть отрицательным числом. Если Покупатель может позволить себе Продукт, то Продукт добавляется в пакет.
Если у Покупателя недостаточно денег, то добавление не происходит. Характеристики Продукта: название и стоимость.
Название продукта не может быть пустой строкой, оно должно быть. Стоимость продукта не может быть отрицательным числом.
2. Поля в классах должны быть private, доступ к полям осуществляется через геттеры и сеттеры или конструктор класса.
3. В классах переопределены методы toString(), equals(), hashcode().
4. Создать в классе App метод main и проверить работу приложения. Данные Покупателей и Продукты вводятся с клавиатуры,
для считывания данных потребуется использовать класс Scanner и его метод nextLine(). Продукты в цикле выбираются
покупателями по очереди и, пока не введено слово END, наполняется пакет.
5. Обработать следующие ситуации:
а. Если покупатель не может позволить себе продукт, то напечатайте соответствующее сообщение ("[Имя человека] не может
 позволить себе [Название продукта]").
б. Если ничего не куплено, выведите имя человека, за которым следует "Ничего не куплено".
в. В случае неверного ввода - сообщение: "Деньги не могут быть отрицательными", пустого имени - сообщение: "Имя не может
быть пустым" или длина имени менее 3 символов – сообщение: "Имя не может быть короче 3 символов".*/

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Person> persons = new ArrayList<>();
        List<Product> products = new ArrayList<>();

        System.out.println("Введите покупателей и продукты по очереди. Для завершения ввода - оставьте поле пустым и нажмите Enter.");

        // Ввод покупателей
        while (true) {
            System.out.print("Введите имя покупателя (или Enter для завершения): ");
            String name = scanner.nextLine().trim();
            if (name.isEmpty()) {
                break;
            }
            try {
                Person person = createPerson(scanner, name);
                persons.add(person);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        // Ввод продуктов
        while (true) {
            System.out.print("Введите название продукта (или Enter для завершения): ");
            String productName = scanner.nextLine().trim();
            if (productName.isEmpty()) {
                break;
            }
            try {
                Product product = createProduct(scanner, productName);
                products.add(product);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        // Покупки
        System.out.println("Начинается процесс покупок. Вводите имя покупателя и название продукта, пока не введёте END");
        while (true) {
            System.out.print("Покупатель: ");
            String buyerName = scanner.nextLine().trim();
            if (buyerName.equalsIgnoreCase("END")) {
                break;
            }
            System.out.print("Продукт: ");
            String productName = scanner.nextLine().trim();
            if (productName.equalsIgnoreCase("END")) {
                break;
            }

            Person buyer = findPersonByName(persons, buyerName);
            Product product = findProductByName(products, productName);

            if (buyer == null) {
                System.out.println("Покупатель с именем " + buyerName + " не найден.");
                continue;
            }
            if (product == null) {
                System.out.println("Продукт с названием " + productName + " не найден.");
                continue;
            }

            boolean purchased = buyer.buyProduct(product);
            if (purchased) {
                System.out.println(buyer.getName() + " купил " + product.getName());
            } else {
                System.out.println(buyer.getName() + " не может позволить себе " + product.getName());
            }
        }

        // Вывод результатов
        for (Person person : persons) {
            if (person.getProducts().isEmpty()) {
                System.out.println(person.getName() + " - Ничего не куплено");
            } else {
                System.out.println(person.getName() + " - " + person.getProductsString());
            }
        }

        scanner.close();
    }

    private static Person createPerson(Scanner scanner, String name) {
        if (name.isEmpty()) {
            throw new IllegalArgumentException("Имя не может быть пустым");
        }
        if (name.length() < 3) {
            throw new IllegalArgumentException("Имя не может быть короче 3 символов");
        }
        System.out.print("Введите сумму денег для " + name + ": ");
        String moneyStr = scanner.nextLine().trim();
        double money;
        try {
            money = Double.parseDouble(moneyStr);
            if (money < 0) {
                throw new IllegalArgumentException("Деньги не могут быть отрицательными");
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Некорректное значение денег");
        }
        return new Person(name, money);
    }

    private static Product createProduct(Scanner scanner, String productName) {
        if (productName.isEmpty()) {
            throw new IllegalArgumentException("Название продукта не может быть пустым");
        }
        System.out.print("Введите стоимость " + productName + ": ");
        String costStr = scanner.nextLine().trim();
        double cost;
        try {
            cost = Double.parseDouble(costStr);
            if (cost < 0) {
                throw new IllegalArgumentException("Стоимость не может быть отрицательной");
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Некорректное значение стоимости");
        }
        return new Product(productName, cost);
    }

    private static Person findPersonByName(List<Person> persons, String name) {
        for (Person p : persons) {
            if (p.getName().equalsIgnoreCase(name)) {
                return p;
            }
        }
        return null;
    }

    private static Product findProductByName(List<Product> products, String name) {
        for (Product p : products) {
            if (p.getName().equalsIgnoreCase(name)) {
                return p;
            }
        }
        return null;
    }
}

// Класс Person
class Person {
    private String name;
    private double money;
    private List<Product> packageProducts;

    public Person(String name, double money) {
        this.name = name;
        this.money = money;
        this.packageProducts = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public double getMoney() {
        return money;
    }

    public List<Product> getProducts() {
        return packageProducts;
    }

    public boolean buyProduct(Product product) {
        if (product.getCost() <= this.money) {
            this.money -= product.getCost();
            packageProducts.add(product);
            return true;
        } else {
            return false;
        }
    }

    // Для вывода купленных продуктов через запятую
    public String getProductsString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < packageProducts.size(); i++) {
            sb.append(packageProducts.get(i).getName());
            if (i < packageProducts.size() - 1) {
                sb.append(", ");
            }
        }
        return sb.toString();
    }

    @Override
    public String toString() {
        return "Person{name='" + name + "', money=" + money + ", products=" + getProductsString() + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Person person = (Person) o;
        return Double.compare(person.money, money) == 0 &&
                Objects.equals(name, person.name) &&
                Objects.equals(packageProducts, person.packageProducts);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, money, packageProducts);
    }
}

// Класс Product
class Product {
    private String name;
    private double cost;

    public Product(String name, double cost) {
        this.name = name;
        this.cost = cost;
    }

    public String getName() {
        return name;
    }

    public double getCost() {
        return cost;
    }

    @Override
    public String toString() {
        return "Product{name='" + name + "', cost=" + cost + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return Double.compare(product.cost, cost) == 0 &&
                Objects.equals(name, product.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, cost);
    }
}
