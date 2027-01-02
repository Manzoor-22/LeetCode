class Solution {
    public int secondHighest(String s) {
        int largest = -1, sLargest = -1;

        for(char c : s.toCharArray()){
            if(Character.isDigit(c) && (c-'0') > largest){
                sLargest = Math.max(sLargest, largest);
                largest = c-'0';
            }
            else if(Character.isDigit(c) && (c-'0') > sLargest && (c-'0') != largest){
                sLargest = c-'0';
            }
        }

        return sLargest;
    }
}