package op3;

/* compiled from: JavaVersion.java */
/* renamed from: op3.e */
/* loaded from: classes10.dex */
public final class C58188e {

    /* renamed from: a */
    public static final int f231467a = m182047a();

    /* renamed from: a */
    public static int m182047a() {
        return m182049c(System.getProperty("java.version"));
    }

    /* renamed from: b */
    public static int m182048b(String str) {
        try {
            StringBuilder sb4 = new StringBuilder();
            for (int i14 = 0; i14 < str.length(); i14++) {
                char cCharAt = str.charAt(i14);
                if (!Character.isDigit(cCharAt)) {
                    break;
                }
                sb4.append(cCharAt);
            }
            return Integer.parseInt(sb4.toString());
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    /* renamed from: c */
    public static int m182049c(String str) throws NumberFormatException {
        int iM182051e = m182051e(str);
        if (iM182051e == -1) {
            iM182051e = m182048b(str);
        }
        if (iM182051e == -1) {
            return 6;
        }
        return iM182051e;
    }

    /* renamed from: d */
    public static boolean m182050d() {
        return f231467a >= 9;
    }

    /* renamed from: e */
    public static int m182051e(String str) throws NumberFormatException {
        try {
            String[] strArrSplit = str.split("[._]");
            int i14 = Integer.parseInt(strArrSplit[0]);
            return (i14 != 1 || strArrSplit.length <= 1) ? i14 : Integer.parseInt(strArrSplit[1]);
        } catch (NumberFormatException unused) {
            return -1;
        }
    }
}
