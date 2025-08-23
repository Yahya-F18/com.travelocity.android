package ej0;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* compiled from: Platform.java */
/* renamed from: ej0.r */
/* loaded from: classes17.dex */
public final class C24947r {

    /* renamed from: a */
    public static final b f89714a = m74081e(System.getProperty("java.version"));

    /* renamed from: b */
    public static final a f89715b = new a();

    /* compiled from: Platform.java */
    /* renamed from: ej0.r$b */
    public static final class b {

        /* renamed from: a */
        public final int f89721a;

        /* renamed from: b */
        public final int f89722b;

        /* renamed from: c */
        public final int f89723c;

        public b(int i14, int i15, int i16) {
            this.f89721a = i14;
            this.f89722b = i15;
            this.f89723c = i16;
        }

        /* renamed from: c */
        public static boolean m74083c(int i14, int i15, int i16, int i17, int i18, int i19) {
            if (i14 > i17) {
                return true;
            }
            if (i14 != i17 || i15 <= i18) {
                return i14 == i17 && i15 == i18 && i16 >= i19;
            }
            return true;
        }

        /* renamed from: a */
        public boolean m74084a(int i14) {
            return this.f89721a == i14;
        }

        /* renamed from: b */
        public boolean m74085b(int i14, int i15, int i16) {
            return m74083c(this.f89721a, this.f89722b, this.f89723c, i14, i15, i16);
        }
    }

    /* renamed from: a */
    public static boolean m74077a() {
        return f89715b.f89719d.toLowerCase(Locale.US).contains("graalvm");
    }

    /* renamed from: b */
    public static boolean m74078b() {
        return System.getProperty("java.vm.name").contains("J9");
    }

    /* renamed from: c */
    public static boolean m74079c(int i14) {
        return f89714a.m74084a(i14);
    }

    /* renamed from: d */
    public static boolean m74080d(int i14, int i15, int i16) {
        return f89714a.m74085b(i14, i15, i16);
    }

    /* renamed from: e */
    public static b m74081e(String str) {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIndexOf = str.indexOf(45);
        int i14 = 0;
        if (iIndexOf >= 0) {
            str = str.substring(0, iIndexOf);
        }
        try {
            List<Integer> listM74082f = m74082f(str);
            iIntValue = listM74082f.get(0).intValue();
            try {
                if (iIntValue == 1) {
                    iIntValue = listM74082f.get(1).intValue();
                    iIntValue2 = listM74082f.get(2).intValue();
                    try {
                        iIntValue3 = listM74082f.get(3).intValue();
                    } catch (IndexOutOfBoundsException | NumberFormatException unused) {
                    }
                } else {
                    int iIntValue4 = listM74082f.get(1).intValue();
                    try {
                        iIntValue3 = listM74082f.get(2).intValue();
                        iIntValue2 = iIntValue4;
                    } catch (IndexOutOfBoundsException | NumberFormatException unused2) {
                        iIntValue2 = iIntValue4;
                    }
                }
                i14 = iIntValue3;
            } catch (IndexOutOfBoundsException | NumberFormatException unused3) {
                iIntValue2 = i14;
            }
        } catch (IndexOutOfBoundsException | NumberFormatException unused4) {
            iIntValue = 0;
            iIntValue2 = 0;
        }
        return new b(iIntValue, iIntValue2, i14);
    }

    /* renamed from: f */
    public static List<Integer> m74082f(String str) {
        ArrayList arrayList = new ArrayList();
        int length = str.length();
        int i14 = 0;
        for (int i15 = 0; i15 < length; i15++) {
            char cCharAt = str.charAt(i15);
            if (cCharAt >= '0' && cCharAt <= '9') {
                i14 = (i14 * 10) + (cCharAt - '0');
            } else {
                if (cCharAt != '.' && cCharAt != '_' && cCharAt != '+') {
                    throw new NumberFormatException();
                }
                arrayList.add(Integer.valueOf(i14));
                i14 = 0;
            }
        }
        arrayList.add(Integer.valueOf(i14));
        return arrayList;
    }

    /* compiled from: Platform.java */
    /* renamed from: ej0.r$a */
    public static final class a {

        /* renamed from: a */
        public final String f89716a;

        /* renamed from: b */
        public final String f89717b;

        /* renamed from: c */
        public final String f89718c;

        /* renamed from: d */
        public final String f89719d;

        /* renamed from: e */
        public final String f89720e;

        public a() {
            this(System.getProperty("java.version"), System.getProperty("java.runtime.version"), System.getProperty("java.runtime.name"), System.getProperty("java.vm.vendor"), System.getProperty("java.vendor.version"));
        }

        public a(String str, String str2, String str3, String str4, String str5) {
            this.f89716a = str3 == null ? "" : str3;
            this.f89717b = str4 == null ? "" : str4;
            str = str == null ? "" : str;
            this.f89718c = str;
            this.f89719d = str5 == null ? "" : str5;
            str2 = (str.isEmpty() || str2 == null) ? str : str2;
            this.f89720e = str.length() + 1 < str2.length() ? str2.substring(str.length() + 1) : "";
        }
    }
}
