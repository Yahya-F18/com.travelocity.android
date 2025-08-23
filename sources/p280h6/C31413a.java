package p280h6;

import androidx.media3.common.util.C4212y;
import java.io.IOException;
import p037b6.C6076i0;
import p037b6.C6082l0;
import p037b6.InterfaceC6091q;
import p037b6.InterfaceC6093r;
import p037b6.InterfaceC6095s;

/* compiled from: HeifExtractor.java */
/* renamed from: h6.a */
/* loaded from: classes12.dex */
public final class C31413a implements InterfaceC6091q {

    /* renamed from: a */
    public final C4212y f117749a = new C4212y(4);

    /* renamed from: b */
    public final C6082l0 f117750b = new C6082l0(-1, -1, "image/heif");

    @Override // p037b6.InterfaceC6091q
    /* renamed from: a */
    public void mo21118a(long j14, long j15) {
        this.f117750b.mo21118a(j14, j15);
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: b */
    public void mo21119b(InterfaceC6095s interfaceC6095s) {
        this.f117750b.mo21119b(interfaceC6095s);
    }

    /* renamed from: c */
    public final boolean m93568c(InterfaceC6093r interfaceC6093r, int i14) throws IOException {
        this.f117749a.m19397Q(4);
        interfaceC6093r.mo26883h(this.f117749a.m19408e(), 0, 4);
        return this.f117749a.m19390J() == ((long) i14);
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: e */
    public int mo21120e(InterfaceC6093r interfaceC6093r, C6076i0 c6076i0) throws IOException {
        return this.f117750b.mo21120e(interfaceC6093r, c6076i0);
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: g */
    public boolean mo21121g(InterfaceC6093r interfaceC6093r) throws IOException {
        interfaceC6093r.mo26887l(4);
        return m93568c(interfaceC6093r, 1718909296) && m93568c(interfaceC6093r, 1751476579);
    }

    @Override // p037b6.InterfaceC6091q
    public void release() {
    }
}
