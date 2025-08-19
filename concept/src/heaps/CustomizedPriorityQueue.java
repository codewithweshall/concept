package heaps;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class CustomizedPriorityQueue <T> {

    private List<T> heap = new ArrayList<>();
    private Comparator<T> comparator;

    public CustomizedPriorityQueue(Comparator<T> comp) {
        this.comparator = comp;
    }

    private void swap(int i, int j) {
        T tmp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, tmp);
    }

    private void heapifyUp(int index) {
        while (index > 0) {
            int parent = (index - 1) / 2;
            if (comparator.compare(heap.get(index), heap.get(parent)) < 0) {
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

            if (left < size && comparator.compare(heap.get(left), heap.get(smallest)) < 0)
                smallest = left;
            if (right < size && comparator.compare(heap.get(right), heap.get(smallest)) < 0)
                smallest = right;

            if (smallest != index) {
                swap(index, smallest);
                index = smallest;
            } else break;
        }
    }

    public void offer(T val) {
        heap.add(val);
        heapifyUp(heap.size() - 1);
    }

    public T peek() {
        return heap.isEmpty() ? null : heap.get(0);
    }

    public T poll() {
        if (heap.isEmpty()) return null;
        T root = heap.get(0);
        T last = heap.remove(heap.size() - 1);
        if (!heap.isEmpty()) {
            heap.set(0, last);
            heapifyDown(0);
        }
        return root;
    }

    public boolean remove(T val) {
        int index = heap.indexOf(val);
        if (index == -1) return false;

        T last = heap.remove(heap.size() - 1);
        if (index < heap.size()) {
            heap.set(index, last);
            heapifyUp(index);
            heapifyDown(index);
        }
        return true;
    }

    public boolean isEmpty() {
        return heap.isEmpty();
    }

    public int size() {
        return heap.size();
    }

    public void clear() {
        heap.clear();
    }


    public static void main(String[] args) {
        Comparator<Integer> maxComp = (a, b) -> b - a; // Max-heap
        CustomizedPriorityQueue<Integer> pq = new CustomizedPriorityQueue<>(maxComp);

        pq.offer(10);
        pq.offer(5);
        pq.offer(20);
        System.out.println(pq.peek()); // 20
        pq.poll();                     // removes 20
        System.out.println(pq.peek()); // 10
        pq.remove(10);
        System.out.println(pq.peek()); // 5
    }


}


