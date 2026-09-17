public class BinomialCoefficient {

    // factorial funtion = fkt factorial kadhane 
     public static int factorial(int n) {
        int fact = 1;

        for (int i = 1; i <= n; i++) {
            fact = fact * i;
        }

        return fact;
    }

    // binCoeff() Function = BinomialCoefficient kadhane
    public static int binCoeff(int n, int r){
        
        int fact_n = factorial(n);
        int fact_r = factorial(r);
        int fact_nmr = factorial(n-r);

        int binCoeff = fact_n /(fact_r * fact_nmr);
        return binCoeff;
    }
    public static void main(String[] args) {
        System.out.println(binCoeff(5, 2));
    }
}

