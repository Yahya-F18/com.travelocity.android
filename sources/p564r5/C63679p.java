package p564r5;

import android.media.MediaCodec;
import android.os.Bundle;
import p399l5.C42991c;

/* compiled from: SynchronousMediaCodecBufferEnqueuer.java */
/* renamed from: r5.p */
/* loaded from: classes.dex */
public class C63679p implements InterfaceC63671h {

    /* renamed from: a */
    public final MediaCodec f254064a;

    public C63679p(MediaCodec mediaCodec) {
        this.f254064a = mediaCodec;
    }

    @Override // p564r5.InterfaceC63671h
    /* renamed from: a */
    public void mo198221a(Bundle bundle) {
        this.f254064a.setParameters(bundle);
    }

    @Override // p564r5.InterfaceC63671h
    /* renamed from: b */
    public void mo198222b(int i14, int i15, int i16, long j14, int i17) throws MediaCodec.CryptoException {
        this.f254064a.queueInputBuffer(i14, i15, i16, j14, i17);
    }

    @Override // p564r5.InterfaceC63671h
    /* renamed from: c */
    public void mo198223c(int i14, int i15, C42991c c42991c, long j14, int i16) throws MediaCodec.CryptoException {
        this.f254064a.queueSecureInputBuffer(i14, i15, c42991c.m135589a(), j14, i16);
    }

    @Override // p564r5.InterfaceC63671h
    /* renamed from: d */
    public void mo198224d() {
    }

    @Override // p564r5.InterfaceC63671h
    public void flush() {
    }

    @Override // p564r5.InterfaceC63671h
    public void shutdown() {
    }

    @Override // p564r5.InterfaceC63671h
    public void start() {
    }
}
