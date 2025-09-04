import java.io.*;
class Processor extends Components implements Serializable{
    public Processor(String name, double price) throws InvalidComponentException {
        super("Processor", name, price);
    }
}