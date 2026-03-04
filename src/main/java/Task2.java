import java.util.*;

import static java.lang.Math.pow;

public class Task2
{
    public static void main(String[] args){
        Scanner scanner =new Scanner(System.in);
        int n =scanner.nextInt();
        List<Double> list=new ArrayList<>();
        Random random=new Random();
        for(int i=0;i<n;i++){
            list.add(random.nextDouble());
        }
        System.out.println(list);
        for(int i=0;i<n;i++){
            int minElemIdx=i;
            for(int j=i+1;j<n;j++){
                if(list.get(minElemIdx)-list.get(j)>pow(10,-7)){
                    minElemIdx=j;
                }
            }
            if(minElemIdx!=i){
                Collections.swap(list,i,minElemIdx);
            }
        }
        System.out.println(list);
    }
}
