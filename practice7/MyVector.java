public class MyVector {
    private Object[] data;
    private int size;

    public MyVector() {
        this.data = new Object[10]; 
        this.size = 0;
    }

    public int getSize() {
        return size;
    }

    public int getCapacity() {
        return data.length;
    }

    public void add(Object element) {
        ensureCapacity();
        data[size] = element;
        size++;
    }

    public void add(int index, Object element) {
        if (index < 0 || index > size) {
            System.out.println("Помилка: Індекс поза межами!");
            return;
        }
        
        ensureCapacity();

        for (int i = size; i > index; i--) {
            data[i] = data[i - 1];
        }

        data[index] = element;
        size++;
    }

    public Object get(int index) {
        if (index < 0 || index >= size) {
            System.out.println("Помилка: Невірний індекс!");
            return null;
        }
        return data[index];
    }

    public void remove(int index) {
        if (index < 0 || index >= size) {
            System.out.println("Помилка: Неможливо видалити!");
            return;
        }

        for (int i = index; i < size - 1; i++) {
            data[i] = data[i + 1];
        }

        data[size - 1] = null;
        size--;
    }

    public void clear() {
        data = new Object[10];
        size = 0;
    }

    private void ensureCapacity() {
        if (size == data.length) {
            int newCapacity = data.length * 2;
            Object[] newData = new Object[newCapacity];
            
            for (int i = 0; i < data.length; i++) {
                newData[i] = data[i];
            }
            data = newData;
        }
    }

    public void print() {
        System.out.print("[ ");
        for (int i = 0; i < size; i++) {
            System.out.print(data[i] + " ");
        }
        System.out.println("] (size: " + size + ", capacity: " + data.length + ")");
    }
}