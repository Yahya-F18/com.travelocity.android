package nm3;

import java.util.NoSuchElementException;
import mm3.C52609q;

/* compiled from: AbstractIterator.java */
/* renamed from: nm3.b */
/* loaded from: classes10.dex */
public abstract class AbstractC55474b<T> extends AbstractC55477b2<T> {

    /* renamed from: d */
    public a f219648d = a.NOT_READY;

    /* renamed from: e */
    public T f219649e;

    /* compiled from: AbstractIterator.java */
    /* renamed from: nm3.b$a */
    public enum a {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    /* renamed from: a */
    public abstract T mo172735a();

    /* renamed from: c */
    public final T m172736c() {
        this.f219648d = a.DONE;
        return null;
    }

    /* renamed from: d */
    public final boolean m172737d() {
        this.f219648d = a.FAILED;
        this.f219649e = mo172735a();
        if (this.f219648d == a.DONE) {
            return false;
        }
        this.f219648d = a.READY;
        return true;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        C52609q.m165302w(this.f219648d != a.FAILED);
        int iOrdinal = this.f219648d.ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal != 2) {
            return m172737d();
        }
        return false;
    }

    @Override // java.util.Iterator
    public final T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f219648d = a.NOT_READY;
        T t14 = (T) C55490f1.m172838a(this.f219649e);
        this.f219649e = null;
        return t14;
    }
}
