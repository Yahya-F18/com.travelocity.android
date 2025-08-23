package androidx.media3.exoplayer.source;

import androidx.media3.exoplayer.C4373k1;
import androidx.media3.exoplayer.C4382m2;
import androidx.media3.exoplayer.source.InterfaceC4443u;
import java.io.IOException;
import p632u5.C74788i0;
import p632u5.InterfaceC74776c0;
import p728x5.InterfaceC81602y;

/* compiled from: MediaPeriod.java */
/* renamed from: androidx.media3.exoplayer.source.k */
/* loaded from: classes.dex */
public interface InterfaceC4433k extends InterfaceC4443u {

    /* compiled from: MediaPeriod.java */
    /* renamed from: androidx.media3.exoplayer.source.k$a */
    public interface a extends InterfaceC4443u.a<InterfaceC4433k> {
        /* renamed from: f */
        void mo20289f(InterfaceC4433k interfaceC4433k);
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4443u
    /* renamed from: b */
    long mo21065b();

    @Override // androidx.media3.exoplayer.source.InterfaceC4443u
    /* renamed from: c */
    void mo21066c(long j14);

    @Override // androidx.media3.exoplayer.source.InterfaceC4443u
    /* renamed from: d */
    boolean mo21067d(C4373k1 c4373k1);

    @Override // androidx.media3.exoplayer.source.InterfaceC4443u
    /* renamed from: e */
    long mo21068e();

    /* renamed from: g */
    long mo21069g(long j14, C4382m2 c4382m2);

    /* renamed from: h */
    long mo21070h(long j14);

    /* renamed from: i */
    long mo21071i();

    @Override // androidx.media3.exoplayer.source.InterfaceC4443u
    boolean isLoading();

    /* renamed from: l */
    C74788i0 mo21072l();

    /* renamed from: p */
    long mo21076p(InterfaceC81602y[] interfaceC81602yArr, boolean[] zArr, InterfaceC74776c0[] interfaceC74776c0Arr, boolean[] zArr2, long j14);

    /* renamed from: q */
    void mo21077q() throws IOException;

    /* renamed from: r */
    void mo21078r(a aVar, long j14);

    /* renamed from: t */
    void mo21080t(long j14, boolean z14);
}
