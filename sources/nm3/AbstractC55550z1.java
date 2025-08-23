package nm3;

import java.util.Iterator;
import mm3.C52609q;

/* compiled from: TransformedIterator.java */
/* renamed from: nm3.z1 */
/* loaded from: classes10.dex */
public abstract class AbstractC55550z1<F, T> implements Iterator<T> {

    /* renamed from: d */
    public final Iterator<? extends F> f219940d;

    public AbstractC55550z1(Iterator<? extends F> it) {
        this.f219940d = (Iterator) C52609q.m165296q(it);
    }

    /* renamed from: a */
    public abstract T mo173083a(F f14);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f219940d.hasNext();
    }

    @Override // java.util.Iterator
    public final T next() {
        return mo173083a(this.f219940d.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f219940d.remove();
    }
}
