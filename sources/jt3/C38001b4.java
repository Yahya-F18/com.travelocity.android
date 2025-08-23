package jt3;

import at3.C5406f;
import at3.EnumC5403c;
import java.util.Objects;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import jt3.C38007c4;
import tt3.C74134a;
import ws3.AbstractC80849q;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88525o;

/* compiled from: ObservableTimeout.java */
/* renamed from: jt3.b4 */
/* loaded from: classes11.dex */
public final class C38001b4<T, U, V> extends AbstractC37990a<T, T> {

    /* renamed from: e */
    public final InterfaceC80854v<U> f146281e;

    /* renamed from: f */
    public final InterfaceC88525o<? super T, ? extends InterfaceC80854v<V>> f146282f;

    /* renamed from: g */
    public final InterfaceC80854v<? extends T> f146283g;

    /* compiled from: ObservableTimeout.java */
    /* renamed from: jt3.b4$a */
    public static final class a extends AtomicReference<InterfaceC83962c> implements InterfaceC80856x<Object>, InterfaceC83962c {
        private static final long serialVersionUID = 8708641127342403073L;

        /* renamed from: d */
        public final d f146284d;

        /* renamed from: e */
        public final long f146285e;

        public a(long j14, d dVar) {
            this.f146285e = j14;
            this.f146284d = dVar;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            EnumC5403c.m25104a(this);
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return EnumC5403c.m25105b(get());
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            Object obj = get();
            EnumC5403c enumC5403c = EnumC5403c.DISPOSED;
            if (obj != enumC5403c) {
                lazySet(enumC5403c);
                this.f146284d.mo114005b(this.f146285e);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            Object obj = get();
            EnumC5403c enumC5403c = EnumC5403c.DISPOSED;
            if (obj == enumC5403c) {
                C74134a.m233755t(th4);
            } else {
                lazySet(enumC5403c);
                this.f146284d.mo114004a(this.f146285e, th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(Object obj) {
            InterfaceC83962c interfaceC83962c = (InterfaceC83962c) get();
            EnumC5403c enumC5403c = EnumC5403c.DISPOSED;
            if (interfaceC83962c != enumC5403c) {
                interfaceC83962c.dispose();
                lazySet(enumC5403c);
                this.f146284d.mo114005b(this.f146285e);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            EnumC5403c.m25109s(this, interfaceC83962c);
        }
    }

    /* compiled from: ObservableTimeout.java */
    /* renamed from: jt3.b4$b */
    public static final class b<T> extends AtomicReference<InterfaceC83962c> implements InterfaceC80856x<T>, InterfaceC83962c, d {
        private static final long serialVersionUID = -7508389464265974549L;

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f146286d;

        /* renamed from: e */
        public final InterfaceC88525o<? super T, ? extends InterfaceC80854v<?>> f146287e;

        /* renamed from: f */
        public final C5406f f146288f = new C5406f();

        /* renamed from: g */
        public final AtomicLong f146289g = new AtomicLong();

        /* renamed from: h */
        public final AtomicReference<InterfaceC83962c> f146290h = new AtomicReference<>();

        /* renamed from: i */
        public InterfaceC80854v<? extends T> f146291i;

        public b(InterfaceC80856x<? super T> interfaceC80856x, InterfaceC88525o<? super T, ? extends InterfaceC80854v<?>> interfaceC88525o, InterfaceC80854v<? extends T> interfaceC80854v) {
            this.f146286d = interfaceC80856x;
            this.f146287e = interfaceC88525o;
            this.f146291i = interfaceC80854v;
        }

        @Override // jt3.C38001b4.d
        /* renamed from: a */
        public void mo114004a(long j14, Throwable th4) {
            if (!this.f146289g.compareAndSet(j14, Long.MAX_VALUE)) {
                C74134a.m233755t(th4);
            } else {
                EnumC5403c.m25104a(this);
                this.f146286d.onError(th4);
            }
        }

        @Override // jt3.C38007c4.d
        /* renamed from: b */
        public void mo114005b(long j14) {
            if (this.f146289g.compareAndSet(j14, Long.MAX_VALUE)) {
                EnumC5403c.m25104a(this.f146290h);
                InterfaceC80854v<? extends T> interfaceC80854v = this.f146291i;
                this.f146291i = null;
                interfaceC80854v.subscribe(new C38007c4.a(this.f146286d, this));
            }
        }

        /* renamed from: c */
        public void m114006c(InterfaceC80854v<?> interfaceC80854v) {
            if (interfaceC80854v != null) {
                a aVar = new a(0L, this);
                if (this.f146288f.m25122a(aVar)) {
                    interfaceC80854v.subscribe(aVar);
                }
            }
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            EnumC5403c.m25104a(this.f146290h);
            EnumC5403c.m25104a(this);
            this.f146288f.dispose();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return EnumC5403c.m25105b(get());
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            if (this.f146289g.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.f146288f.dispose();
                this.f146286d.onComplete();
                this.f146288f.dispose();
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            if (this.f146289g.getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
                C74134a.m233755t(th4);
                return;
            }
            this.f146288f.dispose();
            this.f146286d.onError(th4);
            this.f146288f.dispose();
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            long j14 = this.f146289g.get();
            if (j14 != Long.MAX_VALUE) {
                long j15 = 1 + j14;
                if (this.f146289g.compareAndSet(j14, j15)) {
                    InterfaceC83962c interfaceC83962c = this.f146288f.get();
                    if (interfaceC83962c != null) {
                        interfaceC83962c.dispose();
                    }
                    this.f146286d.onNext(t14);
                    try {
                        InterfaceC80854v<?> interfaceC80854vApply = this.f146287e.apply(t14);
                        Objects.requireNonNull(interfaceC80854vApply, "The itemTimeoutIndicator returned a null ObservableSource.");
                        InterfaceC80854v<?> interfaceC80854v = interfaceC80854vApply;
                        a aVar = new a(j15, this);
                        if (this.f146288f.m25122a(aVar)) {
                            interfaceC80854v.subscribe(aVar);
                        }
                    } catch (Throwable th4) {
                        C86095a.m270326b(th4);
                        this.f146290h.get().dispose();
                        this.f146289g.getAndSet(Long.MAX_VALUE);
                        this.f146286d.onError(th4);
                    }
                }
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            EnumC5403c.m25109s(this.f146290h, interfaceC83962c);
        }
    }

    /* compiled from: ObservableTimeout.java */
    /* renamed from: jt3.b4$c */
    public static final class c<T> extends AtomicLong implements InterfaceC80856x<T>, InterfaceC83962c, d {
        private static final long serialVersionUID = 3764492702657003550L;

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f146292d;

        /* renamed from: e */
        public final InterfaceC88525o<? super T, ? extends InterfaceC80854v<?>> f146293e;

        /* renamed from: f */
        public final C5406f f146294f = new C5406f();

        /* renamed from: g */
        public final AtomicReference<InterfaceC83962c> f146295g = new AtomicReference<>();

        public c(InterfaceC80856x<? super T> interfaceC80856x, InterfaceC88525o<? super T, ? extends InterfaceC80854v<?>> interfaceC88525o) {
            this.f146292d = interfaceC80856x;
            this.f146293e = interfaceC88525o;
        }

        @Override // jt3.C38001b4.d
        /* renamed from: a */
        public void mo114004a(long j14, Throwable th4) {
            if (!compareAndSet(j14, Long.MAX_VALUE)) {
                C74134a.m233755t(th4);
            } else {
                EnumC5403c.m25104a(this.f146295g);
                this.f146292d.onError(th4);
            }
        }

        @Override // jt3.C38007c4.d
        /* renamed from: b */
        public void mo114005b(long j14) {
            if (compareAndSet(j14, Long.MAX_VALUE)) {
                EnumC5403c.m25104a(this.f146295g);
                this.f146292d.onError(new TimeoutException());
            }
        }

        /* renamed from: c */
        public void m114007c(InterfaceC80854v<?> interfaceC80854v) {
            if (interfaceC80854v != null) {
                a aVar = new a(0L, this);
                if (this.f146294f.m25122a(aVar)) {
                    interfaceC80854v.subscribe(aVar);
                }
            }
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            EnumC5403c.m25104a(this.f146295g);
            this.f146294f.dispose();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return EnumC5403c.m25105b(this.f146295g.get());
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.f146294f.dispose();
                this.f146292d.onComplete();
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            if (getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
                C74134a.m233755t(th4);
            } else {
                this.f146294f.dispose();
                this.f146292d.onError(th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            long j14 = get();
            if (j14 != Long.MAX_VALUE) {
                long j15 = 1 + j14;
                if (compareAndSet(j14, j15)) {
                    InterfaceC83962c interfaceC83962c = this.f146294f.get();
                    if (interfaceC83962c != null) {
                        interfaceC83962c.dispose();
                    }
                    this.f146292d.onNext(t14);
                    try {
                        InterfaceC80854v<?> interfaceC80854vApply = this.f146293e.apply(t14);
                        Objects.requireNonNull(interfaceC80854vApply, "The itemTimeoutIndicator returned a null ObservableSource.");
                        InterfaceC80854v<?> interfaceC80854v = interfaceC80854vApply;
                        a aVar = new a(j15, this);
                        if (this.f146294f.m25122a(aVar)) {
                            interfaceC80854v.subscribe(aVar);
                        }
                    } catch (Throwable th4) {
                        C86095a.m270326b(th4);
                        this.f146295g.get().dispose();
                        getAndSet(Long.MAX_VALUE);
                        this.f146292d.onError(th4);
                    }
                }
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            EnumC5403c.m25109s(this.f146295g, interfaceC83962c);
        }
    }

    /* compiled from: ObservableTimeout.java */
    /* renamed from: jt3.b4$d */
    public interface d extends C38007c4.d {
        /* renamed from: a */
        void mo114004a(long j14, Throwable th4);
    }

    public C38001b4(AbstractC80849q<T> abstractC80849q, InterfaceC80854v<U> interfaceC80854v, InterfaceC88525o<? super T, ? extends InterfaceC80854v<V>> interfaceC88525o, InterfaceC80854v<? extends T> interfaceC80854v2) {
        super(abstractC80849q);
        this.f146281e = interfaceC80854v;
        this.f146282f = interfaceC88525o;
        this.f146283g = interfaceC80854v2;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        if (this.f146283g == null) {
            c cVar = new c(interfaceC80856x, this.f146282f);
            interfaceC80856x.onSubscribe(cVar);
            cVar.m114007c(this.f146281e);
            this.f146232d.subscribe(cVar);
            return;
        }
        b bVar = new b(interfaceC80856x, this.f146282f, this.f146283g);
        interfaceC80856x.onSubscribe(bVar);
        bVar.m114006c(this.f146281e);
        this.f146232d.subscribe(bVar);
    }
}
