class Solution {
    public static int getMaxArea(int arr[]) {
        // your code here
        int[] leftMinIndex = new int[arr.length];
        int[] rightMinIndex =  new int[arr.length];
        
        // find min on left side
        Stack<Integer> left = new Stack<Integer>();
        for(int i = 0; i<arr.length; i++)
        {
            int height = arr[i];
            while( !left.isEmpty() && arr[left.peek()] >= height)
            {
                left.pop();
            }
            leftMinIndex[i] = left.isEmpty()?-1:left.peek();
            left.push(i);
        }
        
        // find min on right side
        Stack<Integer> right = new Stack<Integer>();
        
        for(int i = arr.length - 1; i>=0;i--)
        {
            int height = arr[i];
            while( !right.isEmpty() && arr[right.peek()] >= height)
            {
                right.pop();
            }
            rightMinIndex[i] = right.isEmpty()?arr.length:right.peek();
            right.push(i);
        }
        
        int result = 0;
        // for each point check the maxPossible histogram size
        for(int i = 0; i<arr.length;i++)
        {
            int l = leftMinIndex[i], r = rightMinIndex[i];
            result = Math.max((r-l-1)*arr[i], result);
        }
        return result;
    }
}

