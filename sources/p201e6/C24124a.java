package p201e6;

import java.io.IOException;
import p037b6.C6076i0;
import p037b6.C6082l0;
import p037b6.InterfaceC6091q;
import p037b6.InterfaceC6093r;
import p037b6.InterfaceC6095s;

/* compiled from: BmpExtractor.java */
/* renamed from: e6.a */
/* loaded from: classes12.dex */
public final class C24124a implements InterfaceC6091q {

    /* renamed from: a */
    public final C6082l0 f85176a = new C6082l0(16973, 2, "image/bmp");

    @Override // p037b6.InterfaceC6091q
    /* renamed from: a */
    public void mo21118a(long j14, long j15) {
        this.f85176a.mo21118a(j14, j15);
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: b */
    public void mo21119b(InterfaceC6095s interfaceC6095s) {
        this.f85176a.mo21119b(interfaceC6095s);
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: e */
    public int mo21120e(InterfaceC6093r interfaceC6093r, C6076i0 c6076i0) throws IOException {
        return this.f85176a.mo21120e(interfaceC6093r, c6076i0);
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: g */
    public boolean mo21121g(InterfaceC6093r interfaceC6093r) throws IOException {
        return this.f85176a.mo21121g(interfaceC6093r);
    }

    @Override // p037b6.InterfaceC6091q
    public void release() {
    }
}
