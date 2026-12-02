import java.util.Scanner;
public class Calculator{
public static void main(String[] args){
    Scanner obj = new Scanner(System.in);
    int n = obj.nextInt();
    int r = obj.nextInt();
    char op = obj.next().charAt(0);
    switch(op){
        case '*':
            System.out.println(n*r);
            break;
        case '+':
            System.out.println(n+r);
        case'-':
            System.out.println(n-r);
        case '/':
            if(r!=0){
                System.out.println(n/r);
            }
            else{
                System.out.println("dont divisible with zero");
                break;
            }
    }
}
}
