package vp3;

import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;
import java.util.List;

/* compiled from: PolyUtil.java */
/* renamed from: vp3.a */
/* loaded from: classes10.dex */
public class C78203a {
    /* renamed from: a */
    public static List<LatLng> m245628a(String str) {
        int i14;
        int i15;
        int length = str.length();
        ArrayList arrayList = new ArrayList();
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        while (i16 < length) {
            int i19 = 1;
            int i24 = 0;
            int i25 = 1;
            while (true) {
                i14 = i16 + 1;
                int iCharAt = str.charAt(i16) - '@';
                i25 += iCharAt << i24;
                i24 += 5;
                if (iCharAt < 31) {
                    break;
                }
                i16 = i14;
            }
            int i26 = ((i25 & 1) != 0 ? ~(i25 >> 1) : i25 >> 1) + i17;
            int i27 = 0;
            while (true) {
                i15 = i14 + 1;
                int iCharAt2 = str.charAt(i14) - '@';
                i19 += iCharAt2 << i27;
                i27 += 5;
                if (iCharAt2 < 31) {
                    break;
                }
                i14 = i15;
            }
            i18 += (i19 & 1) != 0 ? ~(i19 >> 1) : i19 >> 1;
            arrayList.add(new LatLng(i26 * 1.0E-5d, i18 * 1.0E-5d));
            i17 = i26;
            i16 = i15;
        }
        return arrayList;
    }
}
