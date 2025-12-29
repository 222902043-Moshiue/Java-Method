public class Bike {
    String band_name,model,color;
    int cc,price;
    void Setvalue(String n,String m,String c,int ci,int p){
        band_name=n;
        model=m;
        color=c;
        cc=ci;
        price=p;
    
    }

    void printinformation(){
        System.out.println("Name :"+band_name);
        System.out.println("Model :"+model);
        System.out.println("Color :"+color);
        System.out.println("CC :"+cc);
        System.out.println("Price :"+price);
        System.out.println();
    }
public static void main(String[] args) {
    System.out.println("Lets talk about Bike");

     Bike b1=new Bike();
     b1.Setvalue("Yamaha", "FZS", "Red", 150, 243000);
     b1.printinformation();

     Bike b2=new Bike();
     b2.Setvalue("Suzuki", "Gixxer", "Black", 150, 210000);
     b2.printinformation();

     Bike b3=new Bike();
     b3.Setvalue("Honda", "Hornet", "Orange", 160, 225000);
     b3.printinformation();

    }
}
