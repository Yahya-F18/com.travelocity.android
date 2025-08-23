package androidx.media3.exoplayer.audio;

import androidx.media3.common.audio.AbstractC4168b;
import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import com.expedia.bookings.data.SuggestionResultType;
import java.nio.ByteBuffer;

/* compiled from: SilenceSkippingAudioProcessor.java */
/* renamed from: androidx.media3.exoplayer.audio.m0 */
/* loaded from: classes.dex */
public final class C4286m0 extends AbstractC4168b {

    /* renamed from: i */
    public final float f23476i;

    /* renamed from: j */
    public final short f23477j;

    /* renamed from: k */
    public final int f23478k;

    /* renamed from: l */
    public final long f23479l;

    /* renamed from: m */
    public final long f23480m;

    /* renamed from: n */
    public AudioProcessor.C4166a f23481n;

    /* renamed from: o */
    public int f23482o;

    /* renamed from: p */
    public boolean f23483p;

    /* renamed from: q */
    public int f23484q;

    /* renamed from: r */
    public long f23485r;

    /* renamed from: s */
    public int f23486s;

    /* renamed from: t */
    public byte[] f23487t;

    /* renamed from: u */
    public int f23488u;

    /* renamed from: v */
    public int f23489v;

    /* renamed from: w */
    public byte[] f23490w;

    public C4286m0() {
        this(100000L, 0.2f, 2000000L, 10, (short) 1024);
    }

    /* renamed from: C */
    public static void m19824C(byte[] bArr, int i14, int i15) {
        if (i15 >= 32767) {
            bArr[i14] = -1;
            bArr[i14 + 1] = Byte.MAX_VALUE;
        } else if (i15 <= -32768) {
            bArr[i14] = 0;
            bArr[i14 + 1] = Byte.MIN_VALUE;
        } else {
            bArr[i14] = (byte) (i15 & SuggestionResultType.REGION);
            bArr[i14 + 1] = (byte) (i15 >> 8);
        }
    }

    /* renamed from: F */
    public static int m19825F(byte b14, byte b15) {
        return (b14 << 8) | (b15 & 255);
    }

    /* renamed from: A */
    public final void m19826A(int i14, int i15) {
        if (i14 == 0) {
            return;
        }
        C4176a.m19070a(this.f23489v >= i14);
        if (i15 == 2) {
            int i16 = this.f23488u;
            int i17 = this.f23489v;
            int i18 = i16 + i17;
            byte[] bArr = this.f23487t;
            if (i18 <= bArr.length) {
                System.arraycopy(bArr, (i16 + i17) - i14, this.f23490w, 0, i14);
            } else {
                int length = i17 - (bArr.length - i16);
                if (length >= i14) {
                    System.arraycopy(bArr, length - i14, this.f23490w, 0, i14);
                } else {
                    int i19 = i14 - length;
                    System.arraycopy(bArr, bArr.length - i19, this.f23490w, 0, i19);
                    System.arraycopy(this.f23487t, 0, this.f23490w, i19, length);
                }
            }
        } else {
            int i24 = this.f23488u;
            int i25 = i24 + i14;
            byte[] bArr2 = this.f23487t;
            if (i25 <= bArr2.length) {
                System.arraycopy(bArr2, i24, this.f23490w, 0, i14);
            } else {
                int length2 = bArr2.length - i24;
                System.arraycopy(bArr2, i24, this.f23490w, 0, length2);
                System.arraycopy(this.f23487t, 0, this.f23490w, length2, i14 - length2);
            }
        }
        C4176a.m19071b(i14 % this.f23482o == 0, "sizeToOutput is not aligned to frame size: " + i14);
        C4176a.m19076g(this.f23488u < this.f23487t.length);
        m19842y(this.f23490w, i14, i15);
    }

    /* renamed from: B */
    public final void m19827B(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        byteBuffer.limit(Math.min(iLimit, byteBuffer.position() + this.f23487t.length));
        int iM19836s = m19836s(byteBuffer);
        if (iM19836s == byteBuffer.position()) {
            this.f23484q = 1;
        } else {
            byteBuffer.limit(Math.min(iM19836s, byteBuffer.capacity()));
            m19841x(byteBuffer);
        }
        byteBuffer.limit(iLimit);
    }

    /* renamed from: D */
    public void m19828D(boolean z14) {
        this.f23483p = z14;
    }

    /* renamed from: E */
    public final void m19829E(ByteBuffer byteBuffer) {
        int length;
        int i14;
        C4176a.m19076g(this.f23488u < this.f23487t.length);
        int iLimit = byteBuffer.limit();
        int iM19837t = m19837t(byteBuffer);
        int iPosition = iM19837t - byteBuffer.position();
        int i15 = this.f23488u;
        int i16 = this.f23489v;
        int i17 = i15 + i16;
        byte[] bArr = this.f23487t;
        if (i17 < bArr.length) {
            length = bArr.length - (i16 + i15);
            i14 = i15 + i16;
        } else {
            int length2 = i16 - (bArr.length - i15);
            length = i15 - length2;
            i14 = length2;
        }
        boolean z14 = iM19837t < iLimit;
        int iMin = Math.min(iPosition, length);
        byteBuffer.limit(byteBuffer.position() + iMin);
        byteBuffer.get(this.f23487t, i14, iMin);
        int i18 = this.f23489v + iMin;
        this.f23489v = i18;
        C4176a.m19076g(i18 <= this.f23487t.length);
        boolean z15 = z14 && iPosition < length;
        m19843z(z15);
        if (z15) {
            this.f23484q = 0;
            this.f23486s = 0;
        }
        byteBuffer.limit(iLimit);
    }

    @Override // androidx.media3.common.audio.AbstractC4168b, androidx.media3.common.audio.AudioProcessor
    /* renamed from: a */
    public boolean mo18939a() {
        return this.f23481n.f22827a != -1 && this.f23483p;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    /* renamed from: c */
    public void mo18941c(ByteBuffer byteBuffer) {
        while (byteBuffer.hasRemaining() && !m18955g()) {
            int i14 = this.f23484q;
            if (i14 == 0) {
                m19827B(byteBuffer);
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException();
                }
                m19829E(byteBuffer);
            }
        }
    }

    @Override // androidx.media3.common.audio.AbstractC4168b
    /* renamed from: h */
    public AudioProcessor.C4166a mo18956h(AudioProcessor.C4166a c4166a) throws AudioProcessor.UnhandledAudioFormatException {
        if (c4166a.f22829c != 2) {
            throw new AudioProcessor.UnhandledAudioFormatException(c4166a);
        }
        this.f23481n = c4166a;
        this.f23482o = c4166a.f22828b * 2;
        return c4166a;
    }

    @Override // androidx.media3.common.audio.AbstractC4168b
    /* renamed from: i */
    public void mo18957i() {
        int iM19831n;
        if (mo18939a() && this.f23487t.length != (iM19831n = m19831n(m19835r(this.f23479l) / 2) * 2)) {
            this.f23487t = new byte[iM19831n];
            this.f23490w = new byte[iM19831n];
        }
        this.f23484q = 0;
        this.f23485r = 0L;
        this.f23486s = 0;
        this.f23488u = 0;
        this.f23489v = 0;
    }

    @Override // androidx.media3.common.audio.AbstractC4168b
    /* renamed from: j */
    public void mo18958j() {
        if (this.f23489v > 0) {
            m19843z(true);
            this.f23486s = 0;
        }
    }

    @Override // androidx.media3.common.audio.AbstractC4168b
    /* renamed from: k */
    public void mo18959k() {
        this.f23483p = false;
        this.f23481n = AudioProcessor.C4166a.f22826e;
        byte[] bArr = C4197k0.f23025f;
        this.f23487t = bArr;
        this.f23490w = bArr;
    }

    /* renamed from: m */
    public final int m19830m(float f14) {
        return m19831n((int) f14);
    }

    /* renamed from: n */
    public final int m19831n(int i14) {
        int i15 = this.f23482o;
        return (i14 / i15) * i15;
    }

    /* renamed from: o */
    public final int m19832o(int i14, int i15) {
        int i16 = this.f23478k;
        return i16 + ((((100 - i16) * (i14 * 1000)) / i15) / 1000);
    }

    /* renamed from: p */
    public final int m19833p(int i14, int i15) {
        return (((this.f23478k - 100) * ((i14 * 1000) / i15)) / 1000) + 100;
    }

    /* renamed from: q */
    public final int m19834q(int i14) {
        int iM19835r = ((m19835r(this.f23480m) - this.f23486s) * this.f23482o) - (this.f23487t.length / 2);
        C4176a.m19076g(iM19835r >= 0);
        return m19830m(Math.min((i14 * this.f23476i) + 0.5f, iM19835r));
    }

    /* renamed from: r */
    public final int m19835r(long j14) {
        return (int) ((j14 * this.f23481n.f22827a) / 1000000);
    }

    /* renamed from: s */
    public final int m19836s(ByteBuffer byteBuffer) {
        for (int iLimit = byteBuffer.limit() - 1; iLimit >= byteBuffer.position(); iLimit -= 2) {
            if (m19839v(byteBuffer.get(iLimit), byteBuffer.get(iLimit - 1))) {
                int i14 = this.f23482o;
                return ((iLimit / i14) * i14) + i14;
            }
        }
        return byteBuffer.position();
    }

    /* renamed from: t */
    public final int m19837t(ByteBuffer byteBuffer) {
        for (int iPosition = byteBuffer.position() + 1; iPosition < byteBuffer.limit(); iPosition += 2) {
            if (m19839v(byteBuffer.get(iPosition), byteBuffer.get(iPosition - 1))) {
                int i14 = this.f23482o;
                return i14 * (iPosition / i14);
            }
        }
        return byteBuffer.limit();
    }

    /* renamed from: u */
    public long m19838u() {
        return this.f23485r;
    }

    /* renamed from: v */
    public final boolean m19839v(byte b14, byte b15) {
        return Math.abs(m19825F(b14, b15)) > this.f23477j;
    }

    /* renamed from: w */
    public final void m19840w(byte[] bArr, int i14, int i15) {
        if (i15 == 3) {
            return;
        }
        for (int i16 = 0; i16 < i14; i16 += 2) {
            m19824C(bArr, i16, (m19825F(bArr[i16 + 1], bArr[i16]) * (i15 == 0 ? m19833p(i16, i14 - 1) : i15 == 2 ? m19832o(i16, i14 - 1) : this.f23478k)) / 100);
        }
    }

    /* renamed from: x */
    public final void m19841x(ByteBuffer byteBuffer) {
        m18960l(byteBuffer.remaining()).put(byteBuffer).flip();
    }

    /* renamed from: y */
    public final void m19842y(byte[] bArr, int i14, int i15) {
        C4176a.m19071b(i14 % this.f23482o == 0, "byteOutput size is not aligned to frame size " + i14);
        m19840w(bArr, i14, i15);
        m18960l(i14).put(bArr, 0, i14).flip();
    }

    /* renamed from: z */
    public final void m19843z(boolean z14) {
        int length;
        int iM19834q;
        int i14 = this.f23489v;
        byte[] bArr = this.f23487t;
        if (i14 == bArr.length || z14) {
            if (this.f23486s == 0) {
                if (z14) {
                    m19826A(i14, 3);
                    length = i14;
                } else {
                    C4176a.m19076g(i14 >= bArr.length / 2);
                    length = this.f23487t.length / 2;
                    m19826A(length, 0);
                }
                iM19834q = length;
            } else if (z14) {
                int length2 = i14 - (bArr.length / 2);
                int length3 = (bArr.length / 2) + length2;
                int iM19834q2 = m19834q(length2) + (this.f23487t.length / 2);
                m19826A(iM19834q2, 2);
                iM19834q = iM19834q2;
                length = length3;
            } else {
                length = i14 - (bArr.length / 2);
                iM19834q = m19834q(length);
                m19826A(iM19834q, 1);
            }
            C4176a.m19077h(length % this.f23482o == 0, "bytesConsumed is not aligned to frame size: %s" + length);
            C4176a.m19076g(i14 >= iM19834q);
            this.f23489v -= length;
            int i15 = this.f23488u + length;
            this.f23488u = i15;
            this.f23488u = i15 % this.f23487t.length;
            this.f23486s = this.f23486s + (iM19834q / this.f23482o);
            this.f23485r += (length - iM19834q) / r2;
        }
    }

    public C4286m0(long j14, float f14, long j15, int i14, short s14) {
        boolean z14 = false;
        this.f23486s = 0;
        this.f23488u = 0;
        this.f23489v = 0;
        if (f14 >= 0.0f && f14 <= 1.0f) {
            z14 = true;
        }
        C4176a.m19070a(z14);
        this.f23479l = j14;
        this.f23476i = f14;
        this.f23480m = j15;
        this.f23478k = i14;
        this.f23477j = s14;
        this.f23481n = AudioProcessor.C4166a.f22826e;
        byte[] bArr = C4197k0.f23025f;
        this.f23487t = bArr;
        this.f23490w = bArr;
    }
}
