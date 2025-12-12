package h1;

public class Bruch {

	public int zaehler;
    public int nenner;

    
    public Bruch(int zaehler, int nenner) {
        this.zaehler = zaehler;
        this.nenner = nenner;
    }

    
    private int ggT(int x, int y) {
        x = Math.abs(x);
        y = Math.abs(y);

        
        while (y != 0) {
            int rest = x % y;
            x = y;
            y = rest;
        }
        return x;
    }

    
    public void shorten() {
        int g = ggT(zaehler, nenner);
        if (g != 0) {         
            zaehler /= g;
            nenner  /= g;
        }
    }

    public boolean hasSameValueAs(Bruch b) {
        int g1 = ggT(this.zaehler, this.nenner);
        int g2 = ggT(b.zaehler, b.nenner);

        int z1 = this.zaehler / g1;
        int n1 = this.nenner / g1;

        int z2 = b.zaehler / g2;
        int n2 = b.nenner / g2;

        return z1 == z2 && n1 == n2;
    }
}
