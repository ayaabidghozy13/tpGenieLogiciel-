import java.util.Locale;

public class Neurone {
    private final double[] weights;

    public Neurone(int n) {
        if (n <= 0) throw new IllegalArgumentException("n>0");
        this.weights = new double[n];
        for (int i = 0; i < n; i++) this.weights[i] = Math.random();
    }
    

    //somme pondere
    public double somme(double[] inputs) {
        if (inputs == null || inputs.length != weights.length)
            throw new IllegalArgumentException("Taille inputs ≠ " + weights.length);
        double sp = 0;
        for (int i = 0; i < weights.length; i++) sp += inputs[i] * weights[i];
        return sp;
    }

//fonction d'activation 
    public int activation(double x) { return (x > 0.5) ? 1 : 0; }

    
    public int calculerSortie(double[] inputs) { return activation(somme(inputs)); }

    @Override public String toString() {
        StringBuilder sb = new StringBuilder("neurone de poids ");
        for (int i = 0; i < weights.length; i++) {
            if (i > 0) sb.append(" | ");
            sb.append(String.format(Locale.US, "%.15f", weights[i]));
        }
        return sb.toString();
    }
}