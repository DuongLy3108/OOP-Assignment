import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Tiny parser for the flat JSON-like lines stored in the data files,
 * e.g. {"pro_id":"p001", "pro_current_price":699.99}.
 */
public final class JsonHelper {
    private JsonHelper() {}

    /** Parses one line into key/value pairs (values are returned without quotes). */
    public static Map<String, String> parse(String line) {
        Map<String, String> map = new LinkedHashMap<>();
        int end = line.lastIndexOf('}');
        int i = line.indexOf('{') + 1;
        if (i <= 0 || end < 0) {
            return map;
        }
        while (i < end) {
            int keyStart = line.indexOf('"', i);
            if (keyStart < 0 || keyStart >= end) break;
            int keyEnd = line.indexOf('"', keyStart + 1);
            int colon = line.indexOf(':', keyEnd);
            if (keyEnd < 0 || colon < 0) break;
            String key = line.substring(keyStart + 1, keyEnd);
            int p = colon + 1;
            while (p < end && line.charAt(p) == ' ') p++;
            String value;
            if (p < end && line.charAt(p) == '"') {
                StringBuilder sb = new StringBuilder();
                int q = p + 1;
                while (q < end && line.charAt(q) != '"') {
                    if (line.charAt(q) == '\\' && q + 1 < end) q++;
                    sb.append(line.charAt(q));
                    q++;
                }
                value = sb.toString();
                i = q + 1;
            } else {
                int e = p;
                while (e < end && line.charAt(e) != ',') e++;
                value = line.substring(p, e).trim();
                i = e + 1;
            }
            map.put(key, value);
        }
        return map;
    }
}
