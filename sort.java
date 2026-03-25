public class sort {
    public static void bubble(int sort[]){

        for(int turn = 0;turn<sort.length-1;turn++){
            for(int j = 0;j< sort.length-1-turn;j++){
                if(sort[j]>sort[j+1]){
                    //swap
                    int temp = sort[j];
                    sort[j]=sort[j+1];
                    sort[j+1] = temp;
                }
            }
        }
    }
    public static void print(int sort[]){
        for(int i = 0;i<sort.length;i++){
            System.out.print(sort[i]+" ");
        }
        System.out.println();
    }
    public static void selectionsort(int sort[]){
        for(int i = 0;i<sort.length-1;i++){
            int minpose = i;
            for(int j = i+1;j< sort.length;j++){
                if(sort[minpose]>sort[j]){
                    minpose = j;
                }
            }
            //swap
            int temp = sort[minpose];
            sort[minpose] = sort[i];
            sort[i] = temp;
        }
    }
    public static void insertionsort(int sort[]){
        for(int i =1;i< sort.length;i++){
            int key = sort[i];
            int j = i-1;
            while(j>=0&&sort[j]>key){
                sort[j+1]= sort[j];
                j = j-1;
            }sort[j+1]=key;
        }
    }
    public static void countingsort(int sort[]){
        int largest = Integer.MIN_VALUE;
        for (int i =0 ;i<sort.length;i++){
            largest = Math.max(largest,sort[i]);

        }
        int count [] = new int[largest+1];
        for(int i = 0;i<sort.length;i++){
            count[sort[i]]++;
        }
        //sorting
        int j =0;
        for(int i = 0;i<count.length;i++){
            while(count[i]>0){
                sort[j]=i;
                j++;
                count[i]--;
            }
        }
    }

    public static void main(String args[]){
        int sort[]={5,1,2,0,0};
        countingsort(sort);
        print(sort);

    }
}