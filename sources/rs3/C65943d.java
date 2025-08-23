package rs3;

import java.util.concurrent.ThreadFactory;
import js3.AbstractC37964d;

/* compiled from: NewThreadScheduler.java */
/* renamed from: rs3.d */
/* loaded from: classes11.dex */
public final class C65943d extends AbstractC37964d {

    /* renamed from: c */
    public static final ThreadFactoryC65945f f264909c = new ThreadFactoryC65945f("RxNewThreadScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx2.newthread-priority", 5).intValue())));

    /* renamed from: b */
    public final ThreadFactory f264910b;

    public C65943d() {
        this(f264909c);
    }

    @Override // js3.AbstractC37964d
    /* renamed from: a */
    public AbstractC37964d.b mo113795a() {
        return new C65944e(this.f264910b);
    }

    public C65943d(ThreadFactory threadFactory) {
        this.f264910b = threadFactory;
    }
}
