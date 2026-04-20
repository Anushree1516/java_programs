public class CountDigit {

    public void countdig(int n){
        int count=0;
        while(n>0){
            count++;
            n=n/10;
        }
     System.out.println(count);
    }
}
