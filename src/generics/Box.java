package generics;

public class Box <T> {
    private T item;
    public Box(){

    }
    public Box(T item){
        this.item= item;
    }

    public void setItem(T item){
        this.item=item;
    }
    public T getItem(){
        return item;
    }

    public static<T> void printArray(T[] array){
        for(T item: array){
            System.out.println(item);
        }
    }

    public static void main(String[] args) {
        Box <String> stringBox =new Box<>();
        stringBox.setItem("Salam");
        System.out.println(stringBox.getItem());

        Box <Integer> integerBox = new Box<>();
        integerBox.setItem(32);
        System.out.println(integerBox.getItem());

        Box <String> stringBox1 = new Box<>("sal");

        String[] names= {"Ayan", "Sefeq", "Agca"};
        Integer[] nums= {1,2,3};
        printArray(names);
        printArray(nums);
    }
}
