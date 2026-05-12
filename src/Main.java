import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.Vector;




public class Main {

    static double SumOfDistances (Vector<Star> v, int i){
        double sum = 0;
        for (int j = 0; j < v.size(); j++) {
            sum += Math.sqrt(Math.pow((v.get(j).getX() - v.get(i).getX()), 2)  + Math.pow((v.get(j).getY() - v.get(i).getY()), 2));
        }
        return sum;
    }

    static double DistanceBeetwen2Stars(Star a, Star b){
        return Math.sqrt(Math.pow((a.getX() - b.getX()), 2)  + Math.pow((a.getY() - b.getY()), 2));
    }


    static Star StringToStar(String data) {
        double x1 = 0;
        double y1 =0;
        String color1 = "";
        String size1 = "";
        int param = 0;
        int x1_end = 0;
        boolean burmalda = true;
        char[] charArray = data.toCharArray();
        for (int i = 0; i < charArray.length; i++) {
            if (charArray[i] == '\t' && param == 0) {
                x1 = Double.parseDouble(data.substring(0, i - 1).replace(',', '.'));
                param++;
                x1_end = i;
                burmalda = false;
            }

            if (charArray[i] == '\t' && param == 1 && burmalda) {
                y1 = Double.parseDouble(data.substring(x1_end + 1, i - 1).replace(',', '.'));
                color1 = data.substring(i + 1, i + 2);
                size1 = data.substring(i + 3, charArray.length);
            }
            burmalda = true;
        }

        return new Star(x1, y1, color1, size1);
    }

    public static void main(String[] args) {

        Vector<Star> vector1 = new Vector<>();

        try {
            File myFile = new File("C:\\Users\\romasap.26\\Downloads\\clast41A.txt");
            Scanner reader = new Scanner(myFile);
            while (reader.hasNextLine()) {
                String data = reader.nextLine();
                vector1.add(StringToStar(data));
                //System.out.println(data);
            }
            reader.close();
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
        /*
        for (int i = 0; i < vector1.size(); i++) {
            System.out.println(vector1.get(i).toString());
        }
        */
        Vector<Star> constalation1 = new Vector<>();
        Vector<Star> constalation2 = new Vector<>();
        constalation1.add (vector1.get(0));
        Star s = vector1.get(0);

        for (int i = 1; i < vector1.size(); i++) {
            if (DistanceBeetwen2Stars(s, vector1.get(i)) < Math.sqrt(18)){
                constalation1.add(vector1.get(i));
            }
            else{
                constalation2.add(vector1.get(i));
            }
        }


        System.out.println("");


        double min = 10000000;
        int minIndex = 0;
        for (int i = 0; i < constalation1.size(); i++) {
            if(min > SumOfDistances(constalation1, i)){
                minIndex = i;
                min = SumOfDistances(constalation1, i);
                //System.out.println(SumOfDistances(vector1, i));
                //System.out.println(i);
            }
        }
        double x_centr_de_constalation1 = constalation1.get(minIndex).getX();
        double y_centr_de_constalation1 = constalation1.get(minIndex).getY();
        System.out.println(x_centr_de_constalation1);
        System.out.println(y_centr_de_constalation1);

        System.out.println("");

        min = 10000000;
        minIndex = 0;
        for (int i = 0; i < constalation2.size(); i++) {
            if(min > SumOfDistances(constalation2, i)){
                minIndex = i;
                min = SumOfDistances(constalation2, i);
                //System.out.println(SumOfDistances(vector1, i));
                //System.out.println(i);
            }
        }
        double x_centr_de_constalation2 = constalation2.get(minIndex).getX();
        double y_centr_de_constalation2 = constalation2.get(minIndex).getY();
        System.out.println(x_centr_de_constalation2);
        System.out.println(y_centr_de_constalation2);

        System.out.println("");
        System.out.println(constalation1.size());
        System.out.println(constalation2.size());
        }
    }

