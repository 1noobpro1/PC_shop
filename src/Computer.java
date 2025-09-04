import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.io.*;

class Computer implements Serializable {
    public List<Components> components;
    public List<Components> setup;

    public Computer() {
        components = new ArrayList<>();
        setup = new ArrayList<>();
    }

    public void addComponent(Components component){
        components.add(component);
    }

    public List<Components> getComponents() {
        return components;
    }

    public void componentsDelete(int index) {
            components.remove(index);
            System.out.println("Компонент удален из корзины.");
    }

    public double totalPrice() {
        double total = 0;
        for (Components component : components) {
            total += component.getPrice();
        }
        return total;
    }

    public void sort1() {
        components.sort(Comparator.comparingDouble(Components::getPrice).reversed());
    }

    public void sort2() {
        components.sort(Comparator.comparingDouble(Components::getPrice));
    }

    public void print() {
        for (Components component : components) {
            System.out.println(component);
        }
    }

    public void printSetup() {
        for (Components component : setup) {
            System.out.println(component);
        }
    }

    public double totalPriceSetup() {
        double total = 0;
        for (Components component : setup) {
            total += component.getPrice();
        }
        return total;
    }

    public List<Components> maxPrice(double maxPrice) {
        List<Components> result = new ArrayList<>();
        for (Components component : components) {
            if (component.getPrice() <= maxPrice) {
                result.add(component);
            }
        }
        return result;
    }

    public List<Components> selection(String type) {
        List<Components> select = new ArrayList<>();
        for (Components component : components) {
            if (component.getType().equals(type)) {
                select.add(component);
            }
        }
        return select;
    }

    public void setupDelete(int index) {
        if (index >= 0 && index < setup.size()) {
            setup.remove(index);
            System.out.println("Компонент удален из сборки.");
        } else {
            System.out.println("Неверный индекс. Компонент не удален.");
        }
    }

    public List<Components> getSetup() {
        return setup;
    }

    public void addToSetup(Components component) {
        setup.add(component);
    }

    public void saveToFile(String filename) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(this);
            System.out.println("Данные успешно сохранены в файл: " + filename);
        }
    }

    public static Computer loadFromFile(String filename) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            Computer computer = (Computer) ois.readObject();
            System.out.println("Данные успешно загружены из файла: " + filename);
            return computer;
        }
    }
}