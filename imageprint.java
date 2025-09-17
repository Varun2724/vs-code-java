import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;


public class imageprint {
    public static void main(String[] args) {
        try{
            File file = new File("D:\\OIP.jpeg");
            BufferedImage image = ImageIO.read(file);
            for (int i = 0; i < image.getHeight(); i++){
                for (int j = 0; j < image.getWidth(); j++){
                    Color color = new Color(image.getRGB(j,i));
                    if(color.getRed()==0 && color.getGreen()==0 && color.getBlue()==0)
                    {
                        System.out.print("@ ");

                    }
                    else{ 
                        System.out.print(" ");
                    }
                } System.out.println();
            }
        } catch (Exception e) {
            System.out.println("SOMETHING WENT WRONG");
        }
    } 
    
}
// int sq = num * num;
//         int temp = num;
//         int count = 0;
//         while (temp > 0) {
//             temp = temp / 10;
//             count++;
//         }
//         int last = sq % (int) Math.pow(10, count);
//         if (num == last) {
//             System.out.println(num + " is automorphic number");
//         } else {
//             System.out.println(num + " is not automorphic number");
//         }
