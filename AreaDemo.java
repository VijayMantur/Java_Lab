interface Area {
    void calculate();
}

class Rectangle implements Area {
    double l, b;

    Rectangle(double l, double b) {
        this.l = l;
        this.b = b;
    }

    public void calculate() {
        System.out.println("Area of Rectangle = " + (l * b));
    }
}

class Triangle implements Area {
    double b, h;

    Triangle(double b, double h) {
        this.b = b;
        this.h = h;
    }

    public void calculate() {
        System.out.println("Area of Triangle = " + (0.5 * b * h));
    }
}

class AreaDemo {
    public static void main(String[] args) {
        Rectangle r = new Rectangle(5, 4);
        Triangle t = new Triangle(6, 3);

        r.calculate();
        t.calculate();
    }
}