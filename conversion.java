import java.util.Scanner;
public class conversion {
    public static int decimal_to_binary(int n){
        int pow=1;
        int sum=0;
        while(n>0){
            int rem=n%2;
            n=n/2;
            sum=sum+(rem*pow);
            pow=pow*10;
        }
        return sum;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int ans=decimal_to_binary(n);
        System.out.println(ans);
    }
}
