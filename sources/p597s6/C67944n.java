package p597s6;

import androidx.media3.common.Metadata;
import androidx.media3.common.util.C4212y;
import androidx.media3.extractor.metadata.mp4.SmtaMetadataEntry;
import com.expedia.bookings.utils.Constants;

/* compiled from: SmtaAtomUtil.java */
/* renamed from: s6.n */
/* loaded from: classes12.dex */
public final class C67944n {
    /* renamed from: a */
    public static int m213358a(int i14, C4212y c4212y, int i15) {
        if (i14 == 12) {
            return 240;
        }
        if (i14 == 13) {
            return Constants.SWIPE_MIN_DISTANCE;
        }
        if (i14 == 21 && c4212y.m19404a() >= 8 && c4212y.m19409f() + 8 <= i15) {
            int iM19420q = c4212y.m19420q();
            int iM19420q2 = c4212y.m19420q();
            if (iM19420q >= 12 && iM19420q2 == 1936877170) {
                return c4212y.m19389I();
            }
        }
        return -2147483647;
    }

    /* renamed from: b */
    public static Metadata m213359b(C4212y c4212y, int i14) {
        c4212y.m19402V(12);
        while (c4212y.m19409f() < i14) {
            int iM19409f = c4212y.m19409f();
            int iM19420q = c4212y.m19420q();
            if (c4212y.m19420q() == 1935766900) {
                if (iM19420q < 16) {
                    return null;
                }
                c4212y.m19402V(4);
                int i15 = -1;
                int i16 = 0;
                for (int i17 = 0; i17 < 2; i17++) {
                    int iM19388H = c4212y.m19388H();
                    int iM19388H2 = c4212y.m19388H();
                    if (iM19388H == 0) {
                        i15 = iM19388H2;
                    } else if (iM19388H == 1) {
                        i16 = iM19388H2;
                    }
                }
                int iM213358a = m213358a(i15, c4212y, i14);
                if (iM213358a == -2147483647) {
                    return null;
                }
                return new Metadata(new SmtaMetadataEntry(iM213358a, i16));
            }
            c4212y.m19401U(iM19409f + iM19420q);
        }
        return null;
    }
}
