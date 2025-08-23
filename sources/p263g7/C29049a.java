package p263g7;

import androidx.media3.common.util.C4212y;
import java.io.IOException;
import p037b6.C6076i0;
import p037b6.C6082l0;
import p037b6.InterfaceC6091q;
import p037b6.InterfaceC6093r;
import p037b6.InterfaceC6095s;

/* compiled from: WebpExtractor.java */
/* renamed from: g7.a */
/* loaded from: classes12.dex */
public final class C29049a implements InterfaceC6091q {

    /* renamed from: a */
    public final C4212y f107839a = new C4212y(4);

    /* renamed from: b */
    public final C6082l0 f107840b = new C6082l0(-1, -1, "image/webp");

    @Override // p037b6.InterfaceC6091q
    /* renamed from: a */
    public void mo21118a(long j14, long j15) {
        this.f107840b.mo21118a(j14, j15);
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: b */
    public void mo21119b(InterfaceC6095s interfaceC6095s) {
        this.f107840b.mo21119b(interfaceC6095s);
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: e */
    public int mo21120e(InterfaceC6093r interfaceC6093r, C6076i0 c6076i0) throws IOException {
        return this.f107840b.mo21120e(interfaceC6093r, c6076i0);
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: g */
    public boolean mo21121g(InterfaceC6093r interfaceC6093r) throws IOException {
        this.f107839a.m19397Q(4);
        interfaceC6093r.mo26883h(this.f107839a.m19408e(), 0, 4);
        if (this.f107839a.m19390J() != 1380533830) {
            return false;
        }
        interfaceC6093r.mo26887l(4);
        this.f107839a.m19397Q(4);
        interfaceC6093r.mo26883h(this.f107839a.m19408e(), 0, 4);
        return this.f107839a.m19390J() == 1464156752;
    }

    @Override // p037b6.InterfaceC6091q
    public void release() {
    }
}
