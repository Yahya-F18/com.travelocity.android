package p311i6;

import androidx.media3.common.util.C4176a;
import p037b6.C6060a0;
import p037b6.InterfaceC6093r;

/* compiled from: StartOffsetExtractorInput.java */
/* renamed from: i6.d */
/* loaded from: classes12.dex */
public final class C33697d extends C6060a0 {

    /* renamed from: b */
    public final long f127219b;

    public C33697d(InterfaceC6093r interfaceC6093r, long j14) {
        super(interfaceC6093r);
        C4176a.m19070a(interfaceC6093r.getPosition() >= j14);
        this.f127219b = j14;
    }

    @Override // p037b6.C6060a0, p037b6.InterfaceC6093r
    public long getLength() {
        return super.getLength() - this.f127219b;
    }

    @Override // p037b6.C6060a0, p037b6.InterfaceC6093r
    public long getPosition() {
        return super.getPosition() - this.f127219b;
    }

    @Override // p037b6.C6060a0, p037b6.InterfaceC6093r
    /* renamed from: k */
    public long mo26886k() {
        return super.mo26886k() - this.f127219b;
    }
}
