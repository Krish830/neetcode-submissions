class MedianFinder {
    private PriorityQueue<Integer> leftMaxHeap;  // Lower half (max-heap)
    private PriorityQueue<Integer> rightMinHeap; // Upper half (min-heap)

    public MedianFinder() {
        leftMaxHeap = new PriorityQueue<>(Collections.reverseOrder());
        rightMinHeap = new PriorityQueue<>();
    }

    public void addNum(int num) {
        leftMaxHeap.offer(num);
        rightMinHeap.offer(leftMaxHeap.poll());

        if (rightMinHeap.size() > leftMaxHeap.size()) {
            leftMaxHeap.offer(rightMinHeap.poll());
        }
    }

    public double findMedian() {
        if (leftMaxHeap.size() == rightMinHeap.size()) {
            return ((double) leftMaxHeap.peek() + rightMinHeap.peek()) / 2.0;
        }
        return leftMaxHeap.peek();
    }
}