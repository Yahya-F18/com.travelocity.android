package jt3;

import at3.EnumC5403c;
import io.reactivex.rxjava3.observers.AbstractC35179c;
import io.reactivex.rxjava3.observers.C35182f;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.C76896e1;
import tt3.C74134a;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88525o;

/* compiled from: ObservableDebounce.java */
/* renamed from: jt3.c0 */
/* loaded from: classes11.dex */
public final class C38003c0<T, U> extends AbstractC37990a<T, T> {

    /* renamed from: e */
    public final InterfaceC88525o<? super T, ? extends InterfaceC80854v<U>> f146300e;

    /* compiled from: ObservableDebounce.java */
    /* renamed from: jt3.c0$a */
    public static final class a<T, U> implements InterfaceC80856x<T>, InterfaceC83962c {

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f146301d;

        /* renamed from: e */
        public final InterfaceC88525o<? super T, ? extends InterfaceC80854v<U>> f146302e;

        /* renamed from: f */
        public InterfaceC83962c f146303f;

        /* renamed from: g */
        public final AtomicReference<InterfaceC83962c> f146304g = new AtomicReference<>();

        /* renamed from: h */
        public volatile long f146305h;

        /* renamed from: i */
        public boolean f146306i;

        /* compiled from: ObservableDebounce.java */
        /* renamed from: jt3.c0$a$a, reason: collision with other inner class name */
        public static final class C89852a<T, U> extends AbstractC35179c<U> {

            /* renamed from: d */
            public final a<T, U> f146307d;

            /* renamed from: e */
            public final long f146308e;

            /* renamed from: f */
            public final T f146309f;

            /* renamed from: g */
            public boolean f146310g;

            /* renamed from: h */
            public final AtomicBoolean f146311h = new AtomicBoolean();

            public C89852a(a<T, U> aVar, long j14, T t14) {
                this.f146307d = aVar;
                this.f146308e = j14;
                this.f146309f = t14;
            }

            /* renamed from: a */
            public void m114010a() {
                if (this.f146311h.compareAndSet(false, true)) {
                    this.f146307d.m114009a(this.f146308e, this.f146309f);
                }
            }

            @Override // ws3.InterfaceC80856x
            public void onComplete() {
                if (this.f146310g) {
                    return;
                }
                this.f146310g = true;
                m114010a();
            }

            @Override // ws3.InterfaceC80856x
            public void onError(Throwable th4) {
                if (this.f146310g) {
                    C74134a.m233755t(th4);
                } else {
                    this.f146310g = true;
                    this.f146307d.onError(th4);
                }
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(U u14) {
                if (this.f146310g) {
                    return;
                }
                this.f146310g = true;
                dispose();
                m114010a();
            }
        }

        public a(InterfaceC80856x<? super T> interfaceC80856x, InterfaceC88525o<? super T, ? extends InterfaceC80854v<U>> interfaceC88525o) {
            this.f146301d = interfaceC80856x;
            this.f146302e = interfaceC88525o;
        }

        /* renamed from: a */
        public void m114009a(long j14, T t14) {
            if (j14 == this.f146305h) {
                this.f146301d.onNext(t14);
            }
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f146303f.dispose();
            EnumC5403c.m25104a(this.f146304g);
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f146303f.isDisposed();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            if (this.f146306i) {
                return;
            }
            this.f146306i = true;
            InterfaceC83962c interfaceC83962c = this.f146304g.get();
            if (interfaceC83962c != EnumC5403c.DISPOSED) {
                C89852a c89852a = (C89852a) interfaceC83962c;
                if (c89852a != null) {
                    c89852a.m114010a();
                }
                EnumC5403c.m25104a(this.f146304g);
                this.f146301d.onComplete();
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            EnumC5403c.m25104a(this.f146304g);
            this.f146301d.onError(th4);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            if (this.f146306i) {
                return;
            }
            long j14 = this.f146305h + 1;
            this.f146305h = j14;
            InterfaceC83962c interfaceC83962c = this.f146304g.get();
            if (interfaceC83962c != null) {
                interfaceC83962c.dispose();
            }
            try {
                InterfaceC80854v<U> interfaceC80854vApply = this.f146302e.apply(t14);
                Objects.requireNonNull(interfaceC80854vApply, "The ObservableSource supplied is null");
                InterfaceC80854v<U> interfaceC80854v = interfaceC80854vApply;
                C89852a c89852a = new C89852a(this, j14, t14);
                if (C76896e1.m240924a(this.f146304g, interfaceC83962c, c89852a)) {
                    interfaceC80854v.subscribe(c89852a);
                }
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                dispose();
                this.f146301d.onError(th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f146303f, interfaceC83962c)) {
                this.f146303f = interfaceC83962c;
                this.f146301d.onSubscribe(this);
            }
        }
    }

    public C38003c0(InterfaceC80854v<T> interfaceC80854v, InterfaceC88525o<? super T, ? extends InterfaceC80854v<U>> interfaceC88525o) {
        super(interfaceC80854v);
        this.f146300e = interfaceC88525o;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        this.f146232d.subscribe(new a(new C35182f(interfaceC80856x), this.f146300e));
    }
}
