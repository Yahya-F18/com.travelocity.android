package p037b6;

import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import p037b6.C6102z;
import p037b6.InterfaceC6078j0;

/* compiled from: FlacSeekTableSeekMap.java */
/* renamed from: b6.y */
/* loaded from: classes12.dex */
public final class C6101y implements InterfaceC6078j0 {

    /* renamed from: a */
    public final C6102z f31915a;

    /* renamed from: b */
    public final long f31916b;

    public C6101y(C6102z c6102z, long j14) {
        this.f31915a = c6102z;
        this.f31916b = j14;
    }

    /* renamed from: a */
    public final C6080k0 m27079a(long j14, long j15) {
        return new C6080k0((j14 * 1000000) / this.f31915a.f31921e, this.f31916b + j15);
    }

    @Override // p037b6.InterfaceC6078j0
    /* renamed from: c */
    public InterfaceC6078j0.a mo26900c(long j14) {
        C4176a.m19078i(this.f31915a.f31927k);
        C6102z c6102z = this.f31915a;
        C6102z.a aVar = c6102z.f31927k;
        long[] jArr = aVar.f31929a;
        long[] jArr2 = aVar.f31930b;
        int iM19257h = C4197k0.m19257h(jArr, c6102z.m27089i(j14), true, false);
        C6080k0 c6080k0M27079a = m27079a(iM19257h == -1 ? 0L : jArr[iM19257h], iM19257h != -1 ? jArr2[iM19257h] : 0L);
        if (c6080k0M27079a.f31827a == j14 || iM19257h == jArr.length - 1) {
            return new InterfaceC6078j0.a(c6080k0M27079a);
        }
        int i14 = iM19257h + 1;
        return new InterfaceC6078j0.a(c6080k0M27079a, m27079a(jArr[i14], jArr2[i14]));
    }

    @Override // p037b6.InterfaceC6078j0
    /* renamed from: f */
    public boolean mo26901f() {
        return true;
    }

    @Override // p037b6.InterfaceC6078j0
    /* renamed from: j */
    public long mo21257j() {
        return this.f31915a.m27086f();
    }
}
