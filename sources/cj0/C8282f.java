package cj0;

import cj0.C8284h;
import com.expedia.cars.utils.Extensions;
import fs3.InterfaceC27988c;
import hs3.InterfaceC32969b;
import java.math.BigInteger;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* compiled from: HaystackHttpCodec.java */
/* renamed from: cj0.f */
/* loaded from: classes17.dex */
public class C8282f implements C8284h.c {

    /* renamed from: a */
    public final Map<String, String> f42505a = new HashMap();

    public C8282f(Map<String, String> map) {
        for (Map.Entry<String, String> entry : map.entrySet()) {
            this.f42505a.put(entry.getKey().trim().toLowerCase(Locale.US), entry.getValue());
        }
    }

    @Override // cj0.C8284h.c
    /* renamed from: a */
    public InterfaceC27988c mo33952a(InterfaceC32969b interfaceC32969b) {
        try {
            Map map = Collections.EMPTY_MAP;
            BigInteger bigInteger = BigInteger.ZERO;
            Map map2 = map;
            Map map3 = map2;
            BigInteger bigIntegerM33970e = bigInteger;
            BigInteger bigIntegerM33971f = bigIntegerM33970e;
            for (Map.Entry<String, String> entry : interfaceC32969b) {
                String key = entry.getKey();
                Locale locale = Locale.US;
                String lowerCase = key.toLowerCase(locale);
                String value = entry.getValue();
                if (value != null) {
                    if (Extensions.KEY_TRACE_ID.equalsIgnoreCase(lowerCase)) {
                        bigIntegerM33970e = C8284h.m33970e(value, 10);
                    } else if ("Span-ID".equalsIgnoreCase(lowerCase)) {
                        bigIntegerM33971f = C8284h.m33971f(value, 10);
                    } else if (lowerCase.startsWith("Baggage-".toLowerCase(locale))) {
                        if (map2.isEmpty()) {
                            map2 = new HashMap();
                        }
                        map2.put(lowerCase.replace("Baggage-".toLowerCase(locale), ""), C8284h.m33968c(value));
                    }
                    if (this.f42505a.containsKey(lowerCase)) {
                        if (map3.isEmpty()) {
                            map3 = new HashMap();
                        }
                        map3.put(this.f42505a.get(lowerCase), C8284h.m33968c(value));
                    }
                }
            }
            if (BigInteger.ZERO.equals(bigIntegerM33970e)) {
                if (map3.isEmpty()) {
                    return null;
                }
                return new C8285i(null, map3);
            }
            C8281e c8281e = new C8281e(bigIntegerM33970e, bigIntegerM33971f, 1, null, map2, map3);
            c8281e.m33965i();
            return c8281e;
        } catch (RuntimeException unused) {
            return null;
        }
    }
}
