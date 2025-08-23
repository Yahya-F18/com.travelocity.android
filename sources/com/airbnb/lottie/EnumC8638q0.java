package com.airbnb.lottie;

/* compiled from: RenderMode.java */
/* renamed from: com.airbnb.lottie.q0 */
/* loaded from: classes12.dex */
public enum EnumC8638q0 {
    AUTOMATIC,
    HARDWARE,
    SOFTWARE;

    /* compiled from: RenderMode.java */
    /* renamed from: com.airbnb.lottie.q0$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f43736a;

        static {
            int[] iArr = new int[EnumC8638q0.values().length];
            f43736a = iArr;
            try {
                iArr[EnumC8638q0.HARDWARE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f43736a[EnumC8638q0.SOFTWARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f43736a[EnumC8638q0.AUTOMATIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: b */
    public boolean m34891b(int i14, boolean z14, int i15) {
        int i16 = a.f43736a[ordinal()];
        if (i16 == 1) {
            return false;
        }
        if (i16 != 2) {
            return (z14 && i14 < 28) || i15 > 4 || i14 <= 25;
        }
        return true;
    }
}
