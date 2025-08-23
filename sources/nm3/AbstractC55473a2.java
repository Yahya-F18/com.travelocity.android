package nm3;

import java.util.ListIterator;

/* compiled from: TransformedListIterator.java */
/* renamed from: nm3.a2 */
/* loaded from: classes10.dex */
public abstract class AbstractC55473a2<F, T> extends AbstractC55550z1<F, T> implements ListIterator<T> {
    public AbstractC55473a2(ListIterator<? extends F> listIterator) {
        super(listIterator);
    }

    @Override // java.util.ListIterator
    public void add(T t14) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: c */
    public final ListIterator<? extends F> m172734c() {
        return (ListIterator) this.f219940d;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return m172734c().hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return m172734c().nextIndex();
    }

    @Override // java.util.ListIterator
    public final T previous() {
        return mo173083a(m172734c().previous());
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return m172734c().previousIndex();
    }

    @Override // java.util.ListIterator
    public void set(T t14) {
        throw new UnsupportedOperationException();
    }
}
