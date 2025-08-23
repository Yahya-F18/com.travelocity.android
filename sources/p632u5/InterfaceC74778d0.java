package p632u5;

import java.util.Arrays;
import java.util.Random;

/* compiled from: ShuffleOrder.java */
/* renamed from: u5.d0 */
/* loaded from: classes.dex */
public interface InterfaceC74778d0 {

    /* compiled from: ShuffleOrder.java */
    /* renamed from: u5.d0$a */
    public static class a implements InterfaceC74778d0 {

        /* renamed from: a */
        public final Random f302341a;

        /* renamed from: b */
        public final int[] f302342b;

        /* renamed from: c */
        public final int[] f302343c;

        public a(int i14) {
            this(i14, new Random());
        }

        /* renamed from: h */
        public static int[] m235067h(int i14, Random random) {
            int[] iArr = new int[i14];
            int i15 = 0;
            while (i15 < i14) {
                int i16 = i15 + 1;
                int iNextInt = random.nextInt(i16);
                iArr[i15] = iArr[iNextInt];
                iArr[iNextInt] = i15;
                i15 = i16;
            }
            return iArr;
        }

        @Override // p632u5.InterfaceC74778d0
        /* renamed from: a */
        public int mo235060a(int i14) {
            int i15 = this.f302343c[i14] - 1;
            if (i15 >= 0) {
                return this.f302342b[i15];
            }
            return -1;
        }

        @Override // p632u5.InterfaceC74778d0
        /* renamed from: b */
        public int mo235061b(int i14) {
            int i15 = this.f302343c[i14] + 1;
            int[] iArr = this.f302342b;
            if (i15 < iArr.length) {
                return iArr[i15];
            }
            return -1;
        }

        @Override // p632u5.InterfaceC74778d0
        /* renamed from: c */
        public int mo235062c() {
            int[] iArr = this.f302342b;
            if (iArr.length > 0) {
                return iArr[iArr.length - 1];
            }
            return -1;
        }

        @Override // p632u5.InterfaceC74778d0
        /* renamed from: d */
        public InterfaceC74778d0 mo235063d() {
            return new a(0, new Random(this.f302341a.nextLong()));
        }

        @Override // p632u5.InterfaceC74778d0
        /* renamed from: e */
        public int mo235064e() {
            int[] iArr = this.f302342b;
            if (iArr.length > 0) {
                return iArr[0];
            }
            return -1;
        }

        @Override // p632u5.InterfaceC74778d0
        /* renamed from: f */
        public InterfaceC74778d0 mo235065f(int i14, int i15) {
            int i16 = i15 - i14;
            int[] iArr = new int[this.f302342b.length - i16];
            int i17 = 0;
            int i18 = 0;
            while (true) {
                int[] iArr2 = this.f302342b;
                if (i17 >= iArr2.length) {
                    return new a(iArr, new Random(this.f302341a.nextLong()));
                }
                int i19 = iArr2[i17];
                if (i19 < i14 || i19 >= i15) {
                    int i24 = i17 - i18;
                    if (i19 >= i14) {
                        i19 -= i16;
                    }
                    iArr[i24] = i19;
                } else {
                    i18++;
                }
                i17++;
            }
        }

        @Override // p632u5.InterfaceC74778d0
        /* renamed from: g */
        public InterfaceC74778d0 mo235066g(int i14, int i15) {
            int[] iArr = new int[i15];
            int[] iArr2 = new int[i15];
            int i16 = 0;
            int i17 = 0;
            while (i17 < i15) {
                iArr[i17] = this.f302341a.nextInt(this.f302342b.length + 1);
                int i18 = i17 + 1;
                int iNextInt = this.f302341a.nextInt(i18);
                iArr2[i17] = iArr2[iNextInt];
                iArr2[iNextInt] = i17 + i14;
                i17 = i18;
            }
            Arrays.sort(iArr);
            int[] iArr3 = new int[this.f302342b.length + i15];
            int i19 = 0;
            int i24 = 0;
            while (true) {
                int[] iArr4 = this.f302342b;
                if (i16 >= iArr4.length + i15) {
                    return new a(iArr3, new Random(this.f302341a.nextLong()));
                }
                if (i19 >= i15 || i24 != iArr[i19]) {
                    int i25 = i24 + 1;
                    int i26 = iArr4[i24];
                    iArr3[i16] = i26;
                    if (i26 >= i14) {
                        iArr3[i16] = i26 + i15;
                    }
                    i24 = i25;
                } else {
                    iArr3[i16] = iArr2[i19];
                    i19++;
                }
                i16++;
            }
        }

        @Override // p632u5.InterfaceC74778d0
        public int getLength() {
            return this.f302342b.length;
        }

        public a(int i14, Random random) {
            this(m235067h(i14, random), random);
        }

        public a(int[] iArr, Random random) {
            this.f302342b = iArr;
            this.f302341a = random;
            this.f302343c = new int[iArr.length];
            for (int i14 = 0; i14 < iArr.length; i14++) {
                this.f302343c[iArr[i14]] = i14;
            }
        }
    }

    /* renamed from: a */
    int mo235060a(int i14);

    /* renamed from: b */
    int mo235061b(int i14);

    /* renamed from: c */
    int mo235062c();

    /* renamed from: d */
    InterfaceC74778d0 mo235063d();

    /* renamed from: e */
    int mo235064e();

    /* renamed from: f */
    InterfaceC74778d0 mo235065f(int i14, int i15);

    /* renamed from: g */
    InterfaceC74778d0 mo235066g(int i14, int i15);

    int getLength();
}
