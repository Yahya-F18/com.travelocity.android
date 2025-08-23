package com.google.protobuf;

/* compiled from: LazyFieldLite.java */
/* renamed from: com.google.protobuf.f0 */
/* loaded from: classes11.dex */
public class C19474f0 {

    /* renamed from: e */
    public static final C19500o f64395e = C19500o.m54684b();

    /* renamed from: a */
    public AbstractC19479h f64396a;

    /* renamed from: b */
    public C19500o f64397b;

    /* renamed from: c */
    public volatile InterfaceC19513s0 f64398c;

    /* renamed from: d */
    public volatile AbstractC19479h f64399d;

    /* renamed from: a */
    public void m54246a(InterfaceC19513s0 interfaceC19513s0) {
        if (this.f64398c != null) {
            return;
        }
        synchronized (this) {
            if (this.f64398c != null) {
                return;
            }
            try {
                if (this.f64396a != null) {
                    this.f64398c = interfaceC19513s0.getParserForType().mo54161a(this.f64396a, this.f64397b);
                    this.f64399d = this.f64396a;
                } else {
                    this.f64398c = interfaceC19513s0;
                    this.f64399d = AbstractC19479h.f64410e;
                }
            } catch (InvalidProtocolBufferException unused) {
                this.f64398c = interfaceC19513s0;
                this.f64399d = AbstractC19479h.f64410e;
            }
        }
    }

    /* renamed from: b */
    public int m54247b() {
        if (this.f64399d != null) {
            return this.f64399d.size();
        }
        AbstractC19479h abstractC19479h = this.f64396a;
        if (abstractC19479h != null) {
            return abstractC19479h.size();
        }
        if (this.f64398c != null) {
            return this.f64398c.getSerializedSize();
        }
        return 0;
    }

    /* renamed from: c */
    public InterfaceC19513s0 m54248c(InterfaceC19513s0 interfaceC19513s0) {
        m54246a(interfaceC19513s0);
        return this.f64398c;
    }

    /* renamed from: d */
    public InterfaceC19513s0 m54249d(InterfaceC19513s0 interfaceC19513s0) {
        InterfaceC19513s0 interfaceC19513s02 = this.f64398c;
        this.f64396a = null;
        this.f64399d = null;
        this.f64398c = interfaceC19513s0;
        return interfaceC19513s02;
    }

    /* renamed from: e */
    public AbstractC19479h m54250e() {
        if (this.f64399d != null) {
            return this.f64399d;
        }
        AbstractC19479h abstractC19479h = this.f64396a;
        if (abstractC19479h != null) {
            return abstractC19479h;
        }
        synchronized (this) {
            try {
                if (this.f64399d != null) {
                    return this.f64399d;
                }
                if (this.f64398c == null) {
                    this.f64399d = AbstractC19479h.f64410e;
                } else {
                    this.f64399d = this.f64398c.toByteString();
                }
                return this.f64399d;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19474f0)) {
            return false;
        }
        C19474f0 c19474f0 = (C19474f0) obj;
        InterfaceC19513s0 interfaceC19513s0 = this.f64398c;
        InterfaceC19513s0 interfaceC19513s02 = c19474f0.f64398c;
        return (interfaceC19513s0 == null && interfaceC19513s02 == null) ? m54250e().equals(c19474f0.m54250e()) : (interfaceC19513s0 == null || interfaceC19513s02 == null) ? interfaceC19513s0 != null ? interfaceC19513s0.equals(c19474f0.m54248c(interfaceC19513s0.getDefaultInstanceForType())) : m54248c(interfaceC19513s02.getDefaultInstanceForType()).equals(interfaceC19513s02) : interfaceC19513s0.equals(interfaceC19513s02);
    }

    public int hashCode() {
        return 1;
    }
}
