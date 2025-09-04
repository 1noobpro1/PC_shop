import java.io.*;
abstract class Components implements Serializable{

    public String type;
    public String name;
    public double price;

    public Components(String type, String name, double price) throws InvalidComponentException {
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidComponentException("Название компонента не может быть пустым.");
        }
        if (price < 0) {
            throw new InvalidComponentException("Цена компонента не может быть отрицательной.");
        }
        this.type = type;
        this.name = name;
        this.price = price;
    }

    public String getType() {
        return type;
    }

    public double getPrice() {
        return price;
    }

    public String toString() {
        return type + ": " + name + "; Цена: " + price;
    }
}