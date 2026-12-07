public class Triangle {
     public static void main(String[] args) {
        Turtle.bgcolor("white");
        Turtle franklin = new Turtle();

        double side = 150;
        double height = side * Math.sqrt(3) / 2;

        franklin.up();
        franklin.setPosition(-side / 2, -height / 3);
        franklin.down();

        for (int i = 0; i < 3; i++) {
            franklin.forward(side);
            franklin.left(120);
        }
    }
}
