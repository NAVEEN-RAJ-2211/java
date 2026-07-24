class Box{
    Object value;
    public void set(Object value){
        this.value=value;
    }
    public Object get(){
        return value;
    }
}
// import java.util.Arraylist;
public class GenericsEx {
    public static void main(String[]args){
        Box b=new Box();
        b.set("hello");
        String s=(String)b.get();
        System.out.println(b.get());
    //     Arraylist list=new Arraylist();
    //     list.add(10);
    //     list.add("hello");
    //
    }  
}
