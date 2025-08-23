package jt3;

import at3.EnumC5403c;
import at3.EnumC5404d;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import pt3.C60986j;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88528r;

/* compiled from: ObservableBuffer.java */
/* renamed from: jt3.l */
/* loaded from: classes11.dex */
public final class C38056l<T, U extends Collection<? super T>> extends AbstractC37990a<T, U> {

    /* renamed from: e */
    public final int f146686e;

    /* renamed from: f */
    public final int f146687f;

    /* renamed from: g */
    public final InterfaceC88528r<U> f146688g;

    /* compiled from: ObservableBuffer.java */
    /* renamed from: jt3.l$a */
    public static final class a<T, U extends Collection<? super T>> implements InterfaceC80856x<T>, InterfaceC83962c {

        /* renamed from: d */
        public final InterfaceC80856x<? super U> f146689d;

        /* renamed from: e */
        public final int f146690e;

        /* renamed from: f */
        public final InterfaceC88528r<U> f146691f;

        /* renamed from: g */
        public U f146692g;

        /* renamed from: h */
        public int f146693h;

        /* renamed from: i */
        public InterfaceC83962c f146694i;

        public a(InterfaceC80856x<? super U> interfaceC80856x, int i14, InterfaceC88528r<U> interfaceC88528r) {
            this.f146689d = interfaceC80856x;
            this.f146690e = i14;
            this.f146691f = interfaceC88528r;
        }

        /* renamed from: a */
        public boolean m114072a() {
            try {
                U u14 = this.f146691f.get();
                Objects.requireNonNull(u14, "Empty buffer supplied");
                this.f146692g = u14;
                return true;
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                this.f146692g = null;
                InterfaceC83962c interfaceC83962c = this.f146694i;
                if (interfaceC83962c == null) {
                    EnumC5404d.m25115r(th4, this.f146689d);
                    return false;
                }
                interfaceC83962c.dispose();
                this.f146689d.onError(th4);
                return false;
            }
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f146694i.dispose();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f146694i.isDisposed();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            U u14 = this.f146692g;
            if (u14 != null) {
                this.f146692g = null;
                if (!u14.isEmpty()) {
                    this.f146689d.onNext(u14);
                }
                this.f146689d.onComplete();
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            this.f146692g = null;
            this.f146689d.onError(th4);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            U u14 = this.f146692g;
            if (u14 != null) {
                u14.add(t14);
                int i14 = this.f146693h + 1;
                this.f146693h = i14;
                if (i14 >= this.f146690e) {
                    this.f146689d.onNext(u14);
                    this.f146693h = 0;
                    m114072a();
                }
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f146694i, interfaceC83962c)) {
                this.f146694i = interfaceC83962c;
                this.f146689d.onSubscribe(this);
            }
        }
    }

    /* compiled from: ObservableBuffer.java */
    /* renamed from: jt3.l$b */
    public static final class b<T, U extends Collection<? super T>> extends AtomicBoolean implements InterfaceC80856x<T>, InterfaceC83962c {
        private static final long serialVersionUID = -8223395059921494546L;

        /* renamed from: d */
        public final InterfaceC80856x<? super U> f146695d;

        /* renamed from: e */
        public final int f146696e;

        /* renamed from: f */
        public final int f146697f;

        /* renamed from: g */
        public final InterfaceC88528r<U> f146698g;

        /* renamed from: h */
        public InterfaceC83962c f146699h;

        /* renamed from: i */
        public final ArrayDeque<U> f146700i = new ArrayDeque<>();

        /* renamed from: j */
        public long f146701j;

        public b(InterfaceC80856x<? super U> interfaceC80856x, int i14, int i15, InterfaceC88528r<U> interfaceC88528r) {
            this.f146695d = interfaceC80856x;
            this.f146696e = i14;
            this.f146697f = i15;
            this.f146698g = interfaceC88528r;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f146699h.dispose();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f146699h.isDisposed();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            while (!this.f146700i.isEmpty()) {
                this.f146695d.onNext(this.f146700i.poll());
            }
            this.f146695d.onComplete();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            this.f146700i.clear();
            this.f146695d.onError(th4);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            long j14 = this.f146701j;
            this.f146701j = 1 + j14;
            if (j14 % this.f146697f == 0) {
                try {
                    this.f146700i.offer((Collection) C60986j.m190455c(this.f146698g.get(), "The bufferSupplier returned a null Collection."));
                } catch (Throwable th4) {
                    C86095a.m270326b(th4);
                    this.f146700i.clear();
                    this.f146699h.dispose();
                    this.f146695d.onError(th4);
                    return;
                }
            }
            Iterator<U> it = this.f146700i.iterator();
            while (it.hasNext()) {
                U next = it.next();
                next.add(t14);
                if (this.f146696e <= next.size()) {
                    it.remove();
                    this.f146695d.onNext(next);
                }
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f146699h, interfaceC83962c)) {
                this.f146699h = interfaceC83962c;
                this.f146695d.onSubscribe(this);
            }
        }
    }

    public C38056l(InterfaceC80854v<T> interfaceC80854v, int i14, int i15, InterfaceC88528r<U> interfaceC88528r) {
        super(interfaceC80854v);
        this.f146686e = i14;
        this.f146687f = i15;
        this.f146688g = interfaceC88528r;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super U> interfaceC80856x) {
        int i14 = this.f146687f;
        int i15 = this.f146686e;
        if (i14 != i15) {
            this.f146232d.subscribe(new b(interfaceC80856x, this.f146686e, this.f146687f, this.f146688g));
            return;
        }
        a aVar = new a(interfaceC80856x, i15, this.f146688g);
        if (aVar.m114072a()) {
            this.f146232d.subscribe(aVar);
        }
    }
}
