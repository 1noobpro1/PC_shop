import java.io.*;
class Storage extends Components implements Serializable{
    public Storage(String name, double price) throws InvalidComponentException{
        super("Storage", name, price);
    }
}
