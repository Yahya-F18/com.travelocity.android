package androidx.media3.exoplayer.drm;

import android.media.MediaDrmException;
import androidx.media3.common.DrmInitData;
import androidx.media3.exoplayer.drm.InterfaceC4332g;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p399l5.InterfaceC42990b;

/* compiled from: DummyExoMediaDrm.java */
/* renamed from: androidx.media3.exoplayer.drm.e */
/* loaded from: classes.dex */
public final class C4330e implements InterfaceC4332g {
    @Override // androidx.media3.exoplayer.drm.InterfaceC4332g
    /* renamed from: b */
    public Map<String, String> mo20095b(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC4332g
    /* renamed from: c */
    public InterfaceC4332g.d mo20096c() {
        throw new IllegalStateException();
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC4332g
    /* renamed from: d */
    public byte[] mo20097d() throws MediaDrmException {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC4332g
    /* renamed from: e */
    public void mo20098e(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC4332g
    /* renamed from: f */
    public byte[] mo20099f(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC4332g
    /* renamed from: g */
    public void mo20100g(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC4332g
    /* renamed from: h */
    public int mo20101h() {
        return 1;
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC4332g
    /* renamed from: i */
    public InterfaceC42990b mo20102i(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC4332g
    /* renamed from: j */
    public boolean mo20103j(byte[] bArr, String str) {
        throw new IllegalStateException();
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC4332g
    /* renamed from: m */
    public InterfaceC4332g.a mo20106m(byte[] bArr, List<DrmInitData.SchemeData> list, int i14, HashMap<String, String> map) {
        throw new IllegalStateException();
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC4332g
    public void release() {
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC4332g
    /* renamed from: k */
    public void mo20104k(byte[] bArr) {
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC4332g
    /* renamed from: l */
    public void mo20105l(InterfaceC4332g.b bVar) {
    }
}
