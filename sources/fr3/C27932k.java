package fr3;

import cr3.C20564g;
import cr3.C20573p;
import cr3.C20578u;
import cr3.C20580w;
import cr3.InterfaceC20559b;
import dr3.C23049h;
import dr3.C23051j;
import io.ably.lib.http.HttpConstants;
import java.io.IOException;
import java.net.Proxy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

/* compiled from: OkHeaders.java */
/* renamed from: fr3.k */
/* loaded from: classes11.dex */
public final class C27932k {

    /* renamed from: a */
    public static final Comparator<String> f103448a = new a();

    /* renamed from: b */
    public static final String f103449b;

    /* renamed from: c */
    public static final String f103450c;

    /* renamed from: d */
    public static final String f103451d;

    /* renamed from: e */
    public static final String f103452e;

    /* renamed from: f */
    public static final String f103453f;

    /* compiled from: OkHeaders.java */
    /* renamed from: fr3.k$a */
    public static class a implements Comparator<String> {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(String str, String str2) {
            if (str == str2) {
                return 0;
            }
            if (str == null) {
                return -1;
            }
            if (str2 == null) {
                return 1;
            }
            return String.CASE_INSENSITIVE_ORDER.compare(str, str2);
        }
    }

    static {
        String strM67538g = C23049h.m67534f().m67538g();
        f103449b = strM67538g;
        f103450c = strM67538g + "-Sent-Millis";
        f103451d = strM67538g + "-Received-Millis";
        f103452e = strM67538g + "-Selected-Protocol";
        f103453f = strM67538g + "-Response-Source";
    }

    /* renamed from: a */
    public static void m83200a(C20578u.b bVar, Map<String, List<String>> map) {
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            String key = entry.getKey();
            if ("Cookie".equalsIgnoreCase(key) || "Cookie2".equalsIgnoreCase(key)) {
                if (!entry.getValue().isEmpty()) {
                    bVar.m60297f(key, m83201b(entry.getValue()));
                }
            }
        }
    }

    /* renamed from: b */
    public static String m83201b(List<String> list) {
        if (list.size() == 1) {
            return list.get(0);
        }
        StringBuilder sb4 = new StringBuilder();
        int size = list.size();
        for (int i14 = 0; i14 < size; i14++) {
            if (i14 > 0) {
                sb4.append("; ");
            }
            sb4.append(list.get(i14));
        }
        return sb4.toString();
    }

    /* renamed from: c */
    public static long m83202c(C20573p c20573p) {
        return m83210k(c20573p.m60160a(HttpConstants.Headers.CONTENT_LENGTH));
    }

    /* renamed from: d */
    public static long m83203d(C20578u c20578u) {
        return m83202c(c20578u.m60284i());
    }

    /* renamed from: e */
    public static long m83204e(C20580w c20580w) {
        return m83202c(c20580w.m60324s());
    }

    /* renamed from: f */
    public static boolean m83205f(C20573p c20573p) {
        return m83212m(c20573p).contains("*");
    }

    /* renamed from: g */
    public static boolean m83206g(C20580w c20580w) {
        return m83205f(c20580w.m60324s());
    }

    /* renamed from: h */
    public static boolean m83207h(String str) {
        return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || HttpConstants.Headers.PROXY_AUTHENTICATE.equalsIgnoreCase(str) || HttpConstants.Headers.PROXY_AUTHORIZATION.equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || "Transfer-Encoding".equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
    }

    /* renamed from: i */
    public static List<C20564g> m83208i(C20573p c20573p, String str) {
        ArrayList arrayList = new ArrayList();
        int iM60164f = c20573p.m60164f();
        for (int i14 = 0; i14 < iM60164f; i14++) {
            if (str.equalsIgnoreCase(c20573p.m60162d(i14))) {
                String strM60165g = c20573p.m60165g(i14);
                int i15 = 0;
                while (i15 < strM60165g.length()) {
                    int iM83132b = C27925d.m83132b(strM60165g, i15, " ");
                    String strTrim = strM60165g.substring(i15, iM83132b).trim();
                    int iM83133c = C27925d.m83133c(strM60165g, iM83132b);
                    if (!strM60165g.regionMatches(true, iM83133c, "realm=\"", 0, 7)) {
                        break;
                    }
                    int i16 = iM83133c + 7;
                    int iM83132b2 = C27925d.m83132b(strM60165g, i16, "\"");
                    String strSubstring = strM60165g.substring(i16, iM83132b2);
                    int iM83133c2 = C27925d.m83133c(strM60165g, C27925d.m83132b(strM60165g, iM83132b2 + 1, ",") + 1);
                    arrayList.add(new C20564g(strTrim, strSubstring));
                    i15 = iM83133c2;
                }
            }
        }
        return arrayList;
    }

    /* renamed from: j */
    public static C20578u m83209j(InterfaceC20559b interfaceC20559b, C20580w c20580w, Proxy proxy) throws IOException {
        return c20580w.m60320o() == 407 ? interfaceC20559b.mo60058b(proxy, c20580w) : interfaceC20559b.mo60057a(proxy, c20580w);
    }

    /* renamed from: k */
    public static long m83210k(String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    /* renamed from: l */
    public static Map<String, List<String>> m83211l(C20573p c20573p, String str) {
        TreeMap treeMap = new TreeMap(f103448a);
        int iM60164f = c20573p.m60164f();
        for (int i14 = 0; i14 < iM60164f; i14++) {
            String strM60162d = c20573p.m60162d(i14);
            String strM60165g = c20573p.m60165g(i14);
            ArrayList arrayList = new ArrayList();
            List list = (List) treeMap.get(strM60162d);
            if (list != null) {
                arrayList.addAll(list);
            }
            arrayList.add(strM60165g);
            treeMap.put(strM60162d, Collections.unmodifiableList(arrayList));
        }
        if (str != null) {
            treeMap.put(null, Collections.unmodifiableList(Collections.singletonList(str)));
        }
        return Collections.unmodifiableMap(treeMap);
    }

    /* renamed from: m */
    public static Set<String> m83212m(C20573p c20573p) {
        Set<String> treeSet = Collections.EMPTY_SET;
        int iM60164f = c20573p.m60164f();
        for (int i14 = 0; i14 < iM60164f; i14++) {
            if ("Vary".equalsIgnoreCase(c20573p.m60162d(i14))) {
                String strM60165g = c20573p.m60165g(i14);
                if (treeSet.isEmpty()) {
                    treeSet = new TreeSet<>((Comparator<? super String>) String.CASE_INSENSITIVE_ORDER);
                }
                for (String str : strM60165g.split(",")) {
                    treeSet.add(str.trim());
                }
            }
        }
        return treeSet;
    }

    /* renamed from: n */
    public static Set<String> m83213n(C20580w c20580w) {
        return m83212m(c20580w.m60324s());
    }

    /* renamed from: o */
    public static C20573p m83214o(C20573p c20573p, C20573p c20573p2) {
        Set<String> setM83212m = m83212m(c20573p2);
        if (setM83212m.isEmpty()) {
            return new C20573p.b().m60171e();
        }
        C20573p.b bVar = new C20573p.b();
        int iM60164f = c20573p.m60164f();
        for (int i14 = 0; i14 < iM60164f; i14++) {
            String strM60162d = c20573p.m60162d(i14);
            if (setM83212m.contains(strM60162d)) {
                bVar.m60168b(strM60162d, c20573p.m60165g(i14));
            }
        }
        return bVar.m60171e();
    }

    /* renamed from: p */
    public static C20573p m83215p(C20580w c20580w) {
        return m83214o(c20580w.m60326u().m60329x().m60284i(), c20580w.m60324s());
    }

    /* renamed from: q */
    public static boolean m83216q(C20580w c20580w, C20573p c20573p, C20578u c20578u) {
        for (String str : m83213n(c20580w)) {
            if (!C23051j.m67553h(c20573p.m60166h(str), c20578u.m60285j(str))) {
                return false;
            }
        }
        return true;
    }
}
