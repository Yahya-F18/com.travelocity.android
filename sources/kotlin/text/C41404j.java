package kotlin.text;

import java.math.BigInteger;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: StringNumberConversionsJVM.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0010\u000e\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u00020\u0000H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007*\u00020\u0000H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u001d\u0010\f\u001a\u0004\u0018\u00010\u0007*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"", "", "n", "(Ljava/lang/String;)Ljava/lang/Float;", "", "m", "(Ljava/lang/String;)Ljava/lang/Double;", "Ljava/math/BigInteger;", "k", "(Ljava/lang/String;)Ljava/math/BigInteger;", "", "radix", "l", "(Ljava/lang/String;I)Ljava/math/BigInteger;", "kotlin-stdlib"}, m122961k = 5, m122962mv = {1, 9, 0}, m122964xi = 49, m122965xs = "kotlin/text/StringsKt")
@SourceDebugExtension
/* renamed from: kotlin.text.j */
/* loaded from: classes11.dex */
public class C41404j extends C41403i {
    @SinceKotlin
    /* renamed from: k */
    public static BigInteger m130394k(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return m130395l(str, 10);
    }

    @SinceKotlin
    /* renamed from: l */
    public static final BigInteger m130395l(@NotNull String str, int i14) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        CharsKt__CharJVMKt.checkRadix(i14);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        if (length != 1) {
            for (int i15 = str.charAt(0) == '-' ? 1 : 0; i15 < length; i15++) {
                if (CharsKt__CharJVMKt.m130182a(str.charAt(i15), i14) < 0) {
                    return null;
                }
            }
        } else if (CharsKt__CharJVMKt.m130182a(str.charAt(0), i14) < 0) {
            return null;
        }
        return new BigInteger(str, CharsKt__CharJVMKt.checkRadix(i14));
    }

    @SinceKotlin
    /* renamed from: m */
    public static Double m130396m(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            if (C41397c.value.m130253h(str)) {
                return Double.valueOf(Double.parseDouble(str));
            }
        } catch (NumberFormatException unused) {
        }
        return null;
    }

    @SinceKotlin
    /* renamed from: n */
    public static Float m130397n(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            if (C41397c.value.m130253h(str)) {
                return Float.valueOf(Float.parseFloat(str));
            }
        } catch (NumberFormatException unused) {
        }
        return null;
    }
}
