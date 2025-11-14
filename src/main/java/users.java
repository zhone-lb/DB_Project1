public class users {
    static public String[] type = {
            "int","varchar","varchar","int","int","int","intList","intList"
    };
    static public String[] name = {
            "AuthorId","AuthorName","Gender","Age","Followers","Following","FollowerUsers","FollowingUsers"
    };
    // 8 elements in total:
    static public int[] valid = {0,1,2,3};
    // 4 lasted

    public Object[] attributes;

    public users(String[] origin_data) {
        attributes = origin_data;
        trans();
    }

    public void trans() {
        for (int i = 0; i < attributes.length; i++) {
            attributes[i] = TypeTrans.trans((String) attributes[i],type[i]);
        }
    }
    public String insertUsers() {
        String sql = "insert into users values(";
        for (int i = 0; i < valid.length; i++) {
            sql += attributes[valid[i]] + (i == valid.length - 1 ? "" : ",");
        }
        sql += ");\n";
        return sql;
    }
    public String insertFollow() {
        String sql = "";
        for (int i = 0; i < ((String[]) attributes[7]).length; i++) {
            sql += "insert into follow values(" + attributes[0] + "," + ((String[]) attributes[7])[i] + ");\n";
        }
        return sql;
    }
}
