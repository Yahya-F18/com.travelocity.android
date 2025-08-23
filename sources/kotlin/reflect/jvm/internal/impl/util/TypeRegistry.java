package kotlin.reflect.jvm.internal.impl.util;

import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import tv3.C74281g;

/* compiled from: ArrayMapOwner.kt */
/* loaded from: classes11.dex */
public abstract class TypeRegistry<K, V> {

    /* renamed from: a */
    @NotNull
    public final ConcurrentHashMap<String, Integer> f164161a = new ConcurrentHashMap<>();

    /* renamed from: b */
    @NotNull
    public final AtomicInteger f164162b = new AtomicInteger(0);

    /* renamed from: f */
    public static final int m130010f(TypeRegistry typeRegistry, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return typeRegistry.f164162b.getAndIncrement();
    }

    /* renamed from: b */
    public abstract int mo129616b(@NotNull ConcurrentHashMap<String, Integer> concurrentHashMap, @NotNull String str, @NotNull Function1<? super String, Integer> function1);

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: c */
    public final <T extends V, KK extends K> NullableArrayMapAccessor<K, V, T> m130011c(@NotNull KClass<KK> kClass) {
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        return new NullableArrayMapAccessor<>(m130013e(kClass));
    }

    /* renamed from: d */
    public final int m130012d(@NotNull String keyQualifiedName) {
        Intrinsics.checkNotNullParameter(keyQualifiedName, "keyQualifiedName");
        return mo129616b(this.f164161a, keyQualifiedName, new C74281g(this));
    }

    /* renamed from: e */
    public final <T extends K> int m130013e(@NotNull KClass<T> kClass) {
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        String strMo123792w = kClass.mo123792w();
        Intrinsics.m123812g(strMo123792w);
        return m130012d(strMo123792w);
    }

    @NotNull
    /* renamed from: g */
    public final Collection<Integer> m130014g() {
        Collection<Integer> collectionValues = this.f164161a.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        return collectionValues;
    }
}
