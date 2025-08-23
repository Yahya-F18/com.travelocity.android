package jt3;

import io.reactivex.rxjava3.observers.AbstractC35179c;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;
import pt3.C60981e;
import pt3.C60986j;
import tt3.C74134a;
import ws3.C80845m;
import ws3.InterfaceC80854v;

/* compiled from: BlockingObservableNext.java */
/* renamed from: jt3.e */
/* loaded from: classes11.dex */
public final class C38014e<T> implements Iterable<T> {

    /* renamed from: d */
    public final InterfaceC80854v<T> f146399d;

    /* compiled from: BlockingObservableNext.java */
    /* renamed from: jt3.e$a */
    public static final class a<T> implements Iterator<T> {

        /* renamed from: d */
        public final b<T> f146400d;

        /* renamed from: e */
        public final InterfaceC80854v<T> f146401e;

        /* renamed from: f */
        public T f146402f;

        /* renamed from: g */
        public boolean f146403g = true;

        /* renamed from: h */
        public boolean f146404h = true;

        /* renamed from: i */
        public Throwable f146405i;

        /* renamed from: j */
        public boolean f146406j;

        public a(InterfaceC80854v<T> interfaceC80854v, b<T> bVar) {
            this.f146401e = interfaceC80854v;
            this.f146400d = bVar;
        }

        /* renamed from: a */
        public final boolean m114026a() {
            if (!this.f146406j) {
                this.f146406j = true;
                this.f146400d.m114028c();
                new C37999b2(this.f146401e).subscribe(this.f146400d);
            }
            try {
                C80845m<T> c80845mM114029d = this.f146400d.m114029d();
                if (c80845mM114029d.m255823h()) {
                    this.f146404h = false;
                    this.f146402f = c80845mM114029d.m255820e();
                    return true;
                }
                this.f146403g = false;
                if (c80845mM114029d.m255821f()) {
                    return false;
                }
                Throwable thM255819d = c80845mM114029d.m255819d();
                this.f146405i = thM255819d;
                throw C60986j.m190459g(thM255819d);
            } catch (InterruptedException e14) {
                this.f146400d.dispose();
                this.f146405i = e14;
                throw C60986j.m190459g(e14);
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            Throwable th4 = this.f146405i;
            if (th4 != null) {
                throw C60986j.m190459g(th4);
            }
            if (this.f146403g) {
                return !this.f146404h || m114026a();
            }
            return false;
        }

        @Override // java.util.Iterator
        public T next() {
            Throwable th4 = this.f146405i;
            if (th4 != null) {
                throw C60986j.m190459g(th4);
            }
            if (!hasNext()) {
                throw new NoSuchElementException("No more elements");
            }
            this.f146404h = true;
            return this.f146402f;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Read only iterator");
        }
    }

    public C38014e(InterfaceC80854v<T> interfaceC80854v) {
        this.f146399d = interfaceC80854v;
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        return new a(this.f146399d, new b());
    }

    /* compiled from: BlockingObservableNext.java */
    /* renamed from: jt3.e$b */
    public static final class b<T> extends AbstractC35179c<C80845m<T>> {

        /* renamed from: d */
        public final BlockingQueue<C80845m<T>> f146407d = new ArrayBlockingQueue(1);

        /* renamed from: e */
        public final AtomicInteger f146408e = new AtomicInteger();

        @Override // ws3.InterfaceC80856x
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(C80845m<T> c80845m) {
            if (this.f146408e.getAndSet(0) == 1 || !c80845m.m255823h()) {
                while (!this.f146407d.offer(c80845m)) {
                    C80845m<T> c80845mPoll = this.f146407d.poll();
                    if (c80845mPoll != null && !c80845mPoll.m255823h()) {
                        c80845m = c80845mPoll;
                    }
                }
            }
        }

        /* renamed from: c */
        public void m114028c() {
            this.f146408e.set(1);
        }

        /* renamed from: d */
        public C80845m<T> m114029d() throws InterruptedException {
            m114028c();
            C60981e.m190446b();
            return this.f146407d.take();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            C74134a.m233755t(th4);
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
        }
    }
}
