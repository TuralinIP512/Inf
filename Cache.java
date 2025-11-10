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

    //cache size
    public int size() {
        return elements.size();
    }

    //it adds element in cache
    public void add(T item){
        if (item == null) {
            throw new NullPointerException("Element cannot be null");
        }

        elements.addLast(item);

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

    public boolean exists(T item){
        if (item == null) {
            throw new NullPointerException("Element cannot be null");
        }
        return elements.contains(item);
    }

    public T getFirst(){
        if(elements.isEmpty()){
            return null;
        }
        return elements.getFirst();
    }

    public T getLast(){
        if(elements.isEmpty()){
            return null;
        }
        return elements.getLast();
    }

    public T getItemByIndex(int i){
        if(i < 0 || i >= elements.size()){
            return null;
        }
        return elements.get(i);
    }
}