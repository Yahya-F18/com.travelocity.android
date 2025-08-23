package androidx.media3.exoplayer.mediacodec;

import android.media.MediaCodec;
import androidx.media3.common.util.C4197k0;
import androidx.media3.decoder.DecoderException;

/* loaded from: classes.dex */
public class MediaCodecDecoderException extends DecoderException {

    /* renamed from: d */
    public final C4394d f24208d;

    /* renamed from: e */
    public final String f24209e;

    public MediaCodecDecoderException(Throwable th4, C4394d c4394d) {
        StringBuilder sb4 = new StringBuilder();
        sb4.append("Decoder failed: ");
        sb4.append(c4394d == null ? null : c4394d.f24311a);
        super(sb4.toString(), th4);
        this.f24208d = c4394d;
        this.f24209e = C4197k0.f23020a >= 21 ? m20628a(th4) : null;
    }

    /* renamed from: a */
    public static String m20628a(Throwable th4) {
        if (th4 instanceof MediaCodec.CodecException) {
            return ((MediaCodec.CodecException) th4).getDiagnosticInfo();
        }
        return null;
    }
}
