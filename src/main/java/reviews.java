public class reviews {
    static public String[] type = {
            "int","int","int","varchar","float","varchar","timestamp","timestamp","intList"
    };
    static public String[] name = {
            "ReviewId","RecipeId","AuthorId","AuthorName","Rating","Review","DateSubmitted","DateModified","Likes"
    };
    // 9 elements in total:
    static public int[] valid = {0,1,2,4,5,6,7};
    // 7 lasted

    public Object[] attributes;

    public reviews(String[] origin_data) {
        attributes = origin_data;
        trans();
    }

    public void trans() {
        for (int i = 0; i < attributes.length; i++) {
            attributes[i] = TypeTrans.trans((String) attributes[i],type[i]);
        }
    }
    public String insertReviews() {
        String sql = "insert into reviews values(";
        for (int i = 0; i < valid.length; i++) {
            sql += attributes[valid[i]] + (i == valid.length - 1 ? "" : ",");
        }
        sql += ");\n";
        return sql;
    }


    public String insertLike_Review() {
        String sql = "";
        for (int i = 0; i < ((String[]) attributes[26]).length; i++) {
            sql += "insert into like_review values(" + attributes[0] + "," + ((String[]) attributes[8])[i] + ");\n";
        }
        return sql;
    }
}
