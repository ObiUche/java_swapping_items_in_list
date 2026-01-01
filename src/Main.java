import java.util.*;

public class Main {
    public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     String input = sc.nextLine();
     List<String> array = new ArrayList<>(List.of(input.split(" ")));

     int swaps = sc.nextInt();
     for(int i = 0 ; i < swaps; i ++){
         Collections.swap(array, sc.nextInt(),sc.nextInt());
     }

     for(int i = 0; i < array.size(); i ++){
         if(i == 0){
             System.out.print(array.get(i)+ " ");
         } else if(i == array.size() -1 ){
             System.out.print(array.get(i));
         }else {
             System.out.print(array.get(i)+ " ");
         }

     }



    }
}
