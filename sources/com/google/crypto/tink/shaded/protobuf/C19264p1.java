package com.google.crypto.tink.shaded.protobuf;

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
/* renamed from: com.google.crypto.tink.shaded.protobuf.p1 */
/* loaded from: classes10.dex */
public final class C19264p1 {

    /* renamed from: a */
    public static final Logger f63595a = Logger.getLogger(C19264p1.class.getName());

    /* renamed from: b */
    public static final Unsafe f63596b = m52946B();

    /* renamed from: c */
    public static final Class<?> f63597c = C19226d.m52446b();

    /* renamed from: d */
    public static final boolean f63598d = m52974m(Long.TYPE);

    /* renamed from: e */
    public static final boolean f63599e = m52974m(Integer.TYPE);

    /* renamed from: f */
    public static final e f63600f = m52987z();

    /* renamed from: g */
    public static final boolean f63601g = m52961Q();

    /* renamed from: h */
    public static final boolean f63602h = m52960P();

    /* renamed from: i */
    public static final long f63603i;

    /* renamed from: j */
    public static final long f63604j;

    /* renamed from: k */
    public static final long f63605k;

    /* renamed from: l */
    public static final long f63606l;

    /* renamed from: m */
    public static final long f63607m;

    /* renamed from: n */
    public static final long f63608n;

    /* renamed from: o */
    public static final long f63609o;

    /* renamed from: p */
    public static final long f63610p;

    /* renamed from: q */
    public static final long f63611q;

    /* renamed from: r */
    public static final long f63612r;

    /* renamed from: s */
    public static final long f63613s;

    /* renamed from: t */
    public static final long f63614t;

    /* renamed from: u */
    public static final long f63615u;

    /* renamed from: v */
    public static final long f63616v;

    /* renamed from: w */
    public static final int f63617w;

    /* renamed from: x */
    public static final boolean f63618x;

    /* compiled from: UnsafeUtil.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.p1$a */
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
    /* renamed from: com.google.crypto.tink.shaded.protobuf.p1$b */
    public static final class b extends e {
        public b(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C19264p1.e
        /* renamed from: c */
        public boolean mo52989c(Object obj, long j14) {
            return C19264p1.f63618x ? C19264p1.m52978q(obj, j14) : C19264p1.m52979r(obj, j14);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C19264p1.e
        /* renamed from: d */
        public byte mo52990d(Object obj, long j14) {
            return C19264p1.f63618x ? C19264p1.m52981t(obj, j14) : C19264p1.m52982u(obj, j14);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C19264p1.e
        /* renamed from: e */
        public double mo52991e(Object obj, long j14) {
            return Double.longBitsToDouble(m53000h(obj, j14));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C19264p1.e
        /* renamed from: f */
        public float mo52992f(Object obj, long j14) {
            return Float.intBitsToFloat(m52999g(obj, j14));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C19264p1.e
        /* renamed from: k */
        public void mo52993k(Object obj, long j14, boolean z14) {
            if (C19264p1.f63618x) {
                C19264p1.m52950F(obj, j14, z14);
            } else {
                C19264p1.m52951G(obj, j14, z14);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C19264p1.e
        /* renamed from: l */
        public void mo52994l(Object obj, long j14, byte b14) {
            if (C19264p1.f63618x) {
                C19264p1.m52953I(obj, j14, b14);
            } else {
                C19264p1.m52954J(obj, j14, b14);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C19264p1.e
        /* renamed from: m */
        public void mo52995m(Object obj, long j14, double d14) {
            m53004p(obj, j14, Double.doubleToLongBits(d14));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C19264p1.e
        /* renamed from: n */
        public void mo52996n(Object obj, long j14, float f14) {
            m53003o(obj, j14, Float.floatToIntBits(f14));
        }
    }

    /* compiled from: UnsafeUtil.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.p1$c */
    public static final class c extends e {
        public c(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C19264p1.e
        /* renamed from: c */
        public boolean mo52989c(Object obj, long j14) {
            return C19264p1.f63618x ? C19264p1.m52978q(obj, j14) : C19264p1.m52979r(obj, j14);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C19264p1.e
        /* renamed from: d */
        public byte mo52990d(Object obj, long j14) {
            return C19264p1.f63618x ? C19264p1.m52981t(obj, j14) : C19264p1.m52982u(obj, j14);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C19264p1.e
        /* renamed from: e */
        public double mo52991e(Object obj, long j14) {
            return Double.longBitsToDouble(m53000h(obj, j14));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C19264p1.e
        /* renamed from: f */
        public float mo52992f(Object obj, long j14) {
            return Float.intBitsToFloat(m52999g(obj, j14));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C19264p1.e
        /* renamed from: k */
        public void mo52993k(Object obj, long j14, boolean z14) {
            if (C19264p1.f63618x) {
                C19264p1.m52950F(obj, j14, z14);
            } else {
                C19264p1.m52951G(obj, j14, z14);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C19264p1.e
        /* renamed from: l */
        public void mo52994l(Object obj, long j14, byte b14) {
            if (C19264p1.f63618x) {
                C19264p1.m52953I(obj, j14, b14);
            } else {
                C19264p1.m52954J(obj, j14, b14);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C19264p1.e
        /* renamed from: m */
        public void mo52995m(Object obj, long j14, double d14) {
            m53004p(obj, j14, Double.doubleToLongBits(d14));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C19264p1.e
        /* renamed from: n */
        public void mo52996n(Object obj, long j14, float f14) {
            m53003o(obj, j14, Float.floatToIntBits(f14));
        }
    }

    /* compiled from: UnsafeUtil.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.p1$d */
    public static final class d extends e {
        public d(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C19264p1.e
        /* renamed from: c */
        public boolean mo52989c(Object obj, long j14) {
            return this.f63619a.getBoolean(obj, j14);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C19264p1.e
        /* renamed from: d */
        public byte mo52990d(Object obj, long j14) {
            return this.f63619a.getByte(obj, j14);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C19264p1.e
        /* renamed from: e */
        public double mo52991e(Object obj, long j14) {
            return this.f63619a.getDouble(obj, j14);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C19264p1.e
        /* renamed from: f */
        public float mo52992f(Object obj, long j14) {
            return this.f63619a.getFloat(obj, j14);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C19264p1.e
        /* renamed from: k */
        public void mo52993k(Object obj, long j14, boolean z14) {
            this.f63619a.putBoolean(obj, j14, z14);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C19264p1.e
        /* renamed from: l */
        public void mo52994l(Object obj, long j14, byte b14) {
            this.f63619a.putByte(obj, j14, b14);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C19264p1.e
        /* renamed from: m */
        public void mo52995m(Object obj, long j14, double d14) {
            this.f63619a.putDouble(obj, j14, d14);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C19264p1.e
        /* renamed from: n */
        public void mo52996n(Object obj, long j14, float f14) {
            this.f63619a.putFloat(obj, j14, f14);
        }
    }

    /* compiled from: UnsafeUtil.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.p1$e */
    public static abstract class e {

        /* renamed from: a */
        public Unsafe f63619a;

        public e(Unsafe unsafe) {
            this.f63619a = unsafe;
        }

        /* renamed from: a */
        public final int m52997a(Class<?> cls) {
            return this.f63619a.arrayBaseOffset(cls);
        }

        /* renamed from: b */
        public final int m52998b(Class<?> cls) {
            return this.f63619a.arrayIndexScale(cls);
        }

        /* renamed from: c */
        public abstract boolean mo52989c(Object obj, long j14);

        /* renamed from: d */
        public abstract byte mo52990d(Object obj, long j14);

        /* renamed from: e */
        public abstract double mo52991e(Object obj, long j14);

        /* renamed from: f */
        public abstract float mo52992f(Object obj, long j14);

        /* renamed from: g */
        public final int m52999g(Object obj, long j14) {
            return this.f63619a.getInt(obj, j14);
        }

        /* renamed from: h */
        public final long m53000h(Object obj, long j14) {
            return this.f63619a.getLong(obj, j14);
        }

        /* renamed from: i */
        public final Object m53001i(Object obj, long j14) {
            return this.f63619a.getObject(obj, j14);
        }

        /* renamed from: j */
        public final long m53002j(Field field) {
            return this.f63619a.objectFieldOffset(field);
        }

        /* renamed from: k */
        public abstract void mo52993k(Object obj, long j14, boolean z14);

        /* renamed from: l */
        public abstract void mo52994l(Object obj, long j14, byte b14);

        /* renamed from: m */
        public abstract void mo52995m(Object obj, long j14, double d14);

        /* renamed from: n */
        public abstract void mo52996n(Object obj, long j14, float f14);

        /* renamed from: o */
        public final void m53003o(Object obj, long j14, int i14) {
            this.f63619a.putInt(obj, j14, i14);
        }

        /* renamed from: p */
        public final void m53004p(Object obj, long j14, long j15) {
            this.f63619a.putLong(obj, j14, j15);
        }

        /* renamed from: q */
        public final void m53005q(Object obj, long j14, Object obj2) {
            this.f63619a.putObject(obj, j14, obj2);
        }
    }

    static {
        long jM52971j = m52971j(byte[].class);
        f63603i = jM52971j;
        f63604j = m52971j(boolean[].class);
        f63605k = m52972k(boolean[].class);
        f63606l = m52971j(int[].class);
        f63607m = m52972k(int[].class);
        f63608n = m52971j(long[].class);
        f63609o = m52972k(long[].class);
        f63610p = m52971j(float[].class);
        f63611q = m52972k(float[].class);
        f63612r = m52971j(double[].class);
        f63613s = m52972k(double[].class);
        f63614t = m52971j(Object[].class);
        f63615u = m52972k(Object[].class);
        f63616v = m52976o(m52973l());
        f63617w = (int) (jM52971j & 7);
        f63618x = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    /* renamed from: A */
    public static Object m52945A(Object obj, long j14) {
        return f63600f.m53001i(obj, j14);
    }

    /* renamed from: B */
    public static Unsafe m52946B() {
        try {
            return (Unsafe) AccessController.doPrivileged(new a());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: C */
    public static boolean m52947C() {
        return f63602h;
    }

    /* renamed from: D */
    public static boolean m52948D() {
        return f63601g;
    }

    /* renamed from: E */
    public static void m52949E(Object obj, long j14, boolean z14) {
        f63600f.mo52993k(obj, j14, z14);
    }

    /* renamed from: F */
    public static void m52950F(Object obj, long j14, boolean z14) {
        m52953I(obj, j14, z14 ? (byte) 1 : (byte) 0);
    }

    /* renamed from: G */
    public static void m52951G(Object obj, long j14, boolean z14) {
        m52954J(obj, j14, z14 ? (byte) 1 : (byte) 0);
    }

    /* renamed from: H */
    public static void m52952H(byte[] bArr, long j14, byte b14) {
        f63600f.mo52994l(bArr, f63603i + j14, b14);
    }

    /* renamed from: I */
    public static void m52953I(Object obj, long j14, byte b14) {
        long j15 = (-4) & j14;
        int iM52985x = m52985x(obj, j15);
        int i14 = ((~((int) j14)) & 3) << 3;
        m52957M(obj, j15, ((255 & b14) << i14) | (iM52985x & (~(SuggestionResultType.REGION << i14))));
    }

    /* renamed from: J */
    public static void m52954J(Object obj, long j14, byte b14) {
        long j15 = (-4) & j14;
        int i14 = (((int) j14) & 3) << 3;
        m52957M(obj, j15, ((255 & b14) << i14) | (m52985x(obj, j15) & (~(SuggestionResultType.REGION << i14))));
    }

    /* renamed from: K */
    public static void m52955K(Object obj, long j14, double d14) {
        f63600f.mo52995m(obj, j14, d14);
    }

    /* renamed from: L */
    public static void m52956L(Object obj, long j14, float f14) {
        f63600f.mo52996n(obj, j14, f14);
    }

    /* renamed from: M */
    public static void m52957M(Object obj, long j14, int i14) {
        f63600f.m53003o(obj, j14, i14);
    }

    /* renamed from: N */
    public static void m52958N(Object obj, long j14, long j15) {
        f63600f.m53004p(obj, j14, j15);
    }

    /* renamed from: O */
    public static void m52959O(Object obj, long j14, Object obj2) {
        f63600f.m53005q(obj, j14, obj2);
    }

    /* renamed from: P */
    public static boolean m52960P() {
        Unsafe unsafe = f63596b;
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
            if (C19226d.m52447c()) {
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
            f63595a.log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th4);
            return false;
        }
    }

    /* renamed from: Q */
    public static boolean m52961Q() {
        Unsafe unsafe = f63596b;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls = unsafe.getClass();
            cls.getMethod("objectFieldOffset", Field.class);
            Class cls2 = Long.TYPE;
            cls.getMethod("getLong", Object.class, cls2);
            if (m52973l() == null) {
                return false;
            }
            if (C19226d.m52447c()) {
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
            f63595a.log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th4);
            return false;
        }
    }

    /* renamed from: i */
    public static <T> T m52970i(Class<T> cls) {
        try {
            return (T) f63596b.allocateInstance(cls);
        } catch (InstantiationException e14) {
            throw new IllegalStateException(e14);
        }
    }

    /* renamed from: j */
    public static int m52971j(Class<?> cls) {
        if (f63602h) {
            return f63600f.m52997a(cls);
        }
        return -1;
    }

    /* renamed from: k */
    public static int m52972k(Class<?> cls) {
        if (f63602h) {
            return f63600f.m52998b(cls);
        }
        return -1;
    }

    /* renamed from: l */
    public static Field m52973l() {
        Field fieldM52975n;
        if (C19226d.m52447c() && (fieldM52975n = m52975n(Buffer.class, "effectiveDirectAddress")) != null) {
            return fieldM52975n;
        }
        Field fieldM52975n2 = m52975n(Buffer.class, PlaceTypes.ADDRESS);
        if (fieldM52975n2 == null || fieldM52975n2.getType() != Long.TYPE) {
            return null;
        }
        return fieldM52975n2;
    }

    /* renamed from: m */
    public static boolean m52974m(Class<?> cls) {
        if (!C19226d.m52447c()) {
            return false;
        }
        try {
            Class<?> cls2 = f63597c;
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
    public static Field m52975n(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: o */
    public static long m52976o(Field field) {
        e eVar;
        if (field == null || (eVar = f63600f) == null) {
            return -1L;
        }
        return eVar.m53002j(field);
    }

    /* renamed from: p */
    public static boolean m52977p(Object obj, long j14) {
        return f63600f.mo52989c(obj, j14);
    }

    /* renamed from: q */
    public static boolean m52978q(Object obj, long j14) {
        return m52981t(obj, j14) != 0;
    }

    /* renamed from: r */
    public static boolean m52979r(Object obj, long j14) {
        return m52982u(obj, j14) != 0;
    }

    /* renamed from: s */
    public static byte m52980s(byte[] bArr, long j14) {
        return f63600f.mo52990d(bArr, f63603i + j14);
    }

    /* renamed from: t */
    public static byte m52981t(Object obj, long j14) {
        return (byte) ((m52985x(obj, (-4) & j14) >>> ((int) (((~j14) & 3) << 3))) & SuggestionResultType.REGION);
    }

    /* renamed from: u */
    public static byte m52982u(Object obj, long j14) {
        return (byte) ((m52985x(obj, (-4) & j14) >>> ((int) ((j14 & 3) << 3))) & SuggestionResultType.REGION);
    }

    /* renamed from: v */
    public static double m52983v(Object obj, long j14) {
        return f63600f.mo52991e(obj, j14);
    }

    /* renamed from: w */
    public static float m52984w(Object obj, long j14) {
        return f63600f.mo52992f(obj, j14);
    }

    /* renamed from: x */
    public static int m52985x(Object obj, long j14) {
        return f63600f.m52999g(obj, j14);
    }

    /* renamed from: y */
    public static long m52986y(Object obj, long j14) {
        return f63600f.m53000h(obj, j14);
    }

    /* renamed from: z */
    public static e m52987z() {
        Unsafe unsafe = f63596b;
        if (unsafe == null) {
            return null;
        }
        if (!C19226d.m52447c()) {
            return new d(unsafe);
        }
        if (f63598d) {
            return new c(unsafe);
        }
        if (f63599e) {
            return new b(unsafe);
        }
        return null;
    }
}
