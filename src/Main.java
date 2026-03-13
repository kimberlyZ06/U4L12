import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        //original rectangle
        Rectangle original = new Rectangle();
        original.setX(10);
        original.setY(15);
        original.setLength(20);
        original.setWidth(10);

        ArrayList<Rectangle> rectangles = new ArrayList<Rectangle>();
        int overlap = 0;

        for (int i = 0; i < 1000001; i++) {
            Rectangle s = new Rectangle();
            rectangles.add(s);
        }

        for (int i = 0; i < rectangles.size(); i++) {
            int maxXOriginal = original.getX() + original.getLength();
            int minYOriginal = original.getY() - original.getWidth();
            int maxX = rectangles.get(i).getX() + rectangles.get(i).getLength();
            int minY = rectangles.get(i).getY() - rectangles.get(i).getWidth();

            boolean correctX = false;
            boolean correctY = false;

            if ((rectangles.get(i).getY() >= minYOriginal && rectangles.get(i).getY() <= original.getY())
                    || (minY >= minYOriginal && minY <= original.getY())) {
                correctX = true;
            }

            if ((rectangles.get(i).getX() >= original.getX() && rectangles.get(i).getX() <= maxXOriginal) || (maxX >= original.getX() && maxX <= maxXOriginal)) {
                correctY = true;
            }

            if (correctY && correctX) {
                overlap++;
            }
        }

        double totalPercent = (double) overlap/1000000;
        System.out.println("Total: " + totalPercent * 100);


    }
}