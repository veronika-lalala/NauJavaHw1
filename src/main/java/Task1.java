import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Task1
{
    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);
        int n=scanner.nextInt();
        int[]arr=new int[n];
        Random random=new Random();
        for(int i=0;i<n;i++){
            arr[i]=random.nextInt();
        }
        System.out.println(Arrays.toString(arr));
        boolean found=false;
        for(int j=n-1;j>=0;j--){
            if(arr[j]>0){
                System.out.println(arr[j]);
                found=true;
                break;
            }

        }
        if (!found){
            System.out.println("Нет положительных");
        }

    }
}
