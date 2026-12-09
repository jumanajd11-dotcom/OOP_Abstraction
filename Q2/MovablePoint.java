public class MovablePoint implements Movable{

    private int x;
    private int y;
    private int xSpeed;
    private int ySpeed;

    public MovablePoint(){

    }

    public MovablePoint(int x, int y, int xSpeed, int ySpeed){
        this.x=x;
        this.y=y;
        this.xSpeed=xSpeed;
        this.ySpeed=ySpeed;

    }

    public void setX(int x) {
        this.x = x;
    }

    public int getX() {
        return x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getY() {
        return y;
    }

    public void setxSpeed(int xSpeed) {
        this.xSpeed = xSpeed;
    }

    public int getxSpeed() {
        return xSpeed;
    }

    public void setySpeed(int ySpeed) {
        this.ySpeed = ySpeed;
    }

    public int getySpeed() {
        return ySpeed;
    }

    @Override
    public void moveUp() {
      System.out.println("moveUp: " + (y+=ySpeed));
    }

    @Override
    public void moveDown() {
        System.out.println("moveDown: " + (y-=ySpeed));
    }

    @Override
    public void moveLeft() {
        System.out.println("moveLeft: " + (x+=xSpeed));
    }

    @Override
    public void moveRight() {
        System.out.println("moveRight: " + (y-=ySpeed));

    }
}
