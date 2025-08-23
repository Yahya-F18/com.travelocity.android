package nm3;

import java.util.Comparator;
import java.util.Map;
import mm3.C52609q;
import mm3.InterfaceC52600h;

/* compiled from: Ordering.java */
/* renamed from: nm3.h1 */
/* loaded from: classes10.dex */
public abstract class AbstractC55496h1<T> implements Comparator<T> {
    /* renamed from: b */
    public static <T> AbstractC55496h1<T> m172847b(Comparator<T> comparator) {
        return comparator instanceof AbstractC55496h1 ? (AbstractC55496h1) comparator : new C55471a0(comparator);
    }

    /* renamed from: d */
    public static <C extends Comparable> AbstractC55496h1<C> m172848d() {
        return C55487e1.f219705d;
    }

    /* renamed from: a */
    public <U extends T> AbstractC55496h1<U> m172849a(Comparator<? super U> comparator) {
        return new C55479c0(this, (Comparator) C52609q.m165296q(comparator));
    }

    /* renamed from: c */
    public <E extends T> AbstractC55507l0<E> m172850c(Iterable<E> iterable) {
        return AbstractC55507l0.m172894H(this, iterable);
    }

    @Override // java.util.Comparator
    public abstract int compare(T t14, T t15);

    /* renamed from: e */
    public <T2 extends T> AbstractC55496h1<Map.Entry<T2, ?>> m172851e() {
        return (AbstractC55496h1<Map.Entry<T2, ?>>) m172852f(C55549z0.m173293e());
    }

    /* renamed from: f */
    public <F> AbstractC55496h1<F> m172852f(InterfaceC52600h<F, ? extends T> interfaceC52600h) {
        return new C55497i(interfaceC52600h, this);
    }

    /* renamed from: g */
    public <S extends T> AbstractC55496h1<S> mo172833g() {
        return new C55529s1(this);
    }
}
