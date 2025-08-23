package androidx.media3.exoplayer.mediacodec;

import androidx.media3.exoplayer.mediacodec.MediaCodecUtil;
import java.util.List;

/* compiled from: MediaCodecSelector.java */
/* renamed from: androidx.media3.exoplayer.mediacodec.e */
/* loaded from: classes.dex */
public interface InterfaceC4395e {

    /* renamed from: a */
    public static final InterfaceC4395e f24322a = new InterfaceC4395e() { // from class: r5.j
        @Override // androidx.media3.exoplayer.mediacodec.InterfaceC4395e
        /* renamed from: a */
        public final List mo20814a(String str, boolean z14, boolean z15) {
            return MediaCodecUtil.m20736t(str, z14, z15);
        }
    };

    /* renamed from: a */
    List<C4394d> mo20814a(String str, boolean z14, boolean z15) throws MediaCodecUtil.DecoderQueryException;
}
