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
import kotlin.text.StringsKt;
import zi0.C87435e;

/* compiled from: W3CHttpCodec.java */
/* renamed from: cj0.j */
/* loaded from: classes17.dex */
public class C8286j {

    /* renamed from: a */
    public static final String f42510a = String.valueOf(1);

    /* renamed from: b */
    public static final String f42511b = String.valueOf(0);

    /* compiled from: W3CHttpCodec.java */
    /* renamed from: cj0.j$a */
    public static class a implements C8284h.c {

        /* renamed from: a */
        public final Map<String, String> f42512a = new HashMap();

        public a(Map<String, String> map) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                this.f42512a.put(entry.getKey().trim().toLowerCase(Locale.US), entry.getValue());
            }
        }

        /* renamed from: b */
        private int m33978b(String str) {
            return Integer.parseInt(str) == 1 ? 1 : 0;
        }

        @Override // cj0.C8284h.c
        /* renamed from: a */
        public InterfaceC27988c mo33952a(InterfaceC32969b interfaceC32969b) {
            String str;
            Map map;
            BigInteger bigInteger;
            BigInteger bigInteger2;
            int iM33978b;
            try {
                Map map2 = Collections.EMPTY_MAP;
                BigInteger bigInteger3 = BigInteger.ZERO;
                str = null;
                map = map2;
                bigInteger = bigInteger3;
                bigInteger2 = bigInteger;
                iM33978b = Integer.MIN_VALUE;
                for (Map.Entry<String, String> entry : interfaceC32969b) {
                    String lowerCase = entry.getKey().toLowerCase(Locale.US);
                    String value = entry.getValue();
                    if (value != null) {
                        if ("traceparent".equalsIgnoreCase(lowerCase)) {
                            String[] strArrSplit = value.split(FlightsConstants.MINUS_OPERATOR);
                            if (strArrSplit.length == 4 && !"ff".equalsIgnoreCase(strArrSplit[0])) {
                                int length = strArrSplit[1].length();
                                if (length > 32) {
                                    bigInteger = BigInteger.ZERO;
                                } else {
                                    BigInteger bigIntegerM33970e = C8284h.m33970e(length > 16 ? strArrSplit[1].substring(length - 16) : strArrSplit[1], 16);
                                    BigInteger bigIntegerM33971f = C8284h.m33971f(strArrSplit[2], 16);
                                    iM33978b = m33978b(strArrSplit[3]);
                                    bigInteger2 = bigIntegerM33971f;
                                    bigInteger = bigIntegerM33970e;
                                }
                            }
                        } else if ("tracestate".equalsIgnoreCase(lowerCase)) {
                            str = m33979c(value).get("o");
                        }
                        if (this.f42512a.containsKey(lowerCase)) {
                            if (map.isEmpty()) {
                                map = new HashMap();
                            }
                            map.put(this.f42512a.get(lowerCase), C8284h.m33968c(value));
                        }
                    }
                }
            } catch (RuntimeException unused) {
            }
            if (BigInteger.ZERO.equals(bigInteger)) {
                if (!map.isEmpty()) {
                    return new C8285i(str, map);
                }
                return null;
            }
            C8281e c8281e = new C8281e(bigInteger, bigInteger2, iM33978b, str, Collections.EMPTY_MAP, map);
            c8281e.m33965i();
            return c8281e;
        }

        /* renamed from: c */
        public final Map<String, String> m33979c(String str) {
            String[] strArrSplit = str.split(",");
            HashMap map = new HashMap();
            for (String str2 : strArrSplit) {
                if (str2.startsWith("dd=")) {
                    for (String str3 : str2.substring(3).split(";")) {
                        String[] strArrSplit2 = str3.split(":");
                        if (strArrSplit2.length == 2) {
                            map.put(strArrSplit2[0], strArrSplit2[1]);
                        }
                    }
                }
            }
            return map;
        }
    }

    /* compiled from: W3CHttpCodec.java */
    /* renamed from: cj0.j$b */
    public static class b implements C8284h.d {
        /* renamed from: b */
        private String m33980b(int i14) {
            return i14 > 0 ? C8286j.f42510a : C8286j.f42511b;
        }

        @Override // cj0.C8284h.d
        /* renamed from: a */
        public void mo33954a(C87435e c87435e, InterfaceC32971d interfaceC32971d) {
            try {
                String string = c87435e.m274684r().toString(16);
                Locale locale = Locale.US;
                String lowerCase = string.toLowerCase(locale);
                String lowerCase2 = c87435e.m274681o().toString(16).toLowerCase(locale);
                String strM33980b = m33980b(c87435e.m274679m());
                String strM274676j = c87435e.m274676j();
                String str = (String) c87435e.m274682p().get("session_id");
                interfaceC32971d.put("traceparent", String.format("00-%s-%s-0%s", StringsKt.m130359x0(lowerCase, 32, '0'), StringsKt.m130359x0(lowerCase2, 16, '0'), strM33980b));
                interfaceC32971d.put("tracestate", m33982d(strM33980b, strM274676j, lowerCase2));
                interfaceC32971d.put("baggage", m33981c(str));
            } catch (NumberFormatException unused) {
            }
        }

        /* renamed from: c */
        public final String m33981c(String str) {
            return "session.id=" + str;
        }

        /* renamed from: d */
        public final String m33982d(String str, String str2, String str3) {
            StringBuilder sb4 = new StringBuilder("dd=");
            sb4.append("s");
            sb4.append(':');
            sb4.append(str);
            sb4.append(';');
            sb4.append("p");
            sb4.append(':');
            sb4.append(str3);
            if (str2 != null) {
                sb4.append(';');
                sb4.append("o");
                sb4.append(':');
                sb4.append(str2.toLowerCase(Locale.US));
            }
            return sb4.toString();
        }
    }
}
