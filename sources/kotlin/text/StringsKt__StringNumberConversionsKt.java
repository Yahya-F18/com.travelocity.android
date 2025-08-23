package kotlin.text;

import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: StringNumberConversions.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0001\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001d\u0010\u0005\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007*\u00020\u0000H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u001d\u0010\n\u001a\u0004\u0018\u00010\u0007*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"", "", "toIntOrNull", "(Ljava/lang/String;)Ljava/lang/Integer;", "radix", "p", "(Ljava/lang/String;I)Ljava/lang/Integer;", "", "q", "(Ljava/lang/String;)Ljava/lang/Long;", "r", "(Ljava/lang/String;I)Ljava/lang/Long;", "input", "", "o", "(Ljava/lang/String;)Ljava/lang/Void;", "kotlin-stdlib"}, m122961k = 5, m122962mv = {1, 9, 0}, m122964xi = 49, m122965xs = "kotlin/text/StringsKt")
/* loaded from: classes11.dex */
public class StringsKt__StringNumberConversionsKt extends C41404j {
    @NotNull
    /* renamed from: o */
    public static final Void m130273o(@NotNull String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        throw new NumberFormatException("Invalid number format: '" + input + '\'');
    }

    @SinceKotlin
    /* renamed from: p */
    public static final Integer m130274p(@NotNull String str, int i14) {
        boolean z14;
        int i15;
        int i16;
        Intrinsics.checkNotNullParameter(str, "<this>");
        CharsKt__CharJVMKt.checkRadix(i14);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i17 = 0;
        char cCharAt = str.charAt(0);
        int i18 = -2147483647;
        if (Intrinsics.m123814i(cCharAt, 48) < 0) {
            i15 = 1;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '+') {
                z14 = false;
            } else {
                if (cCharAt != '-') {
                    return null;
                }
                i18 = Integer.MIN_VALUE;
                z14 = true;
            }
        } else {
            z14 = false;
            i15 = 0;
        }
        int i19 = -59652323;
        while (i15 < length) {
            int iM130182a = CharsKt__CharJVMKt.m130182a(str.charAt(i15), i14);
            if (iM130182a < 0) {
                return null;
            }
            if ((i17 < i19 && (i19 != -59652323 || i17 < (i19 = i18 / i14))) || (i16 = i17 * i14) < i18 + iM130182a) {
                return null;
            }
            i17 = i16 - iM130182a;
            i15++;
        }
        return z14 ? Integer.valueOf(i17) : Integer.valueOf(-i17);
    }

    @SinceKotlin
    /* renamed from: q */
    public static Long m130275q(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return m130276r(str, 10);
    }

    @SinceKotlin
    /* renamed from: r */
    public static final Long m130276r(@NotNull String str, int i14) {
        boolean z14;
        Intrinsics.checkNotNullParameter(str, "<this>");
        CharsKt__CharJVMKt.checkRadix(i14);
        int length = str.length();
        Long l14 = null;
        if (length == 0) {
            return null;
        }
        int i15 = 0;
        char cCharAt = str.charAt(0);
        long j14 = -9223372036854775807L;
        if (Intrinsics.m123814i(cCharAt, 48) < 0) {
            z14 = true;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '+') {
                z14 = false;
                i15 = 1;
            } else {
                if (cCharAt != '-') {
                    return null;
                }
                j14 = Long.MIN_VALUE;
                i15 = 1;
            }
        } else {
            z14 = false;
        }
        long j15 = 0;
        long j16 = -256204778801521550L;
        while (i15 < length) {
            int iM130182a = CharsKt__CharJVMKt.m130182a(str.charAt(i15), i14);
            if (iM130182a < 0) {
                return l14;
            }
            if (j15 < j16) {
                if (j16 != -256204778801521550L) {
                    return l14;
                }
                j16 = j14 / i14;
                if (j15 < j16) {
                    return l14;
                }
            }
            Long l15 = l14;
            int i16 = i15;
            long j17 = j15 * i14;
            long j18 = iM130182a;
            if (j17 < j14 + j18) {
                return l15;
            }
            j15 = j17 - j18;
            i15 = i16 + 1;
            l14 = l15;
        }
        return z14 ? Long.valueOf(j15) : Long.valueOf(-j15);
    }

    @SinceKotlin
    public static Integer toIntOrNull(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return m130274p(str, 10);
    }
}
