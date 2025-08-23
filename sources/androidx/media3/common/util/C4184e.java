package androidx.media3.common.util;

import android.util.Pair;
import java.util.Collections;
import java.util.List;

/* compiled from: CodecSpecificDataUtil.java */
/* renamed from: androidx.media3.common.util.e */
/* loaded from: classes.dex */
public final class C4184e {

    /* renamed from: a */
    public static final byte[] f22984a = {0, 0, 0, 1};

    /* renamed from: b */
    public static final String[] f22985b = {"", "A", "B", "C"};

    /* renamed from: a */
    public static String m19123a(int i14, int i15, int i16) {
        return String.format("avc1.%02X%02X%02X", Integer.valueOf(i14), Integer.valueOf(i15), Integer.valueOf(i16));
    }

    /* renamed from: b */
    public static List<byte[]> m19124b(boolean z14) {
        return Collections.singletonList(z14 ? new byte[]{1} : new byte[]{0});
    }

    /* renamed from: c */
    public static String m19125c(int i14, boolean z14, int i15, int i16, int[] iArr, int i17) {
        StringBuilder sb4 = new StringBuilder(C4197k0.m19196G("hvc1.%s%d.%X.%c%d", f22985b[i14], Integer.valueOf(i15), Integer.valueOf(i16), Character.valueOf(z14 ? 'H' : 'L'), Integer.valueOf(i17)));
        int length = iArr.length;
        while (length > 0 && iArr[length - 1] == 0) {
            length--;
        }
        for (int i18 = 0; i18 < length; i18++) {
            sb4.append(String.format(".%02X", Integer.valueOf(iArr[i18])));
        }
        return sb4.toString();
    }

    /* renamed from: d */
    public static byte[] m19126d(byte[] bArr, int i14, int i15) {
        byte[] bArr2 = f22984a;
        byte[] bArr3 = new byte[bArr2.length + i15];
        System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
        System.arraycopy(bArr, i14, bArr3, bArr2.length, i15);
        return bArr3;
    }

    /* renamed from: e */
    public static Pair<Integer, Integer> m19127e(byte[] bArr) {
        C4212y c4212y = new C4212y(bArr);
        c4212y.m19401U(9);
        int iM19388H = c4212y.m19388H();
        c4212y.m19401U(20);
        return Pair.create(Integer.valueOf(c4212y.m19392L()), Integer.valueOf(iM19388H));
    }

    /* renamed from: f */
    public static boolean m19128f(List<byte[]> list) {
        return list.size() == 1 && list.get(0).length == 1 && list.get(0)[0] == 1;
    }
}
