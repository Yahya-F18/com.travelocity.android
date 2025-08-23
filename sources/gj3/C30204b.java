package gj3;

import bj3.C6654e;
import hj3.C32263g;
import java.util.Arrays;
import java.util.BitSet;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.C76896e1;

/* compiled from: CharsToNameCanonicalizer.java */
/* renamed from: gj3.b */
/* loaded from: classes9.dex */
public final class C30204b {

    /* renamed from: a */
    public final C30204b f112909a;

    /* renamed from: b */
    public final AtomicReference<b> f112910b;

    /* renamed from: c */
    public final int f112911c;

    /* renamed from: d */
    public final int f112912d;

    /* renamed from: e */
    public boolean f112913e;

    /* renamed from: f */
    public String[] f112914f;

    /* renamed from: g */
    public a[] f112915g;

    /* renamed from: h */
    public int f112916h;

    /* renamed from: i */
    public int f112917i;

    /* renamed from: j */
    public int f112918j;

    /* renamed from: k */
    public int f112919k;

    /* renamed from: l */
    public boolean f112920l;

    /* renamed from: m */
    public BitSet f112921m;

    /* compiled from: CharsToNameCanonicalizer.java */
    /* renamed from: gj3.b$a */
    public static final class a {

        /* renamed from: a */
        public final String f112922a;

        /* renamed from: b */
        public final a f112923b;

        /* renamed from: c */
        public final int f112924c;

        public a(String str, a aVar) {
            this.f112922a = str;
            this.f112923b = aVar;
            this.f112924c = aVar != null ? 1 + aVar.f112924c : 1;
        }

        /* renamed from: a */
        public String m90204a(char[] cArr, int i14, int i15) {
            if (this.f112922a.length() != i15) {
                return null;
            }
            int i16 = 0;
            while (this.f112922a.charAt(i16) == cArr[i14 + i16]) {
                i16++;
                if (i16 >= i15) {
                    return this.f112922a;
                }
            }
            return null;
        }
    }

    public C30204b(int i14) {
        this.f112909a = null;
        this.f112911c = i14;
        this.f112913e = true;
        this.f112912d = -1;
        this.f112920l = false;
        this.f112919k = 0;
        this.f112910b = new AtomicReference<>(b.m90205a(64));
    }

    /* renamed from: f */
    public static int m90186f(int i14) {
        return i14 - (i14 >> 2);
    }

    /* renamed from: j */
    public static C30204b m90187j() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        return m90188k((((int) jCurrentTimeMillis) + ((int) (jCurrentTimeMillis >>> 32))) | 1);
    }

    /* renamed from: k */
    public static C30204b m90188k(int i14) {
        return new C30204b(i14);
    }

    /* renamed from: a */
    public final String m90189a(char[] cArr, int i14, int i15, int i16, int i17) {
        if (this.f112920l) {
            m90196i();
            this.f112920l = false;
        } else if (this.f112916h >= this.f112917i) {
            m90202q();
            i17 = m90192d(m90195h(cArr, i14, i15));
        }
        String str = new String(cArr, i14, i15);
        if (C6654e.a.INTERN_FIELD_NAMES.m28881l(this.f112912d)) {
            str = C32263g.f121279e.m95555a(str);
        }
        this.f112916h++;
        String[] strArr = this.f112914f;
        if (strArr[i17] == null) {
            strArr[i17] = str;
            return str;
        }
        int i18 = i17 >> 1;
        a aVar = new a(str, this.f112915g[i18]);
        int i19 = aVar.f112924c;
        if (i19 > 150) {
            m90191c(i18, aVar, i17);
            return str;
        }
        this.f112915g[i18] = aVar;
        this.f112919k = Math.max(i19, this.f112919k);
        return str;
    }

    /* renamed from: b */
    public final String m90190b(char[] cArr, int i14, int i15, a aVar) {
        while (aVar != null) {
            String strM90204a = aVar.m90204a(cArr, i14, i15);
            if (strM90204a != null) {
                return strM90204a;
            }
            aVar = aVar.f112923b;
        }
        return null;
    }

    /* renamed from: c */
    public final void m90191c(int i14, a aVar, int i15) {
        BitSet bitSet = this.f112921m;
        if (bitSet == null) {
            BitSet bitSet2 = new BitSet();
            this.f112921m = bitSet2;
            bitSet2.set(i14);
        } else if (bitSet.get(i14)) {
            if (C6654e.a.FAIL_ON_SYMBOL_HASH_OVERFLOW.m28881l(this.f112912d)) {
                m90193e(150);
            }
            this.f112913e = false;
        } else {
            this.f112921m.set(i14);
        }
        this.f112914f[i15] = aVar.f112922a;
        this.f112915g[i14] = null;
        this.f112916h -= aVar.f112924c;
        this.f112919k = -1;
    }

    /* renamed from: d */
    public int m90192d(int i14) {
        int i15 = i14 + (i14 >>> 15);
        int i16 = i15 ^ (i15 << 7);
        return this.f112918j & (i16 + (i16 >>> 3));
    }

    /* renamed from: e */
    public void m90193e(int i14) {
        throw new IllegalStateException("Longest collision chain in symbol table (of size " + this.f112916h + ") now exceeds maximum, " + i14 + " -- suspect a DoS attack based on hash collisions");
    }

    /* renamed from: g */
    public int m90194g(String str) {
        int length = str.length();
        int iCharAt = this.f112911c;
        for (int i14 = 0; i14 < length; i14++) {
            iCharAt = (iCharAt * 33) + str.charAt(i14);
        }
        if (iCharAt == 0) {
            return 1;
        }
        return iCharAt;
    }

    /* renamed from: h */
    public int m90195h(char[] cArr, int i14, int i15) {
        int i16 = this.f112911c;
        int i17 = i15 + i14;
        while (i14 < i17) {
            i16 = (i16 * 33) + cArr[i14];
            i14++;
        }
        if (i16 == 0) {
            return 1;
        }
        return i16;
    }

    /* renamed from: i */
    public final void m90196i() {
        String[] strArr = this.f112914f;
        this.f112914f = (String[]) Arrays.copyOf(strArr, strArr.length);
        a[] aVarArr = this.f112915g;
        this.f112915g = (a[]) Arrays.copyOf(aVarArr, aVarArr.length);
    }

    /* renamed from: l */
    public String m90197l(char[] cArr, int i14, int i15, int i16) {
        if (i15 < 1) {
            return "";
        }
        if (!this.f112913e) {
            return new String(cArr, i14, i15);
        }
        int iM90192d = m90192d(i16);
        String str = this.f112914f[iM90192d];
        if (str != null) {
            if (str.length() == i15) {
                int i17 = 0;
                while (str.charAt(i17) == cArr[i14 + i17]) {
                    i17++;
                    if (i17 == i15) {
                        return str;
                    }
                }
            }
            a aVar = this.f112915g[iM90192d >> 1];
            if (aVar != null) {
                String strM90204a = aVar.m90204a(cArr, i14, i15);
                if (strM90204a != null) {
                    return strM90204a;
                }
                String strM90190b = m90190b(cArr, i14, i15, aVar.f112923b);
                if (strM90190b != null) {
                    return strM90190b;
                }
            }
        }
        return m90189a(cArr, i14, i15, i16, iM90192d);
    }

    /* renamed from: m */
    public int m90198m() {
        return this.f112911c;
    }

    /* renamed from: n */
    public C30204b m90199n(int i14) {
        return new C30204b(this, i14, this.f112911c, this.f112910b.get());
    }

    /* renamed from: o */
    public boolean m90200o() {
        return !this.f112920l;
    }

    /* renamed from: p */
    public final void m90201p(b bVar) {
        int i14 = bVar.f112925a;
        b bVar2 = this.f112910b.get();
        if (i14 == bVar2.f112925a) {
            return;
        }
        if (i14 > 12000) {
            bVar = b.m90205a(64);
        }
        C76896e1.m240924a(this.f112910b, bVar2, bVar);
    }

    /* renamed from: q */
    public final void m90202q() {
        String[] strArr = this.f112914f;
        int length = strArr.length;
        int i14 = length + length;
        if (i14 > 65536) {
            this.f112916h = 0;
            this.f112913e = false;
            this.f112914f = new String[64];
            this.f112915g = new a[32];
            this.f112918j = 63;
            this.f112920l = false;
            return;
        }
        a[] aVarArr = this.f112915g;
        this.f112914f = new String[i14];
        this.f112915g = new a[i14 >> 1];
        this.f112918j = i14 - 1;
        this.f112917i = m90186f(i14);
        int i15 = 0;
        int iMax = 0;
        for (String str : strArr) {
            if (str != null) {
                i15++;
                int iM90192d = m90192d(m90194g(str));
                String[] strArr2 = this.f112914f;
                if (strArr2[iM90192d] == null) {
                    strArr2[iM90192d] = str;
                } else {
                    int i16 = iM90192d >> 1;
                    a aVar = new a(str, this.f112915g[i16]);
                    this.f112915g[i16] = aVar;
                    iMax = Math.max(iMax, aVar.f112924c);
                }
            }
        }
        int i17 = length >> 1;
        for (int i18 = 0; i18 < i17; i18++) {
            for (a aVar2 = aVarArr[i18]; aVar2 != null; aVar2 = aVar2.f112923b) {
                i15++;
                String str2 = aVar2.f112922a;
                int iM90192d2 = m90192d(m90194g(str2));
                String[] strArr3 = this.f112914f;
                if (strArr3[iM90192d2] == null) {
                    strArr3[iM90192d2] = str2;
                } else {
                    int i19 = iM90192d2 >> 1;
                    a aVar3 = new a(str2, this.f112915g[i19]);
                    this.f112915g[i19] = aVar3;
                    iMax = Math.max(iMax, aVar3.f112924c);
                }
            }
        }
        this.f112919k = iMax;
        this.f112921m = null;
        if (i15 != this.f112916h) {
            throw new IllegalStateException(String.format("Internal error on SymbolTable.rehash(): had %d entries; now have %d", Integer.valueOf(this.f112916h), Integer.valueOf(i15)));
        }
    }

    /* renamed from: r */
    public void m90203r() {
        C30204b c30204b;
        if (m90200o() && (c30204b = this.f112909a) != null && this.f112913e) {
            c30204b.m90201p(new b(this));
            this.f112920l = true;
        }
    }

    /* compiled from: CharsToNameCanonicalizer.java */
    /* renamed from: gj3.b$b */
    public static final class b {

        /* renamed from: a */
        public final int f112925a;

        /* renamed from: b */
        public final int f112926b;

        /* renamed from: c */
        public final String[] f112927c;

        /* renamed from: d */
        public final a[] f112928d;

        public b(int i14, int i15, String[] strArr, a[] aVarArr) {
            this.f112925a = i14;
            this.f112926b = i15;
            this.f112927c = strArr;
            this.f112928d = aVarArr;
        }

        /* renamed from: a */
        public static b m90205a(int i14) {
            return new b(0, 0, new String[i14], new a[i14 >> 1]);
        }

        public b(C30204b c30204b) {
            this.f112925a = c30204b.f112916h;
            this.f112926b = c30204b.f112919k;
            this.f112927c = c30204b.f112914f;
            this.f112928d = c30204b.f112915g;
        }
    }

    public C30204b(C30204b c30204b, int i14, int i15, b bVar) {
        this.f112909a = c30204b;
        this.f112911c = i15;
        this.f112910b = null;
        this.f112912d = i14;
        this.f112913e = C6654e.a.CANONICALIZE_FIELD_NAMES.m28881l(i14);
        String[] strArr = bVar.f112927c;
        this.f112914f = strArr;
        this.f112915g = bVar.f112928d;
        this.f112916h = bVar.f112925a;
        this.f112919k = bVar.f112926b;
        int length = strArr.length;
        this.f112917i = m90186f(length);
        this.f112918j = length - 1;
        this.f112920l = true;
    }
}
