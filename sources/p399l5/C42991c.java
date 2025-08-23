package p399l5;

import android.media.MediaCodec;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;

/* compiled from: CryptoInfo.java */
/* renamed from: l5.c */
/* loaded from: classes.dex */
public final class C42991c {

    /* renamed from: a */
    public byte[] f171366a;

    /* renamed from: b */
    public byte[] f171367b;

    /* renamed from: c */
    public int f171368c;

    /* renamed from: d */
    public int[] f171369d;

    /* renamed from: e */
    public int[] f171370e;

    /* renamed from: f */
    public int f171371f;

    /* renamed from: g */
    public int f171372g;

    /* renamed from: h */
    public int f171373h;

    /* renamed from: i */
    public final MediaCodec.CryptoInfo f171374i;

    /* renamed from: j */
    public final b f171375j;

    /* compiled from: CryptoInfo.java */
    /* renamed from: l5.c$b */
    public static final class b {

        /* renamed from: a */
        public final MediaCodec.CryptoInfo f171376a;

        /* renamed from: b */
        public final MediaCodec.CryptoInfo.Pattern f171377b;

        /* renamed from: b */
        public final void m135593b(int i14, int i15) {
            this.f171377b.set(i14, i15);
            this.f171376a.setPattern(this.f171377b);
        }

        public b(MediaCodec.CryptoInfo cryptoInfo) {
            this.f171376a = cryptoInfo;
            this.f171377b = new MediaCodec.CryptoInfo.Pattern(0, 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C42991c() {
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.f171374i = cryptoInfo;
        this.f171375j = C4197k0.f23020a >= 24 ? new b(cryptoInfo) : null;
    }

    /* renamed from: a */
    public MediaCodec.CryptoInfo m135589a() {
        return this.f171374i;
    }

    /* renamed from: b */
    public void m135590b(int i14) {
        if (i14 == 0) {
            return;
        }
        if (this.f171369d == null) {
            int[] iArr = new int[1];
            this.f171369d = iArr;
            this.f171374i.numBytesOfClearData = iArr;
        }
        int[] iArr2 = this.f171369d;
        iArr2[0] = iArr2[0] + i14;
    }

    /* renamed from: c */
    public void m135591c(int i14, int[] iArr, int[] iArr2, byte[] bArr, byte[] bArr2, int i15, int i16, int i17) {
        this.f171371f = i14;
        this.f171369d = iArr;
        this.f171370e = iArr2;
        this.f171367b = bArr;
        this.f171366a = bArr2;
        this.f171368c = i15;
        this.f171372g = i16;
        this.f171373h = i17;
        MediaCodec.CryptoInfo cryptoInfo = this.f171374i;
        cryptoInfo.numSubSamples = i14;
        cryptoInfo.numBytesOfClearData = iArr;
        cryptoInfo.numBytesOfEncryptedData = iArr2;
        cryptoInfo.key = bArr;
        cryptoInfo.iv = bArr2;
        cryptoInfo.mode = i15;
        if (C4197k0.f23020a >= 24) {
            ((b) C4176a.m19074e(this.f171375j)).m135593b(i16, i17);
        }
    }
}
