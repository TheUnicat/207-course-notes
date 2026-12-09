/**
 * Rectangle
 *
 */
public class Rectangle {
  private double width;
  private double height;

  /**
   * returns rectangle
   *
   * @param w
   * @param h
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * returns area of rectangle
   */
  public double area() {
    return width * height;
  }


  /**
   * scales the rectangle
   *
   * @param factor
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }


  /**
   * compares rect with other
   *
   * @param other
   */
  public boolean isLargerThan(Rectangle other) {
    if (area() > other.area()) {
      return true;
    }
    else {
      return false;
    }
  }
}
