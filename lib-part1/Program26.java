interface Task{
    void process();
}
public class Program26{
    public static void main(){
        Task task = new Task(){
            @Override
            public void process(){
                System.out.println("Hi!");
            }
        };
        task.process();
    }
}