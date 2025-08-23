package kt3;

import io.reactivex.rxjava3.exceptions.CompositeException;
import ws3.AbstractC80858z;
import ws3.InterfaceC80832a0;
import ws3.InterfaceC80834b0;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88517g;

/* compiled from: SingleDoOnError.java */
/* renamed from: kt3.c */
/* loaded from: classes11.dex */
public final class C41813c<T> extends AbstractC80858z<T> {

    /* renamed from: d */
    public final InterfaceC80834b0<T> f166037d;

    /* renamed from: e */
    public final InterfaceC88517g<? super Throwable> f166038e;

    /* compiled from: SingleDoOnError.java */
    /* renamed from: kt3.c$a */
    public final class a implements InterfaceC80832a0<T> {

        /* renamed from: d */
        public final InterfaceC80832a0<? super T> f166039d;

        public a(InterfaceC80832a0<? super T> interfaceC80832a0) {
            this.f166039d = interfaceC80832a0;
        }

        @Override // ws3.InterfaceC80832a0
        public void onError(Throwable th4) {
            try {
                C41813c.this.f166038e.accept(th4);
            } catch (Throwable th5) {
                C86095a.m270326b(th5);
                th4 = new CompositeException(th4, th5);
            }
            this.f166039d.onError(th4);
        }

        @Override // ws3.InterfaceC80832a0
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            this.f166039d.onSubscribe(interfaceC83962c);
        }

        @Override // ws3.InterfaceC80832a0
        public void onSuccess(T t14) {
            this.f166039d.onSuccess(t14);
        }
    }

    public C41813c(InterfaceC80834b0<T> interfaceC80834b0, InterfaceC88517g<? super Throwable> interfaceC88517g) {
        this.f166037d = interfaceC80834b0;
        this.f166038e = interfaceC88517g;
    }

    @Override // ws3.AbstractC80858z
    /* renamed from: r */
    public void mo67811r(InterfaceC80832a0<? super T> interfaceC80832a0) {
        this.f166037d.mo255791a(new a(interfaceC80832a0));
    }
}
