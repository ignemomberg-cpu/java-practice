public class Circle {
    public static void main(String[] args) {
        Turtle.bgcolor("white");
        Turtle franklin = new Turtle();

        for (int i = 0; i < 360; i++) {
            franklin.forward(1);
            franklin.right(1);
        }
    }
}
