package androidx.datastore.preferences.protobuf;

/* compiled from: LazyFieldLite.java */
/* renamed from: androidx.datastore.preferences.protobuf.c0 */
/* loaded from: classes.dex */
public class C3872c0 {

    /* renamed from: e */
    public static final C3907o f21496e = C3907o.m17587b();

    /* renamed from: a */
    public AbstractC3886h f21497a;

    /* renamed from: b */
    public C3907o f21498b;

    /* renamed from: c */
    public volatile InterfaceC3911p0 f21499c;

    /* renamed from: d */
    public volatile AbstractC3886h f21500d;

    /* renamed from: a */
    public void m17103a(InterfaceC3911p0 interfaceC3911p0) {
        if (this.f21499c != null) {
            return;
        }
        synchronized (this) {
            if (this.f21499c != null) {
                return;
            }
            try {
                if (this.f21497a != null) {
                    this.f21499c = interfaceC3911p0.getParserForType().mo17086b(this.f21497a, this.f21498b);
                    this.f21500d = this.f21497a;
                } else {
                    this.f21499c = interfaceC3911p0;
                    this.f21500d = AbstractC3886h.f21531e;
                }
            } catch (InvalidProtocolBufferException unused) {
                this.f21499c = interfaceC3911p0;
                this.f21500d = AbstractC3886h.f21531e;
            }
        }
    }

    /* renamed from: b */
    public int m17104b() {
        if (this.f21500d != null) {
            return this.f21500d.size();
        }
        AbstractC3886h abstractC3886h = this.f21497a;
        if (abstractC3886h != null) {
            return abstractC3886h.size();
        }
        if (this.f21499c != null) {
            return this.f21499c.getSerializedSize();
        }
        return 0;
    }

    /* renamed from: c */
    public InterfaceC3911p0 m17105c(InterfaceC3911p0 interfaceC3911p0) {
        m17103a(interfaceC3911p0);
        return this.f21499c;
    }

    /* renamed from: d */
    public InterfaceC3911p0 m17106d(InterfaceC3911p0 interfaceC3911p0) {
        InterfaceC3911p0 interfaceC3911p02 = this.f21499c;
        this.f21497a = null;
        this.f21500d = null;
        this.f21499c = interfaceC3911p0;
        return interfaceC3911p02;
    }

    /* renamed from: e */
    public AbstractC3886h m17107e() {
        if (this.f21500d != null) {
            return this.f21500d;
        }
        AbstractC3886h abstractC3886h = this.f21497a;
        if (abstractC3886h != null) {
            return abstractC3886h;
        }
        synchronized (this) {
            try {
                if (this.f21500d != null) {
                    return this.f21500d;
                }
                if (this.f21499c == null) {
                    this.f21500d = AbstractC3886h.f21531e;
                } else {
                    this.f21500d = this.f21499c.toByteString();
                }
                return this.f21500d;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3872c0)) {
            return false;
        }
        C3872c0 c3872c0 = (C3872c0) obj;
        InterfaceC3911p0 interfaceC3911p0 = this.f21499c;
        InterfaceC3911p0 interfaceC3911p02 = c3872c0.f21499c;
        return (interfaceC3911p0 == null && interfaceC3911p02 == null) ? m17107e().equals(c3872c0.m17107e()) : (interfaceC3911p0 == null || interfaceC3911p02 == null) ? interfaceC3911p0 != null ? interfaceC3911p0.equals(c3872c0.m17105c(interfaceC3911p0.getDefaultInstanceForType())) : m17105c(interfaceC3911p02.getDefaultInstanceForType()).equals(interfaceC3911p02) : interfaceC3911p0.equals(interfaceC3911p02);
    }

    public int hashCode() {
        return 1;
    }
}
