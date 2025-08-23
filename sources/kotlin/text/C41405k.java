package kotlin.text;

import io.ably.lib.transport.Defaults;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.collections.AbstractList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;

/* compiled from: StringsJVM.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\f\n\u0002\b\t\n\u0002\u0010\u0019\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\n\n\u0002\u0010\r\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0004\u001a\u00020\u0002*\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a+\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\n\u001a+\u0010\r\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a+\u0010\u000f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u000e\u001a\u0013\u0010\u0011\u001a\u00020\u0000*\u00020\u0010H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a'\u0010\u0016\u001a\u00020\u0000*\u00020\u00102\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0013\u0010\u0019\u001a\u00020\u0000*\u00020\u0018H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0013\u0010\u001b\u001a\u00020\u0018*\u00020\u0000H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a#\u0010\u001e\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u001e\u0010\u0005\u001a+\u0010\u001f\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u001f\u0010 \u001a#\u0010\"\u001a\u00020\u0002*\u00020\u00002\u0006\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\"\u0010\u0005\u001a \u0010$\u001a\u00020\u0002*\u0004\u0018\u00010#2\b\u0010\u0001\u001a\u0004\u0018\u00010#H\u0087\u0004¢\u0006\u0004\b$\u0010%\u001a'\u0010&\u001a\u00020\u0002*\u0004\u0018\u00010#2\b\u0010\u0001\u001a\u0004\u0018\u00010#2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b&\u0010'\u001a;\u0010+\u001a\u00020\u0002*\u00020\u00002\u0006\u0010(\u001a\u00020\u00132\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010)\u001a\u00020\u00132\u0006\u0010*\u001a\u00020\u00132\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b+\u0010,\u001a\u0019\u0010.\u001a\u00020\u0000*\u00020#2\u0006\u0010-\u001a\u00020\u0013¢\u0006\u0004\b.\u0010/\"%\u00105\u001a\u0012\u0012\u0004\u0012\u00020\u000001j\b\u0012\u0004\u0012\u00020\u0000`2*\u0002008F¢\u0006\u0006\u001a\u0004\b3\u00104¨\u00066"}, m122960d2 = {"", "other", "", "ignoreCase", "A", "(Ljava/lang/String;Ljava/lang/String;Z)Z", "", "oldChar", "newChar", "G", "(Ljava/lang/String;CCZ)Ljava/lang/String;", "oldValue", "newValue", "H", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;", "K", "", "s", "([C)Ljava/lang/String;", "", "startIndex", "endIndex", "t", "([CII)Ljava/lang/String;", "", "w", "([B)Ljava/lang/String;", "x", "(Ljava/lang/String;)[B", "prefix", "N", "M", "(Ljava/lang/String;Ljava/lang/String;IZ)Z", "suffix", "y", "", "u", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z", Defaults.ABLY_VERSION_PARAM, "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z", "thisOffset", "otherOffset", "length", "D", "(Ljava/lang/String;ILjava/lang/String;IIZ)Z", "n", "F", "(Ljava/lang/CharSequence;I)Ljava/lang/String;", "Lkotlin/String$Companion;", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "C", "(Lkotlin/jvm/internal/StringCompanionObject;)Ljava/util/Comparator;", "CASE_INSENSITIVE_ORDER", "kotlin-stdlib"}, m122961k = 5, m122962mv = {1, 9, 0}, m122964xi = 49, m122965xs = "kotlin/text/StringsKt")
@SourceDebugExtension
/* renamed from: kotlin.text.k */
/* loaded from: classes11.dex */
public class C41405k extends StringsKt__StringNumberConversionsKt {
    /* renamed from: A */
    public static boolean m130398A(String str, String str2, boolean z14) {
        return str == null ? str2 == null : !z14 ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    /* renamed from: B */
    public static /* synthetic */ boolean m130399B(String str, String str2, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        return m130398A(str, str2, z14);
    }

    @NotNull
    /* renamed from: C */
    public static Comparator<String> m130400C(@NotNull StringCompanionObject stringCompanionObject) {
        Intrinsics.checkNotNullParameter(stringCompanionObject, "<this>");
        Comparator<String> CASE_INSENSITIVE_ORDER = String.CASE_INSENSITIVE_ORDER;
        Intrinsics.checkNotNullExpressionValue(CASE_INSENSITIVE_ORDER, "CASE_INSENSITIVE_ORDER");
        return CASE_INSENSITIVE_ORDER;
    }

    /* renamed from: D */
    public static boolean m130401D(@NotNull String str, int i14, @NotNull String other, int i15, int i16, boolean z14) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        return !z14 ? str.regionMatches(i14, other, i15, i16) : str.regionMatches(z14, i14, other, i15, i16);
    }

    /* renamed from: E */
    public static /* synthetic */ boolean m130402E(String str, int i14, String str2, int i15, int i16, boolean z14, int i17, Object obj) {
        if ((i17 & 16) != 0) {
            z14 = false;
        }
        return m130401D(str, i14, str2, i15, i16, z14);
    }

    @NotNull
    /* renamed from: F */
    public static String m130403F(@NotNull CharSequence charSequence, int i14) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        if (i14 < 0) {
            throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i14 + '.').toString());
        }
        if (i14 == 0) {
            return "";
        }
        int i15 = 1;
        if (i14 == 1) {
            return charSequence.toString();
        }
        int length = charSequence.length();
        if (length == 0) {
            return "";
        }
        if (length == 1) {
            char cCharAt = charSequence.charAt(0);
            char[] cArr = new char[i14];
            for (int i16 = 0; i16 < i14; i16++) {
                cArr[i16] = cCharAt;
            }
            return new String(cArr);
        }
        StringBuilder sb4 = new StringBuilder(charSequence.length() * i14);
        if (1 <= i14) {
            while (true) {
                sb4.append(charSequence);
                if (i15 == i14) {
                    break;
                }
                i15++;
            }
        }
        String string = sb4.toString();
        Intrinsics.m123812g(string);
        return string;
    }

    @NotNull
    /* renamed from: G */
    public static final String m130404G(@NotNull String str, char c14, char c15, boolean z14) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (!z14) {
            String strReplace = str.replace(c14, c15);
            Intrinsics.checkNotNullExpressionValue(strReplace, "replace(...)");
            return strReplace;
        }
        StringBuilder sb4 = new StringBuilder(str.length());
        for (int i14 = 0; i14 < str.length(); i14++) {
            char cCharAt = str.charAt(i14);
            if (C41395a.m130381f(cCharAt, c14, z14)) {
                cCharAt = c15;
            }
            sb4.append(cCharAt);
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @NotNull
    /* renamed from: H */
    public static String m130405H(@NotNull String str, @NotNull String oldValue, @NotNull String newValue, boolean z14) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(oldValue, "oldValue");
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        int i14 = 0;
        int iM130327h0 = StringsKt__StringsKt.m130327h0(str, oldValue, 0, z14);
        if (iM130327h0 < 0) {
            return str;
        }
        int length = oldValue.length();
        int iM123969g = C41123b.m123969g(length, 1);
        int length2 = (str.length() - length) + newValue.length();
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb4 = new StringBuilder(length2);
        do {
            sb4.append((CharSequence) str, i14, iM130327h0);
            sb4.append(newValue);
            i14 = iM130327h0 + length;
            if (iM130327h0 >= str.length()) {
                break;
            }
            iM130327h0 = StringsKt__StringsKt.m130327h0(str, oldValue, iM130327h0 + iM123969g, z14);
        } while (iM130327h0 > 0);
        sb4.append((CharSequence) str, i14, str.length());
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* renamed from: I */
    public static /* synthetic */ String m130406I(String str, char c14, char c15, boolean z14, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            z14 = false;
        }
        return m130404G(str, c14, c15, z14);
    }

    /* renamed from: J */
    public static /* synthetic */ String m130407J(String str, String str2, String str3, boolean z14, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            z14 = false;
        }
        return m130405H(str, str2, str3, z14);
    }

    @NotNull
    /* renamed from: K */
    public static final String m130408K(@NotNull String str, @NotNull String oldValue, @NotNull String newValue, boolean z14) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(oldValue, "oldValue");
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        int iM130335l0 = StringsKt__StringsKt.m130335l0(str, oldValue, 0, z14, 2, null);
        return iM130335l0 < 0 ? str : StringsKt__StringsKt.m130290N0(str, iM130335l0, oldValue.length() + iM130335l0, newValue).toString();
    }

    /* renamed from: L */
    public static /* synthetic */ String m130409L(String str, String str2, String str3, boolean z14, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            z14 = false;
        }
        return m130408K(str, str2, str3, z14);
    }

    /* renamed from: M */
    public static boolean m130410M(@NotNull String str, @NotNull String prefix, int i14, boolean z14) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        return !z14 ? str.startsWith(prefix, i14) : m130401D(str, i14, prefix, 0, prefix.length(), z14);
    }

    /* renamed from: N */
    public static boolean m130411N(@NotNull String str, @NotNull String prefix, boolean z14) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        return !z14 ? str.startsWith(prefix) : m130401D(str, 0, prefix, 0, prefix.length(), z14);
    }

    /* renamed from: O */
    public static /* synthetic */ boolean m130412O(String str, String str2, int i14, boolean z14, int i15, Object obj) {
        if ((i15 & 4) != 0) {
            z14 = false;
        }
        return m130410M(str, str2, i14, z14);
    }

    /* renamed from: P */
    public static /* synthetic */ boolean m130413P(String str, String str2, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        return m130411N(str, str2, z14);
    }

    @SinceKotlin
    @NotNull
    /* renamed from: s */
    public static String m130414s(@NotNull char[] cArr) {
        Intrinsics.checkNotNullParameter(cArr, "<this>");
        return new String(cArr);
    }

    @SinceKotlin
    @NotNull
    /* renamed from: t */
    public static String m130415t(@NotNull char[] cArr, int i14, int i15) {
        Intrinsics.checkNotNullParameter(cArr, "<this>");
        AbstractList.INSTANCE.m123097a(i14, i15, cArr.length);
        return new String(cArr, i14, i15 - i14);
    }

    @SinceKotlin
    /* renamed from: u */
    public static boolean m130416u(CharSequence charSequence, CharSequence charSequence2) {
        return (!(charSequence instanceof String) || charSequence2 == null) ? StringsKt__StringsKt.m130305W(charSequence, charSequence2) : ((String) charSequence).contentEquals(charSequence2);
    }

    @SinceKotlin
    /* renamed from: v */
    public static boolean m130417v(CharSequence charSequence, CharSequence charSequence2, boolean z14) {
        return z14 ? StringsKt__StringsKt.m130303V(charSequence, charSequence2) : m130416u(charSequence, charSequence2);
    }

    @SinceKotlin
    @NotNull
    /* renamed from: w */
    public static String m130418w(@NotNull byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        return new String(bArr, Charsets.UTF_8);
    }

    @SinceKotlin
    @NotNull
    /* renamed from: x */
    public static byte[] m130419x(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return bytes;
    }

    /* renamed from: y */
    public static boolean m130420y(@NotNull String str, @NotNull String suffix, boolean z14) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        return !z14 ? str.endsWith(suffix) : m130401D(str, str.length() - suffix.length(), suffix, 0, suffix.length(), true);
    }

    /* renamed from: z */
    public static /* synthetic */ boolean m130421z(String str, String str2, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        return m130420y(str, str2, z14);
    }
}
