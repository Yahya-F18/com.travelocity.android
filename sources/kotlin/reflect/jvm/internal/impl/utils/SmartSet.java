package kotlin.reflect.jvm.internal.impl.utils;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.collections.AbstractMutableSet;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.C41081x;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.jvm.internal.markers.KMutableIterator;
import org.jetbrains.annotations.NotNull;

/* compiled from: SmartSet.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class SmartSet<T> extends AbstractMutableSet<T> {

    /* renamed from: f */
    @NotNull
    public static final Companion f164189f = new Companion(null);

    /* renamed from: d */
    public Object f164190d;

    /* renamed from: e */
    public int f164191e;

    /* compiled from: SmartSet.kt */
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final <T> SmartSet<T> m130066a() {
            return new SmartSet<>(null);
        }

        @JvmStatic
        @NotNull
        /* renamed from: b */
        public final <T> SmartSet<T> m130067b(@NotNull Collection<? extends T> set) {
            Intrinsics.checkNotNullParameter(set, "set");
            SmartSet<T> smartSet = new SmartSet<>(null);
            smartSet.addAll(set);
            return smartSet;
        }

        private Companion() {
        }
    }

    /* compiled from: SmartSet.kt */
    /* renamed from: kotlin.reflect.jvm.internal.impl.utils.SmartSet$a */
    public static final class C41347a<T> implements Iterator<T>, KMutableIterator {

        /* renamed from: d */
        @NotNull
        public final Iterator<T> f164192d;

        public C41347a(@NotNull T[] array) {
            Intrinsics.checkNotNullParameter(array, "array");
            this.f164192d = ArrayIteratorKt.m123776a(array);
        }

        @Override // java.util.Iterator
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f164192d.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            return this.f164192d.next();
        }
    }

    /* compiled from: SmartSet.kt */
    /* renamed from: kotlin.reflect.jvm.internal.impl.utils.SmartSet$b */
    public static final class C41348b<T> implements Iterator<T>, KMutableIterator {

        /* renamed from: d */
        public final T f164193d;

        /* renamed from: e */
        public boolean f164194e = true;

        public C41348b(T t14) {
            this.f164193d = t14;
        }

        @Override // java.util.Iterator
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f164194e;
        }

        @Override // java.util.Iterator
        public T next() {
            if (!this.f164194e) {
                throw new NoSuchElementException();
            }
            this.f164194e = false;
            return this.f164193d;
        }
    }

    public /* synthetic */ SmartSet(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @JvmStatic
    @NotNull
    /* renamed from: j */
    public static final <T> SmartSet<T> m130064j() {
        return f164189f.m130066a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.util.AbstractCollection, java.util.LinkedHashSet] */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(T t14) {
        Object[] objArr;
        if (size() == 0) {
            this.f164190d = t14;
        } else if (size() == 1) {
            if (Intrinsics.m123810e(this.f164190d, t14)) {
                return false;
            }
            this.f164190d = new Object[]{this.f164190d, t14};
        } else if (size() < 5) {
            Object obj = this.f164190d;
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            Object[] objArr2 = (Object[]) obj;
            if (ArraysKt___ArraysKt.m123221O(objArr2, t14)) {
                return false;
            }
            if (size() == 4) {
                ?? M123631g = C41081x.m123631g(Arrays.copyOf(objArr2, objArr2.length));
                M123631g.add(t14);
                objArr = M123631g;
            } else {
                Object[] objArrCopyOf = Arrays.copyOf(objArr2, size() + 1);
                Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
                objArrCopyOf[objArrCopyOf.length - 1] = t14;
                objArr = objArrCopyOf;
            }
            this.f164190d = objArr;
        } else {
            Object obj2 = this.f164190d;
            Intrinsics.m123813h(obj2, "null cannot be cast to non-null type kotlin.collections.MutableSet<T of org.jetbrains.kotlin.utils.SmartSet>");
            if (!TypeIntrinsics.m123876e(obj2).add(t14)) {
                return false;
            }
        }
        m130065n(size() + 1);
        return true;
    }

    @Override // kotlin.collections.AbstractMutableSet
    /* renamed from: b */
    public int mo123119b() {
        return this.f164191e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.f164190d = null;
        m130065n(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (size() == 0) {
            return false;
        }
        if (size() == 1) {
            return Intrinsics.m123810e(this.f164190d, obj);
        }
        if (size() < 5) {
            Object obj2 = this.f164190d;
            Intrinsics.m123813h(obj2, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            return ArraysKt___ArraysKt.m123221O((Object[]) obj2, obj);
        }
        Object obj3 = this.f164190d;
        Intrinsics.m123813h(obj3, "null cannot be cast to non-null type kotlin.collections.Set<T of org.jetbrains.kotlin.utils.SmartSet>");
        return ((Set) obj3).contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    @NotNull
    public Iterator<T> iterator() {
        if (size() == 0) {
            return Collections.EMPTY_SET.iterator();
        }
        if (size() == 1) {
            return new C41348b(this.f164190d);
        }
        if (size() < 5) {
            Object obj = this.f164190d;
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            return new C41347a((Object[]) obj);
        }
        Object obj2 = this.f164190d;
        Intrinsics.m123813h(obj2, "null cannot be cast to non-null type kotlin.collections.MutableSet<T of org.jetbrains.kotlin.utils.SmartSet>");
        return TypeIntrinsics.m123876e(obj2).iterator();
    }

    /* renamed from: n */
    public void m130065n(int i14) {
        this.f164191e = i14;
    }

    private SmartSet() {
    }
}
