package jt3;

import at3.EnumC5403c;
import io.reactivex.rxjava3.exceptions.CompositeException;
import java.util.Objects;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88525o;
import zs3.InterfaceC88528r;

/* compiled from: ObservableMapNotification.java */
/* renamed from: jt3.a2 */
/* loaded from: classes11.dex */
public final class C37993a2<T, R> extends AbstractC37990a<T, InterfaceC80854v<? extends R>> {

    /* renamed from: e */
    public final InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends R>> f146241e;

    /* renamed from: f */
    public final InterfaceC88525o<? super Throwable, ? extends InterfaceC80854v<? extends R>> f146242f;

    /* renamed from: g */
    public final InterfaceC88528r<? extends InterfaceC80854v<? extends R>> f146243g;

    /* compiled from: ObservableMapNotification.java */
    /* renamed from: jt3.a2$a */
    public static final class a<T, R> implements InterfaceC80856x<T>, InterfaceC83962c {

        /* renamed from: d */
        public final InterfaceC80856x<? super InterfaceC80854v<? extends R>> f146244d;

        /* renamed from: e */
        public final InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends R>> f146245e;

        /* renamed from: f */
        public final InterfaceC88525o<? super Throwable, ? extends InterfaceC80854v<? extends R>> f146246f;

        /* renamed from: g */
        public final InterfaceC88528r<? extends InterfaceC80854v<? extends R>> f146247g;

        /* renamed from: h */
        public InterfaceC83962c f146248h;

        public a(InterfaceC80856x<? super InterfaceC80854v<? extends R>> interfaceC80856x, InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends R>> interfaceC88525o, InterfaceC88525o<? super Throwable, ? extends InterfaceC80854v<? extends R>> interfaceC88525o2, InterfaceC88528r<? extends InterfaceC80854v<? extends R>> interfaceC88528r) {
            this.f146244d = interfaceC80856x;
            this.f146245e = interfaceC88525o;
            this.f146246f = interfaceC88525o2;
            this.f146247g = interfaceC88528r;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f146248h.dispose();
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f146248h.isDisposed();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            try {
                InterfaceC80854v<? extends R> interfaceC80854v = this.f146247g.get();
                Objects.requireNonNull(interfaceC80854v, "The onComplete ObservableSource returned is null");
                this.f146244d.onNext(interfaceC80854v);
                this.f146244d.onComplete();
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                this.f146244d.onError(th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            try {
                InterfaceC80854v<? extends R> interfaceC80854vApply = this.f146246f.apply(th4);
                Objects.requireNonNull(interfaceC80854vApply, "The onError ObservableSource returned is null");
                this.f146244d.onNext(interfaceC80854vApply);
                this.f146244d.onComplete();
            } catch (Throwable th5) {
                C86095a.m270326b(th5);
                this.f146244d.onError(new CompositeException(th4, th5));
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            try {
                InterfaceC80854v<? extends R> interfaceC80854vApply = this.f146245e.apply(t14);
                Objects.requireNonNull(interfaceC80854vApply, "The onNext ObservableSource returned is null");
                this.f146244d.onNext(interfaceC80854vApply);
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                this.f146244d.onError(th4);
            }
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            if (EnumC5403c.m25111u(this.f146248h, interfaceC83962c)) {
                this.f146248h = interfaceC83962c;
                this.f146244d.onSubscribe(this);
            }
        }
    }

    public C37993a2(InterfaceC80854v<T> interfaceC80854v, InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends R>> interfaceC88525o, InterfaceC88525o<? super Throwable, ? extends InterfaceC80854v<? extends R>> interfaceC88525o2, InterfaceC88528r<? extends InterfaceC80854v<? extends R>> interfaceC88528r) {
        super(interfaceC80854v);
        this.f146241e = interfaceC88525o;
        this.f146242f = interfaceC88525o2;
        this.f146243g = interfaceC88528r;
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super InterfaceC80854v<? extends R>> interfaceC80856x) {
        this.f146232d.subscribe(new a(interfaceC80856x, this.f146241e, this.f146242f, this.f146243g));
    }
}
