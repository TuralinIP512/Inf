public class CacheTest{
    public static void main(String[] args){
        //creating of cache
        Cache<String> cache = new Cache<>(3);
        System.out.println("Cache size: " + cache.size());

        //adding elements
        cache.add("User_1");
        cache.add("User_2");
        cache.add("User_3");
        System.out.println("Three elements were added");
        System.out.println("Cache size: " + cache.size());
        System.out.println("First element : " + cache.getFirst());
        System.out.println("Last element : " + cache.getLast() + "\n");

        //exceeding of max size
        cache.add("User_4");
        System.out.println("Fourth element was added");
        System.out.println("Cache size: " + cache.size());
        System.out.println("First element : " + cache.getFirst());
        System.out.println("Last element : " + cache.getLast() + "\n");

        //removing element
        System.out.println("Deleting 'User_3': " + cache.remove("User_3"));
        System.out.println("Cache size: " + cache.size());
        System.out.println("First element : " + cache.getFirst());
        System.out.println("Last element : " + cache.getLast() + "\n");

        //checkimg of existing
        System.out.println("Exists 'User_2': " + cache.exists("User_2"));
        System.out.println("Exists 'User_3': " + cache.exists("User_3") + "\n");

        //access with the index
        System.out.println("Current cache:");
        for (int i = 0; i < cache.size(); i++) {
            System.out.println("Index " + i + ": " + cache.getItemByIndex(i));
        }
    }
}