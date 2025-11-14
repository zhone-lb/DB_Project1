import java.sql.Timestamp;

public class TypeTrans {

    public static Object trans(String str, String type) {
        if(str.isEmpty()) return str;
        switch (type) {
            case "int" : return Integer.valueOf(str);
            case "float" : return Float.valueOf(str);
            case "varchar" : return "\"" + str + "\"";
            case "timestamp" :
                str = str.replace('T',' ');
                str = str.replace('Z',' ');
                return Timestamp.valueOf(str);
            case "interval" :
                int day = 0, hour = 0, minute = 0, second = 0;
                for (int i = 1, j = 0; i < str.length(); i++) {
                    if(str.charAt(i) >= 'A' && str.charAt(i) <= 'Z') {
                        if(i - j > 1) {
                            switch (str.charAt(i)) {
                                case 'D': day = Integer.parseInt(str.substring(j + 1, i - 1)); break;
                                case 'H': hour = Integer.parseInt(str.substring(j + 1, i - 1)); break;
                                case 'M': minute = Integer.parseInt(str.substring(j + 1, i - 1)); break;
                                case 'S': second = Integer.parseInt(str.substring(j + 1, i - 1)); break;
                                default:
                            }
                        }
                        j = i;
                    }
                }
                return day + " " + hour + ":" + minute + ":" + second;
            case "intList" :
                str = str.replace('\"',' ');
                return str.split(",");
            case "strList" :
                str = str.trim();
                str = str.replace("\n","");
                str = str.substring(3, str.length() - 3);
                String[] strList = str.split("\",\"");
                for (int i = 0; i < strList.length; i++) {
                    strList[i] = "\"" + strList[i] + "\"";
                }
                return strList;
            default : return " ";
        }
    }
}
