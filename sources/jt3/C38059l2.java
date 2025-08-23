package jt3;

import at3.EnumC5403c;
import at3.EnumC5404d;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import vt3.C78332b;
import ws3.AbstractC80849q;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88525o;

/* compiled from: ObservablePublishSelector.java */
/* renamed from: jt3.l2 */
/* loaded from: classes11.dex */
public final class C38059l2<T, R> extends AbstractC37990a<T, R> {

    /* renamed from: e */
    public final InterfaceC88525o<? super AbstractC80849q<T>, ? extends InterfaceC80854v<R>> f146714e;

    /* compiled from: ObservablePublishSelector.java */
    /* renamed from: jt3.l2$a */
    public static final class a<T> implements InterfaceC80856x<T> {

        /* renamed from: d */
        public final C78332b<T> f146715d;

        /* renamed from: e */
        public final AtomicReference<InterfaceC83962c> f146716e;

        public a(C78332b<T> c78332b, AtomicReference<InterfaceC83962c> atomicReference) {
            this.f146715d = c78332b;
            this.f146716e = atomicReference;
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            this.f146715d.onComplete();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            this.f146715d.onError(th4);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            this.f146715d.onNext(t14);
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            EnumC5403c.m25109s(this.f146716e, interfaceC83962c);
        }
    }

    /* compiled from: ObservablePublishSelector.java */
    /* renamed from: jt3.l2$b */
    public static final class b<R> extends AtomicReference<InterfaceC83962c> implements InterfaceC80856x<R>, InterfaceC83962c {
        private static final long serialVersionUID = 854110278590336484L;

        /* renamed from: d */
        public final InterfaceC80856x<? super R> f146717d;

        /* renamed from: e */
        public InterfaceC83962c f146718e;

        public b(InterfaceC80856x<? super R> interfaceC80856x) {
            this.f146717d = interfaceC80856x;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f146718e.dispose();
            EnumC5403c.m25104a(this);
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f146718e.isDisposed();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            EnumC5403c.m25104a(this);
            this.f146717d.onComplete();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            EnumC5403c.m25104a(this);
            this.f146717d.onError(th4);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(R r14) {
            this.f146717d.onNext(r14);
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f146718e, interfaceC83962c)) {
                this.f146718e = interfaceC83962c;
                this.f146717d.onSubscribe(this);
            }
        }
    }

    public C38059l2(InterfaceC80854v<T> interfaceC80854v, InterfaceC88525o<? super AbstractC80849q<T>, ? extends InterfaceC80854v<R>> interfaceC88525o) {
        super(interfaceC80854v);
        this.f146714e = interfaceC88525o;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super R> interfaceC80856x) {
        C78332b c78332bM246056c = C78332b.m246056c();
        try {
            InterfaceC80854v<R> interfaceC80854vApply = this.f146714e.apply(c78332bM246056c);
            Objects.requireNonNull(interfaceC80854vApply, "The selector returned a null ObservableSource");
            InterfaceC80854v<R> interfaceC80854v = interfaceC80854vApply;
            b bVar = new b(interfaceC80856x);
            interfaceC80854v.subscribe(bVar);
            this.f146232d.subscribe(new a(c78332bM246056c, bVar));
        } catch (Throwable th4) {
            C86095a.m270326b(th4);
            EnumC5404d.m25115r(th4, interfaceC80856x);
        }
    }
}
