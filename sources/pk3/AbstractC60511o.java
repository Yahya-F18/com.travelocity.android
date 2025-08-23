package pk3;

import mk3.AbstractC52411d;
import mk3.C52410c;
import mk3.InterfaceC52415h;
import pk3.C60499c;

/* compiled from: SendRequest.java */
/* renamed from: pk3.o */
/* loaded from: classes10.dex */
public abstract class AbstractC60511o {

    /* compiled from: SendRequest.java */
    /* renamed from: pk3.o$a */
    public static abstract class a {
        /* renamed from: a */
        public abstract AbstractC60511o mo189014a();

        /* renamed from: b */
        public abstract a mo189015b(C52410c c52410c);

        /* renamed from: c */
        public abstract a mo189016c(AbstractC52411d<?> abstractC52411d);

        /* renamed from: d */
        public abstract a mo189017d(InterfaceC52415h<?, byte[]> interfaceC52415h);

        /* renamed from: e */
        public abstract a mo189018e(AbstractC60512p abstractC60512p);

        /* renamed from: f */
        public abstract a mo189019f(String str);
    }

    /* renamed from: a */
    public static a m189052a() {
        return new C60499c.b();
    }

    /* renamed from: b */
    public abstract C52410c mo189009b();

    /* renamed from: c */
    public abstract AbstractC52411d<?> mo189010c();

    /* renamed from: d */
    public byte[] m189053d() {
        return mo189011e().apply(mo189010c().mo164854c());
    }

    /* renamed from: e */
    public abstract InterfaceC52415h<?, byte[]> mo189011e();

    /* renamed from: f */
    public abstract AbstractC60512p mo189012f();

    /* renamed from: g */
    public abstract String mo189013g();
}
