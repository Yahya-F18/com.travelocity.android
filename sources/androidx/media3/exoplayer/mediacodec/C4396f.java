package androidx.media3.exoplayer.mediacodec;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4187f0;
import androidx.media3.common.util.C4197k0;
import androidx.media3.exoplayer.mediacodec.C4396f;
import androidx.media3.exoplayer.mediacodec.InterfaceC4393c;
import java.io.IOException;
import java.nio.ByteBuffer;
import p399l5.C42991c;

/* compiled from: SynchronousMediaCodecAdapter.java */
/* renamed from: androidx.media3.exoplayer.mediacodec.f */
/* loaded from: classes.dex */
public final class C4396f implements InterfaceC4393c {

    /* renamed from: a */
    public final MediaCodec f24323a;

    /* renamed from: b */
    public ByteBuffer[] f24324b;

    /* renamed from: c */
    public ByteBuffer[] f24325c;

    /* compiled from: SynchronousMediaCodecAdapter.java */
    /* renamed from: androidx.media3.exoplayer.mediacodec.f$b */
    public static class b implements InterfaceC4393c.b {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.media3.exoplayer.mediacodec.InterfaceC4393c.b
        /* renamed from: a */
        public InterfaceC4393c mo20775a(InterfaceC4393c.a aVar) throws Throwable {
            MediaCodec mediaCodec = null;
            Object[] objArr = 0;
            try {
                MediaCodec mediaCodecM20816b = m20816b(aVar);
                try {
                    C4187f0.m19144a("configureCodec");
                    mediaCodecM20816b.configure(aVar.f24306b, aVar.f24308d, aVar.f24309e, aVar.f24310f);
                    C4187f0.m19146c();
                    C4187f0.m19144a("startCodec");
                    mediaCodecM20816b.start();
                    C4187f0.m19146c();
                    return new C4396f(mediaCodecM20816b);
                } catch (IOException | RuntimeException e14) {
                    e = e14;
                    mediaCodec = mediaCodecM20816b;
                    if (mediaCodec != null) {
                        mediaCodec.release();
                    }
                    throw e;
                }
            } catch (IOException | RuntimeException e15) {
                e = e15;
            }
        }

        /* renamed from: b */
        public MediaCodec m20816b(InterfaceC4393c.a aVar) throws IOException {
            C4176a.m19074e(aVar.f24305a);
            String str = aVar.f24305a.f24311a;
            C4187f0.m19144a("createCodec:" + str);
            MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
            C4187f0.m19146c();
            return mediaCodecCreateByCodecName;
        }
    }

    /* renamed from: o */
    public static /* synthetic */ void m20815o(C4396f c4396f, InterfaceC4393c.c cVar, MediaCodec mediaCodec, long j14, long j15) {
        c4396f.getClass();
        cVar.mo20781a(c4396f, j14, j15);
    }

    @Override // androidx.media3.exoplayer.mediacodec.InterfaceC4393c
    /* renamed from: a */
    public void mo20757a(Bundle bundle) {
        this.f24323a.setParameters(bundle);
    }

    @Override // androidx.media3.exoplayer.mediacodec.InterfaceC4393c
    /* renamed from: b */
    public void mo20758b(int i14, int i15, int i16, long j14, int i17) throws MediaCodec.CryptoException {
        this.f24323a.queueInputBuffer(i14, i15, i16, j14, i17);
    }

    @Override // androidx.media3.exoplayer.mediacodec.InterfaceC4393c
    /* renamed from: c */
    public void mo20759c(int i14, int i15, C42991c c42991c, long j14, int i16) throws MediaCodec.CryptoException {
        this.f24323a.queueSecureInputBuffer(i14, i15, c42991c.m135589a(), j14, i16);
    }

    @Override // androidx.media3.exoplayer.mediacodec.InterfaceC4393c
    /* renamed from: d */
    public void mo20760d(int i14) {
        this.f24323a.setVideoScalingMode(i14);
    }

    @Override // androidx.media3.exoplayer.mediacodec.InterfaceC4393c
    /* renamed from: e */
    public boolean mo20761e() {
        return false;
    }

    @Override // androidx.media3.exoplayer.mediacodec.InterfaceC4393c
    /* renamed from: f */
    public void mo20762f(int i14, long j14) {
        this.f24323a.releaseOutputBuffer(i14, j14);
    }

    @Override // androidx.media3.exoplayer.mediacodec.InterfaceC4393c
    public void flush() {
        this.f24323a.flush();
    }

    @Override // androidx.media3.exoplayer.mediacodec.InterfaceC4393c
    /* renamed from: g */
    public int mo20763g(MediaCodec.BufferInfo bufferInfo) {
        int iDequeueOutputBuffer;
        do {
            iDequeueOutputBuffer = this.f24323a.dequeueOutputBuffer(bufferInfo, 0L);
            if (iDequeueOutputBuffer == -3 && C4197k0.f23020a < 21) {
                this.f24325c = this.f24323a.getOutputBuffers();
            }
        } while (iDequeueOutputBuffer == -3);
        return iDequeueOutputBuffer;
    }

    @Override // androidx.media3.exoplayer.mediacodec.InterfaceC4393c
    /* renamed from: h */
    public void mo20764h(int i14, boolean z14) {
        this.f24323a.releaseOutputBuffer(i14, z14);
    }

    @Override // androidx.media3.exoplayer.mediacodec.InterfaceC4393c
    /* renamed from: i */
    public void mo20765i(final InterfaceC4393c.c cVar, Handler handler) {
        this.f24323a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: r5.o
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j14, long j15) {
                C4396f.m20815o(this.f254062a, cVar, mediaCodec, j14, j15);
            }
        }, handler);
    }

    @Override // androidx.media3.exoplayer.mediacodec.InterfaceC4393c
    /* renamed from: j */
    public MediaFormat mo20766j() {
        return this.f24323a.getOutputFormat();
    }

    @Override // androidx.media3.exoplayer.mediacodec.InterfaceC4393c
    /* renamed from: k */
    public ByteBuffer mo20767k(int i14) {
        return C4197k0.f23020a >= 21 ? this.f24323a.getInputBuffer(i14) : ((ByteBuffer[]) C4197k0.m19260i(this.f24324b))[i14];
    }

    @Override // androidx.media3.exoplayer.mediacodec.InterfaceC4393c
    /* renamed from: l */
    public void mo20768l(Surface surface) {
        this.f24323a.setOutputSurface(surface);
    }

    @Override // androidx.media3.exoplayer.mediacodec.InterfaceC4393c
    /* renamed from: m */
    public int mo20769m() {
        return this.f24323a.dequeueInputBuffer(0L);
    }

    @Override // androidx.media3.exoplayer.mediacodec.InterfaceC4393c
    /* renamed from: n */
    public ByteBuffer mo20770n(int i14) {
        return C4197k0.f23020a >= 21 ? this.f24323a.getOutputBuffer(i14) : ((ByteBuffer[]) C4197k0.m19260i(this.f24325c))[i14];
    }

    @Override // androidx.media3.exoplayer.mediacodec.InterfaceC4393c
    public void release() {
        this.f24324b = null;
        this.f24325c = null;
        this.f24323a.release();
    }

    public C4396f(MediaCodec mediaCodec) {
        this.f24323a = mediaCodec;
        if (C4197k0.f23020a < 21) {
            this.f24324b = mediaCodec.getInputBuffers();
            this.f24325c = mediaCodec.getOutputBuffers();
        }
    }
}
