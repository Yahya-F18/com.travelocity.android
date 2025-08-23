package mt3;

import java.util.concurrent.ThreadFactory;
import ws3.AbstractC80857y;

/* compiled from: NewThreadScheduler.java */
/* renamed from: mt3.g */
/* loaded from: classes11.dex */
public final class C53193g extends AbstractC80857y {

    /* renamed from: d */
    public static final ThreadFactoryC53196j f213337d = new ThreadFactoryC53196j("RxNewThreadScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx3.newthread-priority", 5).intValue())));

    /* renamed from: c */
    public final ThreadFactory f213338c;

    public C53193g() {
        this(f213337d);
    }

    @Override // ws3.AbstractC80857y
    /* renamed from: c */
    public AbstractC80857y.c mo84788c() {
        return new C53194h(this.f213338c);
    }

    public C53193g(ThreadFactory threadFactory) {
        this.f213338c = threadFactory;
    }
}
