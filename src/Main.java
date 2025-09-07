import java.util.ArrayList;
import java.util.List;


public class Main {

    public static List<Integer> twoSum(int[] nums,int target) {
        List<Integer> list = new ArrayList<>();
        for(int i = 0; i < nums.length; i++) {
            for(int j = i + 1; j < nums.length; j++){
                if(nums[i] + nums[j] == target) {
                 list.add(i);
                 list.add(j);
                }
            }
        }
        return list;
    }

    public static void moveZeros (int[] array) {
        int i = 0;
        for(int j = 1; j < array.length; j++) {
             if(array[i] != 0 && array[j] == 0) {
                 i++;
             }else if(array[i] == 0 && array[j] != 0){
                 int temp = array[i];
                 array[i] = array[j];
                 array[j] = temp;
                 i++;
            }
        }

        for(int k : array){
            System.out.println(k);
        }
    }

    public static void removeDuplicates(int[] array) {
        int[] ans = new int[array.length];
        ans[0] = array[0];
        int j = 0;
        for(int i = 0; i < array.length; i++) {
            if(array[i] != ans[j]) {
                j++;
                ans[j] = array[i];
            }
        }

        for(int k : ans){
            System.out.println(k);
        }
    }

    public static void removeElement(int[] array, int val) {
        int i = 0;
        int j = array.length - 1;

        while(i < j) {
           if(array[j] == val) {
               j --;
           }
           if(array[i] == val){
               int temp = array[i];
               array[i] = array[j];
               array[j] = temp;
               i++;
               j--;
           }
           if(array[i] != val) {
               i++;
           }
        }
        for(int k : array){
            System.out.println(k);
        }

    }

    public static void reverseArray(int[] array, int st,int end) {
        while(st < end) {
            int temp = array[st];
            array[st] = array[end];
            array[end] = temp;
            st++;
            end--;
        }
    }

    public static int[] rotateArrayByKTimes(int[] array, int k) {
        int n = array.length;
        k = k % n;

        reverseArray(array,n-k,n-1);
        reverseArray(array,0,n-k-1);
        reverseArray(array,0,n-1);

        return array;
    }

    public static void sortingArrayConsistOfO1(int[] array) {
        int i = 0;
        int j = array.length - 1;

        while(i < j) {
            if(array[i] == 1 && array[j] == 0) {
                int temp = array[i];
                array[i] = array[j];
                array[j] = temp;
                i++;
                j--;
            }
            else if(array[i] == 0 && array[j] == 1) {
                i++;
                j--;
            }
            else if(array[i] == 0 && array[j] == 0) {
                i++;
            }
            else if(array[i] == 1 && array[j] == 1){
                j--;
            }
        }

        for(int k : array){
            System.out.println(k);
        }
    }


    public static void moveAllEvenToBegin(int[] array){
        int i = 0;
        int j = array.length - 1;

        while(i < j) {
            if(array[i] % 2 != 0 && array[j] % 2 == 0){
                int temp = array[i];
                array[i] = array[j];
                array[j] = temp;
                i++;
                j--;
            }
            if(array[i] % 2 == 0) {
                i++;
            }
            if(array[j] % 2 != 0) {
                j--;
            }
        }
        for(int k : array){
            System.out.println(k);
        }
    }

    public static int[] sortSquares(int[] array) {
        int i = 0, j = array.length - 1;
        int[] ans = new int[array.length];
        int k = 0;

        while(i <= j) {
            if(Math.abs(array[i]) > Math.abs(array[j])) {
                ans[k++] = array[i] * array[i];
                i++;
            }
            else if(Math.abs(array[i]) < Math.abs(array[j])) {
                ans[k++] = array[j] * array[j];
                j--;
            }
            else if(i == j) {
                ans[k++] = array[i] * array[i];
                i++;
                j--;
            }
            else if(Math.abs(array[i]) == Math.abs(array[j])) {
                ans[k++] = array[i] * array[i];
                ans[k++] = array[j] * array[j];
                i++;
                j--;
            }
        }
        return ans;
    }

    public static int sumOfArrayFromLtoR(int[] array, int l, int r) {
        int sum = 0;

        for(int i = l-1; i < r; i++){  // still work not done watch pref sum video
            sum = sum + array[i];
        }
        return sum;
    }

    public static int[] prefSum(int[] array) {
        int[] ans = new int[array.length];

        for(int i = 0; i < ans.length; i++) {
            ans[i] = array[i];
        }
        for(int i = 1; i < ans.length; i++ ) {
            ans[i] += ans[i-1];
        }
        return ans;
    }

    public static int[] sufSum(int[] array) {
        int[] ans = new int[array.length];
        for(int i = 0; i < ans.length; i++) {
            ans[i] = array[i];
        }

        for(int i = ans.length - 2; i >= 0; i--) {
            ans[i] += ans[i+1];
        }
        return ans;
    }


    public static boolean subArrayWithEqualSum(int[] array) {
        int[] array1 = prefSum(array);
        int[] array2 = sufSum(array);

        for(int i = 0; i < array.length - 1; i++) {
            if(array1[i] == array2[i+1]) {
                return true;
            }
        }
        return false;
    }


    

    public static void main(String[] args) {
        
    }
}