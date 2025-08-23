package androidx.media3.exoplayer.drm;

import androidx.media3.common.util.C4176a;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.drm.InterfaceC4327b;
import java.util.Map;
import java.util.UUID;
import p200e5.C24011i;
import p399l5.InterfaceC42990b;

/* compiled from: ErrorStateDrmSession.java */
/* renamed from: androidx.media3.exoplayer.drm.f */
/* loaded from: classes.dex */
public final class C4331f implements DrmSession {

    /* renamed from: a */
    public final DrmSession.DrmSessionException f23711a;

    public C4331f(DrmSession.DrmSessionException drmSessionException) {
        this.f23711a = (DrmSession.DrmSessionException) C4176a.m19074e(drmSessionException);
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public int getState() {
        return 1;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    /* renamed from: l */
    public DrmSession.DrmSessionException mo19995l() {
        return this.f23711a;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    /* renamed from: m */
    public boolean mo19996m() {
        return false;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    /* renamed from: o */
    public InterfaceC42990b mo19997o() {
        return null;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    /* renamed from: p */
    public Map<String, String> mo19998p() {
        return null;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    /* renamed from: r */
    public final UUID mo20000r() {
        return C24011i.f84491a;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    /* renamed from: t */
    public boolean mo20002t(String str) {
        return false;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    /* renamed from: q */
    public void mo19999q(InterfaceC4327b.a aVar) {
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    /* renamed from: s */
    public void mo20001s(InterfaceC4327b.a aVar) {
    }
}
