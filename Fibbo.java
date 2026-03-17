package JavaTrainingWork;

public class Fibbo {

public static void printFibbo(int a, int b,int c, int n)
{
    if(n==0)
    {
        return;
    } 
    System.out.println(b+c);
    printFibbo(b,c,b+c,n-1);
}
    public static void main(String args[])
    {
        int a=0,b=1;
        int c=a+b;
        int n =10;
        System.out.println(a);
        System.out.println(b);
        
        printFibbo(a,b,c,n-2);
    }
}
