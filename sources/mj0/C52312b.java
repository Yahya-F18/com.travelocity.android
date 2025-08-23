package mj0;

import nj0.C55251h;

/* compiled from: VCDiffDecoderBuilder.java */
/* renamed from: mj0.b */
/* loaded from: classes17.dex */
public class C52312b {

    /* renamed from: a */
    public long f209480a = -1;

    /* renamed from: b */
    public int f209481b = -1;

    /* renamed from: c */
    public boolean f209482c = true;

    /* renamed from: d */
    public static C52312b m164533d() {
        return new C52312b();
    }

    /* renamed from: a */
    public C52311a m164534a() {
        return new C52311a(m164535b());
    }

    /* renamed from: b */
    public InterfaceC52313c m164535b() {
        return m164536c(new C55251h());
    }

    /* renamed from: c */
    public synchronized InterfaceC52313c m164536c(InterfaceC52313c interfaceC52313c) {
        try {
            long j14 = this.f209480a;
            if (j14 >= 0) {
                interfaceC52313c.mo164541e(j14);
            }
            int i14 = this.f209481b;
            if (i14 >= 0) {
                interfaceC52313c.mo164542f(i14);
            }
            interfaceC52313c.mo164540d(this.f209482c);
        } catch (Throwable th4) {
            throw th4;
        }
        return interfaceC52313c;
    }
}
