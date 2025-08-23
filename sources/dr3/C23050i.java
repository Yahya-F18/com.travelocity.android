package dr3;

import cr3.C20582y;
import java.util.LinkedHashSet;
import java.util.Set;

/* compiled from: RouteDatabase.java */
/* renamed from: dr3.i */
/* loaded from: classes11.dex */
public final class C23050i {

    /* renamed from: a */
    public final Set<C20582y> f79906a = new LinkedHashSet();

    /* renamed from: a */
    public synchronized void m67543a(C20582y c20582y) {
        this.f79906a.remove(c20582y);
    }

    /* renamed from: b */
    public synchronized void m67544b(C20582y c20582y) {
        this.f79906a.add(c20582y);
    }

    /* renamed from: c */
    public synchronized boolean m67545c(C20582y c20582y) {
        return this.f79906a.contains(c20582y);
    }
}
