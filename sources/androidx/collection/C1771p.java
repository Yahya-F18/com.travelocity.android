package androidx.collection;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: IntObjectMap.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0001\n\u0002\b\u0003\u001a\u0019\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0019\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001aI\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00028\u0000¢\u0006\u0004\b\u000e\u0010\u000f\"\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"V", "Landroidx/collection/o;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Landroidx/collection/o;", "Landroidx/collection/e0;", "b", "()Landroidx/collection/e0;", "", "key1", "value1", "key2", "value2", "key3", "value3", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(ILjava/lang/Object;ILjava/lang/Object;ILjava/lang/Object;)Landroidx/collection/e0;", "", "Landroidx/collection/e0;", "EmptyIntObjectMap", "collection"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.collection.p */
/* loaded from: classes.dex */
public final class C1771p {

    /* renamed from: a */
    @NotNull
    public static final C1750e0 f8571a = new C1750e0(0);

    @NotNull
    /* renamed from: a */
    public static final <V> AbstractC1769o<V> m6205a() {
        C1750e0 c1750e0 = f8571a;
        Intrinsics.m123813h(c1750e0, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        return c1750e0;
    }

    @NotNull
    /* renamed from: b */
    public static final <V> C1750e0<V> m6206b() {
        return new C1750e0<>(0, 1, null);
    }

    @NotNull
    /* renamed from: c */
    public static final <V> C1750e0<V> m6207c(int i14, V v14, int i15, V v15, int i16, V v16) {
        C1750e0<V> c1750e0 = new C1750e0<>(0, 1, null);
        c1750e0.m6050t(i14, v14);
        c1750e0.m6050t(i15, v15);
        c1750e0.m6050t(i16, v16);
        return c1750e0;
    }
}
