public class Triangles {
     public static void main(String[] args) {
        Turtle.bgcolor("white");
        Turtle franklin = new Turtle();

        double redSide = 150;
        double greenSide = 200;
        double blueSide = 250;
        double height = redSide * Math.sqrt(3) / 2;

        franklin.up();
        franklin.setPosition(-redSide / 2, -height / 3);
        franklin.down();

        for (int i = 0; i < 3; i++) {
            franklin.penColor("red");
            franklin.forward(redSide);
            franklin.left(120);
        }
            franklin.penColor("green");
            franklin.right(120);
            franklin.forward(10);
            franklin.left(120);

        for (int i = 0; i < 3; i++) {
            franklin.penColor("green");
            franklin.forward(greenSide);
            franklin.left(120);

        }
            franklin.penColor("blue");
            franklin.right(120);
            franklin.forward(10);
            franklin.left(120);

        for (int i = 0; i < 3; i++) {
            franklin.penColor("blue");
            franklin.forward(blueSide);
            franklin.left(120);

        }
    }
}
