package androidx.media3.exoplayer.audio;

import androidx.media3.common.audio.AbstractC4168b;
import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.util.C4176a;
import java.nio.ByteBuffer;

/* compiled from: ChannelMappingAudioProcessor.java */
/* renamed from: androidx.media3.exoplayer.audio.y */
/* loaded from: classes.dex */
public final class C4300y extends AbstractC4168b {

    /* renamed from: i */
    public int[] f23567i;

    /* renamed from: j */
    public int[] f23568j;

    @Override // androidx.media3.common.audio.AudioProcessor
    /* renamed from: c */
    public void mo18941c(ByteBuffer byteBuffer) {
        int[] iArr = (int[]) C4176a.m19074e(this.f23568j);
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBufferM18960l = m18960l(((iLimit - iPosition) / this.f22837b.f22830d) * this.f22838c.f22830d);
        while (iPosition < iLimit) {
            for (int i14 : iArr) {
                byteBufferM18960l.putShort(byteBuffer.getShort((i14 * 2) + iPosition));
            }
            iPosition += this.f22837b.f22830d;
        }
        byteBuffer.position(iLimit);
        byteBufferM18960l.flip();
    }

    @Override // androidx.media3.common.audio.AbstractC4168b
    /* renamed from: h */
    public AudioProcessor.C4166a mo18956h(AudioProcessor.C4166a c4166a) throws AudioProcessor.UnhandledAudioFormatException {
        int[] iArr = this.f23567i;
        if (iArr == null) {
            return AudioProcessor.C4166a.f22826e;
        }
        if (c4166a.f22829c != 2) {
            throw new AudioProcessor.UnhandledAudioFormatException(c4166a);
        }
        boolean z14 = c4166a.f22828b != iArr.length;
        int i14 = 0;
        while (i14 < iArr.length) {
            int i15 = iArr[i14];
            if (i15 >= c4166a.f22828b) {
                throw new AudioProcessor.UnhandledAudioFormatException(c4166a);
            }
            z14 |= i15 != i14;
            i14++;
        }
        return z14 ? new AudioProcessor.C4166a(c4166a.f22827a, iArr.length, 2) : AudioProcessor.C4166a.f22826e;
    }

    @Override // androidx.media3.common.audio.AbstractC4168b
    /* renamed from: i */
    public void mo18957i() {
        this.f23568j = this.f23567i;
    }

    @Override // androidx.media3.common.audio.AbstractC4168b
    /* renamed from: k */
    public void mo18959k() {
        this.f23568j = null;
        this.f23567i = null;
    }

    /* renamed from: m */
    public void m19918m(int[] iArr) {
        this.f23567i = iArr;
    }
}
