package io.reactivex.rxjava3.observers;

import at3.EnumC5403c;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.C76896e1;
import ws3.InterfaceC80832a0;
import ws3.InterfaceC80835c;
import ws3.InterfaceC80843k;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: TestObserver.java */
/* renamed from: io.reactivex.rxjava3.observers.g */
/* loaded from: classes11.dex */
public class C35183g<T> extends AbstractC35177a<T, C35183g<T>> implements InterfaceC80856x<T>, InterfaceC83962c, InterfaceC80843k<T>, InterfaceC80832a0<T>, InterfaceC80835c {

    /* renamed from: j */
    public final InterfaceC80856x<? super T> f134201j;

    /* renamed from: k */
    public final AtomicReference<InterfaceC83962c> f134202k;

    public C35183g() {
        this(a.INSTANCE);
    }

    @Override // xs3.InterfaceC83962c
    public final void dispose() {
        EnumC5403c.m25104a(this.f134202k);
    }

    @Override // xs3.InterfaceC83962c
    public final boolean isDisposed() {
        return EnumC5403c.m25105b(this.f134202k.get());
    }

    @Override // ws3.InterfaceC80856x
    public void onComplete() {
        if (!this.f134190i) {
            this.f134190i = true;
            if (this.f134202k.get() == null) {
                this.f134187f.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        try {
            this.f134189h = Thread.currentThread();
            this.f134188g++;
            this.f134201j.onComplete();
        } finally {
            this.f134185d.countDown();
        }
    }

    @Override // ws3.InterfaceC80856x
    public void onError(Throwable th4) {
        if (!this.f134190i) {
            this.f134190i = true;
            if (this.f134202k.get() == null) {
                this.f134187f.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        try {
            this.f134189h = Thread.currentThread();
            if (th4 == null) {
                this.f134187f.add(new NullPointerException("onError received a null Throwable"));
            } else {
                this.f134187f.add(th4);
            }
            this.f134201j.onError(th4);
            this.f134185d.countDown();
        } catch (Throwable th5) {
            this.f134185d.countDown();
            throw th5;
        }
    }

    @Override // ws3.InterfaceC80856x
    public void onNext(T t14) {
        if (!this.f134190i) {
            this.f134190i = true;
            if (this.f134202k.get() == null) {
                this.f134187f.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        this.f134189h = Thread.currentThread();
        this.f134186e.add(t14);
        if (t14 == null) {
            this.f134187f.add(new NullPointerException("onNext received a null value"));
        }
        this.f134201j.onNext(t14);
    }

    @Override // ws3.InterfaceC80856x
    public void onSubscribe(InterfaceC83962c interfaceC83962c) {
        this.f134189h = Thread.currentThread();
        if (interfaceC83962c == null) {
            this.f134187f.add(new NullPointerException("onSubscribe received a null Subscription"));
            return;
        }
        if (C76896e1.m240924a(this.f134202k, null, interfaceC83962c)) {
            this.f134201j.onSubscribe(interfaceC83962c);
            return;
        }
        interfaceC83962c.dispose();
        if (this.f134202k.get() != EnumC5403c.DISPOSED) {
            this.f134187f.add(new IllegalStateException("onSubscribe received multiple subscriptions: " + interfaceC83962c));
        }
    }

    @Override // ws3.InterfaceC80843k
    public void onSuccess(T t14) {
        onNext(t14);
        onComplete();
    }

    public C35183g(InterfaceC80856x<? super T> interfaceC80856x) {
        this.f134202k = new AtomicReference<>();
        this.f134201j = interfaceC80856x;
    }

    /* compiled from: TestObserver.java */
    /* renamed from: io.reactivex.rxjava3.observers.g$a */
    public enum a implements InterfaceC80856x<Object> {
        INSTANCE;

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(Object obj) {
        }

        @Override // ws3.InterfaceC80856x
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
        }
    }
}
