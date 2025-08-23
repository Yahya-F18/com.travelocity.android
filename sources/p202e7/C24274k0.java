package p202e7;

import androidx.media3.common.C4165a;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4212y;
import java.util.List;
import p037b6.C6069f;
import p037b6.InterfaceC6086n0;
import p037b6.InterfaceC6095s;
import p202e7.InterfaceC24270i0;

/* compiled from: UserDataReader.java */
/* renamed from: e7.k0 */
/* loaded from: classes12.dex */
public final class C24274k0 {

    /* renamed from: a */
    public final List<C4165a> f85949a;

    /* renamed from: b */
    public final InterfaceC6086n0[] f85950b;

    public C24274k0(List<C4165a> list) {
        this.f85949a = list;
        this.f85950b = new InterfaceC6086n0[list.size()];
    }

    /* renamed from: a */
    public void m71621a(long j14, C4212y c4212y) {
        if (c4212y.m19404a() < 9) {
            return;
        }
        int iM19420q = c4212y.m19420q();
        int iM19420q2 = c4212y.m19420q();
        int iM19388H = c4212y.m19388H();
        if (iM19420q == 434 && iM19420q2 == 1195456820 && iM19388H == 3) {
            C6069f.m26956b(j14, c4212y, this.f85950b);
        }
    }

    /* renamed from: b */
    public void m71622b(InterfaceC6095s interfaceC6095s, InterfaceC24270i0.d dVar) {
        for (int i14 = 0; i14 < this.f85950b.length; i14++) {
            dVar.m71603a();
            InterfaceC6086n0 interfaceC6086n0Mo21255m = interfaceC6095s.mo21255m(dVar.m71605c(), 3);
            C4165a c4165a = this.f85949a.get(i14);
            String str = c4165a.f22776l;
            C4176a.m19071b("application/cea-608".equals(str) || "application/cea-708".equals(str), "Invalid closed caption MIME type provided: " + str);
            interfaceC6086n0Mo21255m.mo21330f(new C4165a.b().m18919W(dVar.m71604b()).m18931i0(str).m18933k0(c4165a.f22768d).m18922Z(c4165a.f22767c).m18905I(c4165a.f22759D).m18920X(c4165a.f22778n).m18904H());
            this.f85950b[i14] = interfaceC6086n0Mo21255m;
        }
    }
}
