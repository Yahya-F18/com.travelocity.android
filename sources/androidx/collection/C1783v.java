package androidx.collection;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LongObjectMap.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\u001a\u0019\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a)\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00028\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\u0004\b\u0000\u0010\u0000¢\u0006\u0004\b\n\u0010\u000b\"\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\r¨\u0006\u000f"}, m122960d2 = {"V", "Landroidx/collection/u;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Landroidx/collection/u;", "", "key1", "value1", "b", "(JLjava/lang/Object;)Landroidx/collection/u;", "Landroidx/collection/h0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Landroidx/collection/h0;", "", "Landroidx/collection/h0;", "EmptyLongObjectMap", "collection"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.collection.v */
/* loaded from: classes.dex */
public final class C1783v {

    /* renamed from: a */
    @NotNull
    public static final C1756h0 f8610a = new C1756h0(0);

    @NotNull
    /* renamed from: a */
    public static final <V> AbstractC1781u<V> m6258a() {
        C1756h0 c1756h0 = f8610a;
        Intrinsics.m123813h(c1756h0, "null cannot be cast to non-null type androidx.collection.LongObjectMap<V of androidx.collection.LongObjectMapKt.emptyLongObjectMap>");
        return c1756h0;
    }

    @NotNull
    /* renamed from: b */
    public static final <V> AbstractC1781u<V> m6259b(long j14, V v14) {
        C1756h0 c1756h0 = new C1756h0(0, 1, null);
        c1756h0.m6093s(j14, v14);
        return c1756h0;
    }

    @NotNull
    /* renamed from: c */
    public static final <V> C1756h0<V> m6260c() {
        return new C1756h0<>(0, 1, null);
    }
}
