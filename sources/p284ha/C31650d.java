package p284ha;

/* compiled from: JsonScope.java */
/* renamed from: ha.d */
/* loaded from: classes12.dex */
public final class C31650d {
    /* renamed from: a */
    public static String m94033a(int i14, int[] iArr, String[] strArr, int[] iArr2) {
        StringBuilder sb4 = new StringBuilder();
        sb4.append('$');
        for (int i15 = 0; i15 < i14; i15++) {
            int i16 = iArr[i15];
            if (i16 == 1 || i16 == 2) {
                sb4.append('[');
                sb4.append(iArr2[i15]);
                sb4.append(']');
            } else if (i16 == 3 || i16 == 4 || i16 == 5) {
                sb4.append('.');
                String str = strArr[i15];
                if (str != null) {
                    sb4.append(str);
                }
            }
        }
        return sb4.toString();
    }
}
