/**
 * A rectangle with a width and a height.
 */
public class Rectangle {
  private double width;
  private double height;

  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  public double area() {
    return width * height;
  }

  /**
   * Scales the rectangle by the given factor.
   *
   * @param factor the scaling factor
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
