
public class Factorial {
    int factorialIBF(int n ){
        int facto = 1;
        for (int i = 1; i < n; i++) {
            facto = facto*i;
        }
        return facto;
    }
    int factorialIDC(int n){
        if (n==1) {
            return 1;
        }else{
            int facto = n*factorialIDC(n-1);
            return facto;
        }
        
    }
}
