package androidx.media3.exoplayer.video;

import android.view.Surface;
import androidx.media3.exoplayer.mediacodec.C4394d;
import androidx.media3.exoplayer.mediacodec.MediaCodecDecoderException;

/* loaded from: classes.dex */
public class MediaCodecVideoDecoderException extends MediaCodecDecoderException {

    /* renamed from: f */
    public final int f24841f;

    /* renamed from: g */
    public final boolean f24842g;

    public MediaCodecVideoDecoderException(Throwable th4, C4394d c4394d, Surface surface) {
        super(th4, c4394d);
        this.f24841f = System.identityHashCode(surface);
        this.f24842g = surface == null || surface.isValid();
    }
}
