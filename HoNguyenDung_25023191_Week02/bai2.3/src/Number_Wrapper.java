//Number_Wrapper
public class Number_Wrapper {

    public int value;

    public Number_Wrapper(int n){
        this.value = n;
    }

    public void swap(Number_Wrapper other){
        int temp = this.value;
        this.value = other.value;
        other.value = temp;
    }
 

    public static void main(String[] args) {

        System.out.println("---TESTING---");
        Number_Wrapper n1 = new Number_Wrapper(5);
        Number_Wrapper n2 = new Number_Wrapper(10);
        n1.swap(n2);
        System.out.println("n1 = 5, n2 = 10 --> " + "n1 = " + n1.value + " , " +"n2 : " + n2.value);
    }
}