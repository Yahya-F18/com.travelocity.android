package cj0;

import cj0.C8284h;
import com.expedia.flights.shared.FlightsConstants;
import fs3.InterfaceC27988c;
import hs3.InterfaceC32969b;
import hs3.InterfaceC32971d;
import java.math.BigInteger;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import zi0.C87435e;

/* compiled from: B3HttpCodec.java */
/* renamed from: cj0.a */
/* loaded from: classes17.dex */
public class C8277a {

    /* renamed from: a */
    public static final String f42492a = String.valueOf(1);

    /* renamed from: b */
    public static final String f42493b = String.valueOf(0);

    /* compiled from: B3HttpCodec.java */
    /* renamed from: cj0.a$a */
    public static class a implements C8284h.c {

        /* renamed from: a */
        public final Map<String, String> f42494a = new HashMap();

        public a(Map<String, String> map) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                this.f42494a.put(entry.getKey().trim().toLowerCase(Locale.US), entry.getValue());
            }
        }

        @Override // cj0.C8284h.c
        /* renamed from: a */
        public InterfaceC27988c mo33952a(InterfaceC32969b interfaceC32969b) {
            Map map;
            BigInteger bigInteger;
            BigInteger bigInteger2;
            int iM33953b;
            try {
                Map map2 = Collections.EMPTY_MAP;
                BigInteger bigInteger3 = BigInteger.ZERO;
                map = map2;
                bigInteger = bigInteger3;
                bigInteger2 = bigInteger;
                iM33953b = Integer.MIN_VALUE;
                for (Map.Entry<String, String> entry : interfaceC32969b) {
                    String lowerCase = entry.getKey().toLowerCase(Locale.US);
                    String value = entry.getValue();
                    if (value != null) {
                        if ("b3".equalsIgnoreCase(lowerCase)) {
                            String[] strArrSplit = value.split(FlightsConstants.MINUS_OPERATOR);
                            if (strArrSplit.length >= 2 && strArrSplit.length <= 4) {
                                int length = strArrSplit[0].length();
                                if (length > 32) {
                                    bigInteger = BigInteger.ZERO;
                                } else {
                                    BigInteger bigIntegerM33970e = C8284h.m33970e(length > 16 ? strArrSplit[0].substring(length - 16) : strArrSplit[0], 16);
                                    BigInteger bigIntegerM33971f = C8284h.m33971f(strArrSplit[1], 16);
                                    if (strArrSplit.length >= 3) {
                                        iM33953b = m33953b(strArrSplit[2]);
                                    }
                                    bigInteger2 = bigIntegerM33971f;
                                    bigInteger = bigIntegerM33970e;
                                }
                            }
                        }
                        if (this.f42494a.containsKey(lowerCase)) {
                            if (map.isEmpty()) {
                                map = new HashMap();
                            }
                            map.put(this.f42494a.get(lowerCase), C8284h.m33968c(value));
                        }
                    }
                }
            } catch (RuntimeException unused) {
            }
            if (BigInteger.ZERO.equals(bigInteger)) {
                if (!map.isEmpty()) {
                    return new C8285i(null, map);
                }
                return null;
            }
            C8281e c8281e = new C8281e(bigInteger, bigInteger2, iM33953b, null, Collections.EMPTY_MAP, map);
            c8281e.m33965i();
            return c8281e;
        }

        /* renamed from: b */
        public final int m33953b(String str) {
            return Integer.parseInt(str) == 1 ? 1 : 0;
        }
    }

    /* compiled from: B3HttpCodec.java */
    /* renamed from: cj0.a$b */
    public static class b implements C8284h.d {
        @Override // cj0.C8284h.d
        /* renamed from: a */
        public void mo33954a(C87435e c87435e, InterfaceC32971d interfaceC32971d) {
            try {
                String string = c87435e.m274684r().toString(16);
                Locale locale = Locale.US;
                String lowerCase = string.toLowerCase(locale);
                String lowerCase2 = c87435e.m274681o().toString(16).toLowerCase(locale);
                if (c87435e.m274686t()) {
                    interfaceC32971d.put("b3", String.format("%s-%s-%s", lowerCase, lowerCase2, m33955b(c87435e.m274679m())));
                } else {
                    interfaceC32971d.put("b3", String.format("%s-%s", lowerCase, lowerCase2));
                }
            } catch (NumberFormatException unused) {
            }
        }

        /* renamed from: b */
        public final String m33955b(int i14) {
            return i14 > 0 ? C8277a.f42492a : C8277a.f42493b;
        }
    }
}
