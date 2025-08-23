package kotlin.text;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.ExperimentalStdlibApi;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.AbstractList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.text.HexFormat;
import org.jetbrains.annotations.NotNull;

/* compiled from: HexExtensions.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\b\n\u0002\u0010\u0016\n\u0002\b\u0003\u001a1\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a3\u0010\n\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\n\u0010\u000b\u001aC\u0010\u0011\u001a\u00020\u0010*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a+\u0010\u0013\u001a\u00020\u0010*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a#\u0010\u0015\u001a\u00020\u0010*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a#\u0010\u0017\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a3\u0010\u001b\u001a\u00020\u0010*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001a3\u0010 \u001a\u00020\u0010*\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u0000H\u0002¢\u0006\u0004\b \u0010!\u001a3\u0010\"\u001a\u00020\u0010*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\"\u0010!\u001a\u001b\u0010$\u001a\u00020#*\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u0001H\u0002¢\u0006\u0004\b$\u0010%\" \u0010,\u001a\u00020&8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010'\u0012\u0004\b*\u0010+\u001a\u0004\b(\u0010)\"\u0014\u0010-\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010'\"\u0014\u0010.\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010'\"\u0014\u00101\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u00100¨\u00062"}, m122960d2 = {"", "", "startIndex", "endIndex", "Lkotlin/text/HexFormat;", "format", "", "e", "(Ljava/lang/String;IILkotlin/text/HexFormat;)J", "typeHexLength", "g", "(Ljava/lang/String;IILkotlin/text/HexFormat;I)J", "prefix", "suffix", "", "ignoreCase", "", "b", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;ZI)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;III)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;II)V", "h", "(Ljava/lang/String;II)J", "specifier", "expected", "j", "(Ljava/lang/String;IILjava/lang/String;I)V", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "part", "partName", "l", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;)V", "k", "", "i", "(Ljava/lang/String;I)Ljava/lang/Void;", "", "[I", "d", "()[I", "getBYTE_TO_LOWER_CASE_HEX_DIGITS$annotations", "()V", "BYTE_TO_LOWER_CASE_HEX_DIGITS", "BYTE_TO_UPPER_CASE_HEX_DIGITS", "HEX_DIGITS_TO_DECIMAL", "", "[J", "HEX_DIGITS_TO_LONG_DECIMAL", "kotlin-stdlib"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class HexExtensionsKt {

    /* renamed from: a */
    @NotNull
    public static final int[] f164421a;

    /* renamed from: b */
    @NotNull
    public static final int[] f164422b;

    /* renamed from: c */
    @NotNull
    public static final int[] f164423c;

    /* renamed from: d */
    @NotNull
    public static final long[] f164424d;

    static {
        int[] iArr = new int[256];
        int i14 = 0;
        for (int i15 = 0; i15 < 256; i15++) {
            iArr[i15] = "0123456789abcdef".charAt(i15 & 15) | ("0123456789abcdef".charAt(i15 >> 4) << '\b');
        }
        f164421a = iArr;
        int[] iArr2 = new int[256];
        for (int i16 = 0; i16 < 256; i16++) {
            iArr2[i16] = "0123456789ABCDEF".charAt(i16 & 15) | ("0123456789ABCDEF".charAt(i16 >> 4) << '\b');
        }
        f164422b = iArr2;
        int[] iArr3 = new int[256];
        for (int i17 = 0; i17 < 256; i17++) {
            iArr3[i17] = -1;
        }
        int i18 = 0;
        int i19 = 0;
        while (i18 < "0123456789abcdef".length()) {
            iArr3["0123456789abcdef".charAt(i18)] = i19;
            i18++;
            i19++;
        }
        int i24 = 0;
        int i25 = 0;
        while (i24 < "0123456789ABCDEF".length()) {
            iArr3["0123456789ABCDEF".charAt(i24)] = i25;
            i24++;
            i25++;
        }
        f164423c = iArr3;
        long[] jArr = new long[256];
        for (int i26 = 0; i26 < 256; i26++) {
            jArr[i26] = -1;
        }
        int i27 = 0;
        int i28 = 0;
        while (i27 < "0123456789abcdef".length()) {
            jArr["0123456789abcdef".charAt(i27)] = i28;
            i27++;
            i28++;
        }
        int i29 = 0;
        while (i14 < "0123456789ABCDEF".length()) {
            jArr["0123456789ABCDEF".charAt(i14)] = i29;
            i14++;
            i29++;
        }
        f164424d = jArr;
    }

    /* renamed from: a */
    public static final void m130194a(String str, int i14, int i15, int i16) {
        int i17 = i15 - i14;
        if (i17 < 1) {
            m130203j(str, i14, i15, "at least", 1);
        } else if (i17 > i16) {
            m130196c(str, i14, (i17 + i14) - i16);
        }
    }

    /* renamed from: b */
    public static final void m130195b(String str, int i14, int i15, String str2, String str3, boolean z14, int i16) {
        if ((i15 - i14) - str2.length() <= str3.length()) {
            m130204k(str, i14, i15, str2, str3);
        }
        if (str2.length() != 0) {
            int length = str2.length();
            for (int i17 = 0; i17 < length; i17++) {
                if (!C41395a.m130381f(str2.charAt(i17), str.charAt(i14 + i17), z14)) {
                    m130205l(str, i14, i15, str2, "prefix");
                }
            }
            i14 += str2.length();
        }
        int length2 = i15 - str3.length();
        if (str3.length() != 0) {
            int length3 = str3.length();
            for (int i18 = 0; i18 < length3; i18++) {
                if (!C41395a.m130381f(str3.charAt(i18), str.charAt(length2 + i18), z14)) {
                    m130205l(str, length2, i15, str3, "suffix");
                }
            }
        }
        m130194a(str, i14, length2, i16);
    }

    /* renamed from: c */
    public static final void m130196c(String str, int i14, int i15) {
        while (i14 < i15) {
            if (str.charAt(i14) != '0') {
                throw new NumberFormatException("Expected the hexadecimal digit '0' at index " + i14 + ", but was '" + str.charAt(i14) + "'.\nThe result won't fit the type being parsed.");
            }
            i14++;
        }
    }

    @NotNull
    /* renamed from: d */
    public static final int[] m130197d() {
        return f164421a;
    }

    @ExperimentalStdlibApi
    /* renamed from: e */
    public static final long m130198e(@NotNull String str, int i14, int i15, @NotNull HexFormat format) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(format, "format");
        return m130200g(str, i14, i15, format, 16);
    }

    /* renamed from: f */
    public static /* synthetic */ long m130199f(String str, int i14, int i15, HexFormat hexFormat, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            i14 = 0;
        }
        if ((i16 & 2) != 0) {
            i15 = str.length();
        }
        if ((i16 & 4) != 0) {
            hexFormat = HexFormat.INSTANCE.m130218a();
        }
        return m130198e(str, i14, i15, hexFormat);
    }

    @ExperimentalStdlibApi
    /* renamed from: g */
    public static final long m130200g(String str, int i14, int i15, HexFormat hexFormat, int i16) {
        AbstractList.INSTANCE.m123097a(i14, i15, str.length());
        HexFormat.NumberHexFormat numberHexFormatM130207b = hexFormat.getNumber();
        if (numberHexFormatM130207b.getIsDigitsOnly()) {
            m130194a(str, i14, i15, i16);
            return m130201h(str, i14, i15);
        }
        String strM130223e = numberHexFormatM130207b.getPrefix();
        String strM130225g = numberHexFormatM130207b.getSuffix();
        m130195b(str, i14, i15, strM130223e, strM130225g, numberHexFormatM130207b.getIgnoreCase(), i16);
        return m130201h(str, i14 + strM130223e.length(), i15 - strM130225g.length());
    }

    /* renamed from: h */
    public static final long m130201h(String str, int i14, int i15) {
        long j14 = 0;
        while (i14 < i15) {
            long j15 = j14 << 4;
            char cCharAt = str.charAt(i14);
            if ((cCharAt >>> '\b') == 0) {
                long j16 = f164424d[cCharAt];
                if (j16 >= 0) {
                    j14 = j15 | j16;
                    i14++;
                }
            }
            m130202i(str, i14);
            throw new KotlinNothingValueException();
        }
        return j14;
    }

    /* renamed from: i */
    public static final Void m130202i(String str, int i14) {
        throw new NumberFormatException("Expected a hexadecimal digit at index " + i14 + ", but was " + str.charAt(i14));
    }

    /* renamed from: j */
    public static final void m130203j(String str, int i14, int i15, String str2, int i16) {
        Intrinsics.m123813h(str, "null cannot be cast to non-null type java.lang.String");
        String strSubstring = str.substring(i14, i15);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        throw new NumberFormatException("Expected " + str2 + ' ' + i16 + " hexadecimal digits at index " + i14 + ", but was \"" + strSubstring + "\" of length " + (i15 - i14));
    }

    /* renamed from: k */
    public static final void m130204k(String str, int i14, int i15, String str2, String str3) {
        Intrinsics.m123813h(str, "null cannot be cast to non-null type java.lang.String");
        String strSubstring = str.substring(i14, i15);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        throw new NumberFormatException("Expected a hexadecimal number with prefix \"" + str2 + "\" and suffix \"" + str3 + "\", but was " + strSubstring);
    }

    /* renamed from: l */
    public static final void m130205l(String str, int i14, int i15, String str2, String str3) {
        int iM123974l = C41123b.m123974l(str2.length() + i14, i15);
        Intrinsics.m123813h(str, "null cannot be cast to non-null type java.lang.String");
        String strSubstring = str.substring(i14, iM123974l);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        throw new NumberFormatException("Expected " + str3 + " \"" + str2 + "\" at index " + i14 + ", but was " + strSubstring);
    }
}
