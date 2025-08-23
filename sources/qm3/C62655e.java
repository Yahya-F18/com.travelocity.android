package qm3;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
import mm3.C52609q;

/* compiled from: Ints.java */
/* renamed from: qm3.e */
/* loaded from: classes10.dex */
public final class C62655e extends AbstractC62656f {

    /* compiled from: Ints.java */
    /* renamed from: qm3.e$a */
    public static class a extends AbstractList<Integer> implements RandomAccess, Serializable {
        private static final long serialVersionUID = 0;

        /* renamed from: d */
        public final int[] f249499d;

        /* renamed from: e */
        public final int f249500e;

        /* renamed from: f */
        public final int f249501f;

        public a(int[] iArr) {
            this(iArr, 0, iArr.length);
        }

        @Override // java.util.AbstractList, java.util.List
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Integer get(int i14) {
            C52609q.m165294o(i14, size());
            return Integer.valueOf(this.f249499d[this.f249500e + i14]);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return (obj instanceof Integer) && C62655e.m194984h(this.f249499d, ((Integer) obj).intValue(), this.f249500e, this.f249501f) != -1;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return super.equals(obj);
            }
            a aVar = (a) obj;
            int size = size();
            if (aVar.size() != size) {
                return false;
            }
            for (int i14 = 0; i14 < size; i14++) {
                if (this.f249499d[this.f249500e + i14] != aVar.f249499d[aVar.f249500e + i14]) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int iM194982f = 1;
            for (int i14 = this.f249500e; i14 < this.f249501f; i14++) {
                iM194982f = (iM194982f * 31) + C62655e.m194982f(this.f249499d[i14]);
            }
            return iM194982f;
        }

        @Override // java.util.AbstractList, java.util.List
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public Integer set(int i14, Integer num) {
            C52609q.m165294o(i14, size());
            int[] iArr = this.f249499d;
            int i15 = this.f249500e;
            int i16 = iArr[i15 + i14];
            iArr[i15 + i14] = ((Integer) C52609q.m165296q(num)).intValue();
            return Integer.valueOf(i16);
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            int iM194984h;
            if (!(obj instanceof Integer) || (iM194984h = C62655e.m194984h(this.f249499d, ((Integer) obj).intValue(), this.f249500e, this.f249501f)) < 0) {
                return -1;
            }
            return iM194984h - this.f249500e;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        /* renamed from: j */
        public int[] m194990j() {
            return Arrays.copyOfRange(this.f249499d, this.f249500e, this.f249501f);
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            int iM194985i;
            if (!(obj instanceof Integer) || (iM194985i = C62655e.m194985i(this.f249499d, ((Integer) obj).intValue(), this.f249500e, this.f249501f)) < 0) {
                return -1;
            }
            return iM194985i - this.f249500e;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f249501f - this.f249500e;
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Integer> subList(int i14, int i15) {
            C52609q.m165301v(i14, i15, size());
            if (i14 == i15) {
                return Collections.EMPTY_LIST;
            }
            int[] iArr = this.f249499d;
            int i16 = this.f249500e;
            return new a(iArr, i14 + i16, i16 + i15);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder sb4 = new StringBuilder(size() * 5);
            sb4.append('[');
            sb4.append(this.f249499d[this.f249500e]);
            int i14 = this.f249500e;
            while (true) {
                i14++;
                if (i14 >= this.f249501f) {
                    sb4.append(']');
                    return sb4.toString();
                }
                sb4.append(", ");
                sb4.append(this.f249499d[i14]);
            }
        }

        public a(int[] iArr, int i14, int i15) {
            this.f249499d = iArr;
            this.f249500e = i14;
            this.f249501f = i15;
        }
    }

    /* renamed from: c */
    public static List<Integer> m194979c(int... iArr) {
        return iArr.length == 0 ? Collections.EMPTY_LIST : new a(iArr);
    }

    /* renamed from: d */
    public static int m194980d(long j14) {
        int i14 = (int) j14;
        C52609q.m165290k(((long) i14) == j14, "Out of range: %s", j14);
        return i14;
    }

    /* renamed from: e */
    public static int m194981e(int i14, int i15, int i16) {
        C52609q.m165288i(i15 <= i16, "min (%s) must be less than or equal to max (%s)", i15, i16);
        return Math.min(Math.max(i14, i15), i16);
    }

    /* renamed from: g */
    public static int m194983g(int[] iArr, int i14) {
        return m194984h(iArr, i14, 0, iArr.length);
    }

    /* renamed from: h */
    public static int m194984h(int[] iArr, int i14, int i15, int i16) {
        while (i15 < i16) {
            if (iArr[i15] == i14) {
                return i15;
            }
            i15++;
        }
        return -1;
    }

    /* renamed from: i */
    public static int m194985i(int[] iArr, int i14, int i15, int i16) {
        for (int i17 = i16 - 1; i17 >= i15; i17--) {
            if (iArr[i17] == i14) {
                return i17;
            }
        }
        return -1;
    }

    /* renamed from: j */
    public static int m194986j(long j14) {
        if (j14 > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (j14 < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j14;
    }

    /* renamed from: k */
    public static int[] m194987k(Collection<? extends Number> collection) {
        if (collection instanceof a) {
            return ((a) collection).m194990j();
        }
        Object[] array = collection.toArray();
        int length = array.length;
        int[] iArr = new int[length];
        for (int i14 = 0; i14 < length; i14++) {
            iArr[i14] = ((Number) C52609q.m165296q(array[i14])).intValue();
        }
        return iArr;
    }

    /* renamed from: f */
    public static int m194982f(int i14) {
        return i14;
    }
}
