package com.onetrust.otpublishers.headless.gpp;

import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import java.util.regex.Pattern;

/* renamed from: com.onetrust.otpublishers.headless.gpp.a */
/* loaded from: classes11.dex */
public final class C19845a {

    /* renamed from: a */
    public static final Pattern f66450a = Pattern.compile("^[0-1]*$", 2);

    /* renamed from: a */
    public static String m56110a(String str) {
        if (!f66450a.matcher(str).matches()) {
            OTLogger.m55341a(6, "GPPBase64UrlEncoder", "Base64Url encoding failed");
        }
        while (str.length() % 6 > 0) {
            str = str + 0;
        }
        StringBuilder sb4 = new StringBuilder();
        int i14 = 0;
        while (i14 <= str.length() - 6) {
            int i15 = i14 + 6;
            String strSubstring = str.substring(i14, i15);
            try {
                if (!C19850f.f66464a.matcher(strSubstring).matches()) {
                    OTLogger.m55341a(6, "GPPIntegerEncoder", "Integer decode failed");
                }
                int i16 = 0;
                int i17 = 0;
                while (i16 < strSubstring.length()) {
                    int i18 = i16 + 1;
                    if (strSubstring.charAt(strSubstring.length() - i18) == '1') {
                        i17 += 1 << i16;
                    }
                    i16 = i18;
                }
                sb4.append("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_".charAt(i17));
                i14 = i15;
            } catch (Exception unused) {
                OTLogger.m55341a(6, "GPPBase64UrlEncoder", "Base64Url encoding failed");
            }
        }
        return sb4.toString();
    }
}
