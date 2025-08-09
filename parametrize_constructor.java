class a{
    int x,y;
    a(int z,int b){
        x=z;
        y=b;

    }
    void display(){
        System.out.println(x+" "+y);
    }
}
public class parametrize_constructor {
    public static void main(String[] args) {
        a r=new a(100,200);
    r.display();

    }

    
}