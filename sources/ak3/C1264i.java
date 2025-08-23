package ak3;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* compiled from: CompactStringObjectMap.java */
/* renamed from: ak3.i */
/* loaded from: classes10.dex */
public final class C1264i implements Serializable {

    /* renamed from: g */
    public static final C1264i f6423g = new C1264i(1, 0, new Object[4]);
    private static final long serialVersionUID = 1;

    /* renamed from: d */
    public final int f6424d;

    /* renamed from: e */
    public final int f6425e;

    /* renamed from: f */
    public final Object[] f6426f;

    public C1264i(int i14, int i15, Object[] objArr) {
        this.f6424d = i14;
        this.f6425e = i15;
        this.f6426f = objArr;
    }

    /* renamed from: b */
    public static <T> C1264i m3930b(Map<String, T> map) {
        if (map.isEmpty()) {
            return f6423g;
        }
        int iM3931e = m3931e(map.size());
        int i14 = iM3931e - 1;
        int i15 = (iM3931e >> 1) + iM3931e;
        Object[] objArrCopyOf = new Object[i15 * 2];
        int i16 = 0;
        for (Map.Entry<String, T> entry : map.entrySet()) {
            String key = entry.getKey();
            if (key != null) {
                int iHashCode = key.hashCode() & i14;
                int i17 = iHashCode + iHashCode;
                if (objArrCopyOf[i17] != null) {
                    i17 = ((iHashCode >> 1) + iM3931e) << 1;
                    if (objArrCopyOf[i17] != null) {
                        i17 = (i15 << 1) + i16;
                        i16 += 2;
                        if (i17 >= objArrCopyOf.length) {
                            objArrCopyOf = Arrays.copyOf(objArrCopyOf, objArrCopyOf.length + 4);
                        }
                    }
                }
                objArrCopyOf[i17] = key;
                objArrCopyOf[i17 + 1] = entry.getValue();
            }
        }
        return new C1264i(i14, i16, objArrCopyOf);
    }

    /* renamed from: e */
    public static final int m3931e(int i14) {
        if (i14 <= 5) {
            return 8;
        }
        if (i14 <= 12) {
            return 16;
        }
        int i15 = 32;
        while (i15 < i14 + (i14 >> 2)) {
            i15 += i15;
        }
        return i15;
    }

    /* renamed from: a */
    public final Object m3932a(String str, int i14, Object obj) {
        if (obj == null) {
            return null;
        }
        int i15 = this.f6424d + 1;
        int i16 = ((i14 >> 1) + i15) << 1;
        Object obj2 = this.f6426f[i16];
        if (str.equals(obj2)) {
            return this.f6426f[i16 + 1];
        }
        if (obj2 != null) {
            int i17 = (i15 + (i15 >> 1)) << 1;
            int i18 = this.f6425e + i17;
            while (i17 < i18) {
                Object obj3 = this.f6426f[i17];
                if (obj3 == str || str.equals(obj3)) {
                    return this.f6426f[i17 + 1];
                }
                i17 += 2;
            }
        }
        return null;
    }

    /* renamed from: c */
    public Object m3933c(String str) {
        int iHashCode = str.hashCode() & this.f6424d;
        int i14 = iHashCode << 1;
        Object obj = this.f6426f[i14];
        return (obj == str || str.equals(obj)) ? this.f6426f[i14 + 1] : m3932a(str, iHashCode, obj);
    }

    /* renamed from: d */
    public Object m3934d(String str) {
        int length = this.f6426f.length;
        for (int i14 = 0; i14 < length; i14 += 2) {
            Object obj = this.f6426f[i14];
            if (obj != null && ((String) obj).equalsIgnoreCase(str)) {
                return this.f6426f[i14 + 1];
            }
        }
        return null;
    }

    /* renamed from: f */
    public List<String> m3935f() {
        int length = this.f6426f.length;
        ArrayList arrayList = new ArrayList(length >> 2);
        for (int i14 = 0; i14 < length; i14 += 2) {
            Object obj = this.f6426f[i14];
            if (obj != null) {
                arrayList.add((String) obj);
            }
        }
        return arrayList;
    }
}
