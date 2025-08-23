package nm3;

import java.util.Arrays;
import mm3.C52605m;

/* compiled from: CompactHashing.java */
/* renamed from: nm3.z */
/* loaded from: classes10.dex */
public final class C55548z {
    /* renamed from: a */
    public static Object m173279a(int i14) {
        if (i14 >= 2 && i14 <= 1073741824 && Integer.highestOneBit(i14) == i14) {
            return i14 <= 256 ? new byte[i14] : i14 <= 65536 ? new short[i14] : new int[i14];
        }
        throw new IllegalArgumentException("must be power of 2 between 2^1 and 2^30: " + i14);
    }

    /* renamed from: b */
    public static int m173280b(int i14, int i15) {
        return i14 & (~i15);
    }

    /* renamed from: c */
    public static int m173281c(int i14, int i15) {
        return i14 & i15;
    }

    /* renamed from: d */
    public static int m173282d(int i14, int i15, int i16) {
        return (i14 & (~i16)) | (i15 & i16);
    }

    /* renamed from: e */
    public static int m173283e(int i14) {
        return (i14 < 32 ? 4 : 2) * (i14 + 1);
    }

    /* renamed from: f */
    public static int m173284f(Object obj, Object obj2, int i14, Object obj3, int[] iArr, Object[] objArr, Object[] objArr2) {
        int i15;
        int i16;
        int iM172855c = C55498i0.m172855c(obj);
        int i17 = iM172855c & i14;
        int iM173286h = m173286h(obj3, i17);
        if (iM173286h == 0) {
            return -1;
        }
        int iM173280b = m173280b(iM172855c, i14);
        int i18 = -1;
        while (true) {
            i15 = iM173286h - 1;
            i16 = iArr[i15];
            if (m173280b(i16, i14) == iM173280b && C52605m.m165271a(obj, objArr[i15]) && (objArr2 == null || C52605m.m165271a(obj2, objArr2[i15]))) {
                break;
            }
            int iM173281c = m173281c(i16, i14);
            if (iM173281c == 0) {
                return -1;
            }
            i18 = i15;
            iM173286h = iM173281c;
        }
        int iM173281c2 = m173281c(i16, i14);
        if (i18 == -1) {
            m173287i(obj3, i17, iM173281c2);
            return i15;
        }
        iArr[i18] = m173282d(iArr[i18], iM173281c2, i14);
        return i15;
    }

    /* renamed from: g */
    public static void m173285g(Object obj) {
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
    }

    /* renamed from: h */
    public static int m173286h(Object obj, int i14) {
        return obj instanceof byte[] ? ((byte[]) obj)[i14] & 255 : obj instanceof short[] ? ((short[]) obj)[i14] & 65535 : ((int[]) obj)[i14];
    }

    /* renamed from: i */
    public static void m173287i(Object obj, int i14, int i15) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i14] = (byte) i15;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i14] = (short) i15;
        } else {
            ((int[]) obj)[i14] = i15;
        }
    }

    /* renamed from: j */
    public static int m173288j(int i14) {
        return Math.max(4, C55498i0.m172853a(i14 + 1, 1.0d));
    }
}
