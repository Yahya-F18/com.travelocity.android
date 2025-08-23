package gg0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MapUtils.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a=\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00030\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\"\u001d\u0010\r\u001a\u00020\u00078\u0006¢\u0006\u0012\n\u0004\b\b\u0010\t\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\b\u0010\n¨\u0006\u000e"}, m122960d2 = {"K", "V", "", "Lkotlin/Pair;", "", "b", "(Ljava/lang/Iterable;)Ljava/util/Map;", "Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Object;", "()Ljava/lang/Object;", "getNULL_MAP_VALUE$annotations", "()V", "NULL_MAP_VALUE", "dd-sdk-android-core_release"}, m122961k = 2, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: gg0.d */
/* loaded from: classes17.dex */
public final class C29926d {

    /* renamed from: a */
    @NotNull
    public static final Object f111651a = new Object();

    @NotNull
    /* renamed from: a */
    public static final Object m89292a() {
        return f111651a;
    }

    @NotNull
    /* renamed from: b */
    public static final <K, V> Map<K, V> m89293b(@NotNull Iterable<? extends Pair<? extends K, ? extends V>> iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        return C41077t.m123603w(iterable, new LinkedHashMap());
    }
}
