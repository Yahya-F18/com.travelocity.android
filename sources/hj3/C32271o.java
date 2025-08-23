package hj3;

import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import ej3.C24967h;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: TextBuffer.java */
/* renamed from: hj3.o */
/* loaded from: classes9.dex */
public final class C32271o {

    /* renamed from: l */
    public static final char[] f121292l = new char[0];

    /* renamed from: a */
    public final C32257a f121293a;

    /* renamed from: b */
    public char[] f121294b;

    /* renamed from: c */
    public int f121295c;

    /* renamed from: d */
    public int f121296d;

    /* renamed from: e */
    public ArrayList<char[]> f121297e;

    /* renamed from: f */
    public boolean f121298f;

    /* renamed from: g */
    public int f121299g;

    /* renamed from: h */
    public char[] f121300h;

    /* renamed from: i */
    public int f121301i;

    /* renamed from: j */
    public String f121302j;

    /* renamed from: k */
    public char[] f121303k;

    public C32271o(C32257a c32257a) {
        this.f121293a = c32257a;
    }

    /* renamed from: q */
    public static C32271o m95567q(char[] cArr) {
        return new C32271o(null, cArr);
    }

    /* renamed from: A */
    public String m95568A(int i14) {
        this.f121301i = i14;
        if (this.f121299g > 0) {
            return m95583l();
        }
        String str = i14 == 0 ? "" : new String(this.f121300h, 0, i14);
        this.f121302j = str;
        return str;
    }

    /* renamed from: B */
    public void m95569B(int i14) {
        this.f121301i = i14;
    }

    /* renamed from: C */
    public int m95570C() {
        if (this.f121295c >= 0) {
            return this.f121296d;
        }
        char[] cArr = this.f121303k;
        if (cArr != null) {
            return cArr.length;
        }
        String str = this.f121302j;
        return str != null ? str.length() : this.f121299g + this.f121301i;
    }

    /* renamed from: D */
    public final void m95571D(int i14) {
        int i15 = this.f121296d;
        this.f121296d = 0;
        char[] cArr = this.f121294b;
        this.f121294b = null;
        int i16 = this.f121295c;
        this.f121295c = -1;
        int i17 = i14 + i15;
        char[] cArr2 = this.f121300h;
        if (cArr2 == null || i17 > cArr2.length) {
            this.f121300h = m95575d(i17);
        }
        if (i15 > 0) {
            System.arraycopy(cArr, i16, this.f121300h, 0, i15);
        }
        this.f121299g = 0;
        this.f121301i = i15;
    }

    /* renamed from: a */
    public void m95572a(char c14) {
        if (this.f121295c >= 0) {
            m95571D(16);
        }
        this.f121302j = null;
        this.f121303k = null;
        char[] cArr = this.f121300h;
        if (this.f121301i >= cArr.length) {
            m95585n(1);
            cArr = this.f121300h;
        }
        int i14 = this.f121301i;
        this.f121301i = i14 + 1;
        cArr[i14] = c14;
    }

    /* renamed from: b */
    public void m95573b(String str, int i14, int i15) {
        if (this.f121295c >= 0) {
            m95571D(i15);
        }
        this.f121302j = null;
        this.f121303k = null;
        char[] cArr = this.f121300h;
        int length = cArr.length;
        int i16 = this.f121301i;
        int i17 = length - i16;
        if (i17 >= i15) {
            str.getChars(i14, i14 + i15, cArr, i16);
            this.f121301i += i15;
            return;
        }
        if (i17 > 0) {
            int i18 = i14 + i17;
            str.getChars(i14, i18, cArr, i16);
            i15 -= i17;
            i14 = i18;
        }
        while (true) {
            m95585n(i15);
            int iMin = Math.min(this.f121300h.length, i15);
            int i19 = i14 + iMin;
            str.getChars(i14, i19, this.f121300h, 0);
            this.f121301i += iMin;
            i15 -= iMin;
            if (i15 <= 0) {
                return;
            } else {
                i14 = i19;
            }
        }
    }

    /* renamed from: c */
    public void m95574c(char[] cArr, int i14, int i15) {
        if (this.f121295c >= 0) {
            m95571D(i15);
        }
        this.f121302j = null;
        this.f121303k = null;
        char[] cArr2 = this.f121300h;
        int length = cArr2.length;
        int i16 = this.f121301i;
        int i17 = length - i16;
        if (i17 >= i15) {
            System.arraycopy(cArr, i14, cArr2, i16, i15);
            this.f121301i += i15;
            return;
        }
        if (i17 > 0) {
            System.arraycopy(cArr, i14, cArr2, i16, i17);
            i14 += i17;
            i15 -= i17;
        }
        do {
            m95585n(i15);
            int iMin = Math.min(this.f121300h.length, i15);
            System.arraycopy(cArr, i14, this.f121300h, 0, iMin);
            this.f121301i += iMin;
            i14 += iMin;
            i15 -= iMin;
        } while (i15 > 0);
    }

    /* renamed from: d */
    public final char[] m95575d(int i14) {
        C32257a c32257a = this.f121293a;
        return c32257a != null ? c32257a.m95530d(2, i14) : new char[Math.max(i14, TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY)];
    }

    /* renamed from: e */
    public final char[] m95576e(int i14) {
        return new char[i14];
    }

    /* renamed from: f */
    public final void m95577f() {
        this.f121298f = false;
        this.f121297e.clear();
        this.f121299g = 0;
        this.f121301i = 0;
    }

    /* renamed from: g */
    public char[] m95578g() {
        char[] cArr = this.f121303k;
        if (cArr != null) {
            return cArr;
        }
        char[] cArrM95596z = m95596z();
        this.f121303k = cArrM95596z;
        return cArrM95596z;
    }

    /* renamed from: h */
    public BigDecimal m95579h() throws NumberFormatException {
        char[] cArr;
        char[] cArr2;
        char[] cArr3 = this.f121303k;
        if (cArr3 != null) {
            return C24967h.m74201f(cArr3);
        }
        int i14 = this.f121295c;
        return (i14 < 0 || (cArr2 = this.f121294b) == null) ? (this.f121299g != 0 || (cArr = this.f121300h) == null) ? C24967h.m74201f(m95578g()) : C24967h.m74202g(cArr, 0, this.f121301i) : C24967h.m74202g(cArr2, i14, this.f121296d);
    }

    /* renamed from: i */
    public double m95580i() throws NumberFormatException {
        return C24967h.m74203h(m95583l());
    }

    /* renamed from: j */
    public int m95581j(boolean z14) {
        char[] cArr;
        int i14 = this.f121295c;
        return (i14 < 0 || (cArr = this.f121294b) == null) ? z14 ? -C24967h.m74205j(this.f121300h, 1, this.f121301i - 1) : C24967h.m74205j(this.f121300h, 0, this.f121301i) : z14 ? -C24967h.m74205j(cArr, i14 + 1, this.f121296d - 1) : C24967h.m74205j(cArr, i14, this.f121296d);
    }

    /* renamed from: k */
    public long m95582k(boolean z14) {
        char[] cArr;
        int i14 = this.f121295c;
        return (i14 < 0 || (cArr = this.f121294b) == null) ? z14 ? -C24967h.m74207l(this.f121300h, 1, this.f121301i - 1) : C24967h.m74207l(this.f121300h, 0, this.f121301i) : z14 ? -C24967h.m74207l(cArr, i14 + 1, this.f121296d - 1) : C24967h.m74207l(cArr, i14, this.f121296d);
    }

    /* renamed from: l */
    public String m95583l() {
        if (this.f121302j == null) {
            char[] cArr = this.f121303k;
            if (cArr != null) {
                this.f121302j = new String(cArr);
            } else {
                int i14 = this.f121295c;
                if (i14 >= 0) {
                    int i15 = this.f121296d;
                    if (i15 < 1) {
                        this.f121302j = "";
                        return "";
                    }
                    this.f121302j = new String(this.f121294b, i14, i15);
                } else {
                    int i16 = this.f121299g;
                    int i17 = this.f121301i;
                    if (i16 == 0) {
                        this.f121302j = i17 != 0 ? new String(this.f121300h, 0, i17) : "";
                    } else {
                        StringBuilder sb4 = new StringBuilder(i16 + i17);
                        ArrayList<char[]> arrayList = this.f121297e;
                        if (arrayList != null) {
                            int size = arrayList.size();
                            for (int i18 = 0; i18 < size; i18++) {
                                char[] cArr2 = this.f121297e.get(i18);
                                sb4.append(cArr2, 0, cArr2.length);
                            }
                        }
                        sb4.append(this.f121300h, 0, this.f121301i);
                        this.f121302j = sb4.toString();
                    }
                }
            }
        }
        return this.f121302j;
    }

    /* renamed from: m */
    public char[] m95584m() {
        this.f121295c = -1;
        this.f121301i = 0;
        this.f121296d = 0;
        this.f121294b = null;
        this.f121302j = null;
        this.f121303k = null;
        if (this.f121298f) {
            m95577f();
        }
        char[] cArr = this.f121300h;
        if (cArr != null) {
            return cArr;
        }
        char[] cArrM95575d = m95575d(0);
        this.f121300h = cArrM95575d;
        return cArrM95575d;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0026 A[PHI: r0
  0x0026: PHI (r0v8 int) = (r0v6 int), (r0v7 int) binds: [B:6:0x0024, B:9:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m95585n(int r3) {
        /*
            r2 = this;
            java.util.ArrayList<char[]> r3 = r2.f121297e
            if (r3 != 0) goto Lb
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r2.f121297e = r3
        Lb:
            char[] r3 = r2.f121300h
            r0 = 1
            r2.f121298f = r0
            java.util.ArrayList<char[]> r0 = r2.f121297e
            r0.add(r3)
            int r0 = r2.f121299g
            int r1 = r3.length
            int r0 = r0 + r1
            r2.f121299g = r0
            r0 = 0
            r2.f121301i = r0
            int r3 = r3.length
            int r0 = r3 >> 1
            int r3 = r3 + r0
            r0 = 500(0x1f4, float:7.0E-43)
            if (r3 >= r0) goto L28
        L26:
            r3 = r0
            goto L2d
        L28:
            r0 = 65536(0x10000, float:9.18355E-41)
            if (r3 <= r0) goto L2d
            goto L26
        L2d:
            char[] r3 = r2.m95576e(r3)
            r2.f121300h = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: hj3.C32271o.m95585n(int):void");
    }

    /* renamed from: o */
    public char[] m95586o() {
        char[] cArr = this.f121300h;
        int length = cArr.length;
        int i14 = (length >> 1) + length;
        if (i14 > 65536) {
            i14 = (length >> 2) + length;
        }
        char[] cArrCopyOf = Arrays.copyOf(cArr, i14);
        this.f121300h = cArrCopyOf;
        return cArrCopyOf;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0027 A[PHI: r1
  0x0027: PHI (r1v7 int) = (r1v5 int), (r1v6 int) binds: [B:6:0x0025, B:9:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public char[] m95587p() {
        /*
            r2 = this;
            java.util.ArrayList<char[]> r0 = r2.f121297e
            if (r0 != 0) goto Lb
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.f121297e = r0
        Lb:
            r0 = 1
            r2.f121298f = r0
            java.util.ArrayList<char[]> r0 = r2.f121297e
            char[] r1 = r2.f121300h
            r0.add(r1)
            char[] r0 = r2.f121300h
            int r0 = r0.length
            int r1 = r2.f121299g
            int r1 = r1 + r0
            r2.f121299g = r1
            r1 = 0
            r2.f121301i = r1
            int r1 = r0 >> 1
            int r0 = r0 + r1
            r1 = 500(0x1f4, float:7.0E-43)
            if (r0 >= r1) goto L29
        L27:
            r0 = r1
            goto L2e
        L29:
            r1 = 65536(0x10000, float:9.18355E-41)
            if (r0 <= r1) goto L2e
            goto L27
        L2e:
            char[] r0 = r2.m95576e(r0)
            r2.f121300h = r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: hj3.C32271o.m95587p():char[]");
    }

    /* renamed from: r */
    public char[] m95588r() {
        if (this.f121295c >= 0) {
            m95571D(1);
        } else {
            char[] cArr = this.f121300h;
            if (cArr == null) {
                this.f121300h = m95575d(0);
            } else if (this.f121301i >= cArr.length) {
                m95585n(1);
            }
        }
        return this.f121300h;
    }

    /* renamed from: s */
    public int m95589s() {
        return this.f121301i;
    }

    /* renamed from: t */
    public char[] m95590t() {
        if (this.f121295c >= 0) {
            return this.f121294b;
        }
        char[] cArr = this.f121303k;
        if (cArr != null) {
            return cArr;
        }
        String str = this.f121302j;
        if (str != null) {
            char[] charArray = str.toCharArray();
            this.f121303k = charArray;
            return charArray;
        }
        if (this.f121298f) {
            return m95578g();
        }
        char[] cArr2 = this.f121300h;
        return cArr2 == null ? f121292l : cArr2;
    }

    public String toString() {
        return m95583l();
    }

    /* renamed from: u */
    public int m95591u() {
        int i14 = this.f121295c;
        if (i14 >= 0) {
            return i14;
        }
        return 0;
    }

    /* renamed from: v */
    public void m95592v() {
        char[] cArr;
        this.f121295c = -1;
        this.f121301i = 0;
        this.f121296d = 0;
        this.f121294b = null;
        this.f121303k = null;
        if (this.f121298f) {
            m95577f();
        }
        C32257a c32257a = this.f121293a;
        if (c32257a == null || (cArr = this.f121300h) == null) {
            return;
        }
        this.f121300h = null;
        c32257a.m95536j(2, cArr);
    }

    /* renamed from: w */
    public void m95593w(char[] cArr, int i14, int i15) {
        this.f121294b = null;
        this.f121295c = -1;
        this.f121296d = 0;
        this.f121302j = null;
        this.f121303k = null;
        if (this.f121298f) {
            m95577f();
        } else if (this.f121300h == null) {
            this.f121300h = m95575d(i15);
        }
        this.f121299g = 0;
        this.f121301i = 0;
        m95574c(cArr, i14, i15);
    }

    /* renamed from: x */
    public void m95594x(char[] cArr, int i14, int i15) {
        this.f121302j = null;
        this.f121303k = null;
        this.f121294b = cArr;
        this.f121295c = i14;
        this.f121296d = i15;
        if (this.f121298f) {
            m95577f();
        }
    }

    /* renamed from: y */
    public void m95595y(String str) {
        this.f121294b = null;
        this.f121295c = -1;
        this.f121296d = 0;
        this.f121302j = str;
        this.f121303k = null;
        if (this.f121298f) {
            m95577f();
        }
        this.f121301i = 0;
    }

    /* renamed from: z */
    public final char[] m95596z() {
        int i14;
        String str = this.f121302j;
        if (str != null) {
            return str.toCharArray();
        }
        int i15 = this.f121295c;
        if (i15 >= 0) {
            int i16 = this.f121296d;
            return i16 < 1 ? f121292l : i15 == 0 ? Arrays.copyOf(this.f121294b, i16) : Arrays.copyOfRange(this.f121294b, i15, i16 + i15);
        }
        int iM95570C = m95570C();
        if (iM95570C < 1) {
            return f121292l;
        }
        char[] cArrM95576e = m95576e(iM95570C);
        ArrayList<char[]> arrayList = this.f121297e;
        if (arrayList != null) {
            int size = arrayList.size();
            i14 = 0;
            for (int i17 = 0; i17 < size; i17++) {
                char[] cArr = this.f121297e.get(i17);
                int length = cArr.length;
                System.arraycopy(cArr, 0, cArrM95576e, i14, length);
                i14 += length;
            }
        } else {
            i14 = 0;
        }
        System.arraycopy(this.f121300h, 0, cArrM95576e, i14, this.f121301i);
        return cArrM95576e;
    }

    public C32271o(C32257a c32257a, char[] cArr) {
        this.f121293a = c32257a;
        this.f121300h = cArr;
        this.f121301i = cArr.length;
        this.f121295c = -1;
    }
}
