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

    
}