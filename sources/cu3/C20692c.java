package cu3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: _ComparisonsJvm.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0010\u000f\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\u0010\u0014\n\u0002\b\u0005\u001a/\u0010\u0004\u001a\u00028\u0000\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0002\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a#\u0010\t\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00062\n\u0010\b\u001a\u00020\u0007\"\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a#\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\u000b2\n\u0010\b\u001a\u00020\f\"\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a/\u0010\u000f\u001a\u00028\u0000\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0002\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u000f\u0010\u0005\u001a#\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\u000b2\n\u0010\b\u001a\u00020\f\"\u00020\u000bH\u0007¢\u0006\u0004\b\u0010\u0010\u000e¨\u0006\u0011"}, m122960d2 = {"", "T", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "j", "(Ljava/lang/Comparable;Ljava/lang/Comparable;)Ljava/lang/Comparable;", "", "", "other", "i", "(I[I)I", "", "", "h", "(F[F)F", "l", "k", "kotlin-stdlib"}, m122961k = 5, m122962mv = {1, 9, 0}, m122964xi = 49, m122965xs = "kotlin/comparisons/ComparisonsKt")
/* renamed from: cu3.c */
/* loaded from: classes11.dex */
public class C20692c extends C20691b {
    @SinceKotlin
    /* renamed from: h */
    public static float m60635h(float f14, @NotNull float... other) {
        Intrinsics.checkNotNullParameter(other, "other");
        for (float f15 : other) {
            f14 = Math.max(f14, f15);
        }
        return f14;
    }

    @SinceKotlin
    /* renamed from: i */
    public static int m60636i(int i14, @NotNull int... other) {
        Intrinsics.checkNotNullParameter(other, "other");
        for (int i15 : other) {
            i14 = Math.max(i14, i15);
        }
        return i14;
    }

    @SinceKotlin
    @NotNull
    /* renamed from: j */
    public static <T extends Comparable<? super T>> T m60637j(@NotNull T a14, @NotNull T b14) {
        Intrinsics.checkNotNullParameter(a14, "a");
        Intrinsics.checkNotNullParameter(b14, "b");
        return a14.compareTo(b14) >= 0 ? a14 : b14;
    }

    @SinceKotlin
    /* renamed from: k */
    public static float m60638k(float f14, @NotNull float... other) {
        Intrinsics.checkNotNullParameter(other, "other");
        for (float f15 : other) {
            f14 = Math.min(f14, f15);
        }
        return f14;
    }

    @SinceKotlin
    @NotNull
    /* renamed from: l */
    public static <T extends Comparable<? super T>> T m60639l(@NotNull T a14, @NotNull T b14) {
        Intrinsics.checkNotNullParameter(a14, "a");
        Intrinsics.checkNotNullParameter(b14, "b");
        return a14.compareTo(b14) <= 0 ? a14 : b14;
    }
}
