package ak3;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: ArrayIterator.java */
/* renamed from: ak3.d */
/* loaded from: classes10.dex */
public class C1259d<T> implements Iterator<T>, Iterable<T> {

    /* renamed from: d */
    public final T[] f6406d;

    /* renamed from: e */
    public int f6407e = 0;

    public C1259d(T[] tArr) {
        this.f6406d = tArr;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f6407e < this.f6406d.length;
    }

    @Override // java.util.Iterator
    public T next() {
        int i14 = this.f6407e;
        T[] tArr = this.f6406d;
        if (i14 >= tArr.length) {
            throw new NoSuchElementException();
        }
        this.f6407e = i14 + 1;
        return tArr[i14];
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        return this;
    }
}
