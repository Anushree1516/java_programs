public class Factorial {
    public int factorial(int n){
        int fact=1;
        if(n==0) return 1;
        if(n==1) return 1;
        for(int i=1;i<=n;i++){
            fact=fact*i;
        }
        return fact;
    }
}
