package mm3;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Map;

/* compiled from: MoreObjects.java */
/* renamed from: mm3.k */
/* loaded from: classes10.dex */
public final class C52603k {

    /* compiled from: MoreObjects.java */
    /* renamed from: mm3.k$b */
    public static final class b {

        /* renamed from: a */
        public final String f210600a;

        /* renamed from: b */
        public final C89977b f210601b;

        /* renamed from: c */
        public C89977b f210602c;

        /* renamed from: d */
        public boolean f210603d;

        /* renamed from: e */
        public boolean f210604e;

        /* compiled from: MoreObjects.java */
        /* renamed from: mm3.k$b$a */
        public static final class a extends C89977b {
            public a() {
            }
        }

        /* compiled from: MoreObjects.java */
        /* renamed from: mm3.k$b$b, reason: collision with other inner class name */
        public static class C89977b {

            /* renamed from: a */
            public String f210605a;

            /* renamed from: b */
            public Object f210606b;

            /* renamed from: c */
            public C89977b f210607c;
        }

        /* renamed from: l */
        public static boolean m165257l(Object obj) {
            return obj instanceof CharSequence ? ((CharSequence) obj).length() == 0 : obj instanceof Collection ? ((Collection) obj).isEmpty() : obj instanceof Map ? ((Map) obj).isEmpty() : obj instanceof AbstractC52606n ? !((AbstractC52606n) obj).mo165204c() : obj.getClass().isArray() && Array.getLength(obj) == 0;
        }

        /* renamed from: a */
        public b m165258a(String str, double d14) {
            return m165267j(str, String.valueOf(d14));
        }

        /* renamed from: b */
        public b m165259b(String str, int i14) {
            return m165267j(str, String.valueOf(i14));
        }

        /* renamed from: c */
        public b m165260c(String str, long j14) {
            return m165267j(str, String.valueOf(j14));
        }

        /* renamed from: d */
        public b m165261d(String str, Object obj) {
            return m165265h(str, obj);
        }

        /* renamed from: e */
        public b m165262e(String str, boolean z14) {
            return m165267j(str, String.valueOf(z14));
        }

        /* renamed from: f */
        public final C89977b m165263f() {
            C89977b c89977b = new C89977b();
            this.f210602c.f210607c = c89977b;
            this.f210602c = c89977b;
            return c89977b;
        }

        /* renamed from: g */
        public final b m165264g(Object obj) {
            m165263f().f210606b = obj;
            return this;
        }

        /* renamed from: h */
        public final b m165265h(String str, Object obj) {
            C89977b c89977bM165263f = m165263f();
            c89977bM165263f.f210606b = obj;
            c89977bM165263f.f210605a = (String) C52609q.m165296q(str);
            return this;
        }

        /* renamed from: i */
        public final a m165266i() {
            a aVar = new a();
            this.f210602c.f210607c = aVar;
            this.f210602c = aVar;
            return aVar;
        }

        /* renamed from: j */
        public final b m165267j(String str, Object obj) {
            a aVarM165266i = m165266i();
            aVarM165266i.f210606b = obj;
            aVarM165266i.f210605a = (String) C52609q.m165296q(str);
            return this;
        }

        /* renamed from: k */
        public b m165268k(Object obj) {
            return m165264g(obj);
        }

        /* renamed from: m */
        public b m165269m() {
            this.f210603d = true;
            return this;
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0030  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.String toString() {
            /*
                r6 = this;
                boolean r0 = r6.f210603d
                boolean r1 = r6.f210604e
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r3 = 32
                r2.<init>(r3)
                java.lang.String r3 = r6.f210600a
                r2.append(r3)
                r3 = 123(0x7b, float:1.72E-43)
                r2.append(r3)
                mm3.k$b$b r6 = r6.f210601b
                mm3.k$b$b r6 = r6.f210607c
                java.lang.String r3 = ""
            L1b:
                if (r6 == 0) goto L65
                java.lang.Object r4 = r6.f210606b
                boolean r5 = r6 instanceof mm3.C52603k.b.a
                if (r5 != 0) goto L30
                if (r4 != 0) goto L28
                if (r0 != 0) goto L62
                goto L30
            L28:
                if (r1 == 0) goto L30
                boolean r5 = m165257l(r4)
                if (r5 != 0) goto L62
            L30:
                r2.append(r3)
                java.lang.String r3 = r6.f210605a
                if (r3 == 0) goto L3f
                r2.append(r3)
                r3 = 61
                r2.append(r3)
            L3f:
                if (r4 == 0) goto L5d
                java.lang.Class r3 = r4.getClass()
                boolean r3 = r3.isArray()
                if (r3 == 0) goto L5d
                java.lang.Object[] r3 = new java.lang.Object[]{r4}
                java.lang.String r3 = java.util.Arrays.deepToString(r3)
                int r4 = r3.length()
                r5 = 1
                int r4 = r4 - r5
                r2.append(r3, r5, r4)
                goto L60
            L5d:
                r2.append(r4)
            L60:
                java.lang.String r3 = ", "
            L62:
                mm3.k$b$b r6 = r6.f210607c
                goto L1b
            L65:
                r6 = 125(0x7d, float:1.75E-43)
                r2.append(r6)
                java.lang.String r6 = r2.toString()
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: mm3.C52603k.b.toString():java.lang.String");
        }

        public b(String str) {
            C89977b c89977b = new C89977b();
            this.f210601b = c89977b;
            this.f210602c = c89977b;
            this.f210603d = false;
            this.f210604e = false;
            this.f210600a = (String) C52609q.m165296q(str);
        }
    }

    /* renamed from: a */
    public static <T> T m165254a(T t14, T t15) {
        if (t14 != null) {
            return t14;
        }
        if (t15 != null) {
            return t15;
        }
        throw new NullPointerException("Both parameters are null");
    }

    /* renamed from: b */
    public static b m165255b(Class<?> cls) {
        return new b(cls.getSimpleName());
    }

    /* renamed from: c */
    public static b m165256c(Object obj) {
        return new b(obj.getClass().getSimpleName());
    }
}
