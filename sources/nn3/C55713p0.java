package nn3;

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: OnDemandCounter.java */
/* renamed from: nn3.p0 */
/* loaded from: classes10.dex */
public final class C55713p0 {

    /* renamed from: a */
    public final AtomicInteger f220846a = new AtomicInteger();

    /* renamed from: b */
    public final AtomicInteger f220847b = new AtomicInteger();

    /* renamed from: a */
    public void m173849a() {
        this.f220847b.getAndIncrement();
    }

    /* renamed from: b */
    public void m173850b() {
        this.f220846a.getAndIncrement();
    }

    /* renamed from: c */
    public void m173851c() {
        this.f220847b.set(0);
    }
}
