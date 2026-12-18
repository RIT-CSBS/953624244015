class Twosum {
    public int[] twoSum(int[] nums, int target) {
        
     int a = 1;
     int b = 0;
     int n = nums.length;
     int[] arr = new int [2];
       for(int  i=0; i<n; i++){
        for(int j = a; j<n; j++){
            b = nums[i]+nums[j];
            if(b == target){
                arr[0] = i;
                arr[1] = j;
                return arr;
            }
           
       }
        a++;
           
    }
   return arr;
}

public static void main(String [] args){

int [] arr = {1, 3, 5, 6, 7};

Twosum s = new Twosum();

System.out.println(s.twoSum(arr, 4));

}
}

