public class recipes{
    static public String[] type = {
            "int","varchar","int","varchar","interval","interval","interval","timestamp",
            "varchar","varchar","strList","strList","float",
            "int","float","float","float","float","float",
            "float","float","float","float","varchar","varchar",
            "strList","intList"
    };
    static public String[] name = {
            "RecipeId","Name","AuthorId","AuthorName","CookTime","PrepTime","TotalTime","DatePublished",
            "Description","RecipeCategory","Keywords","RecipeIngredientParts","AggregatedRating",
            "ReviewCount","Calories","FatContent","SaturatedFatContent","CholesterolContent","SodiumContent",
            "CarbohydrateContent","FiberContent","SugarContent","ProteinContent","RecipeServings","RecipeYield",
            "RecipeInstructions","FavoriteUsers"
    };
    // 27 elements in total:
    static public int[] valid = {
            0,1,2,4,5,
            7,8,9,14,15,
            16,17,18,19,20,
            21,22,23,24
    };
    // 19 lasted

    public Object[] attributes;

    public recipes(String[] origin_data) {
        attributes = origin_data;
        trans();
    }

    public void trans() {
        for (int i = 0; i < attributes.length; i++) {
            attributes[i] = TypeTrans.trans((String) attributes[i],type[i]);
        }
    }
    public String insertRecipes() {
        String sql = "insert into recipes values(";
        for (int i = 0; i < valid.length; i++) {
            sql += attributes[valid[i]] + (i == valid.length - 1 ? "" : ",");
        }
        sql += ");\n";
        return sql;
    }
    public String insertKeyword() {
        String sql = "";
        for (int i = 0; i < ((String[]) attributes[10]).length; i++) {
            sql += "insert into keyword values(" + attributes[0] + "," + ((String[]) attributes[10])[i] + ");\n";
        }
        return sql;
    }

    public String insertIngredient() {
        String sql = "";
        for (int i = 0; i < ((String[]) attributes[11]).length; i++) {
            sql += "insert into ingredient values(" + attributes[0] + "," + ((String[]) attributes[11])[i] + ");\n";
        }
        return sql;
    }

    public String insertInstructions() {
        String sql = "";
        for (int i = 0; i < ((String[]) attributes[25]).length; i++) {
            sql += "insert into instructions values(" + attributes[0] + "," + ((String[]) attributes[25])[i] + ");\n";
        }
        return sql;
    }

    public String insertLike_Recipe() {
        String sql = "";
        for (int i = 0; i < ((String[]) attributes[26]).length; i++) {
            sql += "insert into like_recipe values(" + attributes[0] + "," + ((String[]) attributes[26])[i] + ");\n";
        }
        return sql;
    }
}
