package wn3;

import java.util.HashMap;

/* compiled from: RemoveRepeatsStrategy.java */
/* renamed from: wn3.c */
/* loaded from: classes10.dex */
public class C80095c implements InterfaceC80096d {

    /* renamed from: a */
    public final int f330903a;

    public C80095c(int i14) {
        this.f330903a = i14;
    }

    /* renamed from: b */
    public static boolean m252976b(StackTraceElement[] stackTraceElementArr, int i14, int i15) {
        int i16 = i15 - i14;
        if (i15 + i16 > stackTraceElementArr.length) {
            return false;
        }
        for (int i17 = 0; i17 < i16; i17++) {
            if (!stackTraceElementArr[i14 + i17].equals(stackTraceElementArr[i15 + i17])) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: c */
    public static StackTraceElement[] m252977c(StackTraceElement[] stackTraceElementArr, int i14) {
        int i15;
        HashMap map = new HashMap();
        StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[stackTraceElementArr.length];
        int i16 = 0;
        int i17 = 0;
        int i18 = 1;
        while (i16 < stackTraceElementArr.length) {
            StackTraceElement stackTraceElement = stackTraceElementArr[i16];
            Integer num = (Integer) map.get(stackTraceElement);
            if (num == null || !m252976b(stackTraceElementArr, num.intValue(), i16)) {
                stackTraceElementArr2[i17] = stackTraceElementArr[i16];
                i17++;
                i18 = 1;
                i15 = i16;
            } else {
                int iIntValue = i16 - num.intValue();
                if (i18 < i14) {
                    System.arraycopy(stackTraceElementArr, i16, stackTraceElementArr2, i17, iIntValue);
                    i17 += iIntValue;
                    i18++;
                }
                i15 = (iIntValue - 1) + i16;
            }
            map.put(stackTraceElement, Integer.valueOf(i16));
            i16 = i15 + 1;
        }
        StackTraceElement[] stackTraceElementArr3 = new StackTraceElement[i17];
        System.arraycopy(stackTraceElementArr2, 0, stackTraceElementArr3, 0, i17);
        return stackTraceElementArr3;
    }

    @Override // wn3.InterfaceC80096d
    /* renamed from: a */
    public StackTraceElement[] mo252975a(StackTraceElement[] stackTraceElementArr) {
        StackTraceElement[] stackTraceElementArrM252977c = m252977c(stackTraceElementArr, this.f330903a);
        return stackTraceElementArrM252977c.length < stackTraceElementArr.length ? stackTraceElementArrM252977c : stackTraceElementArr;
    }
}
