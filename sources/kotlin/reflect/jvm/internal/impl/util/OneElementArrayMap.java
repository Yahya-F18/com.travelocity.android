package kotlin.reflect.jvm.internal.impl.util;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: ArrayMap.kt */
/* loaded from: classes11.dex */
public final class OneElementArrayMap<T> extends ArrayMap<T> {

    /* renamed from: d */
    @NotNull
    public final T f164087d;

    /* renamed from: e */
    public final int f164088e;

    /* compiled from: ArrayMap.kt */
    /* renamed from: kotlin.reflect.jvm.internal.impl.util.OneElementArrayMap$iterator$1 */
    public static final class C413381 implements Iterator<T>, KMappedMarker {

        /* renamed from: d */
        public boolean f164089d = true;

        /* renamed from: e */
        public final /* synthetic */ OneElementArrayMap<T> f164090e;

        public C413381(OneElementArrayMap<T> oneElementArrayMap) {
            this.f164090e = oneElementArrayMap;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f164089d;
        }

        @Override // java.util.Iterator
        public T next() {
            if (!this.f164089d) {
                throw new NoSuchElementException();
            }
            this.f164089d = false;
            return this.f164090e.m129994n();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OneElementArrayMap(@NotNull T value, int i14) {
        super(null);
        Intrinsics.checkNotNullParameter(value, "value");
        this.f164087d = value;
        this.f164088e = i14;
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.ArrayMap
    /* renamed from: b */
    public int mo129975b() {
        return 1;
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.ArrayMap
    public T get(int i14) {
        if (i14 == this.f164088e) {
            return this.f164087d;
        }
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.ArrayMap, java.lang.Iterable
    @NotNull
    public Iterator<T> iterator() {
        return new C413381(this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.ArrayMap
    /* renamed from: j */
    public void mo129976j(int i14, @NotNull T value) {
        Intrinsics.checkNotNullParameter(value, "value");
        throw new IllegalStateException();
    }

    /* renamed from: k */
    public final int m129993k() {
        return this.f164088e;
    }

    @NotNull
    /* renamed from: n */
    public final T m129994n() {
        return this.f164087d;
    }
}
