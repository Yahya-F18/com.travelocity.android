package kotlin.jvm.internal;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.collections.BooleanIterator;
import kotlin.collections.ByteIterator;
import kotlin.collections.CharIterator;
import kotlin.collections.DoubleIterator;
import kotlin.collections.FloatIterator;
import kotlin.collections.IntIterator;
import kotlin.collections.LongIterator;
import kotlin.collections.ShortIterator;
import org.jetbrains.annotations.NotNull;

/* compiled from: ArrayIterators.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0019\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0017\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b\u001a\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f\u001a\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0015\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0001\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0015\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0001\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0015\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0001\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"", "array", "Lkotlin/collections/ByteIterator;", "b", "([B)Lkotlin/collections/ByteIterator;", "", "Lkotlin/collections/CharIterator;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "([C)Lkotlin/collections/CharIterator;", "", "Lkotlin/collections/ShortIterator;", "h", "([S)Lkotlin/collections/ShortIterator;", "", "Lkotlin/collections/IntIterator;", PhoneLaunchActivity.TAG, "([I)Lkotlin/collections/IntIterator;", "", "Lkotlin/collections/LongIterator;", "g", "([J)Lkotlin/collections/LongIterator;", "", "Lkotlin/collections/FloatIterator;", "e", "([F)Lkotlin/collections/FloatIterator;", "", "Lkotlin/collections/DoubleIterator;", "d", "([D)Lkotlin/collections/DoubleIterator;", "", "Lkotlin/collections/BooleanIterator;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "([Z)Lkotlin/collections/BooleanIterator;", "kotlin-stdlib"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes11.dex */
public final class ArrayIteratorsKt {
    @NotNull
    /* renamed from: a */
    public static final BooleanIterator m123777a(@NotNull boolean[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        return new C41111a(array);
    }

    @NotNull
    /* renamed from: b */
    public static final ByteIterator m123778b(@NotNull byte[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        return new C41112b(array);
    }

    @NotNull
    /* renamed from: c */
    public static final CharIterator m123779c(@NotNull char[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        return new C41113c(array);
    }

    @NotNull
    /* renamed from: d */
    public static final DoubleIterator m123780d(@NotNull double[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        return new C41114d(array);
    }

    @NotNull
    /* renamed from: e */
    public static final FloatIterator m123781e(@NotNull float[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        return new C41115e(array);
    }

    @NotNull
    /* renamed from: f */
    public static final IntIterator m123782f(@NotNull int[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        return new C41116f(array);
    }

    @NotNull
    /* renamed from: g */
    public static final LongIterator m123783g(@NotNull long[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        return new C41118h(array);
    }

    @NotNull
    /* renamed from: h */
    public static final ShortIterator m123784h(@NotNull short[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        return new C41119i(array);
    }
}
