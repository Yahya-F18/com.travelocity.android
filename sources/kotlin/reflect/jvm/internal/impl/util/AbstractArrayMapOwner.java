package kotlin.reflect.jvm.internal.impl.util;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;

/* compiled from: ArrayMapOwner.kt */
/* loaded from: classes11.dex */
public abstract class AbstractArrayMapOwner<K, V> implements Iterable<V>, KMappedMarker {

    /* compiled from: ArrayMapOwner.kt */
    public static abstract class AbstractArrayMapAccessor<K, V, T extends V> {

        /* renamed from: a */
        public final int f164063a;

        public AbstractArrayMapAccessor(int i14) {
            this.f164063a = i14;
        }

        /* renamed from: a */
        public final T m129972a(@NotNull AbstractArrayMapOwner<K, V> thisRef) {
            Intrinsics.checkNotNullParameter(thisRef, "thisRef");
            return thisRef.mo129969b().get(this.f164063a);
        }
    }

    @NotNull
    /* renamed from: b */
    public abstract ArrayMap<V> mo129969b();

    public final boolean isEmpty() {
        return mo129969b().mo129975b() == 0;
    }

    @Override // java.lang.Iterable
    @NotNull
    public final Iterator<V> iterator() {
        return mo129969b().iterator();
    }

    @NotNull
    /* renamed from: j */
    public abstract TypeRegistry<K, V> mo129609j();

    /* renamed from: k */
    public abstract void mo129970k(@NotNull String str, @NotNull V v14);

    /* renamed from: n */
    public final void m129971n(@NotNull KClass<? extends K> tClass, @NotNull V value) {
        Intrinsics.checkNotNullParameter(tClass, "tClass");
        Intrinsics.checkNotNullParameter(value, "value");
        String strMo123792w = tClass.mo123792w();
        Intrinsics.m123812g(strMo123792w);
        mo129970k(strMo123792w, value);
    }
}
