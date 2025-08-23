package bq3;

import java.util.HashMap;
import java.util.Map;

/* compiled from: CharacterSetECI.java */
/* renamed from: bq3.c */
/* loaded from: classes11.dex */
public enum EnumC6901c {
    Cp437(new int[]{0, 2}, new String[0]),
    ISO8859_1(new int[]{1, 3}, "ISO-8859-1"),
    ISO8859_2(4, "ISO-8859-2"),
    ISO8859_3(5, "ISO-8859-3"),
    ISO8859_4(6, "ISO-8859-4"),
    ISO8859_5(7, "ISO-8859-5"),
    ISO8859_6(8, "ISO-8859-6"),
    ISO8859_7(9, "ISO-8859-7"),
    ISO8859_8(10, "ISO-8859-8"),
    ISO8859_9(11, "ISO-8859-9"),
    ISO8859_10(12, "ISO-8859-10"),
    ISO8859_11(13, "ISO-8859-11"),
    ISO8859_13(15, "ISO-8859-13"),
    ISO8859_14(16, "ISO-8859-14"),
    ISO8859_15(17, "ISO-8859-15"),
    ISO8859_16(18, "ISO-8859-16"),
    SJIS(20, "Shift_JIS"),
    Cp1250(21, "windows-1250"),
    Cp1251(22, "windows-1251"),
    Cp1252(23, "windows-1252"),
    Cp1256(24, "windows-1256"),
    UnicodeBigUnmarked(25, "UTF-16BE", "UnicodeBig"),
    UTF8(26, "UTF-8"),
    ASCII(new int[]{27, 170}, "US-ASCII"),
    Big5(28),
    GB18030(29, "GB2312", "EUC_CN", "GBK"),
    EUC_KR(30, "EUC-KR");


    /* renamed from: G */
    public static final Map<Integer, EnumC6901c> f36094G = new HashMap();

    /* renamed from: H */
    public static final Map<String, EnumC6901c> f36095H = new HashMap();

    /* renamed from: d */
    public final int[] f36118d;

    /* renamed from: e */
    public final String[] f36119e;

    static {
        for (EnumC6901c enumC6901c : values()) {
            for (int i14 : enumC6901c.f36118d) {
                f36094G.put(Integer.valueOf(i14), enumC6901c);
            }
            f36095H.put(enumC6901c.name(), enumC6901c);
            for (String str : enumC6901c.f36119e) {
                f36095H.put(str, enumC6901c);
            }
        }
    }

    EnumC6901c(int i14) {
        this(new int[]{i14}, new String[0]);
    }

    /* renamed from: a */
    public static EnumC6901c m29667a(String str) {
        return f36095H.get(str);
    }

    /* renamed from: b */
    public int m29668b() {
        return this.f36118d[0];
    }

    EnumC6901c(int i14, String... strArr) {
        this.f36118d = new int[]{i14};
        this.f36119e = strArr;
    }

    EnumC6901c(int[] iArr, String... strArr) {
        this.f36118d = iArr;
        this.f36119e = strArr;
    }
}
