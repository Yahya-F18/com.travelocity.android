package p564r5;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import androidx.collection.C1749e;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import java.util.ArrayDeque;

/* compiled from: AsynchronousMediaCodecCallback.java */
/* renamed from: r5.f */
/* loaded from: classes.dex */
public final class C63669f extends MediaCodec.Callback {

    /* renamed from: b */
    public final HandlerThread f254044b;

    /* renamed from: c */
    public Handler f254045c;

    /* renamed from: h */
    public MediaFormat f254050h;

    /* renamed from: i */
    public MediaFormat f254051i;

    /* renamed from: j */
    public MediaCodec.CodecException f254052j;

    /* renamed from: k */
    public MediaCodec.CryptoException f254053k;

    /* renamed from: l */
    public long f254054l;

    /* renamed from: m */
    public boolean f254055m;

    /* renamed from: n */
    public IllegalStateException f254056n;

    /* renamed from: a */
    public final Object f254043a = new Object();

    /* renamed from: d */
    public final C1749e f254046d = new C1749e();

    /* renamed from: e */
    public final C1749e f254047e = new C1749e();

    /* renamed from: f */
    public final ArrayDeque<MediaCodec.BufferInfo> f254048f = new ArrayDeque<>();

    /* renamed from: g */
    public final ArrayDeque<MediaFormat> f254049g = new ArrayDeque<>();

    public C63669f(HandlerThread handlerThread) {
        this.f254044b = handlerThread;
    }

    /* renamed from: b */
    public final void m198233b(MediaFormat mediaFormat) {
        this.f254047e.m6033a(-2);
        this.f254049g.add(mediaFormat);
    }

    /* renamed from: c */
    public int m198234c() {
        synchronized (this.f254043a) {
            try {
                m198241j();
                int iM6037e = -1;
                if (m198240i()) {
                    return -1;
                }
                if (!this.f254046d.m6036d()) {
                    iM6037e = this.f254046d.m6037e();
                }
                return iM6037e;
            } finally {
            }
        }
    }

    /* renamed from: d */
    public int m198235d(MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f254043a) {
            try {
                m198241j();
                if (m198240i()) {
                    return -1;
                }
                if (this.f254047e.m6036d()) {
                    return -1;
                }
                int iM6037e = this.f254047e.m6037e();
                if (iM6037e >= 0) {
                    C4176a.m19078i(this.f254050h);
                    MediaCodec.BufferInfo bufferInfoRemove = this.f254048f.remove();
                    bufferInfo.set(bufferInfoRemove.offset, bufferInfoRemove.size, bufferInfoRemove.presentationTimeUs, bufferInfoRemove.flags);
                } else if (iM6037e == -2) {
                    this.f254050h = this.f254049g.remove();
                }
                return iM6037e;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: e */
    public void m198236e() {
        synchronized (this.f254043a) {
            this.f254054l++;
            ((Handler) C4197k0.m19260i(this.f254045c)).post(new Runnable() { // from class: r5.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.f254042d.m198245n();
                }
            });
        }
    }

    /* renamed from: f */
    public final void m198237f() {
        if (!this.f254049g.isEmpty()) {
            this.f254051i = this.f254049g.getLast();
        }
        this.f254046d.m6034b();
        this.f254047e.m6034b();
        this.f254048f.clear();
        this.f254049g.clear();
    }

    /* renamed from: g */
    public MediaFormat m198238g() {
        MediaFormat mediaFormat;
        synchronized (this.f254043a) {
            try {
                mediaFormat = this.f254050h;
                if (mediaFormat == null) {
                    throw new IllegalStateException();
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return mediaFormat;
    }

    /* renamed from: h */
    public void m198239h(MediaCodec mediaCodec) {
        C4176a.m19076g(this.f254045c == null);
        this.f254044b.start();
        Handler handler = new Handler(this.f254044b.getLooper());
        mediaCodec.setCallback(this, handler);
        this.f254045c = handler;
    }

    /* renamed from: i */
    public final boolean m198240i() {
        return this.f254054l > 0 || this.f254055m;
    }

    /* renamed from: j */
    public final void m198241j() {
        m198242k();
        m198244m();
        m198243l();
    }

    /* renamed from: k */
    public final void m198242k() {
        IllegalStateException illegalStateException = this.f254056n;
        if (illegalStateException == null) {
            return;
        }
        this.f254056n = null;
        throw illegalStateException;
    }

    /* renamed from: l */
    public final void m198243l() {
        MediaCodec.CryptoException cryptoException = this.f254053k;
        if (cryptoException == null) {
            return;
        }
        this.f254053k = null;
        throw cryptoException;
    }

    /* renamed from: m */
    public final void m198244m() {
        MediaCodec.CodecException codecException = this.f254052j;
        if (codecException == null) {
            return;
        }
        this.f254052j = null;
        throw codecException;
    }

    /* renamed from: n */
    public final void m198245n() {
        synchronized (this.f254043a) {
            try {
                if (this.f254055m) {
                    return;
                }
                long j14 = this.f254054l - 1;
                this.f254054l = j14;
                if (j14 > 0) {
                    return;
                }
                if (j14 < 0) {
                    m198246o(new IllegalStateException());
                } else {
                    m198237f();
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: o */
    public final void m198246o(IllegalStateException illegalStateException) {
        synchronized (this.f254043a) {
            this.f254056n = illegalStateException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onCryptoError(MediaCodec mediaCodec, MediaCodec.CryptoException cryptoException) {
        synchronized (this.f254043a) {
            this.f254053k = cryptoException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        synchronized (this.f254043a) {
            this.f254052j = codecException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onInputBufferAvailable(MediaCodec mediaCodec, int i14) {
        synchronized (this.f254043a) {
            this.f254046d.m6033a(i14);
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputBufferAvailable(MediaCodec mediaCodec, int i14, MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f254043a) {
            try {
                MediaFormat mediaFormat = this.f254051i;
                if (mediaFormat != null) {
                    m198233b(mediaFormat);
                    this.f254051i = null;
                }
                this.f254047e.m6033a(i14);
                this.f254048f.add(bufferInfo);
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        synchronized (this.f254043a) {
            m198233b(mediaFormat);
            this.f254051i = null;
        }
    }

    /* renamed from: p */
    public void m198247p() {
        synchronized (this.f254043a) {
            this.f254055m = true;
            this.f254044b.quit();
            m198237f();
        }
    }
}
