import com.opencsv.bean.CsvBindByName;

public class recipes {
    @CsvBindByName
    private String RecipeId, Name, AuthorId, AuthorName, CookTime, PrepTime, TotalTime;
}
