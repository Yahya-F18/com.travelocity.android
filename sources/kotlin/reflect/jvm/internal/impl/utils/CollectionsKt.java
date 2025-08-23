package kotlin.reflect.jvm.internal.impl.utils;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: collections.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class CollectionsKt {
    /* renamed from: a */
    public static final <T> void m130023a(@NotNull Collection<T> collection, T t14) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        if (t14 != null) {
            collection.add(t14);
        }
    }

    /* renamed from: b */
    public static final int m130024b(int i14) {
        if (i14 < 3) {
            return 3;
        }
        return i14 + (i14 / 3) + 1;
    }

    @NotNull
    /* renamed from: c */
    public static final <T> List<T> m130025c(@NotNull ArrayList<T> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        int size = arrayList.size();
        if (size == 0) {
            return C41063f.m123527n();
        }
        if (size == 1) {
            return C41062e.m123518e(kotlin.collections.CollectionsKt.m123361v0(arrayList));
        }
        arrayList.trimToSize();
        return arrayList;
    }

    @NotNull
    /* renamed from: d */
    public static final <K> Map<K, Integer> m130026d(@NotNull Iterable<? extends K> iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<? extends K> it = iterable.iterator();
        int i14 = 0;
        while (it.hasNext()) {
            linkedHashMap.put(it.next(), Integer.valueOf(i14));
            i14++;
        }
        return linkedHashMap;
    }

    @NotNull
    /* renamed from: e */
    public static final <K, V> HashMap<K, V> m130027e(int i14) {
        return new HashMap<>(m130024b(i14));
    }

    @NotNull
    /* renamed from: f */
    public static final <E> HashSet<E> m130028f(int i14) {
        return new HashSet<>(m130024b(i14));
    }

    @NotNull
    /* renamed from: g */
    public static final <E> LinkedHashSet<E> m130029g(int i14) {
        return new LinkedHashSet<>(m130024b(i14));
    }
}
