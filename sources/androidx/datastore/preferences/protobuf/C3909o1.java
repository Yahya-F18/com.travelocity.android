package androidx.datastore.preferences.protobuf;

import com.expedia.bookings.data.SuggestionResultType;
import com.google.android.libraries.places.api.model.PlaceTypes;
import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* compiled from: UnsafeUtil.java */
/* renamed from: androidx.datastore.preferences.protobuf.o1 */
/* loaded from: classes.dex */
public final class C3909o1 {

    /* renamed from: a */
    public static final Logger f21636a = Logger.getLogger(C3909o1.class.getName());

    /* renamed from: b */
    public static final Unsafe f21637b = m17591B();

    /* renamed from: c */
    public static final Class<?> f21638c = C3874d.m17114b();

    /* renamed from: d */
    public static final boolean f21639d = m17619m(Long.TYPE);

    /* renamed from: e */
    public static final boolean f21640e = m17619m(Integer.TYPE);

    /* renamed from: f */
    public static final e f21641f = m17632z();

    /* renamed from: g */
    public static final boolean f21642g = m17606Q();

    /* renamed from: h */
    public static final boolean f21643h = m17605P();

    /* renamed from: i */
    public static final long f21644i;

    /* renamed from: j */
    public static final long f21645j;

    /* renamed from: k */
    public static final long f21646k;

    /* renamed from: l */
    public static final long f21647l;

    /* renamed from: m */
    public static final long f21648m;

    /* renamed from: n */
    public static final long f21649n;

    /* renamed from: o */
    public static final long f21650o;

    /* renamed from: p */
    public static final long f21651p;

    /* renamed from: q */
    public static final long f21652q;

    /* renamed from: r */
    public static final long f21653r;

    /* renamed from: s */
    public static final long f21654s;

    /* renamed from: t */
    public static final long f21655t;

    /* renamed from: u */
    public static final long f21656u;

    /* renamed from: v */
    public static final long f21657v;

    /* renamed from: w */
    public static final int f21658w;

    /* renamed from: x */
    public static final boolean f21659x;

    /* compiled from: UnsafeUtil.java */
    /* renamed from: androidx.datastore.preferences.protobuf.o1$a */
    public static class a implements PrivilegedExceptionAction<Unsafe> {
        @Override // java.security.PrivilegedExceptionAction
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unsafe run() throws Exception {
            for (Field field : Unsafe.class.getDeclaredFields()) {
                field.setAccessible(true);
                Object obj = field.get(null);
                if (Unsafe.class.isInstance(obj)) {
                    return (Unsafe) Unsafe.class.cast(obj);
                }
            }
            return null;
        }
    }

    /* compiled from: UnsafeUtil.java */
    /* renamed from: androidx.datastore.preferences.protobuf.o1$b */
    public static final class b extends e {
        public b(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // androidx.datastore.preferences.protobuf.C3909o1.e
        /* renamed from: c */
        public boolean mo17634c(Object obj, long j14) {
            return C3909o1.f21659x ? C3909o1.m17623q(obj, j14) : C3909o1.m17624r(obj, j14);
        }

        @Override // androidx.datastore.preferences.protobuf.C3909o1.e
        /* renamed from: d */
        public byte mo17635d(Object obj, long j14) {
            return C3909o1.f21659x ? C3909o1.m17626t(obj, j14) : C3909o1.m17627u(obj, j14);
        }

        @Override // androidx.datastore.preferences.protobuf.C3909o1.e
        /* renamed from: e */
        public double mo17636e(Object obj, long j14) {
            return Double.longBitsToDouble(m17645h(obj, j14));
        }

        @Override // androidx.datastore.preferences.protobuf.C3909o1.e
        /* renamed from: f */
        public float mo17637f(Object obj, long j14) {
            return Float.intBitsToFloat(m17644g(obj, j14));
        }

        @Override // androidx.datastore.preferences.protobuf.C3909o1.e
        /* renamed from: k */
        public void mo17638k(Object obj, long j14, boolean z14) {
            if (C3909o1.f21659x) {
                C3909o1.m17595F(obj, j14, z14);
            } else {
                C3909o1.m17596G(obj, j14, z14);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.C3909o1.e
        /* renamed from: l */
        public void mo17639l(Object obj, long j14, byte b14) {
            if (C3909o1.f21659x) {
                C3909o1.m17598I(obj, j14, b14);
            } else {
                C3909o1.m17599J(obj, j14, b14);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.C3909o1.e
        /* renamed from: m */
        public void mo17640m(Object obj, long j14, double d14) {
            m17649p(obj, j14, Double.doubleToLongBits(d14));
        }

        @Override // androidx.datastore.preferences.protobuf.C3909o1.e
        /* renamed from: n */
        public void mo17641n(Object obj, long j14, float f14) {
            m17648o(obj, j14, Float.floatToIntBits(f14));
        }
    }

    /* compiled from: UnsafeUtil.java */
    /* renamed from: androidx.datastore.preferences.protobuf.o1$c */
    public static final class c extends e {
        public c(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // androidx.datastore.preferences.protobuf.C3909o1.e
        /* renamed from: c */
        public boolean mo17634c(Object obj, long j14) {
            return C3909o1.f21659x ? C3909o1.m17623q(obj, j14) : C3909o1.m17624r(obj, j14);
        }

        @Override // androidx.datastore.preferences.protobuf.C3909o1.e
        /* renamed from: d */
        public byte mo17635d(Object obj, long j14) {
            return C3909o1.f21659x ? C3909o1.m17626t(obj, j14) : C3909o1.m17627u(obj, j14);
        }

        @Override // androidx.datastore.preferences.protobuf.C3909o1.e
        /* renamed from: e */
        public double mo17636e(Object obj, long j14) {
            return Double.longBitsToDouble(m17645h(obj, j14));
        }

        @Override // androidx.datastore.preferences.protobuf.C3909o1.e
        /* renamed from: f */
        public float mo17637f(Object obj, long j14) {
            return Float.intBitsToFloat(m17644g(obj, j14));
        }

        @Override // androidx.datastore.preferences.protobuf.C3909o1.e
        /* renamed from: k */
        public void mo17638k(Object obj, long j14, boolean z14) {
            if (C3909o1.f21659x) {
                C3909o1.m17595F(obj, j14, z14);
            } else {
                C3909o1.m17596G(obj, j14, z14);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.C3909o1.e
        /* renamed from: l */
        public void mo17639l(Object obj, long j14, byte b14) {
            if (C3909o1.f21659x) {
                C3909o1.m17598I(obj, j14, b14);
            } else {
                C3909o1.m17599J(obj, j14, b14);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.C3909o1.e
        /* renamed from: m */
        public void mo17640m(Object obj, long j14, double d14) {
            m17649p(obj, j14, Double.doubleToLongBits(d14));
        }

        @Override // androidx.datastore.preferences.protobuf.C3909o1.e
        /* renamed from: n */
        public void mo17641n(Object obj, long j14, float f14) {
            m17648o(obj, j14, Float.floatToIntBits(f14));
        }
    }

    /* compiled from: UnsafeUtil.java */
    /* renamed from: androidx.datastore.preferences.protobuf.o1$d */
    public static final class d extends e {
        public d(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // androidx.datastore.preferences.protobuf.C3909o1.e
        /* renamed from: c */
        public boolean mo17634c(Object obj, long j14) {
            return this.f21660a.getBoolean(obj, j14);
        }

        @Override // androidx.datastore.preferences.protobuf.C3909o1.e
        /* renamed from: d */
        public byte mo17635d(Object obj, long j14) {
            return this.f21660a.getByte(obj, j14);
        }

        @Override // androidx.datastore.preferences.protobuf.C3909o1.e
        /* renamed from: e */
        public double mo17636e(Object obj, long j14) {
            return this.f21660a.getDouble(obj, j14);
        }

        @Override // androidx.datastore.preferences.protobuf.C3909o1.e
        /* renamed from: f */
        public float mo17637f(Object obj, long j14) {
            return this.f21660a.getFloat(obj, j14);
        }

        @Override // androidx.datastore.preferences.protobuf.C3909o1.e
        /* renamed from: k */
        public void mo17638k(Object obj, long j14, boolean z14) {
            this.f21660a.putBoolean(obj, j14, z14);
        }

        @Override // androidx.datastore.preferences.protobuf.C3909o1.e
        /* renamed from: l */
        public void mo17639l(Object obj, long j14, byte b14) {
            this.f21660a.putByte(obj, j14, b14);
        }

        @Override // androidx.datastore.preferences.protobuf.C3909o1.e
        /* renamed from: m */
        public void mo17640m(Object obj, long j14, double d14) {
            this.f21660a.putDouble(obj, j14, d14);
        }

        @Override // androidx.datastore.preferences.protobuf.C3909o1.e
        /* renamed from: n */
        public void mo17641n(Object obj, long j14, float f14) {
            this.f21660a.putFloat(obj, j14, f14);
        }
    }

    /* compiled from: UnsafeUtil.java */
    /* renamed from: androidx.datastore.preferences.protobuf.o1$e */
    public static abstract class e {

        /* renamed from: a */
        public Unsafe f21660a;

        public e(Unsafe unsafe) {
            this.f21660a = unsafe;
        }

        /* renamed from: a */
        public final int m17642a(Class<?> cls) {
            return this.f21660a.arrayBaseOffset(cls);
        }

        /* renamed from: b */
        public final int m17643b(Class<?> cls) {
            return this.f21660a.arrayIndexScale(cls);
        }

        /* renamed from: c */
        public abstract boolean mo17634c(Object obj, long j14);

        /* renamed from: d */
        public abstract byte mo17635d(Object obj, long j14);

        /* renamed from: e */
        public abstract double mo17636e(Object obj, long j14);

        /* renamed from: f */
        public abstract float mo17637f(Object obj, long j14);

        /* renamed from: g */
        public final int m17644g(Object obj, long j14) {
            return this.f21660a.getInt(obj, j14);
        }

        /* renamed from: h */
        public final long m17645h(Object obj, long j14) {
            return this.f21660a.getLong(obj, j14);
        }

        /* renamed from: i */
        public final Object m17646i(Object obj, long j14) {
            return this.f21660a.getObject(obj, j14);
        }

        /* renamed from: j */
        public final long m17647j(Field field) {
            return this.f21660a.objectFieldOffset(field);
        }

        /* renamed from: k */
        public abstract void mo17638k(Object obj, long j14, boolean z14);

        /* renamed from: l */
        public abstract void mo17639l(Object obj, long j14, byte b14);

        /* renamed from: m */
        public abstract void mo17640m(Object obj, long j14, double d14);

        /* renamed from: n */
        public abstract void mo17641n(Object obj, long j14, float f14);

        /* renamed from: o */
        public final void m17648o(Object obj, long j14, int i14) {
            this.f21660a.putInt(obj, j14, i14);
        }

        /* renamed from: p */
        public final void m17649p(Object obj, long j14, long j15) {
            this.f21660a.putLong(obj, j14, j15);
        }

        /* renamed from: q */
        public final void m17650q(Object obj, long j14, Object obj2) {
            this.f21660a.putObject(obj, j14, obj2);
        }
    }

    static {
        long jM17616j = m17616j(byte[].class);
        f21644i = jM17616j;
        f21645j = m17616j(boolean[].class);
        f21646k = m17617k(boolean[].class);
        f21647l = m17616j(int[].class);
        f21648m = m17617k(int[].class);
        f21649n = m17616j(long[].class);
        f21650o = m17617k(long[].class);
        f21651p = m17616j(float[].class);
        f21652q = m17617k(float[].class);
        f21653r = m17616j(double[].class);
        f21654s = m17617k(double[].class);
        f21655t = m17616j(Object[].class);
        f21656u = m17617k(Object[].class);
        f21657v = m17621o(m17618l());
        f21658w = (int) (jM17616j & 7);
        f21659x = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    /* renamed from: A */
    public static Object m17590A(Object obj, long j14) {
        return f21641f.m17646i(obj, j14);
    }

    /* renamed from: B */
    public static Unsafe m17591B() {
        try {
            return (Unsafe) AccessController.doPrivileged(new a());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: C */
    public static boolean m17592C() {
        return f21643h;
    }

    /* renamed from: D */
    public static boolean m17593D() {
        return f21642g;
    }

    /* renamed from: E */
    public static void m17594E(Object obj, long j14, boolean z14) {
        f21641f.mo17638k(obj, j14, z14);
    }

    /* renamed from: F */
    public static void m17595F(Object obj, long j14, boolean z14) {
        m17598I(obj, j14, z14 ? (byte) 1 : (byte) 0);
    }

    /* renamed from: G */
    public static void m17596G(Object obj, long j14, boolean z14) {
        m17599J(obj, j14, z14 ? (byte) 1 : (byte) 0);
    }

    /* renamed from: H */
    public static void m17597H(byte[] bArr, long j14, byte b14) {
        f21641f.mo17639l(bArr, f21644i + j14, b14);
    }

    /* renamed from: I */
    public static void m17598I(Object obj, long j14, byte b14) {
        long j15 = (-4) & j14;
        int iM17630x = m17630x(obj, j15);
        int i14 = ((~((int) j14)) & 3) << 3;
        m17602M(obj, j15, ((255 & b14) << i14) | (iM17630x & (~(SuggestionResultType.REGION << i14))));
    }

    /* renamed from: J */
    public static void m17599J(Object obj, long j14, byte b14) {
        long j15 = (-4) & j14;
        int i14 = (((int) j14) & 3) << 3;
        m17602M(obj, j15, ((255 & b14) << i14) | (m17630x(obj, j15) & (~(SuggestionResultType.REGION << i14))));
    }

    /* renamed from: K */
    public static void m17600K(Object obj, long j14, double d14) {
        f21641f.mo17640m(obj, j14, d14);
    }

    /* renamed from: L */
    public static void m17601L(Object obj, long j14, float f14) {
        f21641f.mo17641n(obj, j14, f14);
    }

    /* renamed from: M */
    public static void m17602M(Object obj, long j14, int i14) {
        f21641f.m17648o(obj, j14, i14);
    }

    /* renamed from: N */
    public static void m17603N(Object obj, long j14, long j15) {
        f21641f.m17649p(obj, j14, j15);
    }

    /* renamed from: O */
    public static void m17604O(Object obj, long j14, Object obj2) {
        f21641f.m17650q(obj, j14, obj2);
    }

    /* renamed from: P */
    public static boolean m17605P() {
        Unsafe unsafe = f21637b;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls = unsafe.getClass();
            cls.getMethod("objectFieldOffset", Field.class);
            cls.getMethod("arrayBaseOffset", Class.class);
            cls.getMethod("arrayIndexScale", Class.class);
            Class cls2 = Long.TYPE;
            cls.getMethod("getInt", Object.class, cls2);
            cls.getMethod("putInt", Object.class, cls2, Integer.TYPE);
            cls.getMethod("getLong", Object.class, cls2);
            cls.getMethod("putLong", Object.class, cls2, cls2);
            cls.getMethod("getObject", Object.class, cls2);
            cls.getMethod("putObject", Object.class, cls2, Object.class);
            if (C3874d.m17115c()) {
                return true;
            }
            cls.getMethod("getByte", Object.class, cls2);
            cls.getMethod("putByte", Object.class, cls2, Byte.TYPE);
            cls.getMethod("getBoolean", Object.class, cls2);
            cls.getMethod("putBoolean", Object.class, cls2, Boolean.TYPE);
            cls.getMethod("getFloat", Object.class, cls2);
            cls.getMethod("putFloat", Object.class, cls2, Float.TYPE);
            cls.getMethod("getDouble", Object.class, cls2);
            cls.getMethod("putDouble", Object.class, cls2, Double.TYPE);
            return true;
        } catch (Throwable th4) {
            f21636a.log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th4);
            return false;
        }
    }

    /* renamed from: Q */
    public static boolean m17606Q() {
        Unsafe unsafe = f21637b;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls = unsafe.getClass();
            cls.getMethod("objectFieldOffset", Field.class);
            Class cls2 = Long.TYPE;
            cls.getMethod("getLong", Object.class, cls2);
            if (m17618l() == null) {
                return false;
            }
            if (C3874d.m17115c()) {
                return true;
            }
            cls.getMethod("getByte", cls2);
            cls.getMethod("putByte", cls2, Byte.TYPE);
            cls.getMethod("getInt", cls2);
            cls.getMethod("putInt", cls2, Integer.TYPE);
            cls.getMethod("getLong", cls2);
            cls.getMethod("putLong", cls2, cls2);
            cls.getMethod("copyMemory", cls2, cls2, cls2);
            cls.getMethod("copyMemory", Object.class, cls2, Object.class, cls2, cls2);
            return true;
        } catch (Throwable th4) {
            f21636a.log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th4);
            return false;
        }
    }

    /* renamed from: i */
    public static <T> T m17615i(Class<T> cls) {
        try {
            return (T) f21637b.allocateInstance(cls);
        } catch (InstantiationException e14) {
            throw new IllegalStateException(e14);
        }
    }

    /* renamed from: j */
    public static int m17616j(Class<?> cls) {
        if (f21643h) {
            return f21641f.m17642a(cls);
        }
        return -1;
    }

    /* renamed from: k */
    public static int m17617k(Class<?> cls) {
        if (f21643h) {
            return f21641f.m17643b(cls);
        }
        return -1;
    }

    /* renamed from: l */
    public static Field m17618l() {
        Field fieldM17620n;
        if (C3874d.m17115c() && (fieldM17620n = m17620n(Buffer.class, "effectiveDirectAddress")) != null) {
            return fieldM17620n;
        }
        Field fieldM17620n2 = m17620n(Buffer.class, PlaceTypes.ADDRESS);
        if (fieldM17620n2 == null || fieldM17620n2.getType() != Long.TYPE) {
            return null;
        }
        return fieldM17620n2;
    }

    /* renamed from: m */
    public static boolean m17619m(Class<?> cls) {
        if (!C3874d.m17115c()) {
            return false;
        }
        try {
            Class<?> cls2 = f21638c;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: n */
    public static Field m17620n(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: o */
    public static long m17621o(Field field) {
        e eVar;
        if (field == null || (eVar = f21641f) == null) {
            return -1L;
        }
        return eVar.m17647j(field);
    }

    /* renamed from: p */
    public static boolean m17622p(Object obj, long j14) {
        return f21641f.mo17634c(obj, j14);
    }

    /* renamed from: q */
    public static boolean m17623q(Object obj, long j14) {
        return m17626t(obj, j14) != 0;
    }

    /* renamed from: r */
    public static boolean m17624r(Object obj, long j14) {
        return m17627u(obj, j14) != 0;
    }

    /* renamed from: s */
    public static byte m17625s(byte[] bArr, long j14) {
        return f21641f.mo17635d(bArr, f21644i + j14);
    }

    /* renamed from: t */
    public static byte m17626t(Object obj, long j14) {
        return (byte) ((m17630x(obj, (-4) & j14) >>> ((int) (((~j14) & 3) << 3))) & SuggestionResultType.REGION);
    }

    /* renamed from: u */
    public static byte m17627u(Object obj, long j14) {
        return (byte) ((m17630x(obj, (-4) & j14) >>> ((int) ((j14 & 3) << 3))) & SuggestionResultType.REGION);
    }

    /* renamed from: v */
    public static double m17628v(Object obj, long j14) {
        return f21641f.mo17636e(obj, j14);
    }

    /* renamed from: w */
    public static float m17629w(Object obj, long j14) {
        return f21641f.mo17637f(obj, j14);
    }

    /* renamed from: x */
    public static int m17630x(Object obj, long j14) {
        return f21641f.m17644g(obj, j14);
    }

    /* renamed from: y */
    public static long m17631y(Object obj, long j14) {
        return f21641f.m17645h(obj, j14);
    }

    /* renamed from: z */
    public static e m17632z() {
        Unsafe unsafe = f21637b;
        if (unsafe == null) {
            return null;
        }
        if (!C3874d.m17115c()) {
            return new d(unsafe);
        }
        if (f21639d) {
            return new c(unsafe);
        }
        if (f21640e) {
            return new b(unsafe);
        }
        return null;
    }
}
