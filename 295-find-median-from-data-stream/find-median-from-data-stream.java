class MedianFinder {
    PriorityQueue<Integer>minheap;
    PriorityQueue<Integer>maxheap;


    public MedianFinder() {
       minheap=new PriorityQueue<>(); //inc
       maxheap=new PriorityQueue<>((a,b)->b-a); //dec order
    }
    
    public void addNum(int num) {//TC is O(n) a
        //first add the number in maxheap
        maxheap.offer(num);
        //we need to check if maxheap ka largest element is <= minheap ka smallest element so we are checking if this is getting violated
        if(!maxheap.isEmpty() && !minheap.isEmpty() && maxheap.peek()>minheap.peek()){
            int val=maxheap.poll();
            minheap.offer(val); //we will remove that value from max heap and put it in minheap
        }
        //size check-if it is greater than 1 we remove element from maxheap and put it in minheap and viceversa
        if(maxheap.size()>minheap.size()+1){
            int val=maxheap.poll();
            minheap.offer(val);
        }
            if(minheap.size()>maxheap.size()+1){
            int val=minheap.poll();
            maxheap.offer(val);
        }
    }
    
    public double findMedian() { //time complexity is O(1) in peek operation in heaps
        if(maxheap.size()>minheap.size()){
            return maxheap.peek();
        }else if(minheap.size()>maxheap.size()){
            return minheap.peek();
        }else{
            return (maxheap.peek()+minheap.peek())/2.0;
        }
    }
}

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */
