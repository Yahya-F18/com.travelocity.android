package jt3;

import at3.EnumC5403c;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import pt3.C60981e;
import pt3.C60986j;
import st3.C69718i;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: BlockingObservableIterable.java */
/* renamed from: jt3.b */
/* loaded from: classes11.dex */
public final class C37996b<T> implements Iterable<T> {

    /* renamed from: d */
    public final InterfaceC80854v<? extends T> f146265d;

    /* renamed from: e */
    public final int f146266e;

    /* compiled from: BlockingObservableIterable.java */
    /* renamed from: jt3.b$a */
    public static final class a<T> extends AtomicReference<InterfaceC83962c> implements InterfaceC80856x<T>, Iterator<T>, InterfaceC83962c {
        private static final long serialVersionUID = 6695226475494099826L;

        /* renamed from: d */
        public final C69718i<T> f146267d;

        /* renamed from: e */
        public final Lock f146268e;

        /* renamed from: f */
        public final Condition f146269f;

        /* renamed from: g */
        public volatile boolean f146270g;

        /* renamed from: h */
        public volatile Throwable f146271h;

        public a(int i14) {
            this.f146267d = new C69718i<>(i14);
            ReentrantLock reentrantLock = new ReentrantLock();
            this.f146268e = reentrantLock;
            this.f146269f = reentrantLock.newCondition();
        }

        /* renamed from: a */
        public void m113998a() {
            this.f146268e.lock();
            try {
                this.f146269f.signalAll();
            } finally {
                this.f146268e.unlock();
            }
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            EnumC5403c.m25104a(this);
            m113998a();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            while (!isDisposed()) {
                boolean z14 = this.f146270g;
                boolean zIsEmpty = this.f146267d.isEmpty();
                if (z14) {
                    Throwable th4 = this.f146271h;
                    if (th4 != null) {
                        throw C60986j.m190459g(th4);
                    }
                    if (zIsEmpty) {
                        return false;
                    }
                }
                if (!zIsEmpty) {
                    return true;
                }
                try {
                    C60981e.m190446b();
                    this.f146268e.lock();
                    while (!this.f146270g && this.f146267d.isEmpty() && !isDisposed()) {
                        try {
                            this.f146269f.await();
                        } finally {
                        }
                    }
                    this.f146268e.unlock();
                } catch (InterruptedException e14) {
                    EnumC5403c.m25104a(this);
                    m113998a();
                    throw C60986j.m190459g(e14);
                }
            }
            Throwable th5 = this.f146271h;
            if (th5 == null) {
                return false;
            }
            throw C60986j.m190459g(th5);
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return EnumC5403c.m25105b(get());
        }

        @Override // java.util.Iterator
        public T next() {
            if (hasNext()) {
                return this.f146267d.poll();
            }
            throw new NoSuchElementException();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            this.f146270g = true;
            m113998a();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            this.f146271h = th4;
            this.f146270g = true;
            m113998a();
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            this.f146267d.offer(t14);
            m113998a();
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            EnumC5403c.m25109s(this, interfaceC83962c);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("remove");
        }
    }

    public C37996b(InterfaceC80854v<? extends T> interfaceC80854v, int i14) {
        this.f146265d = interfaceC80854v;
        this.f146266e = i14;
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        a aVar = new a(this.f146266e);
        this.f146265d.subscribe(aVar);
        return aVar;
    }
}
