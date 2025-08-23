package pt3;

/* compiled from: OpenHashSet.java */
/* renamed from: pt3.o */
/* loaded from: classes11.dex */
public final class C60991o<T> {

    /* renamed from: a */
    public final float f242650a;

    /* renamed from: b */
    public int f242651b;

    /* renamed from: c */
    public int f242652c;

    /* renamed from: d */
    public int f242653d;

    /* renamed from: e */
    public T[] f242654e;

    public C60991o() {
        this(16, 0.75f);
    }

    /* renamed from: c */
    public static int m190478c(int i14) {
        int i15 = i14 * (-1640531527);
        return i15 ^ (i15 >>> 16);
    }

    /* renamed from: a */
    public boolean m190479a(T t14) {
        T t15;
        T[] tArr = this.f242654e;
        int i14 = this.f242651b;
        int iM190478c = m190478c(t14.hashCode()) & i14;
        T t16 = tArr[iM190478c];
        if (t16 != null) {
            if (t16.equals(t14)) {
                return false;
            }
            do {
                iM190478c = (iM190478c + 1) & i14;
                t15 = tArr[iM190478c];
                if (t15 == null) {
                }
            } while (!t15.equals(t14));
            return false;
        }
        tArr[iM190478c] = t14;
        int i15 = this.f242652c + 1;
        this.f242652c = i15;
        if (i15 >= this.f242653d) {
            m190481d();
        }
        return true;
    }

    /* renamed from: b */
    public Object[] m190480b() {
        return this.f242654e;
    }

    /* renamed from: d */
    public void m190481d() {
        T t14;
        T[] tArr = this.f242654e;
        int length = tArr.length;
        int i14 = length << 1;
        int i15 = i14 - 1;
        T[] tArr2 = (T[]) new Object[i14];
        int i16 = this.f242652c;
        while (true) {
            int i17 = i16 - 1;
            if (i16 == 0) {
                this.f242651b = i15;
                this.f242653d = (int) (i14 * this.f242650a);
                this.f242654e = tArr2;
                return;
            }
            do {
                length--;
                t14 = tArr[length];
            } while (t14 == null);
            int iM190478c = m190478c(t14.hashCode()) & i15;
            if (tArr2[iM190478c] != null) {
                do {
                    iM190478c = (iM190478c + 1) & i15;
                } while (tArr2[iM190478c] != null);
            }
            tArr2[iM190478c] = tArr[length];
            i16 = i17;
        }
    }

    /* renamed from: e */
    public boolean m190482e(T t14) {
        T t15;
        T[] tArr = this.f242654e;
        int i14 = this.f242651b;
        int iM190478c = m190478c(t14.hashCode()) & i14;
        T t16 = tArr[iM190478c];
        if (t16 == null) {
            return false;
        }
        if (t16.equals(t14)) {
            return m190483f(iM190478c, tArr, i14);
        }
        do {
            iM190478c = (iM190478c + 1) & i14;
            t15 = tArr[iM190478c];
            if (t15 == null) {
                return false;
            }
        } while (!t15.equals(t14));
        return m190483f(iM190478c, tArr, i14);
    }

    /* renamed from: f */
    public boolean m190483f(int i14, T[] tArr, int i15) {
        int i16;
        T t14;
        this.f242652c--;
        while (true) {
            int i17 = i14 + 1;
            while (true) {
                i16 = i17 & i15;
                t14 = tArr[i16];
                if (t14 == null) {
                    tArr[i14] = null;
                    return true;
                }
                int iM190478c = m190478c(t14.hashCode()) & i15;
                if (i14 <= i16) {
                    if (i14 >= iM190478c || iM190478c > i16) {
                        break;
                    }
                    i17 = i16 + 1;
                } else if (i14 < iM190478c || iM190478c <= i16) {
                    i17 = i16 + 1;
                }
            }
            tArr[i14] = t14;
            i14 = i16;
        }
    }

    /* renamed from: g */
    public int m190484g() {
        return this.f242652c;
    }

    public C60991o(int i14) {
        this(i14, 0.75f);
    }

    public C60991o(int i14, float f14) {
        this.f242650a = f14;
        int iM190485a = C60992p.m190485a(i14);
        this.f242651b = iM190485a - 1;
        this.f242653d = (int) (f14 * iM190485a);
        this.f242654e = (T[]) new Object[iM190485a];
    }
}
