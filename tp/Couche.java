public class Couche {
    private final Neurone[] neurones;

    public Couche(int n) {
        if (n <= 0) throw new IllegalArgumentException("n>0");
        this.neurones = new Neurone[n];
        for (int i = 0; i < n; i++) this.neurones[i] = new Neurone(2);
    }
    public int[] calculerSorties(double[] inputs) {
        if (inputs == null || inputs.length != 2 * neurones.length)
            throw new IllegalArgumentException("Il faut " + (2 * neurones.length) + " entrées");
        int[] out = new int[neurones.length];
        for (int i = 0; i < neurones.length; i++) {
            double[] pair = { inputs[2*i], inputs[2*i + 1] };
            out[i] = neurones[i].calculerSortie(pair);
        }
        return out;
    }

    public int taille() { return neurones.length; }
}