package androidx.media3.common.audio;

import androidx.media3.common.audio.AudioProcessor;

/* compiled from: ToInt16PcmAudioProcessor.java */
/* renamed from: androidx.media3.common.audio.d */
/* loaded from: classes.dex */
public final class C4170d extends AbstractC4168b {
    /* JADX WARN: Removed duplicated region for block: B:15:0x0034  */
    @Override // androidx.media3.common.audio.AudioProcessor
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo18941c(java.nio.ByteBuffer r12) {
        /*
            Method dump skipped, instructions count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.common.audio.C4170d.mo18941c(java.nio.ByteBuffer):void");
    }

    @Override // androidx.media3.common.audio.AbstractC4168b
    /* renamed from: h */
    public AudioProcessor.C4166a mo18956h(AudioProcessor.C4166a c4166a) throws AudioProcessor.UnhandledAudioFormatException {
        int i14 = c4166a.f22829c;
        if (i14 == 3 || i14 == 2 || i14 == 268435456 || i14 == 21 || i14 == 1342177280 || i14 == 22 || i14 == 1610612736 || i14 == 4) {
            return i14 != 2 ? new AudioProcessor.C4166a(c4166a.f22827a, c4166a.f22828b, 2) : AudioProcessor.C4166a.f22826e;
        }
        throw new AudioProcessor.UnhandledAudioFormatException(c4166a);
    }
}
