import java.io.*;
class RAM extends Components implements Serializable{
    public RAM(String name, double price) throws InvalidComponentException{
        super("RAM", name, price);
    }
}
