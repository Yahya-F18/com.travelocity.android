package androidx.media3.exoplayer;

import androidx.media3.common.util.C4197k0;

/* compiled from: DecoderCounters.java */
/* renamed from: androidx.media3.exoplayer.e */
/* loaded from: classes.dex */
public final class C4336e {

    /* renamed from: a */
    public int f23725a;

    /* renamed from: b */
    public int f23726b;

    /* renamed from: c */
    public int f23727c;

    /* renamed from: d */
    public int f23728d;

    /* renamed from: e */
    public int f23729e;

    /* renamed from: f */
    public int f23730f;

    /* renamed from: g */
    public int f23731g;

    /* renamed from: h */
    public int f23732h;

    /* renamed from: i */
    public int f23733i;

    /* renamed from: j */
    public int f23734j;

    /* renamed from: k */
    public long f23735k;

    /* renamed from: l */
    public int f23736l;

    /* renamed from: a */
    public void m20134a(long j14) {
        m20135b(j14, 1);
    }

    /* renamed from: b */
    public final void m20135b(long j14, int i14) {
        this.f23735k += j14;
        this.f23736l += i14;
    }

    /* renamed from: c */
    public synchronized void m20136c() {
    }

    public String toString() {
        return C4197k0.m19196G("DecoderCounters {\n decoderInits=%s,\n decoderReleases=%s\n queuedInputBuffers=%s\n skippedInputBuffers=%s\n renderedOutputBuffers=%s\n skippedOutputBuffers=%s\n droppedBuffers=%s\n droppedInputBuffers=%s\n maxConsecutiveDroppedBuffers=%s\n droppedToKeyframeEvents=%s\n totalVideoFrameProcessingOffsetUs=%s\n videoFrameProcessingOffsetCount=%s\n}", Integer.valueOf(this.f23725a), Integer.valueOf(this.f23726b), Integer.valueOf(this.f23727c), Integer.valueOf(this.f23728d), Integer.valueOf(this.f23729e), Integer.valueOf(this.f23730f), Integer.valueOf(this.f23731g), Integer.valueOf(this.f23732h), Integer.valueOf(this.f23733i), Integer.valueOf(this.f23734j), Long.valueOf(this.f23735k), Integer.valueOf(this.f23736l));
    }
}
