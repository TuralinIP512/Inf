import java.util.LinkedList;

public class Cache<T>{
    private final LinkedList<T> elements;
    private final int maxSize; //max amount of elements in cache

    public Cache(int maxSize){
        if(maxSize <= 0){
            throw new IllegalArgumentException("Size of cache must be bigger than 0");
        }
        this.maxSize = maxSize;
        this.elements = new LinkedList<>();
    }

    //it adds element in cache
    public void add(T element){
        if (element == null) {
            throw new NullPointerException("Element cannot be null");
        }

        elements.addLast(element);

        //delete the oldesrt element if max size is exceeded
        if(elements.size() > maxSize){
            elements.removeFirst();
        }
    }

    public boolean remove(T item){
        if (item == null) {
            throw new NullPointerException("Element cannot be null");
        }
        return elements.remove(item);
    }
}