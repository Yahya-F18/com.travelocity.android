package dt3;

import at3.EnumC5404d;
import java.util.Iterator;
import java.util.Objects;
import java.util.stream.Stream;
import p309i4.C33623b;
import st3.InterfaceC69711b;
import tt3.C74134a;
import ws3.AbstractC80849q;
import ws3.InterfaceC80856x;
import ys3.C86095a;

/* compiled from: ObservableFromStream.java */
/* renamed from: dt3.f */
/* loaded from: classes11.dex */
public final class C23155f<T> extends AbstractC80849q<T> {

    /* renamed from: d */
    public final Stream<T> f80715d;

    /* compiled from: ObservableFromStream.java */
    /* renamed from: dt3.f$a */
    public static final class a<T> implements InterfaceC69711b<T> {

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f80716d;

        /* renamed from: e */
        public Iterator<T> f80717e;

        /* renamed from: f */
        public AutoCloseable f80718f;

        /* renamed from: g */
        public volatile boolean f80719g;

        /* renamed from: h */
        public boolean f80720h;

        /* renamed from: i */
        public boolean f80721i;

        public a(InterfaceC80856x<? super T> interfaceC80856x, Iterator<T> it, AutoCloseable autoCloseable) {
            this.f80716d = interfaceC80856x;
            this.f80717e = it;
            this.f80718f = autoCloseable;
        }

        /* renamed from: a */
        public void m67816a() {
            if (this.f80721i) {
                return;
            }
            Iterator<T> it = this.f80717e;
            InterfaceC80856x<? super T> interfaceC80856x = this.f80716d;
            while (!this.f80719g) {
                try {
                    T next = it.next();
                    Objects.requireNonNull(next, "The Stream's Iterator.next returned a null value");
                    if (!this.f80719g) {
                        interfaceC80856x.onNext(next);
                        if (!this.f80719g) {
                            try {
                                if (!it.hasNext()) {
                                    interfaceC80856x.onComplete();
                                    this.f80719g = true;
                                }
                            } catch (Throwable th4) {
                                C86095a.m270326b(th4);
                                interfaceC80856x.onError(th4);
                                this.f80719g = true;
                            }
                        }
                    }
                } catch (Throwable th5) {
                    C86095a.m270326b(th5);
                    interfaceC80856x.onError(th5);
                    this.f80719g = true;
                }
            }
            clear();
        }

        @Override // st3.InterfaceC69712c
        /* renamed from: b */
        public int mo25117b(int i14) {
            if ((i14 & 1) == 0) {
                return 0;
            }
            this.f80721i = true;
            return 1;
        }

        @Override // st3.InterfaceC69716g
        public void clear() {
            this.f80717e = null;
            AutoCloseable autoCloseable = this.f80718f;
            this.f80718f = null;
            if (autoCloseable != null) {
                C23155f.m67814a(autoCloseable);
            }
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f80719g = true;
            m67816a();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f80719g;
        }

        @Override // st3.InterfaceC69716g
        public boolean isEmpty() {
            Iterator<T> it = this.f80717e;
            if (it == null) {
                return true;
            }
            if (!this.f80720h || it.hasNext()) {
                return false;
            }
            clear();
            return true;
        }

        @Override // st3.InterfaceC69716g
        public boolean offer(T t14) {
            throw new UnsupportedOperationException();
        }

        @Override // st3.InterfaceC69716g
        public T poll() {
            Iterator<T> it = this.f80717e;
            if (it == null) {
                return null;
            }
            if (!this.f80720h) {
                this.f80720h = true;
            } else if (!it.hasNext()) {
                clear();
                return null;
            }
            T next = this.f80717e.next();
            Objects.requireNonNull(next, "The Stream's Iterator.next() returned a null value");
            return next;
        }
    }

    public C23155f(Stream<T> stream) {
        this.f80715d = stream;
    }

    /* renamed from: a */
    public static void m67814a(AutoCloseable autoCloseable) {
        try {
            C33623b.m99792a(autoCloseable);
        } catch (Throwable th4) {
            C86095a.m270326b(th4);
            C74134a.m233755t(th4);
        }
    }

    /* renamed from: b */
    public static <T> void m67815b(InterfaceC80856x<? super T> interfaceC80856x, Stream<T> stream) {
        try {
            Iterator<T> it = stream.iterator();
            if (!it.hasNext()) {
                EnumC5404d.m25113p(interfaceC80856x);
                m67814a(stream);
            } else {
                a aVar = new a(interfaceC80856x, it, stream);
                interfaceC80856x.onSubscribe(aVar);
                aVar.m67816a();
            }
        } catch (Throwable th4) {
            C86095a.m270326b(th4);
            EnumC5404d.m25115r(th4, interfaceC80856x);
            m67814a(stream);
        }
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        m67815b(interfaceC80856x, this.f80715d);
    }
}
