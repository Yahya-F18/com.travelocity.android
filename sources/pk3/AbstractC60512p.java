package pk3;

import android.util.Base64;
import mk3.EnumC52413f;
import pk3.C60500d;

/* compiled from: TransportContext.java */
/* renamed from: pk3.p */
/* loaded from: classes10.dex */
public abstract class AbstractC60512p {

    /* compiled from: TransportContext.java */
    /* renamed from: pk3.p$a */
    public static abstract class a {
        /* renamed from: a */
        public abstract AbstractC60512p mo189023a();

        /* renamed from: b */
        public abstract a mo189024b(String str);

        /* renamed from: c */
        public abstract a mo189025c(byte[] bArr);

        /* renamed from: d */
        public abstract a mo189026d(EnumC52413f enumC52413f);
    }

    /* renamed from: a */
    public static a m189054a() {
        return new C60500d.b().mo189026d(EnumC52413f.DEFAULT);
    }

    /* renamed from: b */
    public abstract String mo189020b();

    /* renamed from: c */
    public abstract byte[] mo189021c();

    /* renamed from: d */
    public abstract EnumC52413f mo189022d();

    /* renamed from: e */
    public boolean m189055e() {
        return mo189021c() != null;
    }

    /* renamed from: f */
    public AbstractC60512p m189056f(EnumC52413f enumC52413f) {
        return m189054a().mo189024b(mo189020b()).mo189026d(enumC52413f).mo189025c(mo189021c()).mo189023a();
    }

    public final String toString() {
        return String.format("TransportContext(%s, %s, %s)", mo189020b(), mo189022d(), mo189021c() == null ? "" : Base64.encodeToString(mo189021c(), 2));
    }
}
