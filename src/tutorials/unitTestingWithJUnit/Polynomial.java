package tutorials.unitTestingWithJUnit;

public class Polynomial {
    private final int[] coefficients;

    public Polynomial(int[] coefficients) {
        this.coefficients = coefficients;
    }

    public int[] getCoefficients() {
        return coefficients;
    }

    public Polynomial add(Polynomial other) {
        int n = Math.max(coefficients.length, other.coefficients.length);
        int[] result = new int[n];

        for (int i = 0; i < n; i++) {
            int a = i < coefficients.length ? coefficients[i] : 0;
            int b = i < other.coefficients.length ? other.coefficients[i] : 0;
            result[i] = a + b;
        }

        return new Polynomial(result);
    }

    public Polynomial multiply(Polynomial other) {
        int[] result =  new int[coefficients.length + other.coefficients.length - 1];
        for (int i=0; i < coefficients.length; i++) {
            for (int j = 0; j < other.coefficients.length; j++) {
                result[i+j] += coefficients[i] * other.coefficients[j];
            }
        }
        return new Polynomial(result);
    }

    public double evaluate(double x) {
        double result = 0;
        for (int i = coefficients.length - 1; i >= 0; i--) {
            result = result * x + coefficients[i];
        }
        return result;
    }

    public Polynomial derivative() {
        if (coefficients.length <= 1) {
            return new Polynomial(new int[]{0});
        }
        int[] result = new int[coefficients.length - 1];
        for (int i = 1; i < coefficients.length; i++) {
            result[i - 1] = i * coefficients[i];
        }
        return new Polynomial(result);
    }
}
