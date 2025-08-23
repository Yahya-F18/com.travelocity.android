package lu3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.C41122a;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.OpenEndRange;
import org.jetbrains.annotations.NotNull;

/* compiled from: Ranges.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0010\u000f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0004\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a2\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000*\u00028\u00002\u0006\u0010\u0002\u001a\u00028\u0000H\u0087\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\"\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0007*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0004\b\b\u0010\t\u001a\"\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"", "T", "that", "Lkotlin/ranges/OpenEndRange;", "d", "(Ljava/lang/Comparable;Ljava/lang/Comparable;)Lkotlin/ranges/OpenEndRange;", "", "Lkotlin/ranges/ClosedFloatingPointRange;", "b", "(FF)Lkotlin/ranges/ClosedFloatingPointRange;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(FF)Lkotlin/ranges/OpenEndRange;", "", "isPositive", "", "step", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZLjava/lang/Number;)V", "kotlin-stdlib"}, m122961k = 5, m122962mv = {1, 9, 0}, m122964xi = 49, m122965xs = "kotlin/ranges/RangesKt")
/* renamed from: lu3.c */
/* loaded from: classes11.dex */
public class C45420c {
    /* renamed from: a */
    public static final void m143228a(boolean z14, @NotNull Number step) {
        Intrinsics.checkNotNullParameter(step, "step");
        if (z14) {
            return;
        }
        throw new IllegalArgumentException("Step must be positive, was: " + step + '.');
    }

    @SinceKotlin
    @NotNull
    /* renamed from: b */
    public static ClosedFloatingPointRange<Float> m143229b(float f14, float f15) {
        return new C45418a(f14, f15);
    }

    @SinceKotlin
    @WasExperimental
    @NotNull
    /* renamed from: c */
    public static OpenEndRange<Float> m143230c(float f14, float f15) {
        return new C45419b(f14, f15);
    }

    @SinceKotlin
    @WasExperimental
    @NotNull
    /* renamed from: d */
    public static <T extends Comparable<? super T>> OpenEndRange<T> m143231d(@NotNull T t14, @NotNull T that) {
        Intrinsics.checkNotNullParameter(t14, "<this>");
        Intrinsics.checkNotNullParameter(that, "that");
        return new C41122a(t14, that);
    }
}
