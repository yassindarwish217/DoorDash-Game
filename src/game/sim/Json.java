package game.sim;

import java.util.Iterator;
import java.util.Locale;
import java.util.Map;

/** Minimal JSON writer for maps, lists, strings, numbers and booleans. Avoids a dependency. */
final class Json {
    private Json() {}

    static String write(Object value) {
        StringBuilder out = new StringBuilder();
        write(out, value, 0);
        return out.append('\n').toString();
    }

    private static void write(StringBuilder out, Object value, int depth) {
        if (value == null) out.append("null");
        else if (value instanceof String) quote(out, (String) value);
        else if (value instanceof Double || value instanceof Float) {
            double d = ((Number) value).doubleValue();
            out.append(Double.isFinite(d) ? String.format(Locale.ROOT, "%.4f", d) : "null");
        } else if (value instanceof Number || value instanceof Boolean) out.append(value);
        else if (value instanceof Enum) quote(out, ((Enum<?>) value).name());
        else if (value instanceof Map) {
            Iterator<? extends Map.Entry<?, ?>> it = ((Map<?, ?>) value).entrySet().iterator();
            out.append('{');
            while (it.hasNext()) {
                Map.Entry<?, ?> entry = it.next();
                newline(out, depth + 1);
                quote(out, String.valueOf(entry.getKey()));
                out.append(": ");
                write(out, entry.getValue(), depth + 1);
                if (it.hasNext()) out.append(',');
            }
            newline(out, depth);
            out.append('}');
        } else if (value instanceof Iterable) {
            Iterator<?> it = ((Iterable<?>) value).iterator();
            out.append('[');
            while (it.hasNext()) {
                newline(out, depth + 1);
                write(out, it.next(), depth + 1);
                if (it.hasNext()) out.append(',');
            }
            newline(out, depth);
            out.append(']');
        } else if (value instanceof int[]) {
            int[] array = (int[]) value;
            out.append('[');
            for (int i = 0; i < array.length; i++) out.append(i == 0 ? "" : ", ").append(array[i]);
            out.append(']');
        } else quote(out, value.toString());
    }

    private static void newline(StringBuilder out, int depth) {
        out.append('\n');
        for (int i = 0; i < depth; i++) out.append("  ");
    }

    private static void quote(StringBuilder out, String text) {
        out.append('"');
        for (char c : text.toCharArray()) {
            if (c == '"' || c == '\\') out.append('\\').append(c);
            else if (c == '\n') out.append("\\n");
            else if (c < 0x20) out.append(String.format(Locale.ROOT, "\\u%04x", (int) c));
            else out.append(c);
        }
        out.append('"');
    }
}
