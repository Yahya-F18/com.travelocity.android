package com.google.crypto.tink.shaded.protobuf;

/* compiled from: LazyFieldLite.java */
/* renamed from: com.google.crypto.tink.shaded.protobuf.d0 */
/* loaded from: classes10.dex */
public class C19227d0 {

    /* renamed from: e */
    public static final C19262p f63470e = C19262p.m52943b();

    /* renamed from: a */
    public AbstractC19241i f63471a;

    /* renamed from: b */
    public C19262p f63472b;

    /* renamed from: c */
    public volatile InterfaceC19266q0 f63473c;

    /* renamed from: d */
    public volatile AbstractC19241i f63474d;

    /* renamed from: a */
    public void m52448a(InterfaceC19266q0 interfaceC19266q0) {
        if (this.f63473c != null) {
            return;
        }
        synchronized (this) {
            if (this.f63473c != null) {
                return;
            }
            try {
                if (this.f63471a != null) {
                    this.f63473c = interfaceC19266q0.getParserForType().mo52425a(this.f63471a, this.f63472b);
                    this.f63474d = this.f63471a;
                } else {
                    this.f63473c = interfaceC19266q0;
                    this.f63474d = AbstractC19241i.f63507e;
                }
            } catch (InvalidProtocolBufferException unused) {
                this.f63473c = interfaceC19266q0;
                this.f63474d = AbstractC19241i.f63507e;
            }
        }
    }

    /* renamed from: b */
    public int m52449b() {
        if (this.f63474d != null) {
            return this.f63474d.size();
        }
        AbstractC19241i abstractC19241i = this.f63471a;
        if (abstractC19241i != null) {
            return abstractC19241i.size();
        }
        if (this.f63473c != null) {
            return this.f63473c.getSerializedSize();
        }
        return 0;
    }

    /* renamed from: c */
    public InterfaceC19266q0 m52450c(InterfaceC19266q0 interfaceC19266q0) {
        m52448a(interfaceC19266q0);
        return this.f63473c;
    }

    /* renamed from: d */
    public InterfaceC19266q0 m52451d(InterfaceC19266q0 interfaceC19266q0) {
        InterfaceC19266q0 interfaceC19266q02 = this.f63473c;
        this.f63471a = null;
        this.f63474d = null;
        this.f63473c = interfaceC19266q0;
        return interfaceC19266q02;
    }

    /* renamed from: e */
    public AbstractC19241i m52452e() {
        if (this.f63474d != null) {
            return this.f63474d;
        }
        AbstractC19241i abstractC19241i = this.f63471a;
        if (abstractC19241i != null) {
            return abstractC19241i;
        }
        synchronized (this) {
            try {
                if (this.f63474d != null) {
                    return this.f63474d;
                }
                if (this.f63473c == null) {
                    this.f63474d = AbstractC19241i.f63507e;
                } else {
                    this.f63474d = this.f63473c.toByteString();
                }
                return this.f63474d;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19227d0)) {
            return false;
        }
        C19227d0 c19227d0 = (C19227d0) obj;
        InterfaceC19266q0 interfaceC19266q0 = this.f63473c;
        InterfaceC19266q0 interfaceC19266q02 = c19227d0.f63473c;
        return (interfaceC19266q0 == null && interfaceC19266q02 == null) ? m52452e().equals(c19227d0.m52452e()) : (interfaceC19266q0 == null || interfaceC19266q02 == null) ? interfaceC19266q0 != null ? interfaceC19266q0.equals(c19227d0.m52450c(interfaceC19266q0.getDefaultInstanceForType())) : m52450c(interfaceC19266q02.getDefaultInstanceForType()).equals(interfaceC19266q02) : interfaceC19266q0.equals(interfaceC19266q02);
    }

    public int hashCode() {
        return 1;
    }
}
