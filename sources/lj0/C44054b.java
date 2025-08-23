package lj0;

import androidx.annotation.NonNull;

/* compiled from: Strings.java */
/* renamed from: lj0.b */
/* loaded from: classes17.dex */
public final class C44054b {
    @NonNull
    /* renamed from: a */
    public static String m138479a(String str) {
        if (str.isEmpty()) {
            return "";
        }
        StringBuilder sb4 = new StringBuilder(str.length());
        int i14 = -1;
        int i15 = -1;
        for (int i16 = 0; i16 < str.length(); i16++) {
            char cCharAt = str.charAt(i16);
            if (Character.isWhitespace(cCharAt)) {
                sb4.append('_');
            } else {
                if (i14 == -1) {
                    i14 = i16;
                }
                if (Character.isLetterOrDigit(cCharAt) || cCharAt == '_' || cCharAt == '-' || cCharAt == '/') {
                    sb4.append(Character.toLowerCase(cCharAt));
                } else {
                    sb4.append('_');
                }
                i15 = i16;
            }
        }
        return i14 == -1 ? "" : sb4.substring(i14, i15 + 1);
    }

    @NonNull
    /* renamed from: b */
    public static String m138480b(String str) {
        return "dd." + str;
    }

    @NonNull
    /* renamed from: c */
    public static String m138481c(String str) {
        return str == null ? "" : str.trim();
    }
}
