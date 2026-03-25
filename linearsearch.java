import java.util.*;
public class linearsearch{

    public static int search(String menu[], String key){
        for(int i=0;i<menu.length;i++){
            if(menu[i]==key){
                return i;
            }
        }
        return -1;
    }
    public static void main(String args[]){
        String menu[]={"dosa", "chole bhature", "rajma chawal", "uttapam"};
        String key = "chole bhature";

        int index = search(menu,key);
        if(index ==-1){
            System.out.println("not found");
        }
        else{
            System.out.println("found in index : " +index);
        }

    }
}