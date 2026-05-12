public class Star {

    double x;
    double y;
    String color;
    String size;

    public Star(double x, double y, String color, String size) {
        this.x = x;
        this.y = y;
        this.color = color;
        this.size = size;
    }

    @Override
    public String toString() {
        return "Star{" +
                "x=" + x +
                ", y=" + y +
                ", color='" + color + '\'' +
                ", size='" + size + '\'' +
                '}';
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public String getColor() {
        return color;
    }

    public String getSize() {
        return size;
    }

    public void setX(double x) {
        this.x = x;
    }

    public void setY(double y) {
        this.y = y;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setSize(String size) {
        this.size = size;
    }



}
