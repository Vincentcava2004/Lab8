public class RoomSize {
    private String name;
    private double length;
    private double width;

    // constructor
    public RoomSize(String inName, double inLen, double inWid) {
        name = inName;
        length = inLen;
        width = inWid;
    }

    // copy constructor (REQUIRED)
    public RoomSize(RoomSize other) {
        this.name = other.name;
        this.length = other.length;
        this.width = other.width;
    }

    // get area
    public double getArea() {
        return length * width;
    }

    // toString
    public String toString() {
        return "Room Name: " + name + "\n" +
               "Length: " + length + "\n" +
               "Width: " + width + "\n" +
               "Area: " + String.format("%.2f", getArea());
    }
}
