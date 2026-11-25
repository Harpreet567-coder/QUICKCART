package quickkart.util;
import java.util.*;
public class CollectionUtil {
    public static <T> List<T> uniqueList(List<T> values){ LinkedHashSet<T> set=new LinkedHashSet<T>(values); return new ArrayList<T>(set); }
    public static <T extends Comparable<T>> void sort(List<T> values){ Collections.sort(values); }
}
