import java.io.*;
class GraphicCard extends Components implements Serializable{
    public GraphicCard(String name, double price) throws InvalidComponentException{
        super("Graphic Card", name, price);
    }
}