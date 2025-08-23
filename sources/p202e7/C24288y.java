package p202e7;

import androidx.media3.common.util.C4185e0;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4212y;
import java.io.IOException;
import org.msgpack.core.MessagePack;
import p037b6.C6076i0;
import p037b6.InterfaceC6093r;

/* compiled from: PsDurationReader.java */
/* renamed from: e7.y */
/* loaded from: classes12.dex */
public final class C24288y {

    /* renamed from: c */
    public boolean f86147c;

    /* renamed from: d */
    public boolean f86148d;

    /* renamed from: e */
    public boolean f86149e;

    /* renamed from: a */
    public final C4185e0 f86145a = new C4185e0(0);

    /* renamed from: f */
    public long f86150f = -9223372036854775807L;

    /* renamed from: g */
    public long f86151g = -9223372036854775807L;

    /* renamed from: h */
    public long f86152h = -9223372036854775807L;

    /* renamed from: b */
    public final C4212y f86146b = new C4212y();

    /* renamed from: a */
    public static boolean m71693a(byte[] bArr) {
        return (bArr[0] & MessagePack.Code.BIN8) == 68 && (bArr[2] & 4) == 4 && (bArr[4] & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3;
    }

    /* renamed from: l */
    public static long m71694l(C4212y c4212y) {
        int iM19409f = c4212y.m19409f();
        if (c4212y.m19404a() < 9) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[9];
        c4212y.m19415l(bArr, 0, 9);
        c4212y.m19401U(iM19409f);
        if (m71693a(bArr)) {
            return m71695m(bArr);
        }
        return -9223372036854775807L;
    }

    /* renamed from: m */
    public static long m71695m(byte[] bArr) {
        byte b14 = bArr[0];
        long j14 = (((b14 & 56) >> 3) << 30) | ((b14 & 3) << 28) | ((bArr[1] & 255) << 20);
        byte b15 = bArr[2];
        return j14 | (((b15 & 248) >> 3) << 15) | ((b15 & 3) << 13) | ((bArr[3] & 255) << 5) | ((bArr[4] & 248) >> 3);
    }

    /* renamed from: b */
    public final int m71696b(InterfaceC6093r interfaceC6093r) {
        this.f86146b.m19398R(C4197k0.f23025f);
        this.f86147c = true;
        interfaceC6093r.mo26885j();
        return 0;
    }

    /* renamed from: c */
    public long m71697c() {
        return this.f86152h;
    }

    /* renamed from: d */
    public C4185e0 m71698d() {
        return this.f86145a;
    }

    /* renamed from: e */
    public boolean m71699e() {
        return this.f86147c;
    }

    /* renamed from: f */
    public final int m71700f(byte[] bArr, int i14) {
        return ((bArr[i14] & 255) << 24) | ((bArr[i14 + 1] & 255) << 16) | ((bArr[i14 + 2] & 255) << 8) | (bArr[i14 + 3] & 255);
    }

    /* renamed from: g */
    public int m71701g(InterfaceC6093r interfaceC6093r, C6076i0 c6076i0) throws IOException {
        if (!this.f86149e) {
            return m71704j(interfaceC6093r, c6076i0);
        }
        if (this.f86151g == -9223372036854775807L) {
            return m71696b(interfaceC6093r);
        }
        if (!this.f86148d) {
            return m71702h(interfaceC6093r, c6076i0);
        }
        long j14 = this.f86150f;
        if (j14 == -9223372036854775807L) {
            return m71696b(interfaceC6093r);
        }
        this.f86152h = this.f86145a.m19134c(this.f86151g) - this.f86145a.m19133b(j14);
        return m71696b(interfaceC6093r);
    }

    /* renamed from: h */
    public final int m71702h(InterfaceC6093r interfaceC6093r, C6076i0 c6076i0) throws IOException {
        int iMin = (int) Math.min(20000L, interfaceC6093r.getLength());
        long j14 = 0;
        if (interfaceC6093r.getPosition() != j14) {
            c6076i0.f31821a = j14;
            return 1;
        }
        this.f86146b.m19397Q(iMin);
        interfaceC6093r.mo26885j();
        interfaceC6093r.mo26883h(this.f86146b.m19408e(), 0, iMin);
        this.f86150f = m71703i(this.f86146b);
        this.f86148d = true;
        return 0;
    }

    /* renamed from: i */
    public final long m71703i(C4212y c4212y) {
        int iM19410g = c4212y.m19410g();
        for (int iM19409f = c4212y.m19409f(); iM19409f < iM19410g - 3; iM19409f++) {
            if (m71700f(c4212y.m19408e(), iM19409f) == 442) {
                c4212y.m19401U(iM19409f + 4);
                long jM71694l = m71694l(c4212y);
                if (jM71694l != -9223372036854775807L) {
                    return jM71694l;
                }
            }
        }
        return -9223372036854775807L;
    }

    /* renamed from: j */
    public final int m71704j(InterfaceC6093r interfaceC6093r, C6076i0 c6076i0) throws IOException {
        long length = interfaceC6093r.getLength();
        int iMin = (int) Math.min(20000L, length);
        long j14 = length - iMin;
        if (interfaceC6093r.getPosition() != j14) {
            c6076i0.f31821a = j14;
            return 1;
        }
        this.f86146b.m19397Q(iMin);
        interfaceC6093r.mo26885j();
        interfaceC6093r.mo26883h(this.f86146b.m19408e(), 0, iMin);
        this.f86151g = m71705k(this.f86146b);
        this.f86149e = true;
        return 0;
    }

    /* renamed from: k */
    public final long m71705k(C4212y c4212y) {
        int iM19409f = c4212y.m19409f();
        for (int iM19410g = c4212y.m19410g() - 4; iM19410g >= iM19409f; iM19410g--) {
            if (m71700f(c4212y.m19408e(), iM19410g) == 442) {
                c4212y.m19401U(iM19410g + 4);
                long jM71694l = m71694l(c4212y);
                if (jM71694l != -9223372036854775807L) {
                    return jM71694l;
                }
            }
        }
        return -9223372036854775807L;
    }
}
