import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a natural number");
        int n = input.nextInt();
        int mul = 1;
        for(int i=1;i<=10;i++){
            mul = n* i;
            System.out.println(mul);
        }
        for(int i=1;i<=n;i++){
            if(i%2==0){
                System.out.println(i);
            }
        }
    }
}