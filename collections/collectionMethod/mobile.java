import java.util.*;

class mobile {
    String brand;
    Double price;
    String model;


    mobile(String brand, Double price, String model){
        this.brand = brand;
        this.price = price;
        this.model = model;

    }
    @Override
    public String toString(){
        return "Brand: "+brand+" Price: "+price+" Model: "+model;
    }
    static class Sortbrand implements Comparator<mobile>{
        public int compare(mobile m1, mobile m2){
            return m1.brand.compareTo(m2.brand);
        
        }
    }
     class Sortprice implements Comparator<mobile>{
        public int compare(mobile m1, mobile m2){
            return m1.price.compareTo(m2.price);
        
        }
    }
     class Sortmodel implements Comparator<mobile>{
        public int compare(mobile m1, mobile m2){
            return m1.model.compareTo(m2.model);
        
        }
    }
}
class mobileDriver{
    public static void main(String[] args) {
        TreeSet<Mobile> brandSet = new TreeSet<>(new Comparator<Mobile>() ;
        mobiles.add(new mobile("Realme", 15000.21 ,"realme 12x"));
        mobiles.add(new mobile("Samsung", 45000.10, "Galaxy S21"));
        mobiles.add(new mobile("Google", 30000.00, "Pixel 6"));
        mobiles.add(new mobile("OnePlus", 40000.00, "OnePlus 9"));
         mobiles mobile = new mobile("brand", 0.0, "model");
         
       

       
    }  
}






//  System.out.println("Sorting by brand:");
//         Collections.sort(mobiles, new mobile().new Sortbrand());
//         for (mobile m : mobiles) {
//             System.out.println(m);
//         }

//         System.out.println("\nSorting by price:");
//         Collections.sort(mobiles, new mobile().new Sortprice());
//         for (mobile m : mobiles) {
//             System.out.println(m);
//         }

//         System.out.println("\nSorting by model:");
//         Collections.sort(mobiles, new mobile().new Sortmodel());
//         for (mobile m : mobiles) {
//             System.out.println(m);
//         }
