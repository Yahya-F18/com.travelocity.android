package ak3;

import java.lang.reflect.Array;
import java.util.List;

/* compiled from: ObjectBuffer.java */
/* renamed from: ak3.s */
/* loaded from: classes10.dex */
public final class C1274s {

    /* renamed from: a */
    public C1270o<Object[]> f6450a;

    /* renamed from: b */
    public C1270o<Object[]> f6451b;

    /* renamed from: c */
    public int f6452c;

    /* renamed from: d */
    public Object[] f6453d;

    /* renamed from: a */
    public final void m3973a(Object obj, int i14, Object[] objArr, int i15) {
        int i16 = 0;
        for (C1270o<Object[]> c1270oM3968b = this.f6450a; c1270oM3968b != null; c1270oM3968b = c1270oM3968b.m3968b()) {
            Object[] objArrM3969c = c1270oM3968b.m3969c();
            int length = objArrM3969c.length;
            System.arraycopy(objArrM3969c, 0, obj, i16, length);
            i16 += length;
        }
        System.arraycopy(objArr, 0, obj, i16, i15);
        int i17 = i16 + i15;
        if (i17 == i14) {
            return;
        }
        throw new IllegalStateException("Should have gotten " + i14 + " entries, got " + i17);
    }

    /* renamed from: b */
    public void m3974b() {
        C1270o<Object[]> c1270o = this.f6451b;
        if (c1270o != null) {
            this.f6453d = c1270o.m3969c();
        }
        this.f6451b = null;
        this.f6450a = null;
        this.f6452c = 0;
    }

    /* renamed from: c */
    public Object[] m3975c(Object[] objArr) {
        C1270o<Object[]> c1270o = new C1270o<>(objArr, null);
        if (this.f6450a == null) {
            this.f6451b = c1270o;
            this.f6450a = c1270o;
        } else {
            this.f6451b.m3967a(c1270o);
            this.f6451b = c1270o;
        }
        int length = objArr.length;
        this.f6452c += length;
        if (length < 16384) {
            length += length;
        } else if (length < 262144) {
            length += length >> 2;
        }
        return new Object[length];
    }

    /* renamed from: d */
    public int m3976d() {
        return this.f6452c;
    }

    /* renamed from: e */
    public void m3977e(Object[] objArr, int i14, List<Object> list) {
        int i15;
        C1270o<Object[]> c1270oM3968b = this.f6450a;
        while (true) {
            i15 = 0;
            if (c1270oM3968b == null) {
                break;
            }
            Object[] objArrM3969c = c1270oM3968b.m3969c();
            int length = objArrM3969c.length;
            while (i15 < length) {
                list.add(objArrM3969c[i15]);
                i15++;
            }
            c1270oM3968b = c1270oM3968b.m3968b();
        }
        while (i15 < i14) {
            list.add(objArr[i15]);
            i15++;
        }
        m3974b();
    }

    /* renamed from: f */
    public Object[] m3978f(Object[] objArr, int i14) {
        int i15 = this.f6452c + i14;
        Object[] objArr2 = new Object[i15];
        m3973a(objArr2, i15, objArr, i14);
        m3974b();
        return objArr2;
    }

    /* renamed from: g */
    public <T> T[] m3979g(Object[] objArr, int i14, Class<T> cls) {
        int i15 = this.f6452c + i14;
        T[] tArr = (T[]) ((Object[]) Array.newInstance((Class<?>) cls, i15));
        m3973a(tArr, i15, objArr, i14);
        m3974b();
        return tArr;
    }

    /* renamed from: h */
    public int m3980h() {
        Object[] objArr = this.f6453d;
        if (objArr == null) {
            return 0;
        }
        return objArr.length;
    }

    /* renamed from: i */
    public Object[] m3981i() {
        m3974b();
        Object[] objArr = this.f6453d;
        if (objArr != null) {
            return objArr;
        }
        Object[] objArr2 = new Object[12];
        this.f6453d = objArr2;
        return objArr2;
    }

    /* renamed from: j */
    public Object[] m3982j(Object[] objArr, int i14) {
        m3974b();
        Object[] objArr2 = this.f6453d;
        if (objArr2 == null || objArr2.length < i14) {
            this.f6453d = new Object[Math.max(12, i14)];
        }
        System.arraycopy(objArr, 0, this.f6453d, 0, i14);
        return this.f6453d;
    }
}
