class DynamicArray {

    private int[] arr;
    int last;

    public DynamicArray(int capacity) {
        this.arr = new int[capacity];
        this.last = -1;
    }

    public int get(int i) {
        if (i >= arr.length || i < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        return arr[i];
    }

    public void set(int i, int n) {
        if (i >= arr.length || i < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        arr[i] = n;
    }

    public void pushback(int n) {
        if (last == arr.length-1) {
            resize();
        }
        arr[last+1] = n;
        last += 1;
    }

    public int popback() {
        last -= 1;
        return arr[last+1];
    }

    private void resize() {
        // Double the capacity
        int[] arr_2 = new int[arr.length * 2];
        System.arraycopy(arr, 0, arr_2, 0, arr.length);
        this.arr = arr_2;
    }

    public int getSize() {
        return last+1;
    }

    public int getCapacity() {
        return arr.length;
    }
}