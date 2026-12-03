class Solution {
    public int[] twoSum(int[] numbers, int target) {

        int i = 0, j = numbers.length-1, currSum;

        while( i < j){

            currSum = numbers[i] + numbers[j];
            if( currSum == target ) {
                break;
            } else if( currSum < target ) { 
                i++;
            } else {
                j--;
            }

        }

        return new int[]{i+1, j+1};
        
    }
}
