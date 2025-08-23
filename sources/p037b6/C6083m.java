package p037b6;

import androidx.media3.common.util.C4212y;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;

/* compiled from: DolbyVisionConfig.java */
/* renamed from: b6.m */
/* loaded from: classes12.dex */
public final class C6083m {

    /* renamed from: a */
    public final int f31858a;

    /* renamed from: b */
    public final int f31859b;

    /* renamed from: c */
    public final String f31860c;

    public C6083m(int i14, int i15, String str) {
        this.f31858a = i14;
        this.f31859b = i15;
        this.f31860c = str;
    }

    /* renamed from: a */
    public static C6083m m27011a(C4212y c4212y) {
        String str;
        c4212y.m19402V(2);
        int iM19388H = c4212y.m19388H();
        int i14 = iM19388H >> 1;
        int iM19388H2 = ((c4212y.m19388H() >> 3) & 31) | ((iM19388H & 1) << 5);
        if (i14 == 4 || i14 == 5 || i14 == 7) {
            str = "dvhe";
        } else if (i14 == 8) {
            str = "hev1";
        } else {
            if (i14 != 9) {
                return null;
            }
            str = "avc3";
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append(str);
        sb4.append(".0");
        sb4.append(i14);
        sb4.append(iM19388H2 >= 10 ? TypeaheadConstants.DOT_VALUE : ".0");
        sb4.append(iM19388H2);
        return new C6083m(i14, iM19388H2, sb4.toString());
    }
}
