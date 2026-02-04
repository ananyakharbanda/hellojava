class Vector2D {
    private double[] coord;
    
    public Vector2D(double x, double y) {
        this.coord = new double[] {x, y};
        // having changed the implementation to an array of 2 coordinates instead of using 2 separate coordinates
    }
    
    public void add(Vector2D v) {
        this.coord[0] = this.coord[0] + v.coord[0];
        this.coord[1] = this.coord[1] + v.coord[1];
    }
}

class r1Main {
    public static void main(String[] args) {
        Vector2D v1 = new Vector2D(1.0, 1.0);
    }
}
