package androidx.media3.exoplayer.audio;

import androidx.media3.common.audio.AbstractC4168b;
import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.util.C4197k0;
import java.nio.ByteBuffer;

/* compiled from: ToFloatPcmAudioProcessor.java */
/* renamed from: androidx.media3.exoplayer.audio.n0 */
/* loaded from: classes.dex */
public final class C4288n0 extends AbstractC4168b {

    /* renamed from: i */
    public static final int f23493i = Float.floatToIntBits(Float.NaN);

    /* renamed from: m */
    public static void m19844m(int i14, ByteBuffer byteBuffer) {
        int iFloatToIntBits = Float.floatToIntBits((float) (i14 * 4.656612875245797E-10d));
        if (iFloatToIntBits == f23493i) {
            iFloatToIntBits = Float.floatToIntBits(0.0f);
        }
        byteBuffer.putInt(iFloatToIntBits);
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    /* renamed from: c */
    public void mo18941c(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferM18960l;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i14 = iLimit - iPosition;
        int i15 = this.f22837b.f22829c;
        if (i15 == 21) {
            byteBufferM18960l = m18960l((i14 / 3) * 4);
            while (iPosition < iLimit) {
                m19844m(((byteBuffer.get(iPosition) & 255) << 8) | ((byteBuffer.get(iPosition + 1) & 255) << 16) | ((byteBuffer.get(iPosition + 2) & 255) << 24), byteBufferM18960l);
                iPosition += 3;
            }
        } else if (i15 == 22) {
            byteBufferM18960l = m18960l(i14);
            while (iPosition < iLimit) {
                m19844m((byteBuffer.get(iPosition) & 255) | ((byteBuffer.get(iPosition + 1) & 255) << 8) | ((byteBuffer.get(iPosition + 2) & 255) << 16) | ((byteBuffer.get(iPosition + 3) & 255) << 24), byteBufferM18960l);
                iPosition += 4;
            }
        } else if (i15 == 1342177280) {
            byteBufferM18960l = m18960l((i14 / 3) * 4);
            while (iPosition < iLimit) {
                m19844m(((byteBuffer.get(iPosition + 2) & 255) << 8) | ((byteBuffer.get(iPosition + 1) & 255) << 16) | ((byteBuffer.get(iPosition) & 255) << 24), byteBufferM18960l);
                iPosition += 3;
            }
        } else {
            if (i15 != 1610612736) {
                throw new IllegalStateException();
            }
            byteBufferM18960l = m18960l(i14);
            while (iPosition < iLimit) {
                m19844m((byteBuffer.get(iPosition + 3) & 255) | ((byteBuffer.get(iPosition + 2) & 255) << 8) | ((byteBuffer.get(iPosition + 1) & 255) << 16) | ((byteBuffer.get(iPosition) & 255) << 24), byteBufferM18960l);
                iPosition += 4;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferM18960l.flip();
    }

    @Override // androidx.media3.common.audio.AbstractC4168b
    /* renamed from: h */
    public AudioProcessor.C4166a mo18956h(AudioProcessor.C4166a c4166a) throws AudioProcessor.UnhandledAudioFormatException {
        int i14 = c4166a.f22829c;
        if (C4197k0.m19199H0(i14)) {
            return i14 != 4 ? new AudioProcessor.C4166a(c4166a.f22827a, c4166a.f22828b, 4) : AudioProcessor.C4166a.f22826e;
        }
        throw new AudioProcessor.UnhandledAudioFormatException(c4166a);
    }
}
