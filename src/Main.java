import array.MergeInterval;

import java.util.ArrayList;
import java.util.List;


public class Main {

    public static void main(String[] args) {
        Object[] nestedArray = new Object[]{
                "1",
                "2",
                "3",
                new Object[]{
                    "blue", "yellow", "red",
                    new Object[]{"blue", "yellow", "red"}
                },
        };
    }
}
