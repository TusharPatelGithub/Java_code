class Phone {
    String Brand;
    String colour;
    int Ram;
    int Storage;
    public void details(){
        System.out.println("Brand is: " + Brand + " Colour is: "+ colour + "RAM is: " + Ram + " Storage is: " + Storage);

    }
}
public class phone1 {
    public static void main(String[] args) {
        Phone p1=new Phone();
        p1.Brand="Lava";
        p1.Ram=4;
        p1.Storage=64;
        p1.colour="Black";
        Phone p2=new Phone();
        p2.Brand="IQOO";
        p2.Ram=8;
        p2.Storage=128;
        p2.colour="Navvy  blue";
        p1.details();
        p2.details();
        
    }
    
}

















// class Phone {
//     String Brand;
//     String colour;
//     int Ram;
//     int Storage;

//     public void details() {
//         System.out.println("Brand is: " + Brand + " Colour is: " + colour + " RAM is: " + Ram + " Storage is: " + Storage);
//     }
// }

// public class phone {
//     public static void main(String[] args) {
//         Phone p1 = new Phone();
//         p1.Brand = "Lava";
//         p1.Ram = 4;
//         p1.Storage = 64;
//         p1.colour = "Black";

//         Phone p2 = new Phone();
//         p2.Brand = "IQOO";
//         p2.Ram = 8;
//         p2.Storage = 128;
//         p2.colour = "Navy Blue";

//         p1.details();
//         p2.details();
//     }
// }

