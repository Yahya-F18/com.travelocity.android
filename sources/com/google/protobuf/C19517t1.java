package com.google.protobuf;

import com.expedia.bookings.data.SuggestionResultType;
import com.google.android.libraries.places.api.model.PlaceTypes;
import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* compiled from: UnsafeUtil.java */
/* renamed from: com.google.protobuf.t1 */
/* loaded from: classes11.dex */
public final class C19517t1 {

    /* renamed from: a */
    public static final Unsafe f64572a = m54813H();

    /* renamed from: b */
    public static final Class<?> f64573b = C19467d.m54180b();

    /* renamed from: c */
    public static final boolean f64574c = m54846q(Long.TYPE);

    /* renamed from: d */
    public static final boolean f64575d = m54846q(Integer.TYPE);

    /* renamed from: e */
    public static final e f64576e = m54811F();

    /* renamed from: f */
    public static final boolean f64577f = m54829X();

    /* renamed from: g */
    public static final boolean f64578g = m54828W();

    /* renamed from: h */
    public static final long f64579h;

    /* renamed from: i */
    public static final long f64580i;

    /* renamed from: j */
    public static final long f64581j;

    /* renamed from: k */
    public static final long f64582k;

    /* renamed from: l */
    public static final long f64583l;

    /* renamed from: m */
    public static final long f64584m;

    /* renamed from: n */
    public static final long f64585n;

    /* renamed from: o */
    public static final long f64586o;

    /* renamed from: p */
    public static final long f64587p;

    /* renamed from: q */
    public static final long f64588q;

    /* renamed from: r */
    public static final long f64589r;

    /* renamed from: s */
    public static final long f64590s;

    /* renamed from: t */
    public static final long f64591t;

    /* renamed from: u */
    public static final long f64592u;

    /* renamed from: v */
    public static final int f64593v;

    /* renamed from: w */
    public static final boolean f64594w;

    /* compiled from: UnsafeUtil.java */
    /* renamed from: com.google.protobuf.t1$a */
    public class a implements PrivilegedExceptionAction<Unsafe> {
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
    /* renamed from: com.google.protobuf.t1$b */
    public static final class b extends e {
        public b(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.protobuf.C19517t1.e
        /* renamed from: c */
        public void mo54857c(long j14, byte[] bArr, long j15, long j16) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.C19517t1.e
        /* renamed from: d */
        public boolean mo54858d(Object obj, long j14) {
            return C19517t1.f64594w ? C19517t1.m54850u(obj, j14) : C19517t1.m54851v(obj, j14);
        }

        @Override // com.google.protobuf.C19517t1.e
        /* renamed from: e */
        public byte mo54859e(long j14) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.C19517t1.e
        /* renamed from: f */
        public byte mo54860f(Object obj, long j14) {
            return C19517t1.f64594w ? C19517t1.m54854y(obj, j14) : C19517t1.m54855z(obj, j14);
        }

        @Override // com.google.protobuf.C19517t1.e
        /* renamed from: g */
        public double mo54861g(Object obj, long j14) {
            return Double.longBitsToDouble(m54873k(obj, j14));
        }

        @Override // com.google.protobuf.C19517t1.e
        /* renamed from: h */
        public float mo54862h(Object obj, long j14) {
            return Float.intBitsToFloat(m54872i(obj, j14));
        }

        @Override // com.google.protobuf.C19517t1.e
        /* renamed from: j */
        public long mo54863j(long j14) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.C19517t1.e
        /* renamed from: n */
        public void mo54864n(Object obj, long j14, boolean z14) {
            if (C19517t1.f64594w) {
                C19517t1.m54818M(obj, j14, z14);
            } else {
                C19517t1.m54819N(obj, j14, z14);
            }
        }

        @Override // com.google.protobuf.C19517t1.e
        /* renamed from: o */
        public void mo54865o(Object obj, long j14, byte b14) {
            if (C19517t1.f64594w) {
                C19517t1.m54821P(obj, j14, b14);
            } else {
                C19517t1.m54822Q(obj, j14, b14);
            }
        }

        @Override // com.google.protobuf.C19517t1.e
        /* renamed from: p */
        public void mo54866p(Object obj, long j14, double d14) {
            m54877s(obj, j14, Double.doubleToLongBits(d14));
        }

        @Override // com.google.protobuf.C19517t1.e
        /* renamed from: q */
        public void mo54867q(Object obj, long j14, float f14) {
            m54876r(obj, j14, Float.floatToIntBits(f14));
        }

        @Override // com.google.protobuf.C19517t1.e
        /* renamed from: v */
        public boolean mo54868v() {
            return false;
        }
    }

    /* compiled from: UnsafeUtil.java */
    /* renamed from: com.google.protobuf.t1$c */
    public static final class c extends e {
        public c(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.protobuf.C19517t1.e
        /* renamed from: c */
        public void mo54857c(long j14, byte[] bArr, long j15, long j16) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.C19517t1.e
        /* renamed from: d */
        public boolean mo54858d(Object obj, long j14) {
            return C19517t1.f64594w ? C19517t1.m54850u(obj, j14) : C19517t1.m54851v(obj, j14);
        }

        @Override // com.google.protobuf.C19517t1.e
        /* renamed from: e */
        public byte mo54859e(long j14) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.C19517t1.e
        /* renamed from: f */
        public byte mo54860f(Object obj, long j14) {
            return C19517t1.f64594w ? C19517t1.m54854y(obj, j14) : C19517t1.m54855z(obj, j14);
        }

        @Override // com.google.protobuf.C19517t1.e
        /* renamed from: g */
        public double mo54861g(Object obj, long j14) {
            return Double.longBitsToDouble(m54873k(obj, j14));
        }

        @Override // com.google.protobuf.C19517t1.e
        /* renamed from: h */
        public float mo54862h(Object obj, long j14) {
            return Float.intBitsToFloat(m54872i(obj, j14));
        }

        @Override // com.google.protobuf.C19517t1.e
        /* renamed from: j */
        public long mo54863j(long j14) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.C19517t1.e
        /* renamed from: n */
        public void mo54864n(Object obj, long j14, boolean z14) {
            if (C19517t1.f64594w) {
                C19517t1.m54818M(obj, j14, z14);
            } else {
                C19517t1.m54819N(obj, j14, z14);
            }
        }

        @Override // com.google.protobuf.C19517t1.e
        /* renamed from: o */
        public void mo54865o(Object obj, long j14, byte b14) {
            if (C19517t1.f64594w) {
                C19517t1.m54821P(obj, j14, b14);
            } else {
                C19517t1.m54822Q(obj, j14, b14);
            }
        }

        @Override // com.google.protobuf.C19517t1.e
        /* renamed from: p */
        public void mo54866p(Object obj, long j14, double d14) {
            m54877s(obj, j14, Double.doubleToLongBits(d14));
        }

        @Override // com.google.protobuf.C19517t1.e
        /* renamed from: q */
        public void mo54867q(Object obj, long j14, float f14) {
            m54876r(obj, j14, Float.floatToIntBits(f14));
        }

        @Override // com.google.protobuf.C19517t1.e
        /* renamed from: v */
        public boolean mo54868v() {
            return false;
        }
    }

    /* compiled from: UnsafeUtil.java */
    /* renamed from: com.google.protobuf.t1$d */
    public static final class d extends e {
        public d(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.protobuf.C19517t1.e
        /* renamed from: c */
        public void mo54857c(long j14, byte[] bArr, long j15, long j16) {
            this.f64595a.copyMemory((Object) null, j14, bArr, C19517t1.f64579h + j15, j16);
        }

        @Override // com.google.protobuf.C19517t1.e
        /* renamed from: d */
        public boolean mo54858d(Object obj, long j14) {
            return this.f64595a.getBoolean(obj, j14);
        }

        @Override // com.google.protobuf.C19517t1.e
        /* renamed from: e */
        public byte mo54859e(long j14) {
            return this.f64595a.getByte(j14);
        }

        @Override // com.google.protobuf.C19517t1.e
        /* renamed from: f */
        public byte mo54860f(Object obj, long j14) {
            return this.f64595a.getByte(obj, j14);
        }

        @Override // com.google.protobuf.C19517t1.e
        /* renamed from: g */
        public double mo54861g(Object obj, long j14) {
            return this.f64595a.getDouble(obj, j14);
        }

        @Override // com.google.protobuf.C19517t1.e
        /* renamed from: h */
        public float mo54862h(Object obj, long j14) {
            return this.f64595a.getFloat(obj, j14);
        }

        @Override // com.google.protobuf.C19517t1.e
        /* renamed from: j */
        public long mo54863j(long j14) {
            return this.f64595a.getLong(j14);
        }

        @Override // com.google.protobuf.C19517t1.e
        /* renamed from: n */
        public void mo54864n(Object obj, long j14, boolean z14) {
            this.f64595a.putBoolean(obj, j14, z14);
        }

        @Override // com.google.protobuf.C19517t1.e
        /* renamed from: o */
        public void mo54865o(Object obj, long j14, byte b14) {
            this.f64595a.putByte(obj, j14, b14);
        }

        @Override // com.google.protobuf.C19517t1.e
        /* renamed from: p */
        public void mo54866p(Object obj, long j14, double d14) {
            this.f64595a.putDouble(obj, j14, d14);
        }

        @Override // com.google.protobuf.C19517t1.e
        /* renamed from: q */
        public void mo54867q(Object obj, long j14, float f14) {
            this.f64595a.putFloat(obj, j14, f14);
        }

        @Override // com.google.protobuf.C19517t1.e
        /* renamed from: u */
        public boolean mo54869u() {
            if (!super.mo54869u()) {
                return false;
            }
            try {
                Class<?> cls = this.f64595a.getClass();
                Class cls2 = Long.TYPE;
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
                C19517t1.m54816K(th4);
                return false;
            }
        }

        @Override // com.google.protobuf.C19517t1.e
        /* renamed from: v */
        public boolean mo54868v() {
            if (!super.mo54868v()) {
                return false;
            }
            try {
                Class<?> cls = this.f64595a.getClass();
                Class cls2 = Long.TYPE;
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
                C19517t1.m54816K(th4);
                return false;
            }
        }
    }

    /* compiled from: UnsafeUtil.java */
    /* renamed from: com.google.protobuf.t1$e */
    public static abstract class e {

        /* renamed from: a */
        public Unsafe f64595a;

        public e(Unsafe unsafe) {
            this.f64595a = unsafe;
        }

        /* renamed from: a */
        public final int m54870a(Class<?> cls) {
            return this.f64595a.arrayBaseOffset(cls);
        }

        /* renamed from: b */
        public final int m54871b(Class<?> cls) {
            return this.f64595a.arrayIndexScale(cls);
        }

        /* renamed from: c */
        public abstract void mo54857c(long j14, byte[] bArr, long j15, long j16);

        /* renamed from: d */
        public abstract boolean mo54858d(Object obj, long j14);

        /* renamed from: e */
        public abstract byte mo54859e(long j14);

        /* renamed from: f */
        public abstract byte mo54860f(Object obj, long j14);

        /* renamed from: g */
        public abstract double mo54861g(Object obj, long j14);

        /* renamed from: h */
        public abstract float mo54862h(Object obj, long j14);

        /* renamed from: i */
        public final int m54872i(Object obj, long j14) {
            return this.f64595a.getInt(obj, j14);
        }

        /* renamed from: j */
        public abstract long mo54863j(long j14);

        /* renamed from: k */
        public final long m54873k(Object obj, long j14) {
            return this.f64595a.getLong(obj, j14);
        }

        /* renamed from: l */
        public final Object m54874l(Object obj, long j14) {
            return this.f64595a.getObject(obj, j14);
        }

        /* renamed from: m */
        public final long m54875m(Field field) {
            return this.f64595a.objectFieldOffset(field);
        }

        /* renamed from: n */
        public abstract void mo54864n(Object obj, long j14, boolean z14);

        /* renamed from: o */
        public abstract void mo54865o(Object obj, long j14, byte b14);

        /* renamed from: p */
        public abstract void mo54866p(Object obj, long j14, double d14);

        /* renamed from: q */
        public abstract void mo54867q(Object obj, long j14, float f14);

        /* renamed from: r */
        public final void m54876r(Object obj, long j14, int i14) {
            this.f64595a.putInt(obj, j14, i14);
        }

        /* renamed from: s */
        public final void m54877s(Object obj, long j14, long j15) {
            this.f64595a.putLong(obj, j14, j15);
        }

        /* renamed from: t */
        public final void m54878t(Object obj, long j14, Object obj2) {
            this.f64595a.putObject(obj, j14, obj2);
        }

        /* renamed from: u */
        public boolean mo54869u() {
            Unsafe unsafe = this.f64595a;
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
                return true;
            } catch (Throwable th4) {
                C19517t1.m54816K(th4);
                return false;
            }
        }

        /* renamed from: v */
        public boolean mo54868v() {
            Unsafe unsafe = this.f64595a;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("getLong", Object.class, Long.TYPE);
                return C19517t1.m54844o() != null;
            } catch (Throwable th4) {
                C19517t1.m54816K(th4);
                return false;
            }
        }
    }

    static {
        long jM54842m = m54842m(byte[].class);
        f64579h = jM54842m;
        f64580i = m54842m(boolean[].class);
        f64581j = m54843n(boolean[].class);
        f64582k = m54842m(int[].class);
        f64583l = m54843n(int[].class);
        f64584m = m54842m(long[].class);
        f64585n = m54843n(long[].class);
        f64586o = m54842m(float[].class);
        f64587p = m54843n(float[].class);
        f64588q = m54842m(double[].class);
        f64589r = m54843n(double[].class);
        f64590s = m54842m(Object[].class);
        f64591t = m54843n(Object[].class);
        f64592u = m54848s(m54844o());
        f64593v = (int) (jM54842m & 7);
        f64594w = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    /* renamed from: A */
    public static double m54806A(Object obj, long j14) {
        return f64576e.mo54861g(obj, j14);
    }

    /* renamed from: B */
    public static float m54807B(Object obj, long j14) {
        return f64576e.mo54862h(obj, j14);
    }

    /* renamed from: C */
    public static int m54808C(Object obj, long j14) {
        return f64576e.m54872i(obj, j14);
    }

    /* renamed from: D */
    public static long m54809D(long j14) {
        return f64576e.mo54863j(j14);
    }

    /* renamed from: E */
    public static long m54810E(Object obj, long j14) {
        return f64576e.m54873k(obj, j14);
    }

    /* renamed from: F */
    public static e m54811F() {
        Unsafe unsafe = f64572a;
        if (unsafe == null) {
            return null;
        }
        if (!C19467d.m54181c()) {
            return new d(unsafe);
        }
        if (f64574c) {
            return new c(unsafe);
        }
        if (f64575d) {
            return new b(unsafe);
        }
        return null;
    }

    /* renamed from: G */
    public static Object m54812G(Object obj, long j14) {
        return f64576e.m54874l(obj, j14);
    }

    /* renamed from: H */
    public static Unsafe m54813H() {
        try {
            return (Unsafe) AccessController.doPrivileged(new a());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: I */
    public static boolean m54814I() {
        return f64578g;
    }

    /* renamed from: J */
    public static boolean m54815J() {
        return f64577f;
    }

    /* renamed from: K */
    public static void m54816K(Throwable th4) {
        Logger.getLogger(C19517t1.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th4);
    }

    /* renamed from: L */
    public static void m54817L(Object obj, long j14, boolean z14) {
        f64576e.mo54864n(obj, j14, z14);
    }

    /* renamed from: M */
    public static void m54818M(Object obj, long j14, boolean z14) {
        m54821P(obj, j14, z14 ? (byte) 1 : (byte) 0);
    }

    /* renamed from: N */
    public static void m54819N(Object obj, long j14, boolean z14) {
        m54822Q(obj, j14, z14 ? (byte) 1 : (byte) 0);
    }

    /* renamed from: O */
    public static void m54820O(byte[] bArr, long j14, byte b14) {
        f64576e.mo54865o(bArr, f64579h + j14, b14);
    }

    /* renamed from: P */
    public static void m54821P(Object obj, long j14, byte b14) {
        long j15 = (-4) & j14;
        int iM54808C = m54808C(obj, j15);
        int i14 = ((~((int) j14)) & 3) << 3;
        m54825T(obj, j15, ((255 & b14) << i14) | (iM54808C & (~(SuggestionResultType.REGION << i14))));
    }

    /* renamed from: Q */
    public static void m54822Q(Object obj, long j14, byte b14) {
        long j15 = (-4) & j14;
        int i14 = (((int) j14) & 3) << 3;
        m54825T(obj, j15, ((255 & b14) << i14) | (m54808C(obj, j15) & (~(SuggestionResultType.REGION << i14))));
    }

    /* renamed from: R */
    public static void m54823R(Object obj, long j14, double d14) {
        f64576e.mo54866p(obj, j14, d14);
    }

    /* renamed from: S */
    public static void m54824S(Object obj, long j14, float f14) {
        f64576e.mo54867q(obj, j14, f14);
    }

    /* renamed from: T */
    public static void m54825T(Object obj, long j14, int i14) {
        f64576e.m54876r(obj, j14, i14);
    }

    /* renamed from: U */
    public static void m54826U(Object obj, long j14, long j15) {
        f64576e.m54877s(obj, j14, j15);
    }

    /* renamed from: V */
    public static void m54827V(Object obj, long j14, Object obj2) {
        f64576e.m54878t(obj, j14, obj2);
    }

    /* renamed from: W */
    public static boolean m54828W() {
        e eVar = f64576e;
        if (eVar == null) {
            return false;
        }
        return eVar.mo54869u();
    }

    /* renamed from: X */
    public static boolean m54829X() {
        e eVar = f64576e;
        if (eVar == null) {
            return false;
        }
        return eVar.mo54868v();
    }

    /* renamed from: k */
    public static long m54840k(ByteBuffer byteBuffer) {
        return f64576e.m54873k(byteBuffer, f64592u);
    }

    /* renamed from: l */
    public static <T> T m54841l(Class<T> cls) {
        try {
            return (T) f64572a.allocateInstance(cls);
        } catch (InstantiationException e14) {
            throw new IllegalStateException(e14);
        }
    }

    /* renamed from: m */
    public static int m54842m(Class<?> cls) {
        if (f64578g) {
            return f64576e.m54870a(cls);
        }
        return -1;
    }

    /* renamed from: n */
    public static int m54843n(Class<?> cls) {
        if (f64578g) {
            return f64576e.m54871b(cls);
        }
        return -1;
    }

    /* renamed from: o */
    public static Field m54844o() {
        Field fieldM54847r;
        if (C19467d.m54181c() && (fieldM54847r = m54847r(Buffer.class, "effectiveDirectAddress")) != null) {
            return fieldM54847r;
        }
        Field fieldM54847r2 = m54847r(Buffer.class, PlaceTypes.ADDRESS);
        if (fieldM54847r2 == null || fieldM54847r2.getType() != Long.TYPE) {
            return null;
        }
        return fieldM54847r2;
    }

    /* renamed from: p */
    public static void m54845p(long j14, byte[] bArr, long j15, long j16) {
        f64576e.mo54857c(j14, bArr, j15, j16);
    }

    /* renamed from: q */
    public static boolean m54846q(Class<?> cls) {
        if (!C19467d.m54181c()) {
            return false;
        }
        try {
            Class<?> cls2 = f64573b;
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

    /* renamed from: r */
    public static Field m54847r(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: s */
    public static long m54848s(Field field) {
        e eVar;
        if (field == null || (eVar = f64576e) == null) {
            return -1L;
        }
        return eVar.m54875m(field);
    }

    /* renamed from: t */
    public static boolean m54849t(Object obj, long j14) {
        return f64576e.mo54858d(obj, j14);
    }

    /* renamed from: u */
    public static boolean m54850u(Object obj, long j14) {
        return m54854y(obj, j14) != 0;
    }

    /* renamed from: v */
    public static boolean m54851v(Object obj, long j14) {
        return m54855z(obj, j14) != 0;
    }

    /* renamed from: w */
    public static byte m54852w(long j14) {
        return f64576e.mo54859e(j14);
    }

    /* renamed from: x */
    public static byte m54853x(byte[] bArr, long j14) {
        return f64576e.mo54860f(bArr, f64579h + j14);
    }

    /* renamed from: y */
    public static byte m54854y(Object obj, long j14) {
        return (byte) ((m54808C(obj, (-4) & j14) >>> ((int) (((~j14) & 3) << 3))) & SuggestionResultType.REGION);
    }

    /* renamed from: z */
    public static byte m54855z(Object obj, long j14) {
        return (byte) ((m54808C(obj, (-4) & j14) >>> ((int) ((j14 & 3) << 3))) & SuggestionResultType.REGION);
    }
}
