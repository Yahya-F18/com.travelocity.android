package androidx.media3.common.util;

/* compiled from: RepeatModeUtil.java */
/* renamed from: androidx.media3.common.util.z */
/* loaded from: classes.dex */
public final class C4213z {
    /* renamed from: a */
    public static int m19430a(int i14, int i15) {
        for (int i16 = 1; i16 <= 2; i16++) {
            int i17 = (i14 + i16) % 3;
            if (m19431b(i17, i15)) {
                return i17;
            }
        }
        return i14;
    }

    /* renamed from: b */
    public static boolean m19431b(int i14, int i15) {
        if (i14 != 0) {
            return i14 != 1 ? i14 == 2 && (i15 & 2) != 0 : (i15 & 1) != 0;
        }
        return true;
    }
}
