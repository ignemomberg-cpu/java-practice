public class TurtleFollowAlong {
  public static void main(String[] args) {
    Turtle.bgcolor("white");
    Turtle franklin = new Turtle();
    franklin.forward(200);
    franklin.left(90);
    franklin.forward(200);
    franklin.left(135);
    franklin.forward(282.8);

    //drawing a square
    for(int i = 0; i < 4; i++){
      franklin.forward(200);
      franklin.left(90);
    }
   

  } // end main
} // end class