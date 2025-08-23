package androidx.media3.common.util;

import android.net.Uri;
import android.text.TextUtils;
import io.ably.lib.util.AgentHeaderCreator;

/* compiled from: UriUtil.java */
/* renamed from: androidx.media3.common.util.g0 */
/* loaded from: classes.dex */
public final class C4189g0 {
    /* renamed from: a */
    public static int[] m19153a(String str) {
        int iIndexOf;
        int[] iArr = new int[4];
        if (TextUtils.isEmpty(str)) {
            iArr[0] = -1;
            return iArr;
        }
        int length = str.length();
        int iIndexOf2 = str.indexOf(35);
        if (iIndexOf2 != -1) {
            length = iIndexOf2;
        }
        int iIndexOf3 = str.indexOf(63);
        if (iIndexOf3 == -1 || iIndexOf3 > length) {
            iIndexOf3 = length;
        }
        int iIndexOf4 = str.indexOf(47);
        if (iIndexOf4 == -1 || iIndexOf4 > iIndexOf3) {
            iIndexOf4 = iIndexOf3;
        }
        int iIndexOf5 = str.indexOf(58);
        if (iIndexOf5 > iIndexOf4) {
            iIndexOf5 = -1;
        }
        int i14 = iIndexOf5 + 2;
        if (i14 < iIndexOf3 && str.charAt(iIndexOf5 + 1) == '/' && str.charAt(i14) == '/') {
            iIndexOf = str.indexOf(47, iIndexOf5 + 3);
            if (iIndexOf == -1 || iIndexOf > iIndexOf3) {
                iIndexOf = iIndexOf3;
            }
        } else {
            iIndexOf = iIndexOf5 + 1;
        }
        iArr[0] = iIndexOf5;
        iArr[1] = iIndexOf;
        iArr[2] = iIndexOf3;
        iArr[3] = length;
        return iArr;
    }

    /* renamed from: b */
    public static String m19154b(StringBuilder sb4, int i14, int i15) {
        int i16;
        int iLastIndexOf;
        if (i14 >= i15) {
            return sb4.toString();
        }
        if (sb4.charAt(i14) == '/') {
            i14++;
        }
        int i17 = i14;
        int i18 = i17;
        while (i17 <= i15) {
            if (i17 == i15) {
                i16 = i17;
            } else if (sb4.charAt(i17) == '/') {
                i16 = i17 + 1;
            } else {
                i17++;
            }
            int i19 = i18 + 1;
            if (i17 == i19 && sb4.charAt(i18) == '.') {
                sb4.delete(i18, i16);
                i15 -= i16 - i18;
            } else {
                if (i17 == i18 + 2 && sb4.charAt(i18) == '.' && sb4.charAt(i19) == '.') {
                    iLastIndexOf = sb4.lastIndexOf(AgentHeaderCreator.AGENT_DIVIDER, i18 - 2) + 1;
                    int i24 = iLastIndexOf > i14 ? iLastIndexOf : i14;
                    sb4.delete(i24, i16);
                    i15 -= i16 - i24;
                } else {
                    iLastIndexOf = i17 + 1;
                }
                i18 = iLastIndexOf;
            }
            i17 = i18;
        }
        return sb4.toString();
    }

    /* renamed from: c */
    public static String m19155c(String str, String str2) {
        StringBuilder sb4 = new StringBuilder();
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        int[] iArrM19153a = m19153a(str2);
        if (iArrM19153a[0] != -1) {
            sb4.append(str2);
            m19154b(sb4, iArrM19153a[1], iArrM19153a[2]);
            return sb4.toString();
        }
        int[] iArrM19153a2 = m19153a(str);
        if (iArrM19153a[3] == 0) {
            sb4.append((CharSequence) str, 0, iArrM19153a2[3]);
            sb4.append(str2);
            return sb4.toString();
        }
        if (iArrM19153a[2] == 0) {
            sb4.append((CharSequence) str, 0, iArrM19153a2[2]);
            sb4.append(str2);
            return sb4.toString();
        }
        int i14 = iArrM19153a[1];
        if (i14 != 0) {
            int i15 = iArrM19153a2[0] + 1;
            sb4.append((CharSequence) str, 0, i15);
            sb4.append(str2);
            return m19154b(sb4, iArrM19153a[1] + i15, i15 + iArrM19153a[2]);
        }
        if (str2.charAt(i14) == '/') {
            sb4.append((CharSequence) str, 0, iArrM19153a2[1]);
            sb4.append(str2);
            int i16 = iArrM19153a2[1];
            return m19154b(sb4, i16, iArrM19153a[2] + i16);
        }
        int i17 = iArrM19153a2[0] + 2;
        int i18 = iArrM19153a2[1];
        if (i17 >= i18 || i18 != iArrM19153a2[2]) {
            int iLastIndexOf = str.lastIndexOf(47, iArrM19153a2[2] - 1);
            int i19 = iLastIndexOf == -1 ? iArrM19153a2[1] : iLastIndexOf + 1;
            sb4.append((CharSequence) str, 0, i19);
            sb4.append(str2);
            return m19154b(sb4, iArrM19153a2[1], i19 + iArrM19153a[2]);
        }
        sb4.append((CharSequence) str, 0, i18);
        sb4.append('/');
        sb4.append(str2);
        int i24 = iArrM19153a2[1];
        return m19154b(sb4, i24, iArrM19153a[2] + i24 + 1);
    }

    /* renamed from: d */
    public static Uri m19156d(String str, String str2) {
        return Uri.parse(m19155c(str, str2));
    }
}
