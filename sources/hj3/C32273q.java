package hj3;

import bj3.C6668s;
import java.util.regex.Pattern;

/* compiled from: VersionUtil.java */
/* renamed from: hj3.q */
/* loaded from: classes9.dex */
public class C32273q {

    /* renamed from: a */
    public static final Pattern f121308a = Pattern.compile("[-_./;:]");

    /* renamed from: a */
    public static C6668s m95600a(String str, String str2, String str3) {
        if (str != null) {
            String strTrim = str.trim();
            if (strTrim.length() > 0) {
                String[] strArrSplit = f121308a.split(strTrim);
                return new C6668s(m95601b(strArrSplit[0]), strArrSplit.length > 1 ? m95601b(strArrSplit[1]) : 0, strArrSplit.length > 2 ? m95601b(strArrSplit[2]) : 0, strArrSplit.length > 3 ? strArrSplit[3] : null, str2, str3);
            }
        }
        return C6668s.m28984l();
    }

    /* renamed from: b */
    public static int m95601b(String str) {
        int length = str.length();
        int i14 = 0;
        for (int i15 = 0; i15 < length; i15++) {
            char cCharAt = str.charAt(i15);
            if (cCharAt > '9' || cCharAt < '0') {
                break;
            }
            i14 = (i14 * 10) + (cCharAt - '0');
        }
        return i14;
    }

    /* renamed from: c */
    public static final void m95602c() {
        throw new RuntimeException("Internal error: this code path should never get executed");
    }
}
