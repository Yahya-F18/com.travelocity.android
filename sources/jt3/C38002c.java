package jt3;

import io.reactivex.rxjava3.observers.AbstractC35179c;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicReference;
import pt3.C60981e;
import pt3.C60986j;
import tt3.C74134a;
import ws3.AbstractC80849q;
import ws3.C80845m;
import ws3.InterfaceC80854v;

/* compiled from: BlockingObservableLatest.java */
/* renamed from: jt3.c */
/* loaded from: classes11.dex */
public final class C38002c<T> implements Iterable<T> {

    /* renamed from: d */
    public final InterfaceC80854v<T> f146296d;

    public C38002c(InterfaceC80854v<T> interfaceC80854v) {
        this.f146296d = interfaceC80854v;
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        a aVar = new a();
        AbstractC80849q.wrap(this.f146296d).materialize().subscribe(aVar);
        return aVar;
    }

    /* compiled from: BlockingObservableLatest.java */
    /* renamed from: jt3.c$a */
    public static final class a<T> extends AbstractC35179c<C80845m<T>> implements Iterator<T> {

        /* renamed from: d */
        public C80845m<T> f146297d;

        /* renamed from: e */
        public final Semaphore f146298e = new Semaphore(0);

        /* renamed from: f */
        public final AtomicReference<C80845m<T>> f146299f = new AtomicReference<>();

        @Override // ws3.InterfaceC80856x
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(C80845m<T> c80845m) {
            if (this.f146299f.getAndSet(c80845m) == null) {
                this.f146298e.release();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() throws InterruptedException {
            C80845m<T> c80845m = this.f146297d;
            if (c80845m != null && c80845m.m255822g()) {
                throw C60986j.m190459g(this.f146297d.m255819d());
            }
            if (this.f146297d == null) {
                try {
                    C60981e.m190446b();
                    this.f146298e.acquire();
                    C80845m<T> andSet = this.f146299f.getAndSet(null);
                    this.f146297d = andSet;
                    if (andSet.m255822g()) {
                        throw C60986j.m190459g(andSet.m255819d());
                    }
                } catch (InterruptedException e14) {
                    dispose();
                    this.f146297d = C80845m.m255817b(e14);
                    throw C60986j.m190459g(e14);
                }
            }
            return this.f146297d.m255823h();
        }

        @Override // java.util.Iterator
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            T tM255820e = this.f146297d.m255820e();
            this.f146297d = null;
            return tM255820e;
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            C74134a.m233755t(th4);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Read-only iterator.");
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
        }
    }
}
