package com.onetrust.otpublishers.headless.gpp;

import java.util.regex.Pattern;

/* renamed from: com.onetrust.otpublishers.headless.gpp.f */
/* loaded from: classes11.dex */
public final class C19850f {

    /* renamed from: a */
    public static final Pattern f66464a = Pattern.compile("^[0-1]*$", 2);

    /* renamed from: a */
    public static String m56136a(int i14, int i15) {
        StringBuilder sb4 = new StringBuilder();
        while (true) {
            String str = "0";
            if (i14 <= 0) {
                break;
            }
            if ((i14 & 1) == 1) {
                str = "1";
            }
            sb4.insert(0, str);
            i14 >>= 1;
        }
        while (sb4.length() < i15) {
            sb4.insert(0, "0");
        }
        return sb4.toString();
    }
}
