import java.io.*;
class Motherboard extends Components implements Serializable {
    public Motherboard(String name, double price) throws InvalidComponentException{
        super("Motherboard", name, price);
    }
}
