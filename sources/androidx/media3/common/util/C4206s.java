package androidx.media3.common.util;

import android.media.MediaFormat;
import java.nio.ByteBuffer;
import java.util.List;
import p200e5.C24013j;

/* compiled from: MediaFormatUtil.java */
/* renamed from: androidx.media3.common.util.s */
/* loaded from: classes.dex */
public final class C4206s {
    /* renamed from: a */
    public static void m19354a(MediaFormat mediaFormat, String str, byte[] bArr) {
        if (bArr != null) {
            mediaFormat.setByteBuffer(str, ByteBuffer.wrap(bArr));
        }
    }

    /* renamed from: b */
    public static void m19355b(MediaFormat mediaFormat, C24013j c24013j) {
        if (c24013j != null) {
            m19357d(mediaFormat, "color-transfer", c24013j.f84517c);
            m19357d(mediaFormat, "color-standard", c24013j.f84515a);
            m19357d(mediaFormat, "color-range", c24013j.f84516b);
            m19354a(mediaFormat, "hdr-static-info", c24013j.f84518d);
        }
    }

    /* renamed from: c */
    public static void m19356c(MediaFormat mediaFormat, String str, float f14) {
        if (f14 != -1.0f) {
            mediaFormat.setFloat(str, f14);
        }
    }

    /* renamed from: d */
    public static void m19357d(MediaFormat mediaFormat, String str, int i14) {
        if (i14 != -1) {
            mediaFormat.setInteger(str, i14);
        }
    }

    /* renamed from: e */
    public static void m19358e(MediaFormat mediaFormat, List<byte[]> list) {
        for (int i14 = 0; i14 < list.size(); i14++) {
            mediaFormat.setByteBuffer("csd-" + i14, ByteBuffer.wrap(list.get(i14)));
        }
    }
}
