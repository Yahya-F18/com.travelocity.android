package hj3;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: ThreadLocalBufferManager.java */
/* renamed from: hj3.p */
/* loaded from: classes9.dex */
public class C32272p {

    /* renamed from: a */
    public final Object f121304a = new Object();

    /* renamed from: b */
    public final Map<SoftReference<C32257a>, Boolean> f121305b = new ConcurrentHashMap();

    /* renamed from: c */
    public final ReferenceQueue<C32257a> f121306c = new ReferenceQueue<>();

    /* compiled from: ThreadLocalBufferManager.java */
    /* renamed from: hj3.p$a */
    public static final class a {

        /* renamed from: a */
        public static final C32272p f121307a = new C32272p();
    }

    /* renamed from: a */
    public static C32272p m95597a() {
        return a.f121307a;
    }

    /* renamed from: b */
    public final void m95598b() {
        while (true) {
            SoftReference softReference = (SoftReference) this.f121306c.poll();
            if (softReference == null) {
                return;
            } else {
                this.f121305b.remove(softReference);
            }
        }
    }

    /* renamed from: c */
    public SoftReference<C32257a> m95599c(C32257a c32257a) {
        SoftReference<C32257a> softReference = new SoftReference<>(c32257a, this.f121306c);
        this.f121305b.put(softReference, Boolean.TRUE);
        m95598b();
        return softReference;
    }
}
