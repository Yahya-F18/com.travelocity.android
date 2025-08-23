package p037b6;

import androidx.media3.common.util.C4197k0;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import p200e5.C24024u;
import p200e5.InterfaceC24014k;

/* compiled from: DefaultExtractorInput.java */
/* renamed from: b6.i */
/* loaded from: classes12.dex */
public final class C6075i implements InterfaceC6093r {

    /* renamed from: b */
    public final InterfaceC24014k f31815b;

    /* renamed from: c */
    public final long f31816c;

    /* renamed from: d */
    public long f31817d;

    /* renamed from: f */
    public int f31819f;

    /* renamed from: g */
    public int f31820g;

    /* renamed from: e */
    public byte[] f31818e = new byte[65536];

    /* renamed from: a */
    public final byte[] f31814a = new byte[4096];

    static {
        C24024u.m70747a("media3.extractor");
    }

    public C6075i(InterfaceC24014k interfaceC24014k, long j14, long j15) {
        this.f31815b = interfaceC24014k;
        this.f31817d = j14;
        this.f31816c = j15;
    }

    @Override // p037b6.InterfaceC6093r
    /* renamed from: b */
    public int mo26880b(int i14) throws IOException {
        C6075i c6075i;
        int iM26991s = m26991s(i14);
        if (iM26991s == 0) {
            byte[] bArr = this.f31814a;
            c6075i = this;
            iM26991s = c6075i.m26990r(bArr, 0, Math.min(i14, bArr.length), 0, true);
        } else {
            c6075i = this;
        }
        c6075i.m26987o(iM26991s);
        return iM26991s;
    }

    @Override // p037b6.InterfaceC6093r
    /* renamed from: e */
    public boolean mo26881e(byte[] bArr, int i14, int i15, boolean z14) throws IOException {
        int iM26989q = m26989q(bArr, i14, i15);
        while (iM26989q < i15 && iM26989q != -1) {
            iM26989q = m26990r(bArr, i14, i15, iM26989q, z14);
        }
        m26987o(iM26989q);
        return iM26989q != -1;
    }

    @Override // p037b6.InterfaceC6093r
    /* renamed from: f */
    public int mo26882f(byte[] bArr, int i14, int i15) throws IOException {
        C6075i c6075i;
        int iMin;
        m26988p(i15);
        int i16 = this.f31820g;
        int i17 = this.f31819f;
        int i18 = i16 - i17;
        if (i18 == 0) {
            c6075i = this;
            iMin = c6075i.m26990r(this.f31818e, i17, i15, 0, true);
            if (iMin == -1) {
                return -1;
            }
            c6075i.f31820g += iMin;
        } else {
            c6075i = this;
            iMin = Math.min(i15, i18);
        }
        System.arraycopy(c6075i.f31818e, c6075i.f31819f, bArr, i14, iMin);
        c6075i.f31819f += iMin;
        return iMin;
    }

    @Override // p037b6.InterfaceC6093r
    public long getLength() {
        return this.f31816c;
    }

    @Override // p037b6.InterfaceC6093r
    public long getPosition() {
        return this.f31817d;
    }

    @Override // p037b6.InterfaceC6093r
    /* renamed from: h */
    public void mo26883h(byte[] bArr, int i14, int i15) throws IOException {
        mo26884i(bArr, i14, i15, false);
    }

    @Override // p037b6.InterfaceC6093r
    /* renamed from: i */
    public boolean mo26884i(byte[] bArr, int i14, int i15, boolean z14) throws IOException {
        if (!mo26889n(i15, z14)) {
            return false;
        }
        System.arraycopy(this.f31818e, this.f31819f - i15, bArr, i14, i15);
        return true;
    }

    @Override // p037b6.InterfaceC6093r
    /* renamed from: j */
    public void mo26885j() {
        this.f31819f = 0;
    }

    @Override // p037b6.InterfaceC6093r
    /* renamed from: k */
    public long mo26886k() {
        return this.f31817d + this.f31819f;
    }

    @Override // p037b6.InterfaceC6093r
    /* renamed from: l */
    public void mo26887l(int i14) throws IOException {
        mo26889n(i14, false);
    }

    @Override // p037b6.InterfaceC6093r
    /* renamed from: m */
    public void mo26888m(int i14) throws IOException {
        m26992t(i14, false);
    }

    @Override // p037b6.InterfaceC6093r
    /* renamed from: n */
    public boolean mo26889n(int i14, boolean z14) throws IOException {
        m26988p(i14);
        int iM26990r = this.f31820g - this.f31819f;
        while (iM26990r < i14) {
            C6075i c6075i = this;
            int i15 = i14;
            boolean z15 = z14;
            iM26990r = c6075i.m26990r(this.f31818e, this.f31819f, i15, iM26990r, z15);
            if (iM26990r == -1) {
                return false;
            }
            c6075i.f31820g = c6075i.f31819f + iM26990r;
            this = c6075i;
            i14 = i15;
            z14 = z15;
        }
        this.f31819f += i14;
        return true;
    }

    /* renamed from: o */
    public final void m26987o(int i14) {
        if (i14 != -1) {
            this.f31817d += i14;
        }
    }

    /* renamed from: p */
    public final void m26988p(int i14) {
        int i15 = this.f31819f + i14;
        byte[] bArr = this.f31818e;
        if (i15 > bArr.length) {
            this.f31818e = Arrays.copyOf(this.f31818e, C4197k0.m19281p(bArr.length * 2, 65536 + i15, i15 + 524288));
        }
    }

    /* renamed from: q */
    public final int m26989q(byte[] bArr, int i14, int i15) {
        int i16 = this.f31820g;
        if (i16 == 0) {
            return 0;
        }
        int iMin = Math.min(i16, i15);
        System.arraycopy(this.f31818e, 0, bArr, i14, iMin);
        m26993u(iMin);
        return iMin;
    }

    /* renamed from: r */
    public final int m26990r(byte[] bArr, int i14, int i15, int i16, boolean z14) throws IOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int i17 = this.f31815b.read(bArr, i14 + i16, i15 - i16);
        if (i17 != -1) {
            return i16 + i17;
        }
        if (i16 == 0 && z14) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // p037b6.InterfaceC6093r, p200e5.InterfaceC24014k
    public int read(byte[] bArr, int i14, int i15) throws IOException {
        C6075i c6075i;
        int iM26989q = m26989q(bArr, i14, i15);
        if (iM26989q == 0) {
            c6075i = this;
            iM26989q = c6075i.m26990r(bArr, i14, i15, 0, true);
        } else {
            c6075i = this;
        }
        c6075i.m26987o(iM26989q);
        return iM26989q;
    }

    @Override // p037b6.InterfaceC6093r
    public void readFully(byte[] bArr, int i14, int i15) throws IOException {
        mo26881e(bArr, i14, i15, false);
    }

    /* renamed from: s */
    public final int m26991s(int i14) {
        int iMin = Math.min(this.f31820g, i14);
        m26993u(iMin);
        return iMin;
    }

    /* renamed from: t */
    public boolean m26992t(int i14, boolean z14) throws IOException {
        int iM26991s = m26991s(i14);
        while (iM26991s < i14 && iM26991s != -1) {
            iM26991s = m26990r(this.f31814a, -iM26991s, Math.min(i14, this.f31814a.length + iM26991s), iM26991s, z14);
        }
        m26987o(iM26991s);
        return iM26991s != -1;
    }

    /* renamed from: u */
    public final void m26993u(int i14) {
        int i15 = this.f31820g - i14;
        this.f31820g = i15;
        this.f31819f = 0;
        byte[] bArr = this.f31818e;
        byte[] bArr2 = i15 < bArr.length - 524288 ? new byte[65536 + i15] : bArr;
        System.arraycopy(bArr, i14, bArr2, 0, i15);
        this.f31818e = bArr2;
    }
}
