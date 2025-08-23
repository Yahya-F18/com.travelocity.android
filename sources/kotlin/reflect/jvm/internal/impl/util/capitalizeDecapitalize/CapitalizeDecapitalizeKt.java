package kotlin.reflect.jvm.internal.impl.util.capitalizeDecapitalize;

import java.util.Iterator;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: capitalizeDecapitalize.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class CapitalizeDecapitalizeKt {
    @NotNull
    /* renamed from: a */
    public static final String m130015a(@NotNull String str) {
        char cCharAt;
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (str.length() == 0 || 'a' > (cCharAt = str.charAt(0)) || cCharAt >= '{') {
            return str;
        }
        StringBuilder sb4 = new StringBuilder(str.length());
        sb4.append(Character.toUpperCase(cCharAt));
        sb4.append((CharSequence) str, 1, str.length());
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @NotNull
    /* renamed from: b */
    public static final String m130016b(@NotNull String str) {
        char cCharAt;
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (str.length() == 0 || 'A' > (cCharAt = str.charAt(0)) || cCharAt >= '[') {
            return str;
        }
        char lowerCase = Character.toLowerCase(cCharAt);
        String strSubstring = str.substring(1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return lowerCase + strSubstring;
    }

    @NotNull
    /* renamed from: c */
    public static final String m130017c(@NotNull String str, boolean z14) {
        Integer next;
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (str.length() == 0 || !m130018d(str, 0, z14)) {
            return str;
        }
        if (str.length() == 1 || !m130018d(str, 1, z14)) {
            if (z14) {
                return m130016b(str);
            }
            if (str.length() <= 0) {
                return str;
            }
            char lowerCase = Character.toLowerCase(str.charAt(0));
            String strSubstring = str.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return lowerCase + strSubstring;
        }
        Iterator<Integer> it = StringsKt.m130321e0(str).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (!m130018d(str, next.intValue(), z14)) {
                break;
            }
        }
        Integer num = next;
        if (num == null) {
            return m130019e(str, z14);
        }
        int iIntValue = num.intValue() - 1;
        StringBuilder sb4 = new StringBuilder();
        String strSubstring2 = str.substring(0, iIntValue);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        sb4.append(m130019e(strSubstring2, z14));
        String strSubstring3 = str.substring(iIntValue);
        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
        sb4.append(strSubstring3);
        return sb4.toString();
    }

    /* renamed from: d */
    public static final boolean m130018d(String str, int i14, boolean z14) {
        char cCharAt = str.charAt(i14);
        return z14 ? 'A' <= cCharAt && cCharAt < '[' : Character.isUpperCase(cCharAt);
    }

    /* renamed from: e */
    public static final String m130019e(String str, boolean z14) {
        if (z14) {
            return m130020f(str);
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    @NotNull
    /* renamed from: f */
    public static final String m130020f(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        StringBuilder sb4 = new StringBuilder(str.length());
        int length = str.length();
        for (int i14 = 0; i14 < length; i14++) {
            char cCharAt = str.charAt(i14);
            if ('A' <= cCharAt && cCharAt < '[') {
                cCharAt = Character.toLowerCase(cCharAt);
            }
            sb4.append(cCharAt);
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
