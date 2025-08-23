package p311i6;

import java.io.IOException;
import p037b6.C6076i0;
import p037b6.C6082l0;
import p037b6.InterfaceC6091q;
import p037b6.InterfaceC6093r;
import p037b6.InterfaceC6095s;

/* compiled from: JpegExtractor.java */
/* renamed from: i6.a */
/* loaded from: classes12.dex */
public final class C33694a implements InterfaceC6091q {

    /* renamed from: a */
    public final InterfaceC6091q f127202a;

    public C33694a(int i14) {
        if ((i14 & 1) != 0) {
            this.f127202a = new C6082l0(65496, 2, "image/jpeg");
        } else {
            this.f127202a = new C33695b();
        }
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: a */
    public void mo21118a(long j14, long j15) {
        this.f127202a.mo21118a(j14, j15);
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: b */
    public void mo21119b(InterfaceC6095s interfaceC6095s) {
        this.f127202a.mo21119b(interfaceC6095s);
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: e */
    public int mo21120e(InterfaceC6093r interfaceC6093r, C6076i0 c6076i0) throws IOException {
        return this.f127202a.mo21120e(interfaceC6093r, c6076i0);
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: g */
    public boolean mo21121g(InterfaceC6093r interfaceC6093r) throws IOException {
        return this.f127202a.mo21121g(interfaceC6093r);
    }

    @Override // p037b6.InterfaceC6091q
    public void release() {
        this.f127202a.release();
    }
}
