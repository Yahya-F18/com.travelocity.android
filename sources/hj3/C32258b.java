package hj3;

import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import java.lang.ref.SoftReference;

/* compiled from: BufferRecyclers.java */
/* renamed from: hj3.b */
/* loaded from: classes9.dex */
public class C32258b {

    /* renamed from: a */
    public static final C32272p f121256a;

    /* renamed from: b */
    public static final ThreadLocal<SoftReference<C32257a>> f121257b;

    static {
        boolean zEquals;
        try {
            zEquals = InterfaceC20301b.a.f69438p.equals(System.getProperty("com.fasterxml.jackson.core.util.BufferRecyclers.trackReusableBuffers"));
        } catch (SecurityException unused) {
            zEquals = false;
        }
        f121256a = zEquals ? C32272p.m95597a() : null;
        f121257b = new ThreadLocal<>();
    }

    /* renamed from: a */
    public static C32257a m95537a() {
        ThreadLocal<SoftReference<C32257a>> threadLocal = f121257b;
        SoftReference<C32257a> softReference = threadLocal.get();
        C32257a c32257a = softReference == null ? null : softReference.get();
        if (c32257a == null) {
            c32257a = new C32257a();
            C32272p c32272p = f121256a;
            threadLocal.set(c32272p != null ? c32272p.m95599c(c32257a) : new SoftReference<>(c32257a));
        }
        return c32257a;
    }
}
