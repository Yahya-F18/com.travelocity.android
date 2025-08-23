package kotlin.reflect.jvm.internal.impl.util;

import java.util.Arrays;
import java.util.Iterator;
import kotlin.collections.AbstractIterator;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: ArrayMap.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class ArrayMapImpl<T> extends ArrayMap<T> {

    /* renamed from: f */
    @NotNull
    public static final Companion f164064f = new Companion(null);

    /* renamed from: d */
    @NotNull
    public Object[] f164065d;

    /* renamed from: e */
    public int f164066e;

    /* compiled from: ArrayMap.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public ArrayMapImpl(Object[] objArr, int i14) {
        super(null);
        this.f164065d = objArr;
        this.f164066e = i14;
    }

    /* renamed from: n */
    private final void m129978n(int i14) {
        Object[] objArr = this.f164065d;
        if (objArr.length > i14) {
            return;
        }
        int length = objArr.length;
        do {
            length *= 2;
        } while (length <= i14);
        Object[] objArrCopyOf = Arrays.copyOf(this.f164065d, length);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
        this.f164065d = objArrCopyOf;
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.ArrayMap
    /* renamed from: b */
    public int mo129975b() {
        return this.f164066e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.ArrayMap
    public T get(int i14) {
        return (T) ArraysKt___ArraysKt.m123255f0(this.f164065d, i14);
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.ArrayMap, java.lang.Iterable
    @NotNull
    public Iterator<T> iterator() {
        return new AbstractIterator<T>(this) { // from class: kotlin.reflect.jvm.internal.impl.util.ArrayMapImpl.iterator.1

            /* renamed from: f */
            public int f164067f = -1;

            /* renamed from: g */
            public final /* synthetic */ ArrayMapImpl<T> f164068g;

            {
                this.f164068g = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.collections.AbstractIterator
            /* renamed from: a */
            public void mo123093a() {
                do {
                    int i14 = this.f164067f + 1;
                    this.f164067f = i14;
                    if (i14 >= this.f164068g.f164065d.length) {
                        break;
                    }
                } while (this.f164068g.f164065d[this.f164067f] == null);
                if (this.f164067f >= this.f164068g.f164065d.length) {
                    m123094d();
                    return;
                }
                Object obj = this.f164068g.f164065d[this.f164067f];
                Intrinsics.m123813h(obj, "null cannot be cast to non-null type T of org.jetbrains.kotlin.util.ArrayMapImpl");
                m123095e(obj);
            }
        };
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.ArrayMap
    /* renamed from: j */
    public void mo129976j(int i14, @NotNull T value) {
        Intrinsics.checkNotNullParameter(value, "value");
        m129978n(i14);
        if (this.f164065d[i14] == null) {
            this.f164066e = mo129975b() + 1;
        }
        this.f164065d[i14] = value;
    }

    public ArrayMapImpl() {
        this(new Object[20], 0);
    }
}
