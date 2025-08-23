package cj0;

import cj0.C8284h;
import fs3.InterfaceC27988c;
import hs3.InterfaceC32969b;
import hs3.InterfaceC32971d;
import java.math.BigInteger;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import zi0.C87435e;

/* compiled from: B3MHttpCodec.java */
/* renamed from: cj0.b */
/* loaded from: classes17.dex */
public class C8278b {

    /* renamed from: a */
    public static final String f42495a = String.valueOf(1);

    /* renamed from: b */
    public static final String f42496b = String.valueOf(0);

    /* compiled from: B3MHttpCodec.java */
    /* renamed from: cj0.b$a */
    public static class a implements C8284h.c {

        /* renamed from: a */
        public final Map<String, String> f42497a = new HashMap();

        public a(Map<String, String> map) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                this.f42497a.put(entry.getKey().trim().toLowerCase(Locale.US), entry.getValue());
            }
        }

        /* renamed from: b */
        private int m33958b(String str) {
            return Integer.parseInt(str) == 1 ? 1 : 0;
        }

        @Override // cj0.C8284h.c
        /* renamed from: a */
        public InterfaceC27988c mo33952a(InterfaceC32969b interfaceC32969b) {
            Map map;
            BigInteger bigIntegerM33970e;
            BigInteger bigIntegerM33971f;
            int iM33958b;
            try {
                Map map2 = Collections.EMPTY_MAP;
                BigInteger bigInteger = BigInteger.ZERO;
                map = map2;
                bigIntegerM33970e = bigInteger;
                bigIntegerM33971f = bigIntegerM33970e;
                iM33958b = Integer.MIN_VALUE;
                for (Map.Entry<String, String> entry : interfaceC32969b) {
                    String lowerCase = entry.getKey().toLowerCase(Locale.US);
                    String value = entry.getValue();
                    if (value != null) {
                        if ("X-B3-TraceId".equalsIgnoreCase(lowerCase)) {
                            int length = value.length();
                            if (length > 32) {
                                bigIntegerM33970e = BigInteger.ZERO;
                            } else {
                                bigIntegerM33970e = C8284h.m33970e(length > 16 ? value.substring(length - 16) : value, 16);
                            }
                        } else if ("X-B3-SpanId".equalsIgnoreCase(lowerCase)) {
                            bigIntegerM33971f = C8284h.m33971f(value, 16);
                        } else if ("X-B3-Sampled".equalsIgnoreCase(lowerCase)) {
                            iM33958b = m33958b(value);
                        }
                        if (this.f42497a.containsKey(lowerCase)) {
                            if (map.isEmpty()) {
                                map = new HashMap();
                            }
                            map.put(this.f42497a.get(lowerCase), C8284h.m33968c(value));
                        }
                    }
                }
            } catch (RuntimeException unused) {
            }
            if (BigInteger.ZERO.equals(bigIntegerM33970e)) {
                if (!map.isEmpty()) {
                    return new C8285i(null, map);
                }
                return null;
            }
            C8281e c8281e = new C8281e(bigIntegerM33970e, bigIntegerM33971f, iM33958b, null, Collections.EMPTY_MAP, map);
            c8281e.m33965i();
            return c8281e;
        }
    }

    /* compiled from: B3MHttpCodec.java */
    /* renamed from: cj0.b$b */
    public static class b implements C8284h.d {
        /* renamed from: b */
        private String m33959b(int i14) {
            return i14 > 0 ? C8278b.f42495a : C8278b.f42496b;
        }

        @Override // cj0.C8284h.d
        /* renamed from: a */
        public void mo33954a(C87435e c87435e, InterfaceC32971d interfaceC32971d) {
            try {
                String string = c87435e.m274684r().toString(16);
                Locale locale = Locale.US;
                interfaceC32971d.put("X-B3-TraceId", string.toLowerCase(locale));
                interfaceC32971d.put("X-B3-SpanId", c87435e.m274681o().toString(16).toLowerCase(locale));
                if (c87435e.m274686t()) {
                    interfaceC32971d.put("X-B3-Sampled", m33959b(c87435e.m274679m()));
                }
            } catch (NumberFormatException unused) {
            }
        }
    }
}
