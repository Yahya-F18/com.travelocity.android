package mm3;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: AbstractIterator.java */
/* renamed from: mm3.b */
/* loaded from: classes10.dex */
public abstract class AbstractC52592b<T> implements Iterator<T> {

    /* renamed from: d */
    public a f210575d = a.NOT_READY;

    /* renamed from: e */
    public T f210576e;

    /* compiled from: AbstractIterator.java */
    /* renamed from: mm3.b$a */
    public enum a {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    /* renamed from: a */
    public abstract T mo165211a();

    /* renamed from: c */
    public final T m165212c() {
        this.f210575d = a.DONE;
        return null;
    }

    /* renamed from: d */
    public final boolean m165213d() {
        this.f210575d = a.FAILED;
        this.f210576e = mo165211a();
        if (this.f210575d == a.DONE) {
            return false;
        }
        this.f210575d = a.READY;
        return true;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        C52609q.m165302w(this.f210575d != a.FAILED);
        int iOrdinal = this.f210575d.ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal != 2) {
            return m165213d();
        }
        return false;
    }

    @Override // java.util.Iterator
    public final T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f210575d = a.NOT_READY;
        T t14 = (T) C52604l.m165270a(this.f210576e);
        this.f210576e = null;
        return t14;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
