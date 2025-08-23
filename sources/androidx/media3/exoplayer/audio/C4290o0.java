package androidx.media3.exoplayer.audio;

import androidx.media3.common.audio.AbstractC4168b;
import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.util.C4197k0;
import java.nio.ByteBuffer;

/* compiled from: TrimmingAudioProcessor.java */
/* renamed from: androidx.media3.exoplayer.audio.o0 */
/* loaded from: classes.dex */
public final class C4290o0 extends AbstractC4168b {

    /* renamed from: i */
    public int f23496i;

    /* renamed from: j */
    public int f23497j;

    /* renamed from: k */
    public boolean f23498k;

    /* renamed from: l */
    public int f23499l;

    /* renamed from: m */
    public byte[] f23500m = C4197k0.f23025f;

    /* renamed from: n */
    public int f23501n;

    /* renamed from: o */
    public long f23502o;

    @Override // androidx.media3.common.audio.AbstractC4168b, androidx.media3.common.audio.AudioProcessor
    /* renamed from: b */
    public boolean mo18940b() {
        return super.mo18940b() && this.f23501n == 0;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    /* renamed from: c */
    public void mo18941c(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i14 = iLimit - iPosition;
        if (i14 == 0) {
            return;
        }
        int iMin = Math.min(i14, this.f23499l);
        this.f23502o += iMin / this.f22837b.f22830d;
        this.f23499l -= iMin;
        byteBuffer.position(iPosition + iMin);
        if (this.f23499l > 0) {
            return;
        }
        int i15 = i14 - iMin;
        int length = (this.f23501n + i15) - this.f23500m.length;
        ByteBuffer byteBufferM18960l = m18960l(length);
        int iM19281p = C4197k0.m19281p(length, 0, this.f23501n);
        byteBufferM18960l.put(this.f23500m, 0, iM19281p);
        int iM19281p2 = C4197k0.m19281p(length - iM19281p, 0, i15);
        byteBuffer.limit(byteBuffer.position() + iM19281p2);
        byteBufferM18960l.put(byteBuffer);
        byteBuffer.limit(iLimit);
        int i16 = i15 - iM19281p2;
        int i17 = this.f23501n - iM19281p;
        this.f23501n = i17;
        byte[] bArr = this.f23500m;
        System.arraycopy(bArr, iM19281p, bArr, 0, i17);
        byteBuffer.get(this.f23500m, this.f23501n, i16);
        this.f23501n += i16;
        byteBufferM18960l.flip();
    }

    @Override // androidx.media3.common.audio.AbstractC4168b, androidx.media3.common.audio.AudioProcessor
    /* renamed from: e */
    public ByteBuffer mo18943e() {
        int i14;
        if (super.mo18940b() && (i14 = this.f23501n) > 0) {
            m18960l(i14).put(this.f23500m, 0, this.f23501n).flip();
            this.f23501n = 0;
        }
        return super.mo18943e();
    }

    @Override // androidx.media3.common.audio.AbstractC4168b
    /* renamed from: h */
    public AudioProcessor.C4166a mo18956h(AudioProcessor.C4166a c4166a) throws AudioProcessor.UnhandledAudioFormatException {
        if (c4166a.f22829c != 2) {
            throw new AudioProcessor.UnhandledAudioFormatException(c4166a);
        }
        this.f23498k = true;
        return (this.f23496i == 0 && this.f23497j == 0) ? AudioProcessor.C4166a.f22826e : c4166a;
    }

    @Override // androidx.media3.common.audio.AbstractC4168b
    /* renamed from: i */
    public void mo18957i() {
        if (this.f23498k) {
            this.f23498k = false;
            int i14 = this.f23497j;
            int i15 = this.f22837b.f22830d;
            this.f23500m = new byte[i14 * i15];
            this.f23499l = this.f23496i * i15;
        }
        this.f23501n = 0;
    }

    @Override // androidx.media3.common.audio.AbstractC4168b
    /* renamed from: j */
    public void mo18958j() {
        if (this.f23498k) {
            if (this.f23501n > 0) {
                this.f23502o += r0 / this.f22837b.f22830d;
            }
            this.f23501n = 0;
        }
    }

    @Override // androidx.media3.common.audio.AbstractC4168b
    /* renamed from: k */
    public void mo18959k() {
        this.f23500m = C4197k0.f23025f;
    }

    /* renamed from: m */
    public long m19845m() {
        return this.f23502o;
    }

    /* renamed from: n */
    public void m19846n() {
        this.f23502o = 0L;
    }

    /* renamed from: o */
    public void m19847o(int i14, int i15) {
        this.f23496i = i14;
        this.f23497j = i15;
    }
}
