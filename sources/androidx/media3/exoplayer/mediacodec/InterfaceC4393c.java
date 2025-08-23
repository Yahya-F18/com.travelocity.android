package androidx.media3.exoplayer.mediacodec;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import androidx.media3.common.C4165a;
import java.io.IOException;
import java.nio.ByteBuffer;
import p399l5.C42991c;

/* compiled from: MediaCodecAdapter.java */
/* renamed from: androidx.media3.exoplayer.mediacodec.c */
/* loaded from: classes.dex */
public interface InterfaceC4393c {

    /* compiled from: MediaCodecAdapter.java */
    /* renamed from: androidx.media3.exoplayer.mediacodec.c$a */
    public static final class a {

        /* renamed from: a */
        public final C4394d f24305a;

        /* renamed from: b */
        public final MediaFormat f24306b;

        /* renamed from: c */
        public final C4165a f24307c;

        /* renamed from: d */
        public final Surface f24308d;

        /* renamed from: e */
        public final MediaCrypto f24309e;

        /* renamed from: f */
        public final int f24310f;

        public a(C4394d c4394d, MediaFormat mediaFormat, C4165a c4165a, Surface surface, MediaCrypto mediaCrypto, int i14) {
            this.f24305a = c4394d;
            this.f24306b = mediaFormat;
            this.f24307c = c4165a;
            this.f24308d = surface;
            this.f24309e = mediaCrypto;
            this.f24310f = i14;
        }

        /* renamed from: a */
        public static a m20779a(C4394d c4394d, MediaFormat mediaFormat, C4165a c4165a, MediaCrypto mediaCrypto) {
            return new a(c4394d, mediaFormat, c4165a, null, mediaCrypto, 0);
        }

        /* renamed from: b */
        public static a m20780b(C4394d c4394d, MediaFormat mediaFormat, C4165a c4165a, Surface surface, MediaCrypto mediaCrypto) {
            return new a(c4394d, mediaFormat, c4165a, surface, mediaCrypto, 0);
        }
    }

    /* compiled from: MediaCodecAdapter.java */
    /* renamed from: androidx.media3.exoplayer.mediacodec.c$b */
    public interface b {
        /* renamed from: a */
        InterfaceC4393c mo20775a(a aVar) throws IOException;
    }

    /* compiled from: MediaCodecAdapter.java */
    /* renamed from: androidx.media3.exoplayer.mediacodec.c$c */
    public interface c {
        /* renamed from: a */
        void mo20781a(InterfaceC4393c interfaceC4393c, long j14, long j15);
    }

    /* renamed from: a */
    void mo20757a(Bundle bundle);

    /* renamed from: b */
    void mo20758b(int i14, int i15, int i16, long j14, int i17);

    /* renamed from: c */
    void mo20759c(int i14, int i15, C42991c c42991c, long j14, int i16);

    /* renamed from: d */
    void mo20760d(int i14);

    /* renamed from: e */
    boolean mo20761e();

    /* renamed from: f */
    void mo20762f(int i14, long j14);

    void flush();

    /* renamed from: g */
    int mo20763g(MediaCodec.BufferInfo bufferInfo);

    /* renamed from: h */
    void mo20764h(int i14, boolean z14);

    /* renamed from: i */
    void mo20765i(c cVar, Handler handler);

    /* renamed from: j */
    MediaFormat mo20766j();

    /* renamed from: k */
    ByteBuffer mo20767k(int i14);

    /* renamed from: l */
    void mo20768l(Surface surface);

    /* renamed from: m */
    int mo20769m();

    /* renamed from: n */
    ByteBuffer mo20770n(int i14);

    void release();
}
