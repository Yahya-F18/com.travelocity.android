package dt3;

import at3.EnumC5403c;
import at3.EnumC5404d;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Stream;
import tt3.C74134a;
import ws3.AbstractC80849q;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88525o;
import zs3.InterfaceC88528r;

/* compiled from: ObservableFlatMapStream.java */
/* renamed from: dt3.d */
/* loaded from: classes11.dex */
public final class C23153d<T, R> extends AbstractC80849q<R> {

    /* renamed from: d */
    public final AbstractC80849q<T> f80706d;

    /* renamed from: e */
    public final InterfaceC88525o<? super T, ? extends Stream<? extends R>> f80707e;

    /* compiled from: ObservableFlatMapStream.java */
    /* renamed from: dt3.d$a */
    public static final class a<T, R> extends AtomicInteger implements InterfaceC80856x<T>, InterfaceC83962c {
        private static final long serialVersionUID = -5127032662980523968L;

        /* renamed from: d */
        public final InterfaceC80856x<? super R> f80708d;

        /* renamed from: e */
        public final InterfaceC88525o<? super T, ? extends Stream<? extends R>> f80709e;

        /* renamed from: f */
        public InterfaceC83962c f80710f;

        /* renamed from: g */
        public volatile boolean f80711g;

        /* renamed from: h */
        public boolean f80712h;

        public a(InterfaceC80856x<? super R> interfaceC80856x, InterfaceC88525o<? super T, ? extends Stream<? extends R>> interfaceC88525o) {
            this.f80708d = interfaceC80856x;
            this.f80709e = interfaceC88525o;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f80711g = true;
            this.f80710f.dispose();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f80711g;
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            if (this.f80712h) {
                return;
            }
            this.f80712h = true;
            this.f80708d.onComplete();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            if (this.f80712h) {
                C74134a.m233755t(th4);
            } else {
                this.f80712h = true;
                this.f80708d.onError(th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            if (this.f80712h) {
                return;
            }
            try {
                Stream<? extends R> streamApply = this.f80709e.apply(t14);
                Objects.requireNonNull(streamApply, "The mapper returned a null Stream");
                Stream<? extends R> stream = streamApply;
                try {
                    Iterator<? extends R> it = stream.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if (this.f80711g) {
                            this.f80712h = true;
                            break;
                        }
                        R next = it.next();
                        Objects.requireNonNull(next, "The Stream's Iterator.next returned a null value");
                        if (this.f80711g) {
                            this.f80712h = true;
                            break;
                        }
                        this.f80708d.onNext(next);
                        if (this.f80711g) {
                            this.f80712h = true;
                            break;
                        }
                    }
                    stream.close();
                } finally {
                }
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                this.f80710f.dispose();
                onError(th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f80710f, interfaceC83962c)) {
                this.f80710f = interfaceC83962c;
                this.f80708d.onSubscribe(this);
            }
        }
    }

    public C23153d(AbstractC80849q<T> abstractC80849q, InterfaceC88525o<? super T, ? extends Stream<? extends R>> interfaceC88525o) {
        this.f80706d = abstractC80849q;
        this.f80707e = interfaceC88525o;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super R> interfaceC80856x) {
        Stream<? extends R> stream;
        AbstractC80849q<T> abstractC80849q = this.f80706d;
        if (!(abstractC80849q instanceof InterfaceC88528r)) {
            abstractC80849q.subscribe(new a(interfaceC80856x, this.f80707e));
            return;
        }
        try {
            Object obj = ((InterfaceC88528r) abstractC80849q).get();
            if (obj != null) {
                Stream<? extends R> streamApply = this.f80707e.apply(obj);
                Objects.requireNonNull(streamApply, "The mapper returned a null Stream");
                stream = streamApply;
            } else {
                stream = null;
            }
            if (stream != null) {
                C23155f.m67815b(interfaceC80856x, stream);
            } else {
                EnumC5404d.m25113p(interfaceC80856x);
            }
        } catch (Throwable th4) {
            C86095a.m270326b(th4);
            EnumC5404d.m25115r(th4, interfaceC80856x);
        }
    }
}
