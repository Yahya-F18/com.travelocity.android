package com.android.volley.toolbox;

import io.ably.lib.http.HttpConstants;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.TreeMap;
import java.util.TreeSet;
import p376ka.C38984e;
import p376ka.C38987h;
import p376ka.C38993n;
import p376ka.InterfaceC38980a;

/* compiled from: HttpHeaderParser.java */
/* renamed from: com.android.volley.toolbox.e */
/* loaded from: classes12.dex */
public class C8657e {
    /* renamed from: a */
    public static List<C38984e> m34964a(List<C38984e> list, InterfaceC38980a.a aVar) {
        TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
        if (!list.isEmpty()) {
            Iterator<C38984e> it = list.iterator();
            while (it.hasNext()) {
                treeSet.add(it.next().m116466a());
            }
        }
        ArrayList arrayList = new ArrayList(list);
        List<C38984e> list2 = aVar.f151056h;
        if (list2 != null) {
            if (!list2.isEmpty()) {
                for (C38984e c38984e : aVar.f151056h) {
                    if (!treeSet.contains(c38984e.m116466a())) {
                        arrayList.add(c38984e);
                    }
                }
            }
        } else if (!aVar.f151055g.isEmpty()) {
            for (Map.Entry<String, String> entry : aVar.f151055g.entrySet()) {
                if (!treeSet.contains(entry.getKey())) {
                    arrayList.add(new C38984e(entry.getKey(), entry.getValue()));
                }
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public static String m34965b(long j14) {
        return m34967d("EEE, dd MMM yyyy HH:mm:ss 'GMT'").format(new Date(j14));
    }

    /* renamed from: c */
    public static Map<String, String> m34966c(InterfaceC38980a.a aVar) {
        if (aVar == null) {
            return Collections.EMPTY_MAP;
        }
        HashMap map = new HashMap();
        String str = aVar.f151050b;
        if (str != null) {
            map.put("If-None-Match", str);
        }
        long j14 = aVar.f151052d;
        if (j14 > 0) {
            map.put("If-Modified-Since", m34965b(j14));
        }
        return map;
    }

    /* renamed from: d */
    public static SimpleDateFormat m34967d(String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        return simpleDateFormat;
    }

    /* renamed from: e */
    public static InterfaceC38980a.a m34968e(C38987h c38987h) throws NumberFormatException {
        long j14;
        boolean z14;
        long j15;
        long j16;
        long j17;
        long j18;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Map<String, String> map = c38987h.f151085c;
        if (map == null) {
            return null;
        }
        String str = map.get("Date");
        long jM34970g = str != null ? m34970g(str) : 0L;
        String str2 = map.get("Cache-Control");
        int i14 = 0;
        if (str2 != null) {
            String[] strArrSplit = str2.split(",", 0);
            z14 = false;
            j15 = 0;
            j16 = 0;
            while (i14 < strArrSplit.length) {
                String strTrim = strArrSplit[i14].trim();
                if (strTrim.equals("no-cache") || strTrim.equals("no-store")) {
                    return null;
                }
                if (strTrim.startsWith("max-age=")) {
                    try {
                        j15 = Long.parseLong(strTrim.substring(8));
                    } catch (Exception unused) {
                    }
                } else if (strTrim.startsWith("stale-while-revalidate=")) {
                    j16 = Long.parseLong(strTrim.substring(23));
                } else if (strTrim.equals("must-revalidate") || strTrim.equals("proxy-revalidate")) {
                    z14 = true;
                }
                i14++;
            }
            j14 = 0;
            i14 = 1;
        } else {
            j14 = 0;
            z14 = false;
            j15 = 0;
            j16 = 0;
        }
        String str3 = map.get("Expires");
        long jM34970g2 = str3 != null ? m34970g(str3) : j14;
        String str4 = map.get("Last-Modified");
        long jM34970g3 = str4 != null ? m34970g(str4) : j14;
        String str5 = map.get("ETag");
        if (i14 != 0) {
            long j19 = jCurrentTimeMillis + (j15 * 1000);
            j18 = z14 ? j19 : (j16 * 1000) + j19;
            j17 = j19;
        } else {
            j17 = (jM34970g <= j14 || jM34970g2 < jM34970g) ? j14 : jCurrentTimeMillis + (jM34970g2 - jM34970g);
            j18 = j17;
        }
        InterfaceC38980a.a aVar = new InterfaceC38980a.a();
        aVar.f151049a = c38987h.f151084b;
        aVar.f151050b = str5;
        aVar.f151054f = j17;
        aVar.f151053e = j18;
        aVar.f151051c = jM34970g;
        aVar.f151052d = jM34970g3;
        aVar.f151055g = map;
        aVar.f151056h = c38987h.f151086d;
        return aVar;
    }

    /* renamed from: f */
    public static String m34969f(Map<String, String> map, String str) {
        String str2;
        if (map != null && (str2 = map.get(HttpConstants.Headers.CONTENT_TYPE)) != null) {
            String[] strArrSplit = str2.split(";", 0);
            for (int i14 = 1; i14 < strArrSplit.length; i14++) {
                String[] strArrSplit2 = strArrSplit[i14].trim().split("=", 0);
                if (strArrSplit2.length == 2 && strArrSplit2[0].equals("charset")) {
                    return strArrSplit2[1];
                }
            }
        }
        return str;
    }

    /* renamed from: g */
    public static long m34970g(String str) {
        try {
            return m34967d("EEE, dd MMM yyyy HH:mm:ss zzz").parse(str).getTime();
        } catch (ParseException e14) {
            if ("0".equals(str) || "-1".equals(str)) {
                C38993n.m116494e("Unable to parse dateStr: %s, falling back to 0", str);
                return 0L;
            }
            C38993n.m116493d(e14, "Unable to parse dateStr: %s, falling back to 0", str);
            return 0L;
        }
    }

    /* renamed from: h */
    public static List<C38984e> m34971h(Map<String, String> map) {
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            arrayList.add(new C38984e(entry.getKey(), entry.getValue()));
        }
        return arrayList;
    }

    /* renamed from: i */
    public static Map<String, String> m34972i(List<C38984e> list) {
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        for (C38984e c38984e : list) {
            treeMap.put(c38984e.m116466a(), c38984e.m116467b());
        }
        return treeMap;
    }
}
