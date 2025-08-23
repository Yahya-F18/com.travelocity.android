package androidx.media3.common.audio;

import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;
import okhttp3.internal.p482ws.RealWebSocket;
import p230f5.C26394b;

/* compiled from: SonicAudioProcessor.java */
/* renamed from: androidx.media3.common.audio.c */
/* loaded from: classes.dex */
public class C4169c implements AudioProcessor {

    /* renamed from: b */
    public int f22844b;

    /* renamed from: c */
    public float f22845c = 1.0f;

    /* renamed from: d */
    public float f22846d = 1.0f;

    /* renamed from: e */
    public AudioProcessor.C4166a f22847e;

    /* renamed from: f */
    public AudioProcessor.C4166a f22848f;

    /* renamed from: g */
    public AudioProcessor.C4166a f22849g;

    /* renamed from: h */
    public AudioProcessor.C4166a f22850h;

    /* renamed from: i */
    public boolean f22851i;

    /* renamed from: j */
    public C26394b f22852j;

    /* renamed from: k */
    public ByteBuffer f22853k;

    /* renamed from: l */
    public ShortBuffer f22854l;

    /* renamed from: m */
    public ByteBuffer f22855m;

    /* renamed from: n */
    public long f22856n;

    /* renamed from: o */
    public long f22857o;

    /* renamed from: p */
    public boolean f22858p;

    public C4169c() {
        AudioProcessor.C4166a c4166a = AudioProcessor.C4166a.f22826e;
        this.f22847e = c4166a;
        this.f22848f = c4166a;
        this.f22849g = c4166a;
        this.f22850h = c4166a;
        ByteBuffer byteBuffer = AudioProcessor.f22824a;
        this.f22853k = byteBuffer;
        this.f22854l = byteBuffer.asShortBuffer();
        this.f22855m = byteBuffer;
        this.f22844b = -1;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    /* renamed from: a */
    public final boolean mo18939a() {
        if (this.f22848f.f22827a != -1) {
            return Math.abs(this.f22845c - 1.0f) >= 1.0E-4f || Math.abs(this.f22846d - 1.0f) >= 1.0E-4f || this.f22848f.f22827a != this.f22847e.f22827a;
        }
        return false;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    /* renamed from: b */
    public final boolean mo18940b() {
        if (!this.f22858p) {
            return false;
        }
        C26394b c26394b = this.f22852j;
        return c26394b == null || c26394b.m78508k() == 0;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    /* renamed from: c */
    public final void mo18941c(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            C26394b c26394b = (C26394b) C4176a.m19074e(this.f22852j);
            ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
            int iRemaining = byteBuffer.remaining();
            this.f22856n += iRemaining;
            c26394b.m78516t(shortBufferAsShortBuffer);
            byteBuffer.position(byteBuffer.position() + iRemaining);
        }
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    /* renamed from: d */
    public final void mo18942d() {
        C26394b c26394b = this.f22852j;
        if (c26394b != null) {
            c26394b.m78515s();
        }
        this.f22858p = true;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    /* renamed from: e */
    public final ByteBuffer mo18943e() {
        int iM78508k;
        C26394b c26394b = this.f22852j;
        if (c26394b != null && (iM78508k = c26394b.m78508k()) > 0) {
            if (this.f22853k.capacity() < iM78508k) {
                ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(iM78508k).order(ByteOrder.nativeOrder());
                this.f22853k = byteBufferOrder;
                this.f22854l = byteBufferOrder.asShortBuffer();
            } else {
                this.f22853k.clear();
                this.f22854l.clear();
            }
            c26394b.m78507j(this.f22854l);
            this.f22857o += iM78508k;
            this.f22853k.limit(iM78508k);
            this.f22855m = this.f22853k;
        }
        ByteBuffer byteBuffer = this.f22855m;
        this.f22855m = AudioProcessor.f22824a;
        return byteBuffer;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    /* renamed from: f */
    public final AudioProcessor.C4166a mo18944f(AudioProcessor.C4166a c4166a) throws AudioProcessor.UnhandledAudioFormatException {
        if (c4166a.f22829c != 2) {
            throw new AudioProcessor.UnhandledAudioFormatException(c4166a);
        }
        int i14 = this.f22844b;
        if (i14 == -1) {
            i14 = c4166a.f22827a;
        }
        this.f22847e = c4166a;
        AudioProcessor.C4166a c4166a2 = new AudioProcessor.C4166a(i14, c4166a.f22828b, 2);
        this.f22848f = c4166a2;
        this.f22851i = true;
        return c4166a2;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void flush() {
        if (mo18939a()) {
            AudioProcessor.C4166a c4166a = this.f22847e;
            this.f22849g = c4166a;
            AudioProcessor.C4166a c4166a2 = this.f22848f;
            this.f22850h = c4166a2;
            if (this.f22851i) {
                this.f22852j = new C26394b(c4166a.f22827a, c4166a.f22828b, this.f22845c, this.f22846d, c4166a2.f22827a);
            } else {
                C26394b c26394b = this.f22852j;
                if (c26394b != null) {
                    c26394b.m78506i();
                }
            }
        }
        this.f22855m = AudioProcessor.f22824a;
        this.f22856n = 0L;
        this.f22857o = 0L;
        this.f22858p = false;
    }

    /* renamed from: g */
    public final long m18961g(long j14) {
        if (this.f22857o < RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE) {
            return (long) (this.f22845c * j14);
        }
        long jM78509l = this.f22856n - ((C26394b) C4176a.m19074e(this.f22852j)).m78509l();
        int i14 = this.f22850h.f22827a;
        int i15 = this.f22849g.f22827a;
        return i14 == i15 ? C4197k0.m19247d1(j14, jM78509l, this.f22857o) : C4197k0.m19247d1(j14, jM78509l * i14, this.f22857o * i15);
    }

    /* renamed from: h */
    public final void m18962h(float f14) {
        if (this.f22846d != f14) {
            this.f22846d = f14;
            this.f22851i = true;
        }
    }

    /* renamed from: i */
    public final void m18963i(float f14) {
        if (this.f22845c != f14) {
            this.f22845c = f14;
            this.f22851i = true;
        }
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void reset() {
        this.f22845c = 1.0f;
        this.f22846d = 1.0f;
        AudioProcessor.C4166a c4166a = AudioProcessor.C4166a.f22826e;
        this.f22847e = c4166a;
        this.f22848f = c4166a;
        this.f22849g = c4166a;
        this.f22850h = c4166a;
        ByteBuffer byteBuffer = AudioProcessor.f22824a;
        this.f22853k = byteBuffer;
        this.f22854l = byteBuffer.asShortBuffer();
        this.f22855m = byteBuffer;
        this.f22844b = -1;
        this.f22851i = false;
        this.f22852j = null;
        this.f22856n = 0L;
        this.f22857o = 0L;
        this.f22858p = false;
    }
}
