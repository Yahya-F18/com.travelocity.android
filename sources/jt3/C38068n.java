package jt3;

import at3.EnumC5403c;
import at3.EnumC5404d;
import et3.AbstractC25679t;
import io.reactivex.rxjava3.observers.AbstractC35179c;
import io.reactivex.rxjava3.observers.C35182f;
import java.util.Collection;
import java.util.Objects;
import lt3.C45310a;
import pt3.C60993q;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88528r;

/* compiled from: ObservableBufferExactBoundary.java */
/* renamed from: jt3.n */
/* loaded from: classes11.dex */
public final class C38068n<T, U extends Collection<? super T>, B> extends AbstractC37990a<T, U> {

    /* renamed from: e */
    public final InterfaceC80854v<B> f146841e;

    /* renamed from: f */
    public final InterfaceC88528r<U> f146842f;

    /* compiled from: ObservableBufferExactBoundary.java */
    /* renamed from: jt3.n$a */
    public static final class a<T, U extends Collection<? super T>, B> extends AbstractC35179c<B> {

        /* renamed from: d */
        public final b<T, U, B> f146843d;

        public a(b<T, U, B> bVar) {
            this.f146843d = bVar;
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            this.f146843d.onComplete();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            this.f146843d.onError(th4);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(B b14) {
            this.f146843d.m114101j();
        }
    }

    /* compiled from: ObservableBufferExactBoundary.java */
    /* renamed from: jt3.n$b */
    public static final class b<T, U extends Collection<? super T>, B> extends AbstractC25679t<T, U, U> implements InterfaceC83962c {

        /* renamed from: j */
        public final InterfaceC88528r<U> f146844j;

        /* renamed from: k */
        public final InterfaceC80854v<B> f146845k;

        /* renamed from: l */
        public InterfaceC83962c f146846l;

        /* renamed from: m */
        public InterfaceC83962c f146847m;

        /* renamed from: n */
        public U f146848n;

        public b(InterfaceC80856x<? super U> interfaceC80856x, InterfaceC88528r<U> interfaceC88528r, InterfaceC80854v<B> interfaceC80854v) {
            super(interfaceC80856x, new C45310a());
            this.f146844j = interfaceC88528r;
            this.f146845k = interfaceC80854v;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            if (this.f92805g) {
                return;
            }
            this.f92805g = true;
            this.f146847m.dispose();
            this.f146846l.dispose();
            if (m76300e()) {
                this.f92804f.clear();
            }
        }

        @Override // et3.AbstractC25679t, pt3.InterfaceC60990n
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo76296a(InterfaceC80856x<? super U> interfaceC80856x, U u14) {
            this.f92803e.onNext(u14);
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f92805g;
        }

        /* renamed from: j */
        public void m114101j() {
            try {
                U u14 = this.f146844j.get();
                Objects.requireNonNull(u14, "The buffer supplied is null");
                U u15 = u14;
                synchronized (this) {
                    try {
                        U u16 = this.f146848n;
                        if (u16 == null) {
                            return;
                        }
                        this.f146848n = u15;
                        m76301f(u16, false, this);
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            } catch (Throwable th5) {
                C86095a.m270326b(th5);
                dispose();
                this.f92803e.onError(th5);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            synchronized (this) {
                try {
                    U u14 = this.f146848n;
                    if (u14 == null) {
                        return;
                    }
                    this.f146848n = null;
                    this.f92804f.offer(u14);
                    this.f92806h = true;
                    if (m76300e()) {
                        C60993q.m190488c(this.f92804f, this.f92803e, false, this, this);
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            dispose();
            this.f92803e.onError(th4);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            synchronized (this) {
                try {
                    U u14 = this.f146848n;
                    if (u14 == null) {
                        return;
                    }
                    u14.add(t14);
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f146846l, interfaceC83962c)) {
                this.f146846l = interfaceC83962c;
                try {
                    U u14 = this.f146844j.get();
                    Objects.requireNonNull(u14, "The buffer supplied is null");
                    this.f146848n = u14;
                    a aVar = new a(this);
                    this.f146847m = aVar;
                    this.f92803e.onSubscribe(this);
                    if (this.f92805g) {
                        return;
                    }
                    this.f146845k.subscribe(aVar);
                } catch (Throwable th4) {
                    C86095a.m270326b(th4);
                    this.f92805g = true;
                    interfaceC83962c.dispose();
                    EnumC5404d.m25115r(th4, this.f92803e);
                }
            }
        }
    }

    public C38068n(InterfaceC80854v<T> interfaceC80854v, InterfaceC80854v<B> interfaceC80854v2, InterfaceC88528r<U> interfaceC88528r) {
        super(interfaceC80854v);
        this.f146841e = interfaceC80854v2;
        this.f146842f = interfaceC88528r;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super U> interfaceC80856x) {
        this.f146232d.subscribe(new b(new C35182f(interfaceC80856x), this.f146842f, this.f146841e));
    }
}
