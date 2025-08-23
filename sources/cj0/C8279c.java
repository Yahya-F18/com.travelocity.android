package cj0;

import cj0.C8284h;
import fj0.C27340a;
import fs3.InterfaceC27988c;
import hs3.InterfaceC32969b;
import java.math.BigInteger;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* compiled from: DatadogHttpCodec.java */
/* renamed from: cj0.c */
/* loaded from: classes17.dex */
public class C8279c implements C8284h.c {

    /* renamed from: a */
    public final Map<String, String> f42498a = new HashMap();

    public C8279c(Map<String, String> map) {
        for (Map.Entry<String, String> entry : map.entrySet()) {
            this.f42498a.put(entry.getKey().trim().toLowerCase(Locale.US), entry.getValue());
        }
    }

    @Override // cj0.C8284h.c
    /* renamed from: a */
    public InterfaceC27988c mo33952a(InterfaceC32969b interfaceC32969b) throws NumberFormatException {
        String str;
        Map map;
        Map map2;
        BigInteger bigIntegerM33971f;
        int i14;
        String str2;
        String strM33960b;
        try {
            Map map3 = Collections.EMPTY_MAP;
            BigInteger bigInteger = BigInteger.ZERO;
            str = null;
            map = map3;
            map2 = map;
            bigIntegerM33971f = bigInteger;
            i14 = Integer.MIN_VALUE;
            str2 = null;
            strM33960b = null;
            for (Map.Entry<String, String> entry : interfaceC32969b) {
                String lowerCase = entry.getKey().toLowerCase(Locale.US);
                String value = entry.getValue();
                if (value != null) {
                    if ("x-datadog-trace-id".equalsIgnoreCase(lowerCase)) {
                        str2 = value;
                    } else if ("x-datadog-tags".equalsIgnoreCase(lowerCase)) {
                        strM33960b = m33960b(value);
                    } else if ("x-datadog-parent-id".equalsIgnoreCase(lowerCase)) {
                        bigIntegerM33971f = C8284h.m33971f(value, 10);
                    } else if ("x-datadog-sampling-priority".equalsIgnoreCase(lowerCase)) {
                        i14 = Integer.parseInt(value);
                    } else if ("x-datadog-origin".equalsIgnoreCase(lowerCase)) {
                        str = value;
                    } else if (lowerCase.startsWith("ot-baggage-")) {
                        if (map.isEmpty()) {
                            map = new HashMap();
                        }
                        map.put(lowerCase.replace("ot-baggage-", ""), C8284h.m33968c(value));
                    }
                    if (this.f42498a.containsKey(lowerCase)) {
                        if (map2.isEmpty()) {
                            map2 = new HashMap();
                        }
                        map2.put(this.f42498a.get(lowerCase), C8284h.m33968c(value));
                    }
                }
            }
        } catch (RuntimeException unused) {
        }
        if (str2 != null && strM33960b != null) {
            BigInteger bigIntegerM33970e = C8284h.m33970e(strM33960b + C27340a.m81263e(C27340a.m81262d(str2), 16), 16);
            if (!BigInteger.ZERO.equals(bigIntegerM33970e)) {
                C8281e c8281e = new C8281e(bigIntegerM33970e, bigIntegerM33971f, i14, str, map, map2);
                c8281e.m33965i();
                return c8281e;
            }
            if (str != null || !map2.isEmpty()) {
                return new C8285i(str, map2);
            }
            return null;
        }
        return new C8285i(str, map2);
    }

    /* renamed from: b */
    public final String m33960b(String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : str.split(",")) {
            String[] strArrSplit = str2.split("=");
            if (strArrSplit.length >= 2 && "_dd.p.tid".equals(strArrSplit[0])) {
                return strArrSplit[1];
            }
        }
        return null;
    }
}
