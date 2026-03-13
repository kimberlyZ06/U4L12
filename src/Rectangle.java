public class Rectangle {
    private int x = 0;
    private int y = 0;
    private int length = 0;

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getLength() {
        return length;
    }

    public void setLength(int length) {
        this.length = length;
    }

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    private int width = 0;

    public Rectangle (){
        x = (int) (Math.random() * 50);
        y = (int) (Math.random() * 50);
        length = ((int) (Math.random() * 41) + 10);
        width = ((int) (Math.random() * 6) + 5);
    }

    public String returnRectangle(){
        return x +  ", " + y + ", " + length + ", " + width;
    }

}
