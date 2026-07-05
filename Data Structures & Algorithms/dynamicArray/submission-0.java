class DynamicArray {

    private int[] array;
    private int size;

    public DynamicArray(int capacity) {
        if (capacity >= 0)
            array = new int[capacity];
    }

    public int get(int i) {
        return array[i];
    }

    public void set(int i, int n) {
        array[i] = n;
    }

    public void pushback(int n) {
        if (array.length == size)
            resize();

        array[size++] = n;
    }

    public int popback() {
        int temp = array[--size];
        array[size] = 0;
        return temp;
    }

    private void resize() {
        int[] newArray = new int[array.length * 2];
        System.arraycopy(array, 0, newArray, 0, size);
        this.array = newArray;
    }

    public int getSize() {
        return size;
    }

    public int getCapacity() {
        return array.length;
    }
}
