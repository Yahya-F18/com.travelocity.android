package ak3;

import java.lang.reflect.Array;

/* compiled from: ArrayBuilders.java */
/* renamed from: ak3.c */
/* loaded from: classes10.dex */
public final class C1258c {

    /* renamed from: a */
    public b f6396a = null;

    /* renamed from: b */
    public c f6397b = null;

    /* renamed from: c */
    public h f6398c = null;

    /* renamed from: d */
    public f f6399d = null;

    /* renamed from: e */
    public g f6400e = null;

    /* renamed from: f */
    public e f6401f = null;

    /* renamed from: g */
    public d f6402g = null;

    /* compiled from: ArrayBuilders.java */
    /* renamed from: ak3.c$a */
    public static class a {

        /* renamed from: a */
        public final /* synthetic */ Class f6403a;

        /* renamed from: b */
        public final /* synthetic */ int f6404b;

        /* renamed from: c */
        public final /* synthetic */ Object f6405c;

        public a(Class cls, int i14, Object obj) {
            this.f6403a = cls;
            this.f6404b = i14;
            this.f6405c = obj;
        }

        public boolean equals(Object obj) throws ArrayIndexOutOfBoundsException, IllegalArgumentException {
            if (obj == this) {
                return true;
            }
            if (!C1263h.m3861H(obj, this.f6403a) || Array.getLength(obj) != this.f6404b) {
                return false;
            }
            for (int i14 = 0; i14 < this.f6404b; i14++) {
                Object obj2 = Array.get(this.f6405c, i14);
                Object obj3 = Array.get(obj, i14);
                if (obj2 != obj3 && obj2 != null && !obj2.equals(obj3)) {
                    return false;
                }
            }
            return true;
        }
    }

    /* compiled from: ArrayBuilders.java */
    /* renamed from: ak3.c$b */
    public static final class b extends AbstractC1275t<boolean[]> {
        @Override // ak3.AbstractC1275t
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final boolean[] mo3842a(int i14) {
            return new boolean[i14];
        }
    }

    /* compiled from: ArrayBuilders.java */
    /* renamed from: ak3.c$c */
    public static final class c extends AbstractC1275t<byte[]> {
        @Override // ak3.AbstractC1275t
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final byte[] mo3842a(int i14) {
            return new byte[i14];
        }
    }

    /* compiled from: ArrayBuilders.java */
    /* renamed from: ak3.c$d */
    public static final class d extends AbstractC1275t<double[]> {
        @Override // ak3.AbstractC1275t
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final double[] mo3842a(int i14) {
            return new double[i14];
        }
    }

    /* compiled from: ArrayBuilders.java */
    /* renamed from: ak3.c$e */
    public static final class e extends AbstractC1275t<float[]> {
        @Override // ak3.AbstractC1275t
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final float[] mo3842a(int i14) {
            return new float[i14];
        }
    }

    /* compiled from: ArrayBuilders.java */
    /* renamed from: ak3.c$f */
    public static final class f extends AbstractC1275t<int[]> {
        @Override // ak3.AbstractC1275t
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final int[] mo3842a(int i14) {
            return new int[i14];
        }
    }

    /* compiled from: ArrayBuilders.java */
    /* renamed from: ak3.c$g */
    public static final class g extends AbstractC1275t<long[]> {
        @Override // ak3.AbstractC1275t
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final long[] mo3842a(int i14) {
            return new long[i14];
        }
    }

    /* compiled from: ArrayBuilders.java */
    /* renamed from: ak3.c$h */
    public static final class h extends AbstractC1275t<short[]> {
        @Override // ak3.AbstractC1275t
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final short[] mo3842a(int i14) {
            return new short[i14];
        }
    }

    /* renamed from: a */
    public static Object m3833a(Object obj) {
        return new a(obj.getClass(), Array.getLength(obj), obj);
    }

    /* renamed from: i */
    public static <T> T[] m3834i(T[] tArr, T t14) {
        int length = tArr.length;
        for (int i14 = 0; i14 < length; i14++) {
            if (tArr[i14] == t14) {
                if (i14 == 0) {
                    return tArr;
                }
                T[] tArr2 = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), length));
                System.arraycopy(tArr, 0, tArr2, 1, i14);
                tArr2[0] = t14;
                int i15 = i14 + 1;
                int i16 = length - i15;
                if (i16 > 0) {
                    System.arraycopy(tArr, i15, tArr2, i15, i16);
                }
                return tArr2;
            }
        }
        T[] tArr3 = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), length + 1));
        if (length > 0) {
            System.arraycopy(tArr, 0, tArr3, 1, length);
        }
        tArr3[0] = t14;
        return tArr3;
    }

    /* renamed from: b */
    public b m3835b() {
        if (this.f6396a == null) {
            this.f6396a = new b();
        }
        return this.f6396a;
    }

    /* renamed from: c */
    public c m3836c() {
        if (this.f6397b == null) {
            this.f6397b = new c();
        }
        return this.f6397b;
    }

    /* renamed from: d */
    public d m3837d() {
        if (this.f6402g == null) {
            this.f6402g = new d();
        }
        return this.f6402g;
    }

    /* renamed from: e */
    public e m3838e() {
        if (this.f6401f == null) {
            this.f6401f = new e();
        }
        return this.f6401f;
    }

    /* renamed from: f */
    public f m3839f() {
        if (this.f6399d == null) {
            this.f6399d = new f();
        }
        return this.f6399d;
    }

    /* renamed from: g */
    public g m3840g() {
        if (this.f6400e == null) {
            this.f6400e = new g();
        }
        return this.f6400e;
    }

    /* renamed from: h */
    public h m3841h() {
        if (this.f6398c == null) {
            this.f6398c = new h();
        }
        return this.f6398c;
    }
}
