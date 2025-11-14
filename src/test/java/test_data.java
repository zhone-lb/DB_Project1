import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class test_data {
    public static void test() {
        FileReader fileReader = null;
        try {
            fileReader = new FileReader("src//main//resources//data//recipes.csv");
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
        Scanner sc = new Scanner(fileReader);
        FileWriter fileWriter;
        try {
            fileWriter = new FileWriter("src//main//resources//data//test_data.csv");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        for (int i = 0; i < 100; i++) {
            try {
                fileWriter.write(sc.nextLine() + '\n');
                fileWriter.flush();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
    public static void main(String[] args) {
//        ArrayList<String[]> list = new ArrayList<>();
//        CsvToAttributes.trans("src//main//resources//data//test_data.csv",list,100);
//        for (int i = 0; i < list.size(); i++) {
//            for (int j = 0; j < list.get(i).length; j++) {
//                System.out.printf(list.get(i)[j] + ",");
//            }
//            System.out.println("\n");
//            System.out.println(list.get(i).length);
//            System.out.println("\n");
//        }
        test();
//        for (int i = 0; i < 10; i++) {
//            String name, type;
//            Scanner sc = new Scanner(System.in);
//            name = "c(\"EGG WASH 1 Egg, large 1 tsp Water In the bowl of an electric mixer fitted with the paddle attachment blend the flour, the sugar, the baking powder, and the salt until the mixture is combined well.\", \"In a small bowl, whisk together the whole eggs, the yolks, the vanilla and the almond extract, add the mixture to the flour mixture, beating until a dough is formed, and stir in the almonds.\", \"Turn the dough out onto a lightly floured surface, knead it several times, and divide it into fourths.\", \n" +
//                    "\"Working on 2 large buttered and floured baking sheets, with floured hands form each piece of dough into a flattish log 11 inches long and 2 inches wide, arrange the logs at least 3 inches apart on the sheets, and brush them with the egg wash.\", \"Bake the logs in a preheated 350F oven for 35 minutes and let them cool on the baking sheets on racks for 10 minutes.\", \"On a cutting board, cut the logs crosswise on the diagonal into 3/4\\\" inch slices, arrange them the biscotti, cut sides down, on the baking sheets, and bake them in the 350F oven for 5 to 7 minutes on each side, or until they are pale golden.\", \n" +
//                    "\"Transfer the biscotti to racks to cool and store them in airtight containers.\") "; type = "strList";
//            if(!type.contains("List")) System.out.println(TypeTrans.trans(name,type));
//            else {
//                String[] list = (String[]) TypeTrans.trans(name,type);
//                for (int j = 0; j < list.length; j++) {
//                    System.out.printf(list[j] + ",");
//                }
//                System.out.println();
//            }
//        }
    }
}
