public class Main {
    public static void main(String[] args) {

        System.out.println("Second System: ");

        MovablePoint move1 = new MovablePoint(10,9,6,4);
        System.out.println("X:" + move1.getX() + " Y:" + move1.getY() + " X Speed:" + move1.getxSpeed() + " Y Speed:" + move1.getySpeed());
        move1.moveUp();
        move1.moveRight();

        System.out.println(" ");

        MovablePoint move2 = new MovablePoint(14,8,2,1);
        System.out.println("X:" + move2.getX() + " Y:" + move2.getY() + " X Speed:" + move2.getxSpeed() + " Y Speed:" + move2.getySpeed());
        move2.moveDown();
        move2.moveLeft();
    }
}
