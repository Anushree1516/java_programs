public class Palindrome {
    public void palindrome(int n){
        int temp=n;
        int rem=0;
        int rev=0;
        while(n>0){
            rem=n%10;
            rev=rev*10+rem;
            n=n/10;
        }
        if(temp==rev){
            System.out.println("it is palindrome");

        }
        else{
            System.out.println("not palindrome");
        }
    }
}
