package p664v6;

import androidx.media3.common.util.C4176a;
import java.util.List;
import p261g5.C28880a;
import p399l5.AbstractC42993e;

/* compiled from: SubtitleOutputBuffer.java */
/* renamed from: v6.p */
/* loaded from: classes12.dex */
public abstract class AbstractC77307p extends AbstractC42993e implements InterfaceC77302k {

    /* renamed from: h */
    public InterfaceC77302k f314108h;

    /* renamed from: i */
    public long f314109i;

    @Override // p664v6.InterfaceC77302k
    /* renamed from: a */
    public long mo27188a(int i14) {
        return ((InterfaceC77302k) C4176a.m19074e(this.f314108h)).mo27188a(i14) + this.f314109i;
    }

    @Override // p664v6.InterfaceC77302k
    /* renamed from: b */
    public int mo27189b() {
        return ((InterfaceC77302k) C4176a.m19074e(this.f314108h)).mo27189b();
    }

    @Override // p664v6.InterfaceC77302k
    /* renamed from: i */
    public int mo27190i(long j14) {
        return ((InterfaceC77302k) C4176a.m19074e(this.f314108h)).mo27190i(j14 - this.f314109i);
    }

    @Override // p664v6.InterfaceC77302k
    /* renamed from: k */
    public List<C28880a> mo27191k(long j14) {
        return ((InterfaceC77302k) C4176a.m19074e(this.f314108h)).mo27191k(j14 - this.f314109i);
    }

    @Override // p399l5.AbstractC42993e, p399l5.AbstractC42989a
    /* renamed from: m */
    public void mo19539m() {
        super.mo19539m();
        this.f314108h = null;
    }

    /* renamed from: z */
    public void m242606z(long j14, InterfaceC77302k interfaceC77302k, long j15) {
        this.f171378e = j14;
        this.f314108h = interfaceC77302k;
        if (j15 != Long.MAX_VALUE) {
            j14 = j15;
        }
        this.f314109i = j14;
    }
}
