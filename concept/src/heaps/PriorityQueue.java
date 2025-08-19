package heaps;

import java.util.ArrayList;
import java.util.List;

public class PriorityQueue {
    private List<Integer> heap = new ArrayList<>();

    private void swap(int i, int j) {
        int tmp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, tmp);
    }

    private void heapifyUp(int index) {
        while (index > 0) {
            int parent = (index - 1) / 2;
            if (heap.get(index) < heap.get(parent)) {
                swap(index, parent);
                index = parent;
            } else break;
        }
    }

    private void heapifyDown(int index) {
        int size = heap.size();
        while (index < size) {
            int left = 2 * index + 1;
            int right = 2 * index + 2;
            int smallest = index;

            if (left < size && heap.get(left) < heap.get(smallest)) smallest = left;
            if (right < size && heap.get(right) < heap.get(smallest)) smallest = right;

            if (smallest != index) {
                swap(index, smallest);
                index = smallest;
            } else break;
        }

    }
    public void push(int val) {
        heap.add(val);
        heapifyUp(heap.size() - 1);
    }


    public Integer peek() {
        return heap.isEmpty() ? null : heap.get(0);
    }

    public Integer pop() {
        if (heap.isEmpty()) return null;
        int min = heap.get(0);
        int last = heap.remove(heap.size() - 1);
        if (!heap.isEmpty()) {
            heap.set(0, last);
            heapifyDown(0);
        }
        return min;
    }

    public void clear() {
        heap.clear();
    }
    public boolean remove(int val) {
        int index = heap.indexOf(val);
        if (index == -1) return false;

        int last = heap.remove(heap.size() - 1);
        if (index < heap.size()) {
            heap.set(index, last);
            heapifyUp(index);
            heapifyDown(index);
        }
        return true;
    }

    public int size() {
        return heap.size();
    }

    public static void main(String[] args) {
        PriorityQueue pq = new PriorityQueue();
        pq.push(10);
        pq.push(5);
        pq.push(20);
        System.out.println(pq.peek()); // 5
        pq.pop();                      // removes 5
        System.out.println(pq.peek()); // 10
        pq.remove(10);
        System.out.println(pq.peek()); // 20
    }
}
