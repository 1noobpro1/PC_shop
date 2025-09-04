import java.io.*;
class PowerSupply extends Components implements Serializable {
    public PowerSupply(String name, double price) throws InvalidComponentException{
        super("Power Supply", name, price);
    }
}