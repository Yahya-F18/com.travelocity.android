package jt3;

import at3.C5401a;
import at3.EnumC5403c;
import io.reactivex.rxjava3.observers.C35182f;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: ObservableSkipUntil.java */
/* renamed from: jt3.m3 */
/* loaded from: classes11.dex */
public final class C38066m3<T, U> extends AbstractC37990a<T, T> {

    /* renamed from: e */
    public final InterfaceC80854v<U> f146789e;

    /* compiled from: ObservableSkipUntil.java */
    /* renamed from: jt3.m3$a */
    public final class a implements InterfaceC80856x<U> {

        /* renamed from: d */
        public final C5401a f146790d;

        /* renamed from: e */
        public final b<T> f146791e;

        /* renamed from: f */
        public final C35182f<T> f146792f;

        /* renamed from: g */
        public InterfaceC83962c f146793g;

        public a(C5401a c5401a, b<T> bVar, C35182f<T> c35182f) {
            this.f146790d = c5401a;
            this.f146791e = bVar;
            this.f146792f = c35182f;
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            this.f146791e.f146798g = true;
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            this.f146790d.dispose();
            this.f146792f.onError(th4);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(U u14) {
            this.f146793g.dispose();
            this.f146791e.f146798g = true;
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f146793g, interfaceC83962c)) {
                this.f146793g = interfaceC83962c;
                this.f146790d.m25103a(1, interfaceC83962c);
            }
        }
    }

    /* compiled from: ObservableSkipUntil.java */
    /* renamed from: jt3.m3$b */
    public static final class b<T> implements InterfaceC80856x<T> {

        /* renamed from: d */
        public final InterfaceC80856x<? super T> f146795d;

        /* renamed from: e */
        public final C5401a f146796e;

        /* renamed from: f */
        public InterfaceC83962c f146797f;

        /* renamed from: g */
        public volatile boolean f146798g;

        /* renamed from: h */
        public boolean f146799h;

        public b(InterfaceC80856x<? super T> interfaceC80856x, C5401a c5401a) {
            this.f146795d = interfaceC80856x;
            this.f146796e = c5401a;
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            this.f146796e.dispose();
            this.f146795d.onComplete();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            this.f146796e.dispose();
            this.f146795d.onError(th4);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            if (this.f146799h) {
                this.f146795d.onNext(t14);
            } else if (this.f146798g) {
                this.f146799h = true;
                this.f146795d.onNext(t14);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f146797f, interfaceC83962c)) {
                this.f146797f = interfaceC83962c;
                this.f146796e.m25103a(0, interfaceC83962c);
            }
        }
    }

    public C38066m3(InterfaceC80854v<T> interfaceC80854v, InterfaceC80854v<U> interfaceC80854v2) {
        super(interfaceC80854v);
        this.f146789e = interfaceC80854v2;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x) {
        C35182f c35182f = new C35182f(interfaceC80856x);
        C5401a c5401a = new C5401a(2);
        c35182f.onSubscribe(c5401a);
        b bVar = new b(c35182f, c5401a);
        this.f146789e.subscribe(new a(c5401a, bVar, c35182f));
        this.f146232d.subscribe(bVar);
    }
}
