public class Pen {
    public enum Color {
        RED("red"), GREEN("green"), BLUE("blue");
        private final String color;
        Color(String color) { this.color = color; };
        @Override public String toString() { return color; }
    }

    private Color color;
    private boolean isCapOn;

    public Pen() {
        this(Color.RED);
    }

    public Pen(Color color) {
        this.color = color;
        this.isCapOn = true;
    }

    public void capOff() {
        isCapOn = false;
    }

    public void capOn() {
        isCapOn = true;
    }

    public String draw() {
        if (isCapOn) {
            return "";
        }
        return "Drawing " + color;
    }

    public void changeColor(Color newColor) {
        this.color = newColor;
    }
}