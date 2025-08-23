package jm3;

import java.nio.charset.Charset;
import java.util.Locale;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import lm3.C44387c;

/* compiled from: HttpMediaType.java */
/* renamed from: jm3.c */
/* loaded from: classes10.dex */
public final class C37320c {

    /* renamed from: e */
    public static final Pattern f143327e = Pattern.compile("[\\w!#$&.+\\-\\^_]+|[*]");

    /* renamed from: f */
    public static final Pattern f143328f = Pattern.compile("[\\p{ASCII}&&[^\\p{Cntrl} ;/=\\[\\]\\(\\)\\<\\>\\@\\,\\:\\\"\\?\\=]]+");

    /* renamed from: g */
    public static final Pattern f143329g = Pattern.compile("\\s*([^\\s/=;\"]+)/([^\\s/=;\"]+)\\s*(;.*)?", 32);

    /* renamed from: h */
    public static final Pattern f143330h;

    /* renamed from: a */
    public String f143331a = "application";

    /* renamed from: b */
    public String f143332b = "octet-stream";

    /* renamed from: c */
    public final SortedMap<String, String> f143333c = new TreeMap();

    /* renamed from: d */
    public String f143334d;

    static {
        StringBuilder sb4 = new StringBuilder();
        sb4.append("\"([^\"]*)\"");
        sb4.append("|");
        sb4.append("[^\\s;\"]*");
        f143330h = Pattern.compile("\\s*;\\s*([^\\s/=;\"]+)=(" + sb4.toString() + ")");
    }

    public C37320c(String str) {
        m111554c(str);
    }

    /* renamed from: h */
    public static boolean m111550h(String str) {
        return f143328f.matcher(str).matches();
    }

    /* renamed from: i */
    public static String m111551i(String str) {
        return "\"" + str.replace("\\", "\\\\").replace("\"", "\\\"") + "\"";
    }

    /* renamed from: a */
    public String m111552a() {
        String str = this.f143334d;
        if (str != null) {
            return str;
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.f143331a);
        sb4.append('/');
        sb4.append(this.f143332b);
        SortedMap<String, String> sortedMap = this.f143333c;
        if (sortedMap != null) {
            for (Map.Entry<String, String> entry : sortedMap.entrySet()) {
                String value = entry.getValue();
                sb4.append("; ");
                sb4.append(entry.getKey());
                sb4.append("=");
                if (!m111550h(value)) {
                    value = m111551i(value);
                }
                sb4.append(value);
            }
        }
        String string = sb4.toString();
        this.f143334d = string;
        return string;
    }

    /* renamed from: b */
    public boolean m111553b(C37320c c37320c) {
        return c37320c != null && m111558g().equalsIgnoreCase(c37320c.m111558g()) && m111557f().equalsIgnoreCase(c37320c.m111557f());
    }

    /* renamed from: c */
    public final C37320c m111554c(String str) {
        Matcher matcher = f143329g.matcher(str);
        C44387c.m139748a(matcher.matches(), "Type must be in the 'maintype/subtype; parameter=value' format");
        m111562m(matcher.group(1));
        m111561l(matcher.group(2));
        String strGroup = matcher.group(3);
        if (strGroup != null) {
            Matcher matcher2 = f143330h.matcher(strGroup);
            while (matcher2.find()) {
                String strGroup2 = matcher2.group(1);
                String strGroup3 = matcher2.group(3);
                if (strGroup3 == null) {
                    strGroup3 = matcher2.group(2);
                }
                m111560k(strGroup2, strGroup3);
            }
        }
        return this;
    }

    /* renamed from: d */
    public Charset m111555d() {
        String strM111556e = m111556e("charset");
        if (strM111556e == null) {
            return null;
        }
        return Charset.forName(strM111556e);
    }

    /* renamed from: e */
    public String m111556e(String str) {
        return this.f143333c.get(str.toLowerCase(Locale.US));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C37320c)) {
            return false;
        }
        C37320c c37320c = (C37320c) obj;
        return m111553b(c37320c) && this.f143333c.equals(c37320c.f143333c);
    }

    /* renamed from: f */
    public String m111557f() {
        return this.f143332b;
    }

    /* renamed from: g */
    public String m111558g() {
        return this.f143331a;
    }

    public int hashCode() {
        return m111552a().hashCode();
    }

    /* renamed from: j */
    public C37320c m111559j(String str) {
        this.f143334d = null;
        this.f143333c.remove(str.toLowerCase(Locale.US));
        return this;
    }

    /* renamed from: k */
    public C37320c m111560k(String str, String str2) {
        if (str2 == null) {
            m111559j(str);
            return this;
        }
        C44387c.m139748a(f143328f.matcher(str).matches(), "Name contains reserved characters");
        this.f143334d = null;
        this.f143333c.put(str.toLowerCase(Locale.US), str2);
        return this;
    }

    /* renamed from: l */
    public C37320c m111561l(String str) {
        C44387c.m139748a(f143327e.matcher(str).matches(), "Subtype contains reserved characters");
        this.f143332b = str;
        this.f143334d = null;
        return this;
    }

    /* renamed from: m */
    public C37320c m111562m(String str) {
        C44387c.m139748a(f143327e.matcher(str).matches(), "Type contains reserved characters");
        this.f143331a = str;
        this.f143334d = null;
        return this;
    }

    public String toString() {
        return m111552a();
    }
}
