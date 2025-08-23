package p564r5;

import android.media.MediaCodec;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4188g;
import androidx.media3.common.util.C4197k0;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.C76896e1;
import p399l5.C42991c;

/* compiled from: AsynchronousMediaCodecBufferEnqueuer.java */
/* renamed from: r5.d */
/* loaded from: classes.dex */
public class C63667d implements InterfaceC63671h {

    /* renamed from: g */
    public static final ArrayDeque<b> f254027g = new ArrayDeque<>();

    /* renamed from: h */
    public static final Object f254028h = new Object();

    /* renamed from: a */
    public final MediaCodec f254029a;

    /* renamed from: b */
    public final HandlerThread f254030b;

    /* renamed from: c */
    public Handler f254031c;

    /* renamed from: d */
    public final AtomicReference<RuntimeException> f254032d;

    /* renamed from: e */
    public final C4188g f254033e;

    /* renamed from: f */
    public boolean f254034f;

    /* compiled from: AsynchronousMediaCodecBufferEnqueuer.java */
    /* renamed from: r5.d$a */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) throws MediaCodec.CryptoException {
            C63667d.this.m198226j(message);
        }
    }

    /* compiled from: AsynchronousMediaCodecBufferEnqueuer.java */
    /* renamed from: r5.d$b */
    public static class b {

        /* renamed from: a */
        public int f254036a;

        /* renamed from: b */
        public int f254037b;

        /* renamed from: c */
        public int f254038c;

        /* renamed from: d */
        public final MediaCodec.CryptoInfo f254039d = new MediaCodec.CryptoInfo();

        /* renamed from: e */
        public long f254040e;

        /* renamed from: f */
        public int f254041f;

        /* renamed from: a */
        public void m198231a(int i14, int i15, int i16, long j14, int i17) {
            this.f254036a = i14;
            this.f254037b = i15;
            this.f254038c = i16;
            this.f254040e = j14;
            this.f254041f = i17;
        }
    }

    public C63667d(MediaCodec mediaCodec, HandlerThread handlerThread) {
        this(mediaCodec, handlerThread, new C4188g());
    }

    /* renamed from: g */
    public static void m198216g(C42991c c42991c, MediaCodec.CryptoInfo cryptoInfo) {
        cryptoInfo.numSubSamples = c42991c.f171371f;
        cryptoInfo.numBytesOfClearData = m198218i(c42991c.f171369d, cryptoInfo.numBytesOfClearData);
        cryptoInfo.numBytesOfEncryptedData = m198218i(c42991c.f171370e, cryptoInfo.numBytesOfEncryptedData);
        cryptoInfo.key = (byte[]) C4176a.m19074e(m198217h(c42991c.f171367b, cryptoInfo.key));
        cryptoInfo.iv = (byte[]) C4176a.m19074e(m198217h(c42991c.f171366a, cryptoInfo.iv));
        cryptoInfo.mode = c42991c.f171368c;
        if (C4197k0.f23020a >= 24) {
            cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(c42991c.f171372g, c42991c.f171373h));
        }
    }

    /* renamed from: h */
    public static byte[] m198217h(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            return bArr2;
        }
        if (bArr2 == null || bArr2.length < bArr.length) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    /* renamed from: i */
    public static int[] m198218i(int[] iArr, int[] iArr2) {
        if (iArr == null) {
            return iArr2;
        }
        if (iArr2 == null || iArr2.length < iArr.length) {
            return Arrays.copyOf(iArr, iArr.length);
        }
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return iArr2;
    }

    /* renamed from: o */
    public static b m198219o() {
        ArrayDeque<b> arrayDeque = f254027g;
        synchronized (arrayDeque) {
            try {
                if (arrayDeque.isEmpty()) {
                    return new b();
                }
                return arrayDeque.removeFirst();
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: p */
    public static void m198220p(b bVar) {
        ArrayDeque<b> arrayDeque = f254027g;
        synchronized (arrayDeque) {
            arrayDeque.add(bVar);
        }
    }

    @Override // p564r5.InterfaceC63671h
    /* renamed from: a */
    public void mo198221a(Bundle bundle) {
        mo198224d();
        ((Handler) C4197k0.m19260i(this.f254031c)).obtainMessage(3, bundle).sendToTarget();
    }

    @Override // p564r5.InterfaceC63671h
    /* renamed from: b */
    public void mo198222b(int i14, int i15, int i16, long j14, int i17) {
        mo198224d();
        b bVarM198219o = m198219o();
        bVarM198219o.m198231a(i14, i15, i16, j14, i17);
        ((Handler) C4197k0.m19260i(this.f254031c)).obtainMessage(0, bVarM198219o).sendToTarget();
    }

    @Override // p564r5.InterfaceC63671h
    /* renamed from: c */
    public void mo198223c(int i14, int i15, C42991c c42991c, long j14, int i16) {
        mo198224d();
        b bVarM198219o = m198219o();
        bVarM198219o.m198231a(i14, i15, 0, j14, i16);
        m198216g(c42991c, bVarM198219o.f254039d);
        ((Handler) C4197k0.m19260i(this.f254031c)).obtainMessage(1, bVarM198219o).sendToTarget();
    }

    @Override // p564r5.InterfaceC63671h
    /* renamed from: d */
    public void mo198224d() {
        RuntimeException andSet = this.f254032d.getAndSet(null);
        if (andSet != null) {
            throw andSet;
        }
    }

    /* renamed from: f */
    public final void m198225f() throws InterruptedException {
        this.f254033e.m19150c();
        ((Handler) C4176a.m19074e(this.f254031c)).obtainMessage(2).sendToTarget();
        this.f254033e.m19148a();
    }

    @Override // p564r5.InterfaceC63671h
    public void flush() {
        if (this.f254034f) {
            try {
                m198230n();
            } catch (InterruptedException e14) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e14);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m198226j(android.os.Message r9) throws android.media.MediaCodec.CryptoException {
        /*
            r8 = this;
            int r2 = r9.what
            if (r2 == 0) goto L42
            r3 = 1
            if (r2 == r3) goto L2d
            r3 = 2
            r4 = 0
            if (r2 == r3) goto L27
            r3 = 3
            if (r2 == r3) goto L1f
            java.util.concurrent.atomic.AtomicReference<java.lang.RuntimeException> r0 = r8.f254032d
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            int r1 = r9.what
            java.lang.String r1 = java.lang.String.valueOf(r1)
            r2.<init>(r1)
            kotlin.C76896e1.m240924a(r0, r4, r2)
            goto L56
        L1f:
            java.lang.Object r1 = r9.obj
            android.os.Bundle r1 = (android.os.Bundle) r1
            r8.m198229m(r1)
            goto L56
        L27:
            androidx.media3.common.util.g r0 = r8.f254033e
            r0.m19152e()
            goto L56
        L2d:
            java.lang.Object r1 = r9.obj
            r7 = r1
            r5.d$b r7 = (p564r5.C63667d.b) r7
            int r1 = r7.f254036a
            int r2 = r7.f254037b
            android.media.MediaCodec$CryptoInfo r3 = r7.f254039d
            long r4 = r7.f254040e
            int r6 = r7.f254041f
            r0 = r8
            r0.m198228l(r1, r2, r3, r4, r6)
        L40:
            r4 = r7
            goto L56
        L42:
            java.lang.Object r0 = r9.obj
            r7 = r0
            r5.d$b r7 = (p564r5.C63667d.b) r7
            int r1 = r7.f254036a
            int r2 = r7.f254037b
            int r3 = r7.f254038c
            long r4 = r7.f254040e
            int r6 = r7.f254041f
            r0 = r8
            r0.m198227k(r1, r2, r3, r4, r6)
            goto L40
        L56:
            if (r4 == 0) goto L5b
            m198220p(r4)
        L5b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p564r5.C63667d.m198226j(android.os.Message):void");
    }

    /* renamed from: k */
    public final void m198227k(int i14, int i15, int i16, long j14, int i17) throws MediaCodec.CryptoException {
        try {
            this.f254029a.queueInputBuffer(i14, i15, i16, j14, i17);
        } catch (RuntimeException e14) {
            C76896e1.m240924a(this.f254032d, null, e14);
        }
    }

    /* renamed from: l */
    public final void m198228l(int i14, int i15, MediaCodec.CryptoInfo cryptoInfo, long j14, int i16) {
        try {
            synchronized (f254028h) {
                this.f254029a.queueSecureInputBuffer(i14, i15, cryptoInfo, j14, i16);
            }
        } catch (RuntimeException e14) {
            C76896e1.m240924a(this.f254032d, null, e14);
        }
    }

    /* renamed from: m */
    public final void m198229m(Bundle bundle) {
        try {
            this.f254029a.setParameters(bundle);
        } catch (RuntimeException e14) {
            C76896e1.m240924a(this.f254032d, null, e14);
        }
    }

    /* renamed from: n */
    public final void m198230n() throws InterruptedException {
        ((Handler) C4176a.m19074e(this.f254031c)).removeCallbacksAndMessages(null);
        m198225f();
    }

    @Override // p564r5.InterfaceC63671h
    public void shutdown() {
        if (this.f254034f) {
            flush();
            this.f254030b.quit();
        }
        this.f254034f = false;
    }

    @Override // p564r5.InterfaceC63671h
    public void start() {
        if (this.f254034f) {
            return;
        }
        this.f254030b.start();
        this.f254031c = new a(this.f254030b.getLooper());
        this.f254034f = true;
    }

    public C63667d(MediaCodec mediaCodec, HandlerThread handlerThread, C4188g c4188g) {
        this.f254029a = mediaCodec;
        this.f254030b = handlerThread;
        this.f254033e = c4188g;
        this.f254032d = new AtomicReference<>();
    }
}
