package p372k6;

import androidx.media3.common.Metadata;
import androidx.media3.common.util.C4211x;
import androidx.media3.extractor.metadata.dvbsi.AppInfoTable;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import mm3.C52597e;
import p337j6.AbstractC36164c;
import p337j6.C36163b;

/* compiled from: AppInfoTableDecoder.java */
/* renamed from: k6.a */
/* loaded from: classes12.dex */
public final class C38739a extends AbstractC36164c {
    /* renamed from: c */
    public static Metadata m115846c(C4211x c4211x) {
        c4211x.m19379r(12);
        int iM19365d = (c4211x.m19365d() + c4211x.m19369h(12)) - 4;
        c4211x.m19379r(44);
        c4211x.m19380s(c4211x.m19369h(12));
        c4211x.m19379r(16);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String strM19373l = null;
            if (c4211x.m19365d() >= iM19365d) {
                break;
            }
            c4211x.m19379r(48);
            int iM19369h = c4211x.m19369h(8);
            c4211x.m19379r(4);
            int iM19365d2 = c4211x.m19365d() + c4211x.m19369h(12);
            String strM19373l2 = null;
            while (c4211x.m19365d() < iM19365d2) {
                int iM19369h2 = c4211x.m19369h(8);
                int iM19369h3 = c4211x.m19369h(8);
                int iM19365d3 = c4211x.m19365d() + iM19369h3;
                if (iM19369h2 == 2) {
                    int iM19369h4 = c4211x.m19369h(16);
                    c4211x.m19379r(8);
                    if (iM19369h4 == 3) {
                        while (c4211x.m19365d() < iM19365d3) {
                            strM19373l = c4211x.m19373l(c4211x.m19369h(8), C52597e.f210588a);
                            int iM19369h5 = c4211x.m19369h(8);
                            for (int i14 = 0; i14 < iM19369h5; i14++) {
                                c4211x.m19380s(c4211x.m19369h(8));
                            }
                        }
                    }
                } else if (iM19369h2 == 21) {
                    strM19373l2 = c4211x.m19373l(iM19369h3, C52597e.f210588a);
                }
                c4211x.m19377p(iM19365d3 * 8);
            }
            c4211x.m19377p(iM19365d2 * 8);
            if (strM19373l != null && strM19373l2 != null) {
                arrayList.add(new AppInfoTable(iM19369h, strM19373l + strM19373l2));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    @Override // p337j6.AbstractC36164c
    /* renamed from: b */
    public Metadata mo108225b(C36163b c36163b, ByteBuffer byteBuffer) {
        if (byteBuffer.get() == 116) {
            return m115846c(new C4211x(byteBuffer.array(), byteBuffer.limit()));
        }
        return null;
    }
}
