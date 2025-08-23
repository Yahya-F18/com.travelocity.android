package com.google.android.gms.common.util;

import android.text.TextUtils;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: com.google.android.gms:play-services-basement@@18.5.0 */
/* loaded from: classes10.dex */
final class zze {
    private static final Pattern zza = Pattern.compile("\\\\u[0-9a-fA-F]{4}");

    public static String zza(String str) throws NumberFormatException {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        Matcher matcher = zza.matcher(str);
        StringBuilder sb4 = null;
        int iEnd = 0;
        while (matcher.find()) {
            if (sb4 == null) {
                sb4 = new StringBuilder();
            }
            int iStart = matcher.start();
            int i14 = iStart;
            while (i14 >= 0 && str.charAt(i14) == '\\') {
                i14--;
            }
            if ((iStart - i14) % 2 != 0) {
                int i15 = Integer.parseInt(matcher.group().substring(2), 16);
                sb4.append((CharSequence) str, iEnd, matcher.start());
                if (i15 == 92) {
                    sb4.append("\\\\");
                } else {
                    sb4.append(Character.toChars(i15));
                }
                iEnd = matcher.end();
            }
        }
        if (sb4 == null) {
            return str;
        }
        if (iEnd < matcher.regionEnd()) {
            sb4.append((CharSequence) str, iEnd, matcher.regionEnd());
        }
        return sb4.toString();
    }
}
