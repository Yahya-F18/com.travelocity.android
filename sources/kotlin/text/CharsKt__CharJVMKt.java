package kotlin.text;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CharJVM.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0010\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\t\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\b\u001a\u001f\u0010\r\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"", "", "b", "(C)Z", "Ljava/util/Locale;", C20314k.a.f69542n, "", "d", "(CLjava/util/Locale;)Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "char", "", "radix", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(CI)I", "checkRadix", "(I)I", "kotlin-stdlib"}, m122961k = 5, m122962mv = {1, 9, 0}, m122964xi = 49, m122965xs = "kotlin/text/CharsKt")
/* loaded from: classes11.dex */
public class CharsKt__CharJVMKt {
    /* renamed from: a */
    public static final int m130182a(char c14, int i14) {
        return Character.digit((int) c14, i14);
    }

    /* renamed from: b */
    public static boolean m130183b(char c14) {
        return Character.isWhitespace(c14) || Character.isSpaceChar(c14);
    }

    @SinceKotlin
    @WasExperimental
    @NotNull
    /* renamed from: c */
    public static String m130184c(char c14, @NotNull Locale locale) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        String strM130185d = m130185d(c14, locale);
        if (strM130185d.length() <= 1) {
            String strValueOf = String.valueOf(c14);
            Intrinsics.m123813h(strValueOf, "null cannot be cast to non-null type java.lang.String");
            String upperCase = strValueOf.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            if (Intrinsics.m123810e(strM130185d, upperCase)) {
                return String.valueOf(Character.toTitleCase(c14));
            }
        } else if (c14 != 329) {
            char cCharAt = strM130185d.charAt(0);
            Intrinsics.m123813h(strM130185d, "null cannot be cast to non-null type java.lang.String");
            String strSubstring = strM130185d.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            Intrinsics.m123813h(strSubstring, "null cannot be cast to non-null type java.lang.String");
            String lowerCase = strSubstring.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return cCharAt + lowerCase;
        }
        return strM130185d;
    }

    @PublishedApi
    public static int checkRadix(int i14) {
        if (2 <= i14 && i14 < 37) {
            return i14;
        }
        throw new IllegalArgumentException("radix " + i14 + " was not in valid range " + new IntRange(2, 36));
    }

    @SinceKotlin
    @WasExperimental
    @NotNull
    /* renamed from: d */
    public static final String m130185d(char c14, @NotNull Locale locale) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        String strValueOf = String.valueOf(c14);
        Intrinsics.m123813h(strValueOf, "null cannot be cast to non-null type java.lang.String");
        String upperCase = strValueOf.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }
}
