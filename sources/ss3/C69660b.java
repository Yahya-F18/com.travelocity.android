package ss3;

/* compiled from: OpenHashSet.java */
/* renamed from: ss3.b */
/* loaded from: classes11.dex */
public final class C69660b<T> {

    /* renamed from: a */
    public final float f279169a;

    /* renamed from: b */
    public int f279170b;

    /* renamed from: c */
    public int f279171c;

    /* renamed from: d */
    public int f279172d;

    /* renamed from: e */
    public T[] f279173e;

    public C69660b() {
        this(16, 0.75f);
    }

    /* renamed from: c */
    public static int m217526c(int i14) {
        int i15 = i14 * (-1640531527);
        return i15 ^ (i15 >>> 16);
    }

    /* renamed from: a */
    public boolean m217527a(T t14) {
        T t15;
        T[] tArr = this.f279173e;
        int i14 = this.f279170b;
        int iM217526c = m217526c(t14.hashCode()) & i14;
        T t16 = tArr[iM217526c];
        if (t16 != null) {
            if (t16.equals(t14)) {
                return false;
            }
            do {
                iM217526c = (iM217526c + 1) & i14;
                t15 = tArr[iM217526c];
                if (t15 == null) {
                }
            } while (!t15.equals(t14));
            return false;
        }
        tArr[iM217526c] = t14;
        int i15 = this.f279171c + 1;
        this.f279171c = i15;
        if (i15 >= this.f279172d) {
            m217529d();
        }
        return true;
    }

    /* renamed from: b */
    public Object[] m217528b() {
        return this.f279173e;
    }

    /* renamed from: d */
    public void m217529d() {
        T t14;
        T[] tArr = this.f279173e;
        int length = tArr.length;
        int i14 = length << 1;
        int i15 = i14 - 1;
        T[] tArr2 = (T[]) new Object[i14];
        int i16 = this.f279171c;
        while (true) {
            int i17 = i16 - 1;
            if (i16 == 0) {
                this.f279170b = i15;
                this.f279172d = (int) (i14 * this.f279169a);
                this.f279173e = tArr2;
                return;
            }
            do {
                length--;
                t14 = tArr[length];
            } while (t14 == null);
            int iM217526c = m217526c(t14.hashCode()) & i15;
            if (tArr2[iM217526c] != null) {
                do {
                    iM217526c = (iM217526c + 1) & i15;
                } while (tArr2[iM217526c] != null);
            }
            tArr2[iM217526c] = tArr[length];
            i16 = i17;
        }
    }

    /* renamed from: e */
    public boolean m217530e(T t14) {
        T t15;
        T[] tArr = this.f279173e;
        int i14 = this.f279170b;
        int iM217526c = m217526c(t14.hashCode()) & i14;
        T t16 = tArr[iM217526c];
        if (t16 == null) {
            return false;
        }
        if (t16.equals(t14)) {
            return m217531f(iM217526c, tArr, i14);
        }
        do {
            iM217526c = (iM217526c + 1) & i14;
            t15 = tArr[iM217526c];
            if (t15 == null) {
                return false;
            }
        } while (!t15.equals(t14));
        return m217531f(iM217526c, tArr, i14);
    }

    /* renamed from: f */
    public boolean m217531f(int i14, T[] tArr, int i15) {
        int i16;
        T t14;
        this.f279171c--;
        while (true) {
            int i17 = i14 + 1;
            while (true) {
                i16 = i17 & i15;
                t14 = tArr[i16];
                if (t14 == null) {
                    tArr[i14] = null;
                    return true;
                }
                int iM217526c = m217526c(t14.hashCode()) & i15;
                if (i14 <= i16) {
                    if (i14 >= iM217526c || iM217526c > i16) {
                        break;
                    }
                    i17 = i16 + 1;
                } else if (i14 < iM217526c || iM217526c <= i16) {
                    i17 = i16 + 1;
                }
            }
            tArr[i14] = t14;
            i14 = i16;
        }
    }

    public C69660b(int i14, float f14) {
        this.f279169a = f14;
        int iM217532a = C69661c.m217532a(i14);
        this.f279170b = iM217532a - 1;
        this.f279172d = (int) (f14 * iM217532a);
        this.f279173e = (T[]) new Object[iM217532a];
    }
}
