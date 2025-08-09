class details{
    String brand;
    String colour;
    int milege;
    public void detail(){
        System.out.println("Brand name: "+ brand +" colour is: "+colour+" Milege: "+milege);
    }
    
}

public class cars {
    public static void main(String[] args) {
        details car1= new details();
        car1.brand="Mercedes ; ";
        car1.colour="Black ; ";
        car1.milege=12;
        details car2= new details();
        car1.detail();
    }
    
}
