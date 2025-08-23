package nm3;

import java.util.NoSuchElementException;
import mm3.C52609q;

/* compiled from: AbstractIndexedListIterator.java */
/* renamed from: nm3.a */
/* loaded from: classes10.dex */
public abstract class AbstractC55470a<E> extends AbstractC55481c2<E> {

    /* renamed from: d */
    public final int f219645d;

    /* renamed from: e */
    public int f219646e;

    public AbstractC55470a(int i14, int i15) {
        C52609q.m165299t(i15, i14);
        this.f219645d = i14;
        this.f219646e = i15;
    }

    /* renamed from: a */
    public abstract E mo172730a(int i14);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f219646e < this.f219645d;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f219646e > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final E next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i14 = this.f219646e;
        this.f219646e = i14 + 1;
        return mo172730a(i14);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f219646e;
    }

    @Override // java.util.ListIterator
    public final E previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i14 = this.f219646e - 1;
        this.f219646e = i14;
        return mo172730a(i14);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f219646e - 1;
    }
}
