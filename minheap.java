import java.util.ArrayList;

public class MinHeap {

    private ArrayList<Employee> heap;

    public MinHeap() {
        heap = new ArrayList<>();
    }

    public boolean isEmpty() {
        return heap.isEmpty();
    }

    public int size() {
        return heap.size();
    }

    public void insert(Employee employee) {
        heap.add(employee);
        heapifyUp(heap.size() - 1);
    }

    public Employee deleteMin() {
        if (heap.isEmpty()) {
            return null;
        }

        Employee min = heap.get(0);
        Employee last = heap.remove(heap.size() - 1);

        if (!heap.isEmpty()) {
            heap.set(0, last);
            heapifyDown(0);
        }

        return min;
    }

    public boolean deleteById(int id) {
        for (int i = 0; i < heap.size(); i++) {
            if (heap.get(i).getId() == id) {
                Employee last = heap.remove(heap.size() - 1);

                if (i < heap.size()) {
                    heap.set(i, last);
                    heapifyUp(i);
                    heapifyDown(i);
                }

                return true;
            }
        }

        return false;
    }

    public void displayHeap() {
        if (heap.isEmpty()) {
            System.out.println("Heap is empty.");
            return;
        }

        for (Employee employee : heap) {
            System.out.println(employee);
        }
    }

    public ArrayList<Employee> heapSort() {
        ArrayList<Employee> sorted = new ArrayList<>();
        MinHeap copy = new MinHeap();

        for (Employee employee : heap) {
            copy.insert(employee);
        }

        while (!copy.isEmpty()) {
            sorted.add(copy.deleteMin());
        }

        return sorted;
    }

    private void heapifyUp(int index) {
        while (index > 0) {
            int parentIndex = (index - 1) / 2;

            if (heap.get(index).compareTo(heap.get(parentIndex)) < 0) {
                swap(index, parentIndex);
                index = parentIndex;
            } else {
                break;
            }
        }
    }

    private void heapifyDown(int index) {
        while (true) {
            int leftChild = 2 * index + 1;
            int rightChild = 2 * index + 2;
            int smallest = index;

            if (leftChild < heap.size()
                    && heap.get(leftChild).compareTo(heap.get(smallest)) < 0) {
                smallest = leftChild;
            }

            if (rightChild < heap.size()
                    && heap.get(rightChild).compareTo(heap.get(smallest)) < 0) {
                smallest = rightChild;
            }

            if (smallest != index) {
                swap(index, smallest);
                index = smallest;
            } else {
                break;
            }
        }
    }

    private void swap(int i, int j) {
        Employee temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }
}