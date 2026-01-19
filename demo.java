 import java.util.Scanner;
class demo {

    public static void main(String[] args) throws InterruptedException
    {
        Scanner scanner=new Scanner(System.in);

        System.out.println("Entet the Starting number for countdown:");
        int start=scanner.nextInt();
        
    

    for (int i=start;i>0;i--)
    {
        System.out.println(i);
        Thread.sleep(1000);
    }
        System.out.println("Happy New Year!!");
        scanner.close();
    }
}