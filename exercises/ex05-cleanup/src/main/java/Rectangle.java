public class Rectangle {
  private double width;
  private double height;

  public Rectangle(double w, double h){
    this.width = w;
    this.height = h;
  }

  public double area() {
    /**
    * returns area of rectangle
    */
    return width * height;
  }

  public void scale(double factor) {
    /**
     * scales the rectangle
     *
     * @param factor
     */
    width = width * factor;
    height = height * factor;
  }

  public boolean isLargerThan(Rectangle other) {
    /**
     * compares rect with other
     *
     * @param other
     */
    if (area() > other.area()) {
      return true;
    }
    else {
      return false;
    }
  }
}
