package quickkart.util;
public class StringUtil {
    public static String clean(String value){ return value==null ? "" : value.trim(); }
    public static String orderLabel(int id){ StringBuilder b=new StringBuilder("QK-"); b.append(id); return b.toString(); }
}
