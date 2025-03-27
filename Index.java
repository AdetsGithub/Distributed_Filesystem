import java.util.ArrayList;

public class Index {
    public static final int STATUS_STORING = 1;
    public static final int STATUS_STORED = 2;
    public static final int STATUS_REMOVING = 3;
    public static final int STATUS_REMOVED = 4;

    ArrayList<String> fileNames = new ArrayList<>();
    ArrayList<Integer> fileStatus = new ArrayList<>();
}
