package gj0;

import androidx.annotation.NonNull;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kj0.C40553b;
import kj0.InterfaceC40552a;
import lj0.C44054b;

/* compiled from: ConfigConverter.java */
/* renamed from: gj0.a */
/* loaded from: classes17.dex */
public final class C30189a {

    /* renamed from: a */
    public static final InterfaceC40552a f112825a = C40553b.m121811a(C30189a.class);

    /* compiled from: ConfigConverter.java */
    /* renamed from: gj0.a$a */
    public static final class a extends Exception {
        public a(String str) {
            super(str);
        }
    }

    /* renamed from: a */
    public static void m90078a(Map<String, String> map, String str, String str2, char c14) {
        int i14 = 0;
        try {
            int iIndexOf = str.indexOf(c14, 0);
            while (iIndexOf != -1) {
                int i15 = iIndexOf + 1;
                int iIndexOf2 = str.indexOf(c14, i15);
                int iIndexOf3 = str.indexOf(44, i15);
                if (iIndexOf3 == -1) {
                    iIndexOf3 = str.length();
                }
                int iIndexOf4 = str.indexOf(32, i15);
                if (iIndexOf4 == -1) {
                    iIndexOf4 = str.length();
                }
                int i16 = iIndexOf3 < str.length() ? iIndexOf3 : iIndexOf4;
                while (iIndexOf2 != -1 && iIndexOf2 < i16) {
                    iIndexOf2 = str.indexOf(c14, iIndexOf2 + 1);
                }
                if (iIndexOf2 == -1) {
                    if (iIndexOf3 < str.length() - 1) {
                        throw new a("Non white space characters after trailing ','");
                    }
                } else if (iIndexOf3 >= str.length()) {
                    if (iIndexOf4 >= str.length()) {
                        throw new a("Illegal position of split character ':'");
                    }
                    iIndexOf3 = iIndexOf4;
                }
                String strTrim = str.substring(i14, iIndexOf).trim();
                if (strTrim.indexOf(44) != -1) {
                    throw new a("Illegal ',' character in key '" + strTrim + "'");
                }
                String strTrim2 = str.substring(i15, iIndexOf3).trim();
                if (strTrim2.indexOf(32) != -1) {
                    throw new a("Illegal ' ' character in value for key '" + strTrim + "'");
                }
                if (!strTrim.isEmpty() && !strTrim2.isEmpty()) {
                    map.put(strTrim, strTrim2);
                }
                i14 = iIndexOf3 + 1;
                iIndexOf = iIndexOf2;
            }
        } catch (Throwable th4) {
            if (th4 instanceof a) {
                f112825a.mo121806b("Invalid config for {}. {}. Must match 'key1{}value1,key2{}value2' or 'key1{}value1 key2{}value2'.", str2, th4.getMessage(), Character.valueOf(c14), Character.valueOf(c14), Character.valueOf(c14), Character.valueOf(c14));
            } else {
                f112825a.mo121807c("Unexpected exception during config parsing of {}.", str2, th4);
            }
            map.clear();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x007d A[Catch: all -> 0x0007, TRY_LEAVE, TryCatch #0 {all -> 0x0007, blocks: (B:7:0x000a, B:9:0x0010, B:11:0x0016, B:12:0x0025, B:17:0x0038, B:36:0x007d, B:41:0x008d, B:43:0x0097, B:46:0x00a2, B:47:0x00bb, B:51:0x00d9, B:53:0x00df, B:48:0x00bc, B:50:0x00c6, B:54:0x00e3, B:55:0x00fc, B:27:0x0054, B:33:0x0064, B:34:0x007a, B:22:0x0049), top: B:64:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00fd A[SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m90079b(java.util.Map<java.lang.String, java.lang.String> r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gj0.C30189a.m90079b(java.util.Map, java.lang.String, java.lang.String, java.lang.String, boolean):void");
    }

    @NonNull
    /* renamed from: c */
    public static BitSet m90080c(@NonNull String str, String str2) throws NumberFormatException {
        String strReplaceAll = str.replaceAll("\\s", "");
        if (!strReplaceAll.matches("\\d{1,3}(?:-\\d{1,3})?(?:,\\d{1,3}(?:-\\d{1,3})?)*")) {
            f112825a.mo121807c("Invalid config for {}: '{}'. Must be formatted like '400-403,405,410-499'.", str2, strReplaceAll);
            throw new NumberFormatException();
        }
        BitSet bitSet = new BitSet(Integer.parseInt(strReplaceAll.substring(Math.max(strReplaceAll.lastIndexOf(44), strReplaceAll.lastIndexOf(45)) + 1)));
        for (String str3 : strReplaceAll.split(",", -1)) {
            int iIndexOf = str3.indexOf(45);
            if (iIndexOf == -1) {
                bitSet.set(Integer.parseInt(str3));
            } else if (iIndexOf > 0) {
                int i14 = Integer.parseInt(str3.substring(0, iIndexOf));
                int i15 = Integer.parseInt(str3.substring(iIndexOf + 1));
                bitSet.set(Math.min(i14, i15), Math.max(i14, i15) + 1);
            }
        }
        return bitSet;
    }

    @NonNull
    /* renamed from: d */
    public static List<String> m90081d(String str) {
        return m90082e(str, ",");
    }

    @NonNull
    /* renamed from: e */
    public static List<String> m90082e(String str, String str2) {
        String strM138481c = C44054b.m138481c(str);
        if (strM138481c.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        String[] strArrSplit = strM138481c.split(str2, -1);
        for (int i14 = 0; i14 < strArrSplit.length; i14++) {
            strArrSplit[i14] = strArrSplit[i14].trim();
        }
        return Collections.unmodifiableList(Arrays.asList(strArrSplit));
    }

    @NonNull
    /* renamed from: f */
    public static Map<String, String> m90083f(String str, String str2) {
        return m90084g(str, str2, ':');
    }

    @NonNull
    /* renamed from: g */
    public static Map<String, String> m90084g(String str, String str2, char c14) {
        String strM138481c = C44054b.m138481c(str);
        if (strM138481c.isEmpty()) {
            return Collections.EMPTY_MAP;
        }
        HashMap map = new HashMap();
        m90078a(map, strM138481c, str2, c14);
        return map;
    }

    @NonNull
    /* renamed from: h */
    public static Map<String, String> m90085h(String str, String str2, String str3, boolean z14) {
        String strM138481c = C44054b.m138481c(str);
        if (strM138481c.isEmpty()) {
            return Collections.EMPTY_MAP;
        }
        HashMap map = new HashMap();
        m90079b(map, strM138481c, str2, str3, z14);
        return map;
    }

    @NonNull
    /* renamed from: i */
    public static Map<String, String> m90086i(String str, String str2) {
        String strM138481c = C44054b.m138481c(str);
        if (strM138481c.isEmpty()) {
            return Collections.EMPTY_MAP;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        m90078a(linkedHashMap, strM138481c, str2, ':');
        return linkedHashMap;
    }

    /* renamed from: j */
    public static String m90087j(BitSet bitSet) {
        StringBuilder sb4 = new StringBuilder();
        int i14 = 0;
        while (true) {
            int iNextSetBit = bitSet.nextSetBit(i14);
            if (iNextSetBit < 0) {
                return sb4.toString();
            }
            int iNextClearBit = bitSet.nextClearBit(iNextSetBit);
            if (sb4.length() > 0) {
                sb4.append(',');
            }
            if (iNextSetBit < iNextClearBit - 1) {
                sb4.append(iNextSetBit);
                sb4.append('-');
                sb4.append(iNextClearBit);
            } else {
                sb4.append(iNextSetBit);
            }
            i14 = iNextClearBit;
        }
    }

    @NonNull
    /* renamed from: k */
    public static String m90088k(String str, int i14, int i15, boolean z14) {
        if (i14 >= i15) {
            return "";
        }
        StringBuilder sb4 = new StringBuilder(i15 - i14);
        int i16 = -1;
        int i17 = -1;
        for (int i18 = i14; i18 < i15; i18++) {
            char cCharAt = str.charAt(i18);
            if (z14) {
                cCharAt = Character.toLowerCase(cCharAt);
            }
            if (Character.isWhitespace(cCharAt)) {
                sb4.append(' ');
            } else {
                if (i16 == -1) {
                    i16 = i18;
                }
                sb4.append(cCharAt);
                i17 = i18;
            }
        }
        return i16 == -1 ? "" : sb4.substring(i16 - i14, (i17 - i14) + 1);
    }

    /* renamed from: l */
    public static <T> T m90089l(String str, @NonNull Class<T> cls) {
        Objects.requireNonNull(cls, "tClass is marked non-null but is null");
        if (str == null || str.trim().isEmpty()) {
            return null;
        }
        try {
            if (cls == Boolean.class) {
                return (T) Boolean.valueOf(str);
            }
            if (cls == Integer.class) {
                return (T) Integer.valueOf(str);
            }
            if (cls == Long.class) {
                return (T) Long.valueOf(str);
            }
            if (cls == Double.class) {
                return (T) Double.valueOf(str);
            }
            if (cls == Float.class) {
                return (T) Float.valueOf(str);
            }
            return null;
        } catch (NumberFormatException e14) {
            throw e14;
        } catch (Throwable th4) {
            f112825a.mo121809e("Can't parse: ", th4);
            throw new NumberFormatException(th4.toString());
        }
    }
}
