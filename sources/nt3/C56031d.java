package nt3;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import ot3.EnumC58361b;
import pt3.C60979c;
import pt3.C60987k;
import rx3.InterfaceC66731b;
import rx3.InterfaceC66732c;
import ws3.InterfaceC80841i;

/* compiled from: StrictSubscriber.java */
/* renamed from: nt3.d */
/* loaded from: classes11.dex */
public class C56031d<T> extends AtomicInteger implements InterfaceC80841i<T>, InterfaceC66732c {
    private static final long serialVersionUID = -4945028590049415624L;

    /* renamed from: d */
    public final InterfaceC66731b<? super T> f222469d;

    /* renamed from: e */
    public final C60979c f222470e = new C60979c();

    /* renamed from: f */
    public final AtomicLong f222471f = new AtomicLong();

    /* renamed from: g */
    public final AtomicReference<InterfaceC66732c> f222472g = new AtomicReference<>();

    /* renamed from: h */
    public final AtomicBoolean f222473h = new AtomicBoolean();

    /* renamed from: i */
    public volatile boolean f222474i;

    public C56031d(InterfaceC66731b<? super T> interfaceC66731b) {
        this.f222469d = interfaceC66731b;
    }

    @Override // ws3.InterfaceC80841i, rx3.InterfaceC66731b
    /* renamed from: a */
    public void mo91540a(InterfaceC66732c interfaceC66732c) {
        if (this.f222473h.compareAndSet(false, true)) {
            this.f222469d.mo91540a(this);
            EnumC58361b.m182625i(this.f222472g, this.f222471f, interfaceC66732c);
        } else {
            interfaceC66732c.cancel();
            cancel();
            onError(new IllegalStateException("§2.12 violated: onSubscribe must be called at most once"));
        }
    }

    @Override // rx3.InterfaceC66732c
    public void cancel() {
        if (this.f222474i) {
            return;
        }
        EnumC58361b.m182623a(this.f222472g);
    }

    @Override // rx3.InterfaceC66731b
    public void onComplete() {
        this.f222474i = true;
        C60987k.m190460a(this.f222469d, this, this.f222470e);
    }

    @Override // rx3.InterfaceC66731b
    public void onError(Throwable th4) {
        this.f222474i = true;
        C60987k.m190462c(this.f222469d, th4, this, this.f222470e);
    }

    @Override // rx3.InterfaceC66731b
    public void onNext(T t14) {
        C60987k.m190465f(this.f222469d, t14, this, this.f222470e);
    }

    @Override // rx3.InterfaceC66732c
    public void request(long j14) {
        if (j14 > 0) {
            EnumC58361b.m182624b(this.f222472g, this.f222471f, j14);
            return;
        }
        cancel();
        onError(new IllegalArgumentException("§3.9 violated: positive request amount required but it was " + j14));
    }
}
