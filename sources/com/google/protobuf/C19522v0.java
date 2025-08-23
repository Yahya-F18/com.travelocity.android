package com.google.protobuf;

import com.appsflyer.attribution.RequestError;
import com.expedia.account.presenter.Presenter;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.GuestsPickerUtils;
import com.expedia.bookings.webview.WebViewConstants;
import com.expedia.p125lx.common.MapConstants;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import com.google.android.gms.maps.model.PinConfig;
import com.google.protobuf.AbstractC19479h;
import com.google.protobuf.C19470e;
import com.google.protobuf.C19492l0;
import com.google.protobuf.C19523v1;
import com.google.protobuf.C19531z;
import com.google.protobuf.InterfaceC19526w1;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* compiled from: MessageSchema.java */
/* renamed from: com.google.protobuf.v0 */
/* loaded from: classes11.dex */
public final class C19522v0<T> implements InterfaceC19487j1<T> {

    /* renamed from: r */
    public static final int[] f64668r = new int[0];

    /* renamed from: s */
    public static final Unsafe f64669s = C19517t1.m54813H();

    /* renamed from: a */
    public final int[] f64670a;

    /* renamed from: b */
    public final Object[] f64671b;

    /* renamed from: c */
    public final int f64672c;

    /* renamed from: d */
    public final int f64673d;

    /* renamed from: e */
    public final InterfaceC19513s0 f64674e;

    /* renamed from: f */
    public final boolean f64675f;

    /* renamed from: g */
    public final boolean f64676g;

    /* renamed from: h */
    public final EnumC19469d1 f64677h;

    /* renamed from: i */
    public final boolean f64678i;

    /* renamed from: j */
    public final int[] f64679j;

    /* renamed from: k */
    public final int f64680k;

    /* renamed from: l */
    public final int f64681l;

    /* renamed from: m */
    public final InterfaceC19528x0 f64682m;

    /* renamed from: n */
    public final AbstractC19483i0 f64683n;

    /* renamed from: o */
    public final AbstractC19505p1<?, ?> f64684o;

    /* renamed from: p */
    public final AbstractC19503p<?> f64685p;

    /* renamed from: q */
    public final InterfaceC19498n0 f64686q;

    /* compiled from: MessageSchema.java */
    /* renamed from: com.google.protobuf.v0$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f64687a;

        static {
            int[] iArr = new int[C19523v1.b.values().length];
            f64687a = iArr;
            try {
                iArr[C19523v1.b.f64699m.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f64687a[C19523v1.b.f64703q.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f64687a[C19523v1.b.f64692f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f64687a[C19523v1.b.f64698l.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f64687a[C19523v1.b.f64706t.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f64687a[C19523v1.b.f64697k.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f64687a[C19523v1.b.f64707u.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f64687a[C19523v1.b.f64693g.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f64687a[C19523v1.b.f64705s.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f64687a[C19523v1.b.f64696j.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f64687a[C19523v1.b.f64704r.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f64687a[C19523v1.b.f64694h.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f64687a[C19523v1.b.f64695i.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f64687a[C19523v1.b.f64702p.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f64687a[C19523v1.b.f64708v.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f64687a[C19523v1.b.f64709w.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f64687a[C19523v1.b.f64700n.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    public C19522v0(int[] iArr, Object[] objArr, int i14, int i15, InterfaceC19513s0 interfaceC19513s0, EnumC19469d1 enumC19469d1, boolean z14, int[] iArr2, int i16, int i17, InterfaceC19528x0 interfaceC19528x0, AbstractC19483i0 abstractC19483i0, AbstractC19505p1<?, ?> abstractC19505p1, AbstractC19503p<?> abstractC19503p, InterfaceC19498n0 interfaceC19498n0) {
        this.f64670a = iArr;
        this.f64671b = objArr;
        this.f64672c = i14;
        this.f64673d = i15;
        this.f64676g = interfaceC19513s0 instanceof AbstractC19527x;
        this.f64677h = enumC19469d1;
        this.f64675f = abstractC19503p != null && abstractC19503p.mo54696e(interfaceC19513s0);
        this.f64678i = z14;
        this.f64679j = iArr2;
        this.f64680k = i16;
        this.f64681l = i17;
        this.f64682m = interfaceC19528x0;
        this.f64683n = abstractC19483i0;
        this.f64684o = abstractC19505p1;
        this.f64685p = abstractC19503p;
        this.f64674e = interfaceC19513s0;
        this.f64686q = interfaceC19498n0;
    }

    /* renamed from: A */
    public static boolean m54959A(int i14) {
        return (i14 & 536870912) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: D */
    public static boolean m54960D(Object obj, int i14, InterfaceC19487j1 interfaceC19487j1) {
        return interfaceC19487j1.mo54493b(C19517t1.m54812G(obj, m54968X(i14)));
    }

    /* renamed from: E */
    public static boolean m54961E(int i14) {
        return (i14 & Integer.MIN_VALUE) != 0;
    }

    /* renamed from: H */
    public static boolean m54962H(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC19527x) {
            return ((AbstractC19527x) obj).isMutable();
        }
        return true;
    }

    /* renamed from: K */
    public static boolean m54963K(int i14) {
        return (i14 & 268435456) != 0;
    }

    /* renamed from: L */
    public static <T> long m54964L(T t14, long j14) {
        return C19517t1.m54810E(t14, j14);
    }

    /* renamed from: T */
    public static <T> C19522v0<T> m54965T(Class<T> cls, InterfaceC19507q0 interfaceC19507q0, InterfaceC19528x0 interfaceC19528x0, AbstractC19483i0 abstractC19483i0, AbstractC19505p1<?, ?> abstractC19505p1, AbstractC19503p<?> abstractC19503p, InterfaceC19498n0 interfaceC19498n0) {
        return interfaceC19507q0 instanceof C19478g1 ? m54967V((C19478g1) interfaceC19507q0, interfaceC19528x0, abstractC19483i0, abstractC19505p1, abstractC19503p, interfaceC19498n0) : m54966U((C19499n1) interfaceC19507q0, interfaceC19528x0, abstractC19483i0, abstractC19505p1, abstractC19503p, interfaceC19498n0);
    }

    /* renamed from: U */
    public static <T> C19522v0<T> m54966U(C19499n1 c19499n1, InterfaceC19528x0 interfaceC19528x0, AbstractC19483i0 abstractC19483i0, AbstractC19505p1<?, ?> abstractC19505p1, AbstractC19503p<?> abstractC19503p, InterfaceC19498n0 interfaceC19498n0) {
        C19512s[] c19512sArrM54683e = c19499n1.m54683e();
        if (c19512sArrM54683e.length != 0) {
            C19512s c19512s = c19512sArrM54683e[0];
            throw null;
        }
        int length = c19512sArrM54683e.length;
        int[] iArr = new int[length * 3];
        Object[] objArr = new Object[length * 2];
        if (c19512sArrM54683e.length > 0) {
            C19512s c19512s2 = c19512sArrM54683e[0];
            throw null;
        }
        int[] iArrM54682d = c19499n1.m54682d();
        if (iArrM54682d == null) {
            iArrM54682d = f64668r;
        }
        if (c19512sArrM54683e.length > 0) {
            C19512s c19512s3 = c19512sArrM54683e[0];
            throw null;
        }
        int[] iArr2 = f64668r;
        int[] iArr3 = f64668r;
        int[] iArr4 = new int[iArrM54682d.length + iArr2.length + iArr3.length];
        System.arraycopy(iArrM54682d, 0, iArr4, 0, iArrM54682d.length);
        System.arraycopy(iArr2, 0, iArr4, iArrM54682d.length, iArr2.length);
        System.arraycopy(iArr3, 0, iArr4, iArrM54682d.length + iArr2.length, iArr3.length);
        return new C19522v0<>(iArr, objArr, 0, 0, c19499n1.mo54267b(), c19499n1.mo54268c(), true, iArr4, iArrM54682d.length, iArrM54682d.length + iArr2.length, interfaceC19528x0, abstractC19483i0, abstractC19505p1, abstractC19503p, interfaceC19498n0);
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0375  */
    /* renamed from: V */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static <T> com.google.protobuf.C19522v0<T> m54967V(com.google.protobuf.C19478g1 r33, com.google.protobuf.InterfaceC19528x0 r34, com.google.protobuf.AbstractC19483i0 r35, com.google.protobuf.AbstractC19505p1<?, ?> r36, com.google.protobuf.AbstractC19503p<?> r37, com.google.protobuf.InterfaceC19498n0 r38) {
        /*
            Method dump skipped, instructions count: 1008
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C19522v0.m54967V(com.google.protobuf.g1, com.google.protobuf.x0, com.google.protobuf.i0, com.google.protobuf.p1, com.google.protobuf.p, com.google.protobuf.n0):com.google.protobuf.v0");
    }

    /* renamed from: X */
    public static long m54968X(int i14) {
        return i14 & 1048575;
    }

    /* renamed from: Y */
    public static <T> boolean m54969Y(T t14, long j14) {
        return ((Boolean) C19517t1.m54812G(t14, j14)).booleanValue();
    }

    /* renamed from: Z */
    public static <T> double m54970Z(T t14, long j14) {
        return ((Double) C19517t1.m54812G(t14, j14)).doubleValue();
    }

    /* renamed from: a0 */
    public static <T> float m54971a0(T t14, long j14) {
        return ((Float) C19517t1.m54812G(t14, j14)).floatValue();
    }

    /* renamed from: b0 */
    public static <T> int m54972b0(T t14, long j14) {
        return ((Integer) C19517t1.m54812G(t14, j14)).intValue();
    }

    /* renamed from: c0 */
    public static <T> long m54973c0(T t14, long j14) {
        return ((Long) C19517t1.m54812G(t14, j14)).longValue();
    }

    /* renamed from: l */
    public static <T> boolean m54974l(T t14, long j14) {
        return C19517t1.m54849t(t14, j14);
    }

    /* renamed from: m */
    public static void m54975m(Object obj) {
        if (m54962H(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + obj);
    }

    /* renamed from: o0 */
    public static Field m54976o0(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    /* renamed from: p */
    public static <T> double m54977p(T t14, long j14) {
        return C19517t1.m54806A(t14, j14);
    }

    /* renamed from: t */
    public static <T> float m54978t(T t14, long j14) {
        return C19517t1.m54807B(t14, j14);
    }

    /* renamed from: u0 */
    public static int m54979u0(int i14) {
        return (i14 & 267386880) >>> 20;
    }

    /* renamed from: x */
    public static C19508q1 m54980x(Object obj) {
        AbstractC19527x abstractC19527x = (AbstractC19527x) obj;
        C19508q1 c19508q1 = abstractC19527x.unknownFields;
        if (c19508q1 != C19508q1.m54725c()) {
            return c19508q1;
        }
        C19508q1 c19508q1M54729o = C19508q1.m54729o();
        abstractC19527x.unknownFields = c19508q1M54729o;
        return c19508q1M54729o;
    }

    /* renamed from: z */
    public static <T> int m54981z(T t14, long j14) {
        return C19517t1.m54808C(t14, j14);
    }

    /* renamed from: A0 */
    public final <UT, UB> void m54982A0(AbstractC19505p1<UT, UB> abstractC19505p1, T t14, InterfaceC19526w1 interfaceC19526w1) throws IOException {
        abstractC19505p1.mo54724t(abstractC19505p1.mo54711g(t14), interfaceC19526w1);
    }

    /* renamed from: B */
    public final boolean m54983B(T t14, int i14) {
        boolean zEquals;
        int iM55003j0 = m55003j0(i14);
        long j14 = 1048575 & iM55003j0;
        if (j14 != 1048575) {
            return ((1 << (iM55003j0 >>> 20)) & C19517t1.m54808C(t14, j14)) != 0;
        }
        int iM55021v0 = m55021v0(i14);
        long jM54968X = m54968X(iM55021v0);
        switch (m54979u0(iM55021v0)) {
            case 0:
                return Double.doubleToRawLongBits(C19517t1.m54806A(t14, jM54968X)) != 0;
            case 1:
                return Float.floatToRawIntBits(C19517t1.m54807B(t14, jM54968X)) != 0;
            case 2:
                return C19517t1.m54810E(t14, jM54968X) != 0;
            case 3:
                return C19517t1.m54810E(t14, jM54968X) != 0;
            case 4:
                return C19517t1.m54808C(t14, jM54968X) != 0;
            case 5:
                return C19517t1.m54810E(t14, jM54968X) != 0;
            case 6:
                return C19517t1.m54808C(t14, jM54968X) != 0;
            case 7:
                return C19517t1.m54849t(t14, jM54968X);
            case 8:
                Object objM54812G = C19517t1.m54812G(t14, jM54968X);
                if (objM54812G instanceof String) {
                    zEquals = ((String) objM54812G).isEmpty();
                    break;
                } else {
                    if (!(objM54812G instanceof AbstractC19479h)) {
                        throw new IllegalArgumentException();
                    }
                    zEquals = AbstractC19479h.f64410e.equals(objM54812G);
                    break;
                }
            case 9:
                return C19517t1.m54812G(t14, jM54968X) != null;
            case 10:
                zEquals = AbstractC19479h.f64410e.equals(C19517t1.m54812G(t14, jM54968X));
                break;
            case 11:
                return C19517t1.m54808C(t14, jM54968X) != 0;
            case 12:
                return C19517t1.m54808C(t14, jM54968X) != 0;
            case 13:
                return C19517t1.m54808C(t14, jM54968X) != 0;
            case 14:
                return C19517t1.m54810E(t14, jM54968X) != 0;
            case 15:
                return C19517t1.m54808C(t14, jM54968X) != 0;
            case 16:
                return C19517t1.m54810E(t14, jM54968X) != 0;
            case 17:
                return C19517t1.m54812G(t14, jM54968X) != null;
            default:
                throw new IllegalArgumentException();
        }
        return !zEquals;
    }

    /* renamed from: C */
    public final boolean m54984C(T t14, int i14, int i15, int i16, int i17) {
        return i15 == 1048575 ? m54983B(t14, i14) : (i16 & i17) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: F */
    public final <N> boolean m54985F(Object obj, int i14, int i15) {
        List list = (List) C19517t1.m54812G(obj, m54968X(i14));
        if (list.isEmpty()) {
            return true;
        }
        InterfaceC19487j1 interfaceC19487j1M55022w = m55022w(i15);
        for (int i16 = 0; i16 < list.size(); i16++) {
            if (!interfaceC19487j1M55022w.mo54493b(list.get(i16))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [com.google.protobuf.j1] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* renamed from: G */
    public final boolean m54986G(T t14, int i14, int i15) {
        Map<?, ?> mapMo54680g = this.f64686q.mo54680g(C19517t1.m54812G(t14, m54968X(i14)));
        if (mapMo54680g.isEmpty()) {
            return true;
        }
        if (this.f64686q.mo54675b(m55020v(i15)).f64507c.m55031a() != C19523v1.c.MESSAGE) {
            return true;
        }
        ?? M54231c = 0;
        for (Object obj : mapMo54680g.values()) {
            M54231c = M54231c;
            if (M54231c == 0) {
                M54231c = C19472e1.m54229a().m54231c(obj.getClass());
            }
            if (!M54231c.mo54493b(obj)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: I */
    public final boolean m54987I(T t14, T t15, int i14) {
        long jM55003j0 = m55003j0(i14) & 1048575;
        return C19517t1.m54808C(t14, jM55003j0) == C19517t1.m54808C(t15, jM55003j0);
    }

    /* renamed from: J */
    public final boolean m54988J(T t14, int i14, int i15) {
        return C19517t1.m54808C(t14, (long) (m55003j0(i15) & 1048575)) == i14;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    /* renamed from: M */
    public final <UT, UB, ET extends com.google.protobuf.C19515t.b<ET>> void m54989M(com.google.protobuf.AbstractC19505p1<UT, UB> r18, com.google.protobuf.AbstractC19503p<ET> r19, T r20, com.google.protobuf.InterfaceC19481h1 r21, com.google.protobuf.C19500o r22) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 2036
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C19522v0.m54989M(com.google.protobuf.p1, com.google.protobuf.p, java.lang.Object, com.google.protobuf.h1, com.google.protobuf.o):void");
    }

    /* renamed from: N */
    public final <K, V> void m54990N(Object obj, int i14, Object obj2, C19500o c19500o, InterfaceC19481h1 interfaceC19481h1) throws IOException {
        long jM54968X = m54968X(m55021v0(i14));
        Object objM54812G = C19517t1.m54812G(obj, jM54968X);
        if (objM54812G == null) {
            objM54812G = this.f64686q.mo54679f(obj2);
            C19517t1.m54827V(obj, jM54968X, objM54812G);
        } else if (this.f64686q.mo54681h(objM54812G)) {
            Object objMo54679f = this.f64686q.mo54679f(obj2);
            this.f64686q.mo54674a(objMo54679f, objM54812G);
            C19517t1.m54827V(obj, jM54968X, objMo54679f);
            objM54812G = objMo54679f;
        }
        interfaceC19481h1.mo54312I(this.f64686q.mo54678e(objM54812G), this.f64686q.mo54675b(obj2), c19500o);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: O */
    public final void m54991O(T t14, T t15, int i14) {
        if (m54983B(t15, i14)) {
            long jM54968X = m54968X(m55021v0(i14));
            Unsafe unsafe = f64669s;
            Object object = unsafe.getObject(t15, jM54968X);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + m54996W(i14) + " is present but null: " + t15);
            }
            InterfaceC19487j1 interfaceC19487j1M55022w = m55022w(i14);
            if (!m54983B(t14, i14)) {
                if (m54962H(object)) {
                    Object objMo54497f = interfaceC19487j1M55022w.mo54497f();
                    interfaceC19487j1M55022w.mo54492a(objMo54497f, object);
                    unsafe.putObject(t14, jM54968X, objMo54497f);
                } else {
                    unsafe.putObject(t14, jM54968X, object);
                }
                m55011p0(t14, i14);
                return;
            }
            Object object2 = unsafe.getObject(t14, jM54968X);
            if (!m54962H(object2)) {
                Object objMo54497f2 = interfaceC19487j1M55022w.mo54497f();
                interfaceC19487j1M55022w.mo54492a(objMo54497f2, object2);
                unsafe.putObject(t14, jM54968X, objMo54497f2);
                object2 = objMo54497f2;
            }
            interfaceC19487j1M55022w.mo54492a(object2, object);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: P */
    public final void m54992P(T t14, T t15, int i14) {
        int iM54996W = m54996W(i14);
        if (m54988J(t15, iM54996W, i14)) {
            long jM54968X = m54968X(m55021v0(i14));
            Unsafe unsafe = f64669s;
            Object object = unsafe.getObject(t15, jM54968X);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + m54996W(i14) + " is present but null: " + t15);
            }
            InterfaceC19487j1 interfaceC19487j1M55022w = m55022w(i14);
            if (!m54988J(t14, iM54996W, i14)) {
                if (m54962H(object)) {
                    Object objMo54497f = interfaceC19487j1M55022w.mo54497f();
                    interfaceC19487j1M55022w.mo54492a(objMo54497f, object);
                    unsafe.putObject(t14, jM54968X, objMo54497f);
                } else {
                    unsafe.putObject(t14, jM54968X, object);
                }
                m55013q0(t14, iM54996W, i14);
                return;
            }
            Object object2 = unsafe.getObject(t14, jM54968X);
            if (!m54962H(object2)) {
                Object objMo54497f2 = interfaceC19487j1M55022w.mo54497f();
                interfaceC19487j1M55022w.mo54492a(objMo54497f2, object2);
                unsafe.putObject(t14, jM54968X, objMo54497f2);
                object2 = objMo54497f2;
            }
            interfaceC19487j1M55022w.mo54492a(object2, object);
        }
    }

    /* renamed from: Q */
    public final void m54993Q(T t14, T t15, int i14) {
        int iM55021v0 = m55021v0(i14);
        long jM54968X = m54968X(iM55021v0);
        int iM54996W = m54996W(i14);
        switch (m54979u0(iM55021v0)) {
            case 0:
                if (m54983B(t15, i14)) {
                    C19517t1.m54823R(t14, jM54968X, C19517t1.m54806A(t15, jM54968X));
                    m55011p0(t14, i14);
                    break;
                }
                break;
            case 1:
                if (m54983B(t15, i14)) {
                    C19517t1.m54824S(t14, jM54968X, C19517t1.m54807B(t15, jM54968X));
                    m55011p0(t14, i14);
                    break;
                }
                break;
            case 2:
                if (m54983B(t15, i14)) {
                    C19517t1.m54826U(t14, jM54968X, C19517t1.m54810E(t15, jM54968X));
                    m55011p0(t14, i14);
                    break;
                }
                break;
            case 3:
                if (m54983B(t15, i14)) {
                    C19517t1.m54826U(t14, jM54968X, C19517t1.m54810E(t15, jM54968X));
                    m55011p0(t14, i14);
                    break;
                }
                break;
            case 4:
                if (m54983B(t15, i14)) {
                    C19517t1.m54825T(t14, jM54968X, C19517t1.m54808C(t15, jM54968X));
                    m55011p0(t14, i14);
                    break;
                }
                break;
            case 5:
                if (m54983B(t15, i14)) {
                    C19517t1.m54826U(t14, jM54968X, C19517t1.m54810E(t15, jM54968X));
                    m55011p0(t14, i14);
                    break;
                }
                break;
            case 6:
                if (m54983B(t15, i14)) {
                    C19517t1.m54825T(t14, jM54968X, C19517t1.m54808C(t15, jM54968X));
                    m55011p0(t14, i14);
                    break;
                }
                break;
            case 7:
                if (m54983B(t15, i14)) {
                    C19517t1.m54817L(t14, jM54968X, C19517t1.m54849t(t15, jM54968X));
                    m55011p0(t14, i14);
                    break;
                }
                break;
            case 8:
                if (m54983B(t15, i14)) {
                    C19517t1.m54827V(t14, jM54968X, C19517t1.m54812G(t15, jM54968X));
                    m55011p0(t14, i14);
                    break;
                }
                break;
            case 9:
                m54991O(t14, t15, i14);
                break;
            case 10:
                if (m54983B(t15, i14)) {
                    C19517t1.m54827V(t14, jM54968X, C19517t1.m54812G(t15, jM54968X));
                    m55011p0(t14, i14);
                    break;
                }
                break;
            case 11:
                if (m54983B(t15, i14)) {
                    C19517t1.m54825T(t14, jM54968X, C19517t1.m54808C(t15, jM54968X));
                    m55011p0(t14, i14);
                    break;
                }
                break;
            case 12:
                if (m54983B(t15, i14)) {
                    C19517t1.m54825T(t14, jM54968X, C19517t1.m54808C(t15, jM54968X));
                    m55011p0(t14, i14);
                    break;
                }
                break;
            case 13:
                if (m54983B(t15, i14)) {
                    C19517t1.m54825T(t14, jM54968X, C19517t1.m54808C(t15, jM54968X));
                    m55011p0(t14, i14);
                    break;
                }
                break;
            case 14:
                if (m54983B(t15, i14)) {
                    C19517t1.m54826U(t14, jM54968X, C19517t1.m54810E(t15, jM54968X));
                    m55011p0(t14, i14);
                    break;
                }
                break;
            case 15:
                if (m54983B(t15, i14)) {
                    C19517t1.m54825T(t14, jM54968X, C19517t1.m54808C(t15, jM54968X));
                    m55011p0(t14, i14);
                    break;
                }
                break;
            case 16:
                if (m54983B(t15, i14)) {
                    C19517t1.m54826U(t14, jM54968X, C19517t1.m54810E(t15, jM54968X));
                    m55011p0(t14, i14);
                    break;
                }
                break;
            case 17:
                m54991O(t14, t15, i14);
                break;
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case ConnectionResult.API_DISABLED /* 23 */:
            case 24:
            case 25:
            case PinConfig.BITMAP_WIDTH_DP /* 26 */:
            case 27:
            case Constants.MAX_NUMBER_OF_DAYS_SELECTED /* 28 */:
            case 29:
            case 30:
            case 31:
            case 32:
            case WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT /* 33 */:
            case Presenter.FLAG_SKIP_ANIMATION_TIME /* 34 */:
            case PendingPointsDialogFragment.HOTEL_DAYS /* 35 */:
            case 36:
            case PinConfig.BITMAP_LENGTH_DP /* 37 */:
            case 38:
            case 39:
            case 40:
            case RequestError.NO_DEV_KEY /* 41 */:
            case 42:
            case 43:
            case 44:
            case PendingPointsDialogFragment.CRUISE_DAYS /* 45 */:
            case 46:
            case 47:
            case 48:
            case 49:
                this.f64683n.mo54448d(t14, t15, jM54968X);
                break;
            case 50:
                C19493l1.m54579F(this.f64686q, t14, t15, jM54968X);
                break;
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
                if (m54988J(t15, iM54996W, i14)) {
                    C19517t1.m54827V(t14, jM54968X, C19517t1.m54812G(t15, jM54968X));
                    m55013q0(t14, iM54996W, i14);
                    break;
                }
                break;
            case 60:
                m54992P(t14, t15, i14);
                break;
            case Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE /* 61 */:
            case GuestsPickerUtils.MAX_RAIL_SENIORS_AGE /* 62 */:
            case Constants.MERCH_WEB_VIEW_REQUEST_CODE /* 63 */:
            case 64:
            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
            case 66:
            case 67:
                if (m54988J(t15, iM54996W, i14)) {
                    C19517t1.m54827V(t14, jM54968X, C19517t1.m54812G(t15, jM54968X));
                    m55013q0(t14, iM54996W, i14);
                    break;
                }
                break;
            case 68:
                m54992P(t14, t15, i14);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: R */
    public final Object m54994R(T t14, int i14) {
        InterfaceC19487j1 interfaceC19487j1M55022w = m55022w(i14);
        long jM54968X = m54968X(m55021v0(i14));
        if (!m54983B(t14, i14)) {
            return interfaceC19487j1M55022w.mo54497f();
        }
        Object object = f64669s.getObject(t14, jM54968X);
        if (m54962H(object)) {
            return object;
        }
        Object objMo54497f = interfaceC19487j1M55022w.mo54497f();
        if (object != null) {
            interfaceC19487j1M55022w.mo54492a(objMo54497f, object);
        }
        return objMo54497f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: S */
    public final Object m54995S(T t14, int i14, int i15) {
        InterfaceC19487j1 interfaceC19487j1M55022w = m55022w(i15);
        if (!m54988J(t14, i14, i15)) {
            return interfaceC19487j1M55022w.mo54497f();
        }
        Object object = f64669s.getObject(t14, m54968X(m55021v0(i15)));
        if (m54962H(object)) {
            return object;
        }
        Object objMo54497f = interfaceC19487j1M55022w.mo54497f();
        if (object != null) {
            interfaceC19487j1M55022w.mo54492a(objMo54497f, object);
        }
        return objMo54497f;
    }

    /* renamed from: W */
    public final int m54996W(int i14) {
        return this.f64670a[i14];
    }

    @Override // com.google.protobuf.InterfaceC19487j1
    /* renamed from: a */
    public void mo54492a(T t14, T t15) {
        m54975m(t14);
        t15.getClass();
        for (int i14 = 0; i14 < this.f64670a.length; i14 += 3) {
            m54993Q(t14, t15, i14);
        }
        C19493l1.m54580G(this.f64684o, t14, t15);
        if (this.f64675f) {
            C19493l1.m54578E(this.f64685p, t14, t15);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x007c  */
    @Override // com.google.protobuf.InterfaceC19487j1
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean mo54493b(T r15) {
        /*
            r14 = this;
            r0 = 1048575(0xfffff, float:1.469367E-39)
            r1 = 0
            r3 = r0
            r2 = r1
            r4 = r2
        L7:
            int r5 = r14.f64680k
            r6 = 1
            if (r2 >= r5) goto L9c
            int[] r5 = r14.f64679j
            r9 = r5[r2]
            int r5 = r14.m54996W(r9)
            int r13 = r14.m55021v0(r9)
            int[] r7 = r14.f64670a
            int r8 = r9 + 2
            r7 = r7[r8]
            r8 = r7 & r0
            int r7 = r7 >>> 20
            int r12 = r6 << r7
            if (r8 == r3) goto L32
            if (r8 == r0) goto L2f
            sun.misc.Unsafe r3 = com.google.protobuf.C19522v0.f64669s
            long r6 = (long) r8
            int r4 = r3.getInt(r15, r6)
        L2f:
            r11 = r4
            r10 = r8
            goto L34
        L32:
            r10 = r3
            r11 = r4
        L34:
            boolean r3 = m54963K(r13)
            r7 = r14
            r8 = r15
            if (r3 == 0) goto L43
            boolean r14 = r7.m54984C(r8, r9, r10, r11, r12)
            if (r14 != 0) goto L43
            return r1
        L43:
            int r14 = m54979u0(r13)
            r15 = 9
            if (r14 == r15) goto L83
            r15 = 17
            if (r14 == r15) goto L83
            r15 = 27
            if (r14 == r15) goto L7c
            r15 = 60
            if (r14 == r15) goto L6b
            r15 = 68
            if (r14 == r15) goto L6b
            r15 = 49
            if (r14 == r15) goto L7c
            r15 = 50
            if (r14 == r15) goto L64
            goto L94
        L64:
            boolean r14 = r7.m54986G(r8, r13, r9)
            if (r14 != 0) goto L94
            return r1
        L6b:
            boolean r14 = r7.m54988J(r8, r5, r9)
            if (r14 == 0) goto L94
            com.google.protobuf.j1 r14 = r7.m55022w(r9)
            boolean r14 = m54960D(r8, r13, r14)
            if (r14 != 0) goto L94
            return r1
        L7c:
            boolean r14 = r7.m54985F(r8, r13, r9)
            if (r14 != 0) goto L94
            return r1
        L83:
            boolean r14 = r7.m54984C(r8, r9, r10, r11, r12)
            if (r14 == 0) goto L94
            com.google.protobuf.j1 r14 = r7.m55022w(r9)
            boolean r14 = m54960D(r8, r13, r14)
            if (r14 != 0) goto L94
            return r1
        L94:
            int r2 = r2 + 1
            r14 = r7
            r15 = r8
            r3 = r10
            r4 = r11
            goto L7
        L9c:
            r7 = r14
            r8 = r15
            boolean r14 = r7.f64675f
            if (r14 == 0) goto Laf
            com.google.protobuf.p<?> r14 = r7.f64685p
            com.google.protobuf.t r14 = r14.mo54694c(r8)
            boolean r14 = r14.m54794p()
            if (r14 != 0) goto Laf
            return r1
        Laf:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C19522v0.mo54493b(java.lang.Object):boolean");
    }

    @Override // com.google.protobuf.InterfaceC19487j1
    /* renamed from: c */
    public boolean mo54494c(T t14, T t15) {
        int length = this.f64670a.length;
        for (int i14 = 0; i14 < length; i14 += 3) {
            if (!m55012q(t14, t15, i14)) {
                return false;
            }
        }
        if (!this.f64684o.mo54711g(t14).equals(this.f64684o.mo54711g(t15))) {
            return false;
        }
        if (this.f64675f) {
            return this.f64685p.mo54694c(t14).equals(this.f64685p.mo54694c(t15));
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006a  */
    @Override // com.google.protobuf.InterfaceC19487j1
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo54495d(T r8) {
        /*
            r7 = this;
            boolean r0 = m54962H(r8)
            if (r0 != 0) goto L8
            goto L8e
        L8:
            boolean r0 = r8 instanceof com.google.protobuf.AbstractC19527x
            if (r0 == 0) goto L18
            r0 = r8
            com.google.protobuf.x r0 = (com.google.protobuf.AbstractC19527x) r0
            r0.clearMemoizedSerializedSize()
            r0.clearMemoizedHashCode()
            r0.markImmutable()
        L18:
            int[] r0 = r7.f64670a
            int r0 = r0.length
            r1 = 0
        L1c:
            if (r1 >= r0) goto L80
            int r2 = r7.m55021v0(r1)
            long r3 = m54968X(r2)
            int r2 = m54979u0(r2)
            r5 = 9
            if (r2 == r5) goto L6a
            r5 = 60
            if (r2 == r5) goto L52
            r5 = 68
            if (r2 == r5) goto L52
            switch(r2) {
                case 17: goto L6a;
                case 18: goto L4c;
                case 19: goto L4c;
                case 20: goto L4c;
                case 21: goto L4c;
                case 22: goto L4c;
                case 23: goto L4c;
                case 24: goto L4c;
                case 25: goto L4c;
                case 26: goto L4c;
                case 27: goto L4c;
                case 28: goto L4c;
                case 29: goto L4c;
                case 30: goto L4c;
                case 31: goto L4c;
                case 32: goto L4c;
                case 33: goto L4c;
                case 34: goto L4c;
                case 35: goto L4c;
                case 36: goto L4c;
                case 37: goto L4c;
                case 38: goto L4c;
                case 39: goto L4c;
                case 40: goto L4c;
                case 41: goto L4c;
                case 42: goto L4c;
                case 43: goto L4c;
                case 44: goto L4c;
                case 45: goto L4c;
                case 46: goto L4c;
                case 47: goto L4c;
                case 48: goto L4c;
                case 49: goto L4c;
                case 50: goto L3a;
                default: goto L39;
            }
        L39:
            goto L7d
        L3a:
            sun.misc.Unsafe r2 = com.google.protobuf.C19522v0.f64669s
            java.lang.Object r5 = r2.getObject(r8, r3)
            if (r5 == 0) goto L7d
            com.google.protobuf.n0 r6 = r7.f64686q
            java.lang.Object r5 = r6.mo54676c(r5)
            r2.putObject(r8, r3, r5)
            goto L7d
        L4c:
            com.google.protobuf.i0 r2 = r7.f64683n
            r2.mo54447c(r8, r3)
            goto L7d
        L52:
            int r2 = r7.m54996W(r1)
            boolean r2 = r7.m54988J(r8, r2, r1)
            if (r2 == 0) goto L7d
            com.google.protobuf.j1 r2 = r7.m55022w(r1)
            sun.misc.Unsafe r5 = com.google.protobuf.C19522v0.f64669s
            java.lang.Object r3 = r5.getObject(r8, r3)
            r2.mo54495d(r3)
            goto L7d
        L6a:
            boolean r2 = r7.m54983B(r8, r1)
            if (r2 == 0) goto L7d
            com.google.protobuf.j1 r2 = r7.m55022w(r1)
            sun.misc.Unsafe r5 = com.google.protobuf.C19522v0.f64669s
            java.lang.Object r3 = r5.getObject(r8, r3)
            r2.mo54495d(r3)
        L7d:
            int r1 = r1 + 3
            goto L1c
        L80:
            com.google.protobuf.p1<?, ?> r0 = r7.f64684o
            r0.mo54714j(r8)
            boolean r0 = r7.f64675f
            if (r0 == 0) goto L8e
            com.google.protobuf.p<?> r7 = r7.f64685p
            r7.mo54697f(r8)
        L8e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C19522v0.mo54495d(java.lang.Object):void");
    }

    /* renamed from: d0 */
    public final <K, V> int m54997d0(T t14, byte[] bArr, int i14, int i15, int i16, long j14, C19470e.b bVar) throws IOException {
        Unsafe unsafe = f64669s;
        Object objM55020v = m55020v(i16);
        Object object = unsafe.getObject(t14, j14);
        if (this.f64686q.mo54681h(object)) {
            Object objMo54679f = this.f64686q.mo54679f(objM55020v);
            this.f64686q.mo54674a(objMo54679f, object);
            unsafe.putObject(t14, j14, objMo54679f);
            object = objMo54679f;
        }
        return m55008n(bArr, i14, i15, this.f64686q.mo54675b(objM55020v), this.f64686q.mo54678e(object), bVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.protobuf.InterfaceC19487j1
    /* renamed from: e */
    public int mo54496e(T t14) {
        int i14;
        int iM54050j;
        int iM54058r;
        int iM54065y;
        int iM54612i;
        int iM54034V;
        int iM54036X;
        C19522v0<T> c19522v0 = this;
        T t15 = t14;
        Unsafe unsafe = f64669s;
        int i15 = 1048575;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        int i19 = 1048575;
        while (i16 < c19522v0.f64670a.length) {
            int iM55021v0 = c19522v0.m55021v0(i16);
            int iM54979u0 = m54979u0(iM55021v0);
            int iM54996W = c19522v0.m54996W(i16);
            int i24 = c19522v0.f64670a[i16 + 2];
            int i25 = i24 & i15;
            if (iM54979u0 <= 17) {
                if (i25 != i19) {
                    i17 = i25 == i15 ? 0 : unsafe.getInt(t15, i25);
                    i19 = i25;
                }
                i14 = 1 << (i24 >>> 20);
            } else {
                i14 = 0;
            }
            int i26 = i18;
            long jM54968X = m54968X(iM55021v0);
            if (iM54979u0 < EnumC19518u.f64617R.m54879a() || iM54979u0 > EnumC19518u.f64647y0.m54879a()) {
                i25 = 0;
            }
            switch (iM54979u0) {
                case 0:
                    if (c19522v0.m54984C(t15, i16, i19, i17, i14)) {
                        iM54050j = CodedOutputStream.m54050j(iM54996W, MapConstants.DEFAULT_COORDINATE);
                        i18 = i26 + iM54050j;
                        break;
                    }
                    i18 = i26;
                    break;
                case 1:
                    if (c19522v0.m54984C(t15, i16, i19, i17, i14)) {
                        iM54058r = CodedOutputStream.m54058r(iM54996W, 0.0f);
                        i18 = i26 + iM54058r;
                        c19522v0 = this;
                        t15 = t14;
                        break;
                    }
                    c19522v0 = this;
                    t15 = t14;
                    i18 = i26;
                    break;
                case 2:
                    if (c19522v0.m54984C(t15, i16, i19, i17, i14)) {
                        iM54065y = CodedOutputStream.m54065y(iM54996W, unsafe.getLong(t15, jM54968X));
                        i18 = i26 + iM54065y;
                        c19522v0 = this;
                        break;
                    }
                    c19522v0 = this;
                    i18 = i26;
                    break;
                case 3:
                    if (c19522v0.m54984C(t15, i16, i19, i17, i14)) {
                        iM54065y = CodedOutputStream.m54037Y(iM54996W, unsafe.getLong(t15, jM54968X));
                        i18 = i26 + iM54065y;
                        c19522v0 = this;
                        break;
                    }
                    c19522v0 = this;
                    i18 = i26;
                    break;
                case 4:
                    if (c19522v0.m54984C(t15, i16, i19, i17, i14)) {
                        iM54065y = CodedOutputStream.m54063w(iM54996W, unsafe.getInt(t15, jM54968X));
                        i18 = i26 + iM54065y;
                        c19522v0 = this;
                        break;
                    }
                    c19522v0 = this;
                    i18 = i26;
                    break;
                case 5:
                    if (c19522v0.m54984C(t15, i16, i19, i17, i14)) {
                        iM54058r = CodedOutputStream.m54056p(iM54996W, 0L);
                        i18 = i26 + iM54058r;
                        c19522v0 = this;
                        t15 = t14;
                        break;
                    }
                    c19522v0 = this;
                    t15 = t14;
                    i18 = i26;
                    break;
                case 6:
                    if (c19522v0.m54984C(t15, i16, i19, i17, i14)) {
                        iM54058r = CodedOutputStream.m54054n(iM54996W, 0);
                        i18 = i26 + iM54058r;
                        c19522v0 = this;
                        t15 = t14;
                        break;
                    }
                    c19522v0 = this;
                    t15 = t14;
                    i18 = i26;
                    break;
                case 7:
                    if (c19522v0.m54984C(t15, i16, i19, i17, i14)) {
                        iM54058r = CodedOutputStream.m54042e(iM54996W, true);
                        i18 = i26 + iM54058r;
                        c19522v0 = this;
                        t15 = t14;
                        break;
                    }
                    c19522v0 = this;
                    t15 = t14;
                    i18 = i26;
                    break;
                case 8:
                    if (c19522v0.m54984C(t15, i16, i19, i17, i14)) {
                        Object object = unsafe.getObject(t15, jM54968X);
                        iM54065y = object instanceof AbstractC19479h ? CodedOutputStream.m54047h(iM54996W, (AbstractC19479h) object) : CodedOutputStream.m54032T(iM54996W, (String) object);
                        i18 = i26 + iM54065y;
                        c19522v0 = this;
                        break;
                    }
                    c19522v0 = this;
                    i18 = i26;
                    break;
                case 9:
                    if (c19522v0.m54984C(t15, i16, i19, i17, i14)) {
                        iM54050j = C19493l1.m54618o(iM54996W, unsafe.getObject(t15, jM54968X), c19522v0.m55022w(i16));
                        i18 = i26 + iM54050j;
                        break;
                    }
                    i18 = i26;
                    break;
                case 10:
                    if (c19522v0.m54984C(t15, i16, i19, i17, i14)) {
                        iM54065y = CodedOutputStream.m54047h(iM54996W, (AbstractC19479h) unsafe.getObject(t15, jM54968X));
                        i18 = i26 + iM54065y;
                        c19522v0 = this;
                        break;
                    }
                    c19522v0 = this;
                    i18 = i26;
                    break;
                case 11:
                    if (c19522v0.m54984C(t15, i16, i19, i17, i14)) {
                        iM54065y = CodedOutputStream.m54035W(iM54996W, unsafe.getInt(t15, jM54968X));
                        i18 = i26 + iM54065y;
                        c19522v0 = this;
                        break;
                    }
                    c19522v0 = this;
                    i18 = i26;
                    break;
                case 12:
                    if (c19522v0.m54984C(t15, i16, i19, i17, i14)) {
                        iM54065y = CodedOutputStream.m54052l(iM54996W, unsafe.getInt(t15, jM54968X));
                        i18 = i26 + iM54065y;
                        c19522v0 = this;
                        break;
                    }
                    c19522v0 = this;
                    i18 = i26;
                    break;
                case 13:
                    if (c19522v0.m54984C(t15, i16, i19, i17, i14)) {
                        iM54058r = CodedOutputStream.m54024L(iM54996W, 0);
                        i18 = i26 + iM54058r;
                        c19522v0 = this;
                        t15 = t14;
                        break;
                    }
                    c19522v0 = this;
                    t15 = t14;
                    i18 = i26;
                    break;
                case 14:
                    if (c19522v0.m54984C(t15, i16, i19, i17, i14)) {
                        iM54058r = CodedOutputStream.m54026N(iM54996W, 0L);
                        i18 = i26 + iM54058r;
                        c19522v0 = this;
                        t15 = t14;
                        break;
                    }
                    c19522v0 = this;
                    t15 = t14;
                    i18 = i26;
                    break;
                case 15:
                    if (c19522v0.m54984C(t15, i16, i19, i17, i14)) {
                        iM54065y = CodedOutputStream.m54028P(iM54996W, unsafe.getInt(t15, jM54968X));
                        i18 = i26 + iM54065y;
                        c19522v0 = this;
                        break;
                    }
                    c19522v0 = this;
                    i18 = i26;
                    break;
                case 16:
                    if (c19522v0.m54984C(t15, i16, i19, i17, i14)) {
                        iM54065y = CodedOutputStream.m54030R(iM54996W, unsafe.getLong(t15, jM54968X));
                        i18 = i26 + iM54065y;
                        c19522v0 = this;
                        break;
                    }
                    c19522v0 = this;
                    i18 = i26;
                    break;
                case 17:
                    if (c19522v0.m54984C(t15, i16, i19, i17, i14)) {
                        iM54050j = CodedOutputStream.m54060t(iM54996W, (InterfaceC19513s0) unsafe.getObject(t15, jM54968X), c19522v0.m55022w(i16));
                        i18 = i26 + iM54050j;
                        break;
                    }
                    i18 = i26;
                    break;
                case 18:
                    iM54050j = C19493l1.m54611h(iM54996W, (List) unsafe.getObject(t15, jM54968X), false);
                    i18 = i26 + iM54050j;
                    break;
                case 19:
                    iM54050j = C19493l1.m54609f(iM54996W, (List) unsafe.getObject(t15, jM54968X), false);
                    i18 = i26 + iM54050j;
                    break;
                case 20:
                    iM54050j = C19493l1.m54616m(iM54996W, (List) unsafe.getObject(t15, jM54968X), false);
                    i18 = i26 + iM54050j;
                    break;
                case 21:
                    iM54050j = C19493l1.m54627x(iM54996W, (List) unsafe.getObject(t15, jM54968X), false);
                    i18 = i26 + iM54050j;
                    break;
                case 22:
                    iM54050j = C19493l1.m54614k(iM54996W, (List) unsafe.getObject(t15, jM54968X), false);
                    i18 = i26 + iM54050j;
                    break;
                case ConnectionResult.API_DISABLED /* 23 */:
                    iM54050j = C19493l1.m54611h(iM54996W, (List) unsafe.getObject(t15, jM54968X), false);
                    i18 = i26 + iM54050j;
                    break;
                case 24:
                    iM54050j = C19493l1.m54609f(iM54996W, (List) unsafe.getObject(t15, jM54968X), false);
                    i18 = i26 + iM54050j;
                    break;
                case 25:
                    iM54050j = C19493l1.m54600a(iM54996W, (List) unsafe.getObject(t15, jM54968X), false);
                    i18 = i26 + iM54050j;
                    break;
                case PinConfig.BITMAP_WIDTH_DP /* 26 */:
                    iM54050j = C19493l1.m54624u(iM54996W, (List) unsafe.getObject(t15, jM54968X));
                    i18 = i26 + iM54050j;
                    break;
                case 27:
                    iM54050j = C19493l1.m54619p(iM54996W, (List) unsafe.getObject(t15, jM54968X), c19522v0.m55022w(i16));
                    i18 = i26 + iM54050j;
                    break;
                case Constants.MAX_NUMBER_OF_DAYS_SELECTED /* 28 */:
                    iM54050j = C19493l1.m54604c(iM54996W, (List) unsafe.getObject(t15, jM54968X));
                    i18 = i26 + iM54050j;
                    break;
                case 29:
                    iM54050j = C19493l1.m54625v(iM54996W, (List) unsafe.getObject(t15, jM54968X), false);
                    i18 = i26 + iM54050j;
                    break;
                case 30:
                    iM54050j = C19493l1.m54606d(iM54996W, (List) unsafe.getObject(t15, jM54968X), false);
                    i18 = i26 + iM54050j;
                    break;
                case 31:
                    iM54050j = C19493l1.m54609f(iM54996W, (List) unsafe.getObject(t15, jM54968X), false);
                    i18 = i26 + iM54050j;
                    break;
                case 32:
                    iM54050j = C19493l1.m54611h(iM54996W, (List) unsafe.getObject(t15, jM54968X), false);
                    i18 = i26 + iM54050j;
                    break;
                case WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT /* 33 */:
                    iM54050j = C19493l1.m54620q(iM54996W, (List) unsafe.getObject(t15, jM54968X), false);
                    i18 = i26 + iM54050j;
                    break;
                case Presenter.FLAG_SKIP_ANIMATION_TIME /* 34 */:
                    iM54050j = C19493l1.m54622s(iM54996W, (List) unsafe.getObject(t15, jM54968X), false);
                    i18 = i26 + iM54050j;
                    break;
                case PendingPointsDialogFragment.HOTEL_DAYS /* 35 */:
                    iM54612i = C19493l1.m54612i((List) unsafe.getObject(t15, jM54968X));
                    if (iM54612i > 0) {
                        if (c19522v0.f64678i) {
                            unsafe.putInt(t15, i25, iM54612i);
                        }
                        iM54034V = CodedOutputStream.m54034V(iM54996W);
                        iM54036X = CodedOutputStream.m54036X(iM54612i);
                        i18 = i26 + iM54034V + iM54036X + iM54612i;
                        break;
                    }
                    i18 = i26;
                    break;
                case 36:
                    iM54612i = C19493l1.m54610g((List) unsafe.getObject(t15, jM54968X));
                    if (iM54612i > 0) {
                        if (c19522v0.f64678i) {
                            unsafe.putInt(t15, i25, iM54612i);
                        }
                        iM54034V = CodedOutputStream.m54034V(iM54996W);
                        iM54036X = CodedOutputStream.m54036X(iM54612i);
                        i18 = i26 + iM54034V + iM54036X + iM54612i;
                        break;
                    }
                    i18 = i26;
                    break;
                case PinConfig.BITMAP_LENGTH_DP /* 37 */:
                    iM54612i = C19493l1.m54617n((List) unsafe.getObject(t15, jM54968X));
                    if (iM54612i > 0) {
                        if (c19522v0.f64678i) {
                            unsafe.putInt(t15, i25, iM54612i);
                        }
                        iM54034V = CodedOutputStream.m54034V(iM54996W);
                        iM54036X = CodedOutputStream.m54036X(iM54612i);
                        i18 = i26 + iM54034V + iM54036X + iM54612i;
                        break;
                    }
                    i18 = i26;
                    break;
                case 38:
                    iM54612i = C19493l1.m54628y((List) unsafe.getObject(t15, jM54968X));
                    if (iM54612i > 0) {
                        if (c19522v0.f64678i) {
                            unsafe.putInt(t15, i25, iM54612i);
                        }
                        iM54034V = CodedOutputStream.m54034V(iM54996W);
                        iM54036X = CodedOutputStream.m54036X(iM54612i);
                        i18 = i26 + iM54034V + iM54036X + iM54612i;
                        break;
                    }
                    i18 = i26;
                    break;
                case 39:
                    iM54612i = C19493l1.m54615l((List) unsafe.getObject(t15, jM54968X));
                    if (iM54612i > 0) {
                        if (c19522v0.f64678i) {
                            unsafe.putInt(t15, i25, iM54612i);
                        }
                        iM54034V = CodedOutputStream.m54034V(iM54996W);
                        iM54036X = CodedOutputStream.m54036X(iM54612i);
                        i18 = i26 + iM54034V + iM54036X + iM54612i;
                        break;
                    }
                    i18 = i26;
                    break;
                case 40:
                    iM54612i = C19493l1.m54612i((List) unsafe.getObject(t15, jM54968X));
                    if (iM54612i > 0) {
                        if (c19522v0.f64678i) {
                            unsafe.putInt(t15, i25, iM54612i);
                        }
                        iM54034V = CodedOutputStream.m54034V(iM54996W);
                        iM54036X = CodedOutputStream.m54036X(iM54612i);
                        i18 = i26 + iM54034V + iM54036X + iM54612i;
                        break;
                    }
                    i18 = i26;
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    iM54612i = C19493l1.m54610g((List) unsafe.getObject(t15, jM54968X));
                    if (iM54612i > 0) {
                        if (c19522v0.f64678i) {
                            unsafe.putInt(t15, i25, iM54612i);
                        }
                        iM54034V = CodedOutputStream.m54034V(iM54996W);
                        iM54036X = CodedOutputStream.m54036X(iM54612i);
                        i18 = i26 + iM54034V + iM54036X + iM54612i;
                        break;
                    }
                    i18 = i26;
                    break;
                case 42:
                    iM54612i = C19493l1.m54602b((List) unsafe.getObject(t15, jM54968X));
                    if (iM54612i > 0) {
                        if (c19522v0.f64678i) {
                            unsafe.putInt(t15, i25, iM54612i);
                        }
                        iM54034V = CodedOutputStream.m54034V(iM54996W);
                        iM54036X = CodedOutputStream.m54036X(iM54612i);
                        i18 = i26 + iM54034V + iM54036X + iM54612i;
                        break;
                    }
                    i18 = i26;
                    break;
                case 43:
                    iM54612i = C19493l1.m54626w((List) unsafe.getObject(t15, jM54968X));
                    if (iM54612i > 0) {
                        if (c19522v0.f64678i) {
                            unsafe.putInt(t15, i25, iM54612i);
                        }
                        iM54034V = CodedOutputStream.m54034V(iM54996W);
                        iM54036X = CodedOutputStream.m54036X(iM54612i);
                        i18 = i26 + iM54034V + iM54036X + iM54612i;
                        break;
                    }
                    i18 = i26;
                    break;
                case 44:
                    iM54612i = C19493l1.m54608e((List) unsafe.getObject(t15, jM54968X));
                    if (iM54612i > 0) {
                        if (c19522v0.f64678i) {
                            unsafe.putInt(t15, i25, iM54612i);
                        }
                        iM54034V = CodedOutputStream.m54034V(iM54996W);
                        iM54036X = CodedOutputStream.m54036X(iM54612i);
                        i18 = i26 + iM54034V + iM54036X + iM54612i;
                        break;
                    }
                    i18 = i26;
                    break;
                case PendingPointsDialogFragment.CRUISE_DAYS /* 45 */:
                    iM54612i = C19493l1.m54610g((List) unsafe.getObject(t15, jM54968X));
                    if (iM54612i > 0) {
                        if (c19522v0.f64678i) {
                            unsafe.putInt(t15, i25, iM54612i);
                        }
                        iM54034V = CodedOutputStream.m54034V(iM54996W);
                        iM54036X = CodedOutputStream.m54036X(iM54612i);
                        i18 = i26 + iM54034V + iM54036X + iM54612i;
                        break;
                    }
                    i18 = i26;
                    break;
                case 46:
                    iM54612i = C19493l1.m54612i((List) unsafe.getObject(t15, jM54968X));
                    if (iM54612i > 0) {
                        if (c19522v0.f64678i) {
                            unsafe.putInt(t15, i25, iM54612i);
                        }
                        iM54034V = CodedOutputStream.m54034V(iM54996W);
                        iM54036X = CodedOutputStream.m54036X(iM54612i);
                        i18 = i26 + iM54034V + iM54036X + iM54612i;
                        break;
                    }
                    i18 = i26;
                    break;
                case 47:
                    iM54612i = C19493l1.m54621r((List) unsafe.getObject(t15, jM54968X));
                    if (iM54612i > 0) {
                        if (c19522v0.f64678i) {
                            unsafe.putInt(t15, i25, iM54612i);
                        }
                        iM54034V = CodedOutputStream.m54034V(iM54996W);
                        iM54036X = CodedOutputStream.m54036X(iM54612i);
                        i18 = i26 + iM54034V + iM54036X + iM54612i;
                        break;
                    }
                    i18 = i26;
                    break;
                case 48:
                    iM54612i = C19493l1.m54623t((List) unsafe.getObject(t15, jM54968X));
                    if (iM54612i > 0) {
                        if (c19522v0.f64678i) {
                            unsafe.putInt(t15, i25, iM54612i);
                        }
                        iM54034V = CodedOutputStream.m54034V(iM54996W);
                        iM54036X = CodedOutputStream.m54036X(iM54612i);
                        i18 = i26 + iM54034V + iM54036X + iM54612i;
                        break;
                    }
                    i18 = i26;
                    break;
                case 49:
                    iM54050j = C19493l1.m54613j(iM54996W, (List) unsafe.getObject(t15, jM54968X), c19522v0.m55022w(i16));
                    i18 = i26 + iM54050j;
                    break;
                case 50:
                    iM54050j = c19522v0.f64686q.mo54677d(iM54996W, unsafe.getObject(t15, jM54968X), c19522v0.m55020v(i16));
                    i18 = i26 + iM54050j;
                    break;
                case 51:
                    if (c19522v0.m54988J(t15, iM54996W, i16)) {
                        iM54050j = CodedOutputStream.m54050j(iM54996W, MapConstants.DEFAULT_COORDINATE);
                        i18 = i26 + iM54050j;
                        break;
                    }
                    i18 = i26;
                    break;
                case 52:
                    if (c19522v0.m54988J(t15, iM54996W, i16)) {
                        iM54050j = CodedOutputStream.m54058r(iM54996W, 0.0f);
                        i18 = i26 + iM54050j;
                        break;
                    }
                    i18 = i26;
                    break;
                case 53:
                    if (c19522v0.m54988J(t15, iM54996W, i16)) {
                        iM54050j = CodedOutputStream.m54065y(iM54996W, m54973c0(t15, jM54968X));
                        i18 = i26 + iM54050j;
                        break;
                    }
                    i18 = i26;
                    break;
                case 54:
                    if (c19522v0.m54988J(t15, iM54996W, i16)) {
                        iM54050j = CodedOutputStream.m54037Y(iM54996W, m54973c0(t15, jM54968X));
                        i18 = i26 + iM54050j;
                        break;
                    }
                    i18 = i26;
                    break;
                case 55:
                    if (c19522v0.m54988J(t15, iM54996W, i16)) {
                        iM54050j = CodedOutputStream.m54063w(iM54996W, m54972b0(t15, jM54968X));
                        i18 = i26 + iM54050j;
                        break;
                    }
                    i18 = i26;
                    break;
                case 56:
                    if (c19522v0.m54988J(t15, iM54996W, i16)) {
                        iM54050j = CodedOutputStream.m54056p(iM54996W, 0L);
                        i18 = i26 + iM54050j;
                        break;
                    }
                    i18 = i26;
                    break;
                case 57:
                    if (c19522v0.m54988J(t15, iM54996W, i16)) {
                        iM54050j = CodedOutputStream.m54054n(iM54996W, 0);
                        i18 = i26 + iM54050j;
                        break;
                    }
                    i18 = i26;
                    break;
                case 58:
                    if (c19522v0.m54988J(t15, iM54996W, i16)) {
                        iM54050j = CodedOutputStream.m54042e(iM54996W, true);
                        i18 = i26 + iM54050j;
                        break;
                    }
                    i18 = i26;
                    break;
                case 59:
                    if (c19522v0.m54988J(t15, iM54996W, i16)) {
                        Object object2 = unsafe.getObject(t15, jM54968X);
                        iM54050j = object2 instanceof AbstractC19479h ? CodedOutputStream.m54047h(iM54996W, (AbstractC19479h) object2) : CodedOutputStream.m54032T(iM54996W, (String) object2);
                        i18 = i26 + iM54050j;
                        break;
                    }
                    i18 = i26;
                    break;
                case 60:
                    if (c19522v0.m54988J(t15, iM54996W, i16)) {
                        iM54050j = C19493l1.m54618o(iM54996W, unsafe.getObject(t15, jM54968X), c19522v0.m55022w(i16));
                        i18 = i26 + iM54050j;
                        break;
                    }
                    i18 = i26;
                    break;
                case Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE /* 61 */:
                    if (c19522v0.m54988J(t15, iM54996W, i16)) {
                        iM54050j = CodedOutputStream.m54047h(iM54996W, (AbstractC19479h) unsafe.getObject(t15, jM54968X));
                        i18 = i26 + iM54050j;
                        break;
                    }
                    i18 = i26;
                    break;
                case GuestsPickerUtils.MAX_RAIL_SENIORS_AGE /* 62 */:
                    if (c19522v0.m54988J(t15, iM54996W, i16)) {
                        iM54050j = CodedOutputStream.m54035W(iM54996W, m54972b0(t15, jM54968X));
                        i18 = i26 + iM54050j;
                        break;
                    }
                    i18 = i26;
                    break;
                case Constants.MERCH_WEB_VIEW_REQUEST_CODE /* 63 */:
                    if (c19522v0.m54988J(t15, iM54996W, i16)) {
                        iM54050j = CodedOutputStream.m54052l(iM54996W, m54972b0(t15, jM54968X));
                        i18 = i26 + iM54050j;
                        break;
                    }
                    i18 = i26;
                    break;
                case 64:
                    if (c19522v0.m54988J(t15, iM54996W, i16)) {
                        iM54050j = CodedOutputStream.m54024L(iM54996W, 0);
                        i18 = i26 + iM54050j;
                        break;
                    }
                    i18 = i26;
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (c19522v0.m54988J(t15, iM54996W, i16)) {
                        iM54050j = CodedOutputStream.m54026N(iM54996W, 0L);
                        i18 = i26 + iM54050j;
                        break;
                    }
                    i18 = i26;
                    break;
                case 66:
                    if (c19522v0.m54988J(t15, iM54996W, i16)) {
                        iM54050j = CodedOutputStream.m54028P(iM54996W, m54972b0(t15, jM54968X));
                        i18 = i26 + iM54050j;
                        break;
                    }
                    i18 = i26;
                    break;
                case 67:
                    if (c19522v0.m54988J(t15, iM54996W, i16)) {
                        iM54050j = CodedOutputStream.m54030R(iM54996W, m54973c0(t15, jM54968X));
                        i18 = i26 + iM54050j;
                        break;
                    }
                    i18 = i26;
                    break;
                case 68:
                    if (c19522v0.m54988J(t15, iM54996W, i16)) {
                        iM54050j = CodedOutputStream.m54060t(iM54996W, (InterfaceC19513s0) unsafe.getObject(t15, jM54968X), c19522v0.m55022w(i16));
                        i18 = i26 + iM54050j;
                        break;
                    }
                    i18 = i26;
                    break;
                default:
                    i18 = i26;
                    break;
            }
            i16 += 3;
            i15 = 1048575;
        }
        int iM55025y = i18 + c19522v0.m55025y(c19522v0.f64684o, t15);
        return c19522v0.f64675f ? iM55025y + c19522v0.f64685p.mo54694c(t15).m54791l() : iM55025y;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:27:0x009d. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0410 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0422  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x043e  */
    /* renamed from: e0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int m54998e0(T r27, byte[] r28, int r29, int r30, int r31, com.google.protobuf.C19470e.b r32) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C19522v0.m54998e0(java.lang.Object, byte[], int, int, int, com.google.protobuf.e$b):int");
    }

    @Override // com.google.protobuf.InterfaceC19487j1
    /* renamed from: f */
    public T mo54497f() {
        return (T) this.f64682m.mo55047a(this.f64674e);
    }

    /* renamed from: f0 */
    public final int m54999f0(T t14, byte[] bArr, int i14, int i15, int i16, int i17, int i18, int i19, int i24, long j14, int i25, C19470e.b bVar) throws IOException {
        Unsafe unsafe = f64669s;
        long j15 = this.f64670a[i25 + 2] & 1048575;
        switch (i24) {
            case 51:
                if (i18 != 1) {
                    return i14;
                }
                unsafe.putObject(t14, j14, Double.valueOf(C19470e.m54204e(bArr, i14)));
                int i26 = i14 + 8;
                unsafe.putInt(t14, j15, i17);
                return i26;
            case 52:
                if (i18 != 5) {
                    return i14;
                }
                unsafe.putObject(t14, j14, Float.valueOf(C19470e.m54212m(bArr, i14)));
                int i27 = i14 + 4;
                unsafe.putInt(t14, j15, i17);
                return i27;
            case 53:
            case 54:
                if (i18 != 0) {
                    return i14;
                }
                int iM54195M = C19470e.m54195M(bArr, i14, bVar);
                unsafe.putObject(t14, j14, Long.valueOf(bVar.f64382b));
                unsafe.putInt(t14, j15, i17);
                return iM54195M;
            case 55:
            case GuestsPickerUtils.MAX_RAIL_SENIORS_AGE /* 62 */:
                if (i18 != 0) {
                    return i14;
                }
                int iM54192J = C19470e.m54192J(bArr, i14, bVar);
                unsafe.putObject(t14, j14, Integer.valueOf(bVar.f64381a));
                unsafe.putInt(t14, j15, i17);
                return iM54192J;
            case 56:
            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                if (i18 != 1) {
                    return i14;
                }
                unsafe.putObject(t14, j14, Long.valueOf(C19470e.m54210k(bArr, i14)));
                int i28 = i14 + 8;
                unsafe.putInt(t14, j15, i17);
                return i28;
            case 57:
            case 64:
                if (i18 != 5) {
                    return i14;
                }
                unsafe.putObject(t14, j14, Integer.valueOf(C19470e.m54208i(bArr, i14)));
                int i29 = i14 + 4;
                unsafe.putInt(t14, j15, i17);
                return i29;
            case 58:
                if (i18 != 0) {
                    return i14;
                }
                int iM54195M2 = C19470e.m54195M(bArr, i14, bVar);
                unsafe.putObject(t14, j14, Boolean.valueOf(bVar.f64382b != 0));
                unsafe.putInt(t14, j15, i17);
                return iM54195M2;
            case 59:
                if (i18 != 2) {
                    return i14;
                }
                int iM54192J2 = C19470e.m54192J(bArr, i14, bVar);
                int i34 = bVar.f64381a;
                if (i34 == 0) {
                    unsafe.putObject(t14, j14, "");
                } else {
                    if ((i19 & 536870912) != 0 && !C19520u1.m54905t(bArr, iM54192J2, iM54192J2 + i34)) {
                        throw InvalidProtocolBufferException.m54136d();
                    }
                    unsafe.putObject(t14, j14, new String(bArr, iM54192J2, i34, C19531z.f64754b));
                    iM54192J2 += i34;
                }
                unsafe.putInt(t14, j15, i17);
                return iM54192J2;
            case 60:
                if (i18 != 2) {
                    return i14;
                }
                Object objM54995S = m54995S(t14, i17, i25);
                int iM54198P = C19470e.m54198P(objM54995S, m55022w(i25), bArr, i14, i15, bVar);
                m55018t0(t14, i17, i25, objM54995S);
                return iM54198P;
            case Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE /* 61 */:
                if (i18 != 2) {
                    return i14;
                }
                int iM54202c = C19470e.m54202c(bArr, i14, bVar);
                unsafe.putObject(t14, j14, bVar.f64383c);
                unsafe.putInt(t14, j15, i17);
                return iM54202c;
            case Constants.MERCH_WEB_VIEW_REQUEST_CODE /* 63 */:
                if (i18 != 0) {
                    return i14;
                }
                int iM54192J3 = C19470e.m54192J(bArr, i14, bVar);
                int i35 = bVar.f64381a;
                C19531z.e eVarM55019u = m55019u(i25);
                if (eVarM55019u != null && !eVarM55019u.isInRange(i35)) {
                    m54980x(t14).m54744r(i16, Long.valueOf(i35));
                    return iM54192J3;
                }
                unsafe.putObject(t14, j14, Integer.valueOf(i35));
                unsafe.putInt(t14, j15, i17);
                return iM54192J3;
            case 66:
                if (i18 != 0) {
                    return i14;
                }
                int iM54192J4 = C19470e.m54192J(bArr, i14, bVar);
                unsafe.putObject(t14, j14, Integer.valueOf(AbstractC19482i.m54345c(bVar.f64381a)));
                unsafe.putInt(t14, j15, i17);
                return iM54192J4;
            case 67:
                if (i18 != 0) {
                    return i14;
                }
                int iM54195M3 = C19470e.m54195M(bArr, i14, bVar);
                unsafe.putObject(t14, j14, Long.valueOf(AbstractC19482i.m54346d(bVar.f64382b)));
                unsafe.putInt(t14, j15, i17);
                return iM54195M3;
            case 68:
                if (i18 == 3) {
                    Object objM54995S2 = m54995S(t14, i17, i25);
                    int iM54197O = C19470e.m54197O(objM54995S2, m55022w(i25), bArr, i14, i15, (i16 & (-8)) | 4, bVar);
                    m55018t0(t14, i17, i25, objM54995S2);
                    return iM54197O;
                }
                break;
        }
        return i14;
    }

    @Override // com.google.protobuf.InterfaceC19487j1
    /* renamed from: g */
    public int mo54498g(T t14) {
        int i14;
        int iM55064f;
        int length = this.f64670a.length;
        int i15 = 0;
        for (int i16 = 0; i16 < length; i16 += 3) {
            int iM55021v0 = m55021v0(i16);
            int iM54996W = m54996W(i16);
            long jM54968X = m54968X(iM55021v0);
            int iHashCode = 37;
            switch (m54979u0(iM55021v0)) {
                case 0:
                    i14 = i15 * 53;
                    iM55064f = C19531z.m55064f(Double.doubleToLongBits(C19517t1.m54806A(t14, jM54968X)));
                    i15 = i14 + iM55064f;
                    break;
                case 1:
                    i14 = i15 * 53;
                    iM55064f = Float.floatToIntBits(C19517t1.m54807B(t14, jM54968X));
                    i15 = i14 + iM55064f;
                    break;
                case 2:
                    i14 = i15 * 53;
                    iM55064f = C19531z.m55064f(C19517t1.m54810E(t14, jM54968X));
                    i15 = i14 + iM55064f;
                    break;
                case 3:
                    i14 = i15 * 53;
                    iM55064f = C19531z.m55064f(C19517t1.m54810E(t14, jM54968X));
                    i15 = i14 + iM55064f;
                    break;
                case 4:
                    i14 = i15 * 53;
                    iM55064f = C19517t1.m54808C(t14, jM54968X);
                    i15 = i14 + iM55064f;
                    break;
                case 5:
                    i14 = i15 * 53;
                    iM55064f = C19531z.m55064f(C19517t1.m54810E(t14, jM54968X));
                    i15 = i14 + iM55064f;
                    break;
                case 6:
                    i14 = i15 * 53;
                    iM55064f = C19517t1.m54808C(t14, jM54968X);
                    i15 = i14 + iM55064f;
                    break;
                case 7:
                    i14 = i15 * 53;
                    iM55064f = C19531z.m55061c(C19517t1.m54849t(t14, jM54968X));
                    i15 = i14 + iM55064f;
                    break;
                case 8:
                    i14 = i15 * 53;
                    iM55064f = ((String) C19517t1.m54812G(t14, jM54968X)).hashCode();
                    i15 = i14 + iM55064f;
                    break;
                case 9:
                    Object objM54812G = C19517t1.m54812G(t14, jM54968X);
                    if (objM54812G != null) {
                        iHashCode = objM54812G.hashCode();
                    }
                    i15 = (i15 * 53) + iHashCode;
                    break;
                case 10:
                    i14 = i15 * 53;
                    iM55064f = C19517t1.m54812G(t14, jM54968X).hashCode();
                    i15 = i14 + iM55064f;
                    break;
                case 11:
                    i14 = i15 * 53;
                    iM55064f = C19517t1.m54808C(t14, jM54968X);
                    i15 = i14 + iM55064f;
                    break;
                case 12:
                    i14 = i15 * 53;
                    iM55064f = C19517t1.m54808C(t14, jM54968X);
                    i15 = i14 + iM55064f;
                    break;
                case 13:
                    i14 = i15 * 53;
                    iM55064f = C19517t1.m54808C(t14, jM54968X);
                    i15 = i14 + iM55064f;
                    break;
                case 14:
                    i14 = i15 * 53;
                    iM55064f = C19531z.m55064f(C19517t1.m54810E(t14, jM54968X));
                    i15 = i14 + iM55064f;
                    break;
                case 15:
                    i14 = i15 * 53;
                    iM55064f = C19517t1.m54808C(t14, jM54968X);
                    i15 = i14 + iM55064f;
                    break;
                case 16:
                    i14 = i15 * 53;
                    iM55064f = C19531z.m55064f(C19517t1.m54810E(t14, jM54968X));
                    i15 = i14 + iM55064f;
                    break;
                case 17:
                    Object objM54812G2 = C19517t1.m54812G(t14, jM54968X);
                    if (objM54812G2 != null) {
                        iHashCode = objM54812G2.hashCode();
                    }
                    i15 = (i15 * 53) + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case ConnectionResult.API_DISABLED /* 23 */:
                case 24:
                case 25:
                case PinConfig.BITMAP_WIDTH_DP /* 26 */:
                case 27:
                case Constants.MAX_NUMBER_OF_DAYS_SELECTED /* 28 */:
                case 29:
                case 30:
                case 31:
                case 32:
                case WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT /* 33 */:
                case Presenter.FLAG_SKIP_ANIMATION_TIME /* 34 */:
                case PendingPointsDialogFragment.HOTEL_DAYS /* 35 */:
                case 36:
                case PinConfig.BITMAP_LENGTH_DP /* 37 */:
                case 38:
                case 39:
                case 40:
                case RequestError.NO_DEV_KEY /* 41 */:
                case 42:
                case 43:
                case 44:
                case PendingPointsDialogFragment.CRUISE_DAYS /* 45 */:
                case 46:
                case 47:
                case 48:
                case 49:
                    i14 = i15 * 53;
                    iM55064f = C19517t1.m54812G(t14, jM54968X).hashCode();
                    i15 = i14 + iM55064f;
                    break;
                case 50:
                    i14 = i15 * 53;
                    iM55064f = C19517t1.m54812G(t14, jM54968X).hashCode();
                    i15 = i14 + iM55064f;
                    break;
                case 51:
                    if (m54988J(t14, iM54996W, i16)) {
                        i14 = i15 * 53;
                        iM55064f = C19531z.m55064f(Double.doubleToLongBits(m54970Z(t14, jM54968X)));
                        i15 = i14 + iM55064f;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (m54988J(t14, iM54996W, i16)) {
                        i14 = i15 * 53;
                        iM55064f = Float.floatToIntBits(m54971a0(t14, jM54968X));
                        i15 = i14 + iM55064f;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (m54988J(t14, iM54996W, i16)) {
                        i14 = i15 * 53;
                        iM55064f = C19531z.m55064f(m54973c0(t14, jM54968X));
                        i15 = i14 + iM55064f;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (m54988J(t14, iM54996W, i16)) {
                        i14 = i15 * 53;
                        iM55064f = C19531z.m55064f(m54973c0(t14, jM54968X));
                        i15 = i14 + iM55064f;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (m54988J(t14, iM54996W, i16)) {
                        i14 = i15 * 53;
                        iM55064f = m54972b0(t14, jM54968X);
                        i15 = i14 + iM55064f;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (m54988J(t14, iM54996W, i16)) {
                        i14 = i15 * 53;
                        iM55064f = C19531z.m55064f(m54973c0(t14, jM54968X));
                        i15 = i14 + iM55064f;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (m54988J(t14, iM54996W, i16)) {
                        i14 = i15 * 53;
                        iM55064f = m54972b0(t14, jM54968X);
                        i15 = i14 + iM55064f;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (m54988J(t14, iM54996W, i16)) {
                        i14 = i15 * 53;
                        iM55064f = C19531z.m55061c(m54969Y(t14, jM54968X));
                        i15 = i14 + iM55064f;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (m54988J(t14, iM54996W, i16)) {
                        i14 = i15 * 53;
                        iM55064f = ((String) C19517t1.m54812G(t14, jM54968X)).hashCode();
                        i15 = i14 + iM55064f;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (m54988J(t14, iM54996W, i16)) {
                        i14 = i15 * 53;
                        iM55064f = C19517t1.m54812G(t14, jM54968X).hashCode();
                        i15 = i14 + iM55064f;
                        break;
                    } else {
                        break;
                    }
                case Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE /* 61 */:
                    if (m54988J(t14, iM54996W, i16)) {
                        i14 = i15 * 53;
                        iM55064f = C19517t1.m54812G(t14, jM54968X).hashCode();
                        i15 = i14 + iM55064f;
                        break;
                    } else {
                        break;
                    }
                case GuestsPickerUtils.MAX_RAIL_SENIORS_AGE /* 62 */:
                    if (m54988J(t14, iM54996W, i16)) {
                        i14 = i15 * 53;
                        iM55064f = m54972b0(t14, jM54968X);
                        i15 = i14 + iM55064f;
                        break;
                    } else {
                        break;
                    }
                case Constants.MERCH_WEB_VIEW_REQUEST_CODE /* 63 */:
                    if (m54988J(t14, iM54996W, i16)) {
                        i14 = i15 * 53;
                        iM55064f = m54972b0(t14, jM54968X);
                        i15 = i14 + iM55064f;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (m54988J(t14, iM54996W, i16)) {
                        i14 = i15 * 53;
                        iM55064f = m54972b0(t14, jM54968X);
                        i15 = i14 + iM55064f;
                        break;
                    } else {
                        break;
                    }
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (m54988J(t14, iM54996W, i16)) {
                        i14 = i15 * 53;
                        iM55064f = C19531z.m55064f(m54973c0(t14, jM54968X));
                        i15 = i14 + iM55064f;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (m54988J(t14, iM54996W, i16)) {
                        i14 = i15 * 53;
                        iM55064f = m54972b0(t14, jM54968X);
                        i15 = i14 + iM55064f;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (m54988J(t14, iM54996W, i16)) {
                        i14 = i15 * 53;
                        iM55064f = C19531z.m55064f(m54973c0(t14, jM54968X));
                        i15 = i14 + iM55064f;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (m54988J(t14, iM54996W, i16)) {
                        i14 = i15 * 53;
                        iM55064f = C19517t1.m54812G(t14, jM54968X).hashCode();
                        i15 = i14 + iM55064f;
                        break;
                    } else {
                        break;
                    }
            }
        }
        int iHashCode2 = (i15 * 53) + this.f64684o.mo54711g(t14).hashCode();
        return this.f64675f ? (iHashCode2 * 53) + this.f64685p.mo54694c(t14).hashCode() : iHashCode2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: g0 */
    public final int m55000g0(T t14, byte[] bArr, int i14, int i15, int i16, int i17, int i18, int i19, long j14, int i24, long j15, C19470e.b bVar) throws IOException {
        int iM54193K;
        Unsafe unsafe = f64669s;
        C19531z.i iVarMo54234a = (C19531z.i) unsafe.getObject(t14, j15);
        if (!iVarMo54234a.mo54176g()) {
            int size = iVarMo54234a.size();
            iVarMo54234a = iVarMo54234a.mo54234a(size == 0 ? 10 : size * 2);
            unsafe.putObject(t14, j15, iVarMo54234a);
        }
        C19531z.i iVar = iVarMo54234a;
        switch (i24) {
            case 18:
            case PendingPointsDialogFragment.HOTEL_DAYS /* 35 */:
                if (i18 == 2) {
                    return C19470e.m54219t(bArr, i14, iVar, bVar);
                }
                if (i18 == 1) {
                    return C19470e.m54205f(i16, bArr, i14, i15, iVar, bVar);
                }
                return i14;
            case 19:
            case 36:
                if (i18 == 2) {
                    return C19470e.m54222w(bArr, i14, iVar, bVar);
                }
                if (i18 == 5) {
                    return C19470e.m54213n(i16, bArr, i14, i15, iVar, bVar);
                }
                return i14;
            case 20:
            case 21:
            case PinConfig.BITMAP_LENGTH_DP /* 37 */:
            case 38:
                if (i18 == 2) {
                    return C19470e.m54183A(bArr, i14, iVar, bVar);
                }
                if (i18 == 0) {
                    return C19470e.m54196N(i16, bArr, i14, i15, iVar, bVar);
                }
                return i14;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i18 == 2) {
                    return C19470e.m54225z(bArr, i14, iVar, bVar);
                }
                if (i18 == 0) {
                    return C19470e.m54193K(i16, bArr, i14, i15, iVar, bVar);
                }
                return i14;
            case ConnectionResult.API_DISABLED /* 23 */:
            case 32:
            case 40:
            case 46:
                if (i18 == 2) {
                    return C19470e.m54221v(bArr, i14, iVar, bVar);
                }
                if (i18 == 1) {
                    return C19470e.m54211l(i16, bArr, i14, i15, iVar, bVar);
                }
                return i14;
            case 24:
            case 31:
            case RequestError.NO_DEV_KEY /* 41 */:
            case PendingPointsDialogFragment.CRUISE_DAYS /* 45 */:
                if (i18 == 2) {
                    return C19470e.m54220u(bArr, i14, iVar, bVar);
                }
                if (i18 == 5) {
                    return C19470e.m54209j(i16, bArr, i14, i15, iVar, bVar);
                }
                return i14;
            case 25:
            case 42:
                if (i18 == 2) {
                    return C19470e.m54218s(bArr, i14, iVar, bVar);
                }
                if (i18 == 0) {
                    return C19470e.m54201b(i16, bArr, i14, i15, iVar, bVar);
                }
                return i14;
            case PinConfig.BITMAP_WIDTH_DP /* 26 */:
                if (i18 == 2) {
                    return (j14 & 536870912) == 0 ? C19470e.m54187E(i16, bArr, i14, i15, iVar, bVar) : C19470e.m54188F(i16, bArr, i14, i15, iVar, bVar);
                }
                return i14;
            case 27:
                if (i18 == 2) {
                    return C19470e.m54217r(m55022w(i19), i16, bArr, i14, i15, iVar, bVar);
                }
                return i14;
            case Constants.MAX_NUMBER_OF_DAYS_SELECTED /* 28 */:
                if (i18 == 2) {
                    return C19470e.m54203d(i16, bArr, i14, i15, iVar, bVar);
                }
                return i14;
            case 30:
            case 44:
                if (i18 != 2) {
                    if (i18 == 0) {
                        iM54193K = C19470e.m54193K(i16, bArr, i14, i15, iVar, bVar);
                    }
                    return i14;
                }
                iM54193K = C19470e.m54225z(bArr, i14, iVar, bVar);
                C19493l1.m54574A(t14, i17, iVar, m55019u(i19), null, this.f64684o);
                return iM54193K;
            case WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT /* 33 */:
            case 47:
                if (i18 == 2) {
                    return C19470e.m54223x(bArr, i14, iVar, bVar);
                }
                if (i18 == 0) {
                    return C19470e.m54184B(i16, bArr, i14, i15, iVar, bVar);
                }
                return i14;
            case Presenter.FLAG_SKIP_ANIMATION_TIME /* 34 */:
            case 48:
                if (i18 == 2) {
                    return C19470e.m54224y(bArr, i14, iVar, bVar);
                }
                if (i18 == 0) {
                    return C19470e.m54185C(i16, bArr, i14, i15, iVar, bVar);
                }
                return i14;
            case 49:
                if (i18 == 3) {
                    return C19470e.m54215p(m55022w(i19), i16, bArr, i14, i15, iVar, bVar);
                }
                return i14;
            default:
                return i14;
        }
    }

    @Override // com.google.protobuf.InterfaceC19487j1
    /* renamed from: h */
    public void mo54499h(T t14, InterfaceC19526w1 interfaceC19526w1) throws IOException {
        if (interfaceC19526w1.mo54504B() == InterfaceC19526w1.a.DESCENDING) {
            m55024x0(t14, interfaceC19526w1);
        } else {
            m55023w0(t14, interfaceC19526w1);
        }
    }

    /* renamed from: h0 */
    public final int m55001h0(int i14) {
        if (i14 < this.f64672c || i14 > this.f64673d) {
            return -1;
        }
        return m55015r0(i14, 0);
    }

    @Override // com.google.protobuf.InterfaceC19487j1
    /* renamed from: i */
    public void mo54500i(T t14, byte[] bArr, int i14, int i15, C19470e.b bVar) throws IOException {
        m54998e0(t14, bArr, i14, i15, 0, bVar);
    }

    /* renamed from: i0 */
    public final int m55002i0(int i14, int i15) {
        if (i14 < this.f64672c || i14 > this.f64673d) {
            return -1;
        }
        return m55015r0(i14, i15);
    }

    @Override // com.google.protobuf.InterfaceC19487j1
    /* renamed from: j */
    public void mo54501j(T t14, InterfaceC19481h1 interfaceC19481h1, C19500o c19500o) throws IOException {
        c19500o.getClass();
        m54975m(t14);
        m54989M(this.f64684o, this.f64685p, t14, interfaceC19481h1, c19500o);
    }

    /* renamed from: j0 */
    public final int m55003j0(int i14) {
        return this.f64670a[i14 + 2];
    }

    /* renamed from: k */
    public final boolean m55004k(T t14, T t15, int i14) {
        return m54983B(t14, i14) == m54983B(t15, i14);
    }

    /* renamed from: k0 */
    public final <E> void m55005k0(Object obj, long j14, InterfaceC19481h1 interfaceC19481h1, InterfaceC19487j1<E> interfaceC19487j1, C19500o c19500o) throws IOException {
        interfaceC19481h1.mo54315L(this.f64683n.mo54449e(obj, j14), interfaceC19487j1, c19500o);
    }

    /* renamed from: l0 */
    public final <E> void m55006l0(Object obj, int i14, InterfaceC19481h1 interfaceC19481h1, InterfaceC19487j1<E> interfaceC19487j1, C19500o c19500o) throws IOException {
        interfaceC19481h1.mo54316M(this.f64683n.mo54449e(obj, m54968X(i14)), interfaceC19487j1, c19500o);
    }

    /* renamed from: m0 */
    public final void m55007m0(Object obj, int i14, InterfaceC19481h1 interfaceC19481h1) throws IOException {
        if (m54959A(i14)) {
            C19517t1.m54827V(obj, m54968X(i14), interfaceC19481h1.mo54311H());
        } else if (this.f64676g) {
            C19517t1.m54827V(obj, m54968X(i14), interfaceC19481h1.mo54309F());
        } else {
            C19517t1.m54827V(obj, m54968X(i14), interfaceC19481h1.mo54325g());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: n */
    public final <K, V> int m55008n(byte[] bArr, int i14, int i15, C19492l0.a<K, V> aVar, Map<K, V> map, C19470e.b bVar) throws IOException {
        int iM54192J = C19470e.m54192J(bArr, i14, bVar);
        int i16 = bVar.f64381a;
        if (i16 < 0 || i16 > i15 - iM54192J) {
            throw InvalidProtocolBufferException.m54143n();
        }
        int i17 = iM54192J + i16;
        Object obj = aVar.f64506b;
        Object obj2 = aVar.f64508d;
        while (iM54192J < i17) {
            int iM54191I = iM54192J + 1;
            int i18 = bArr[iM54192J];
            if (i18 < 0) {
                iM54191I = C19470e.m54191I(i18, bArr, iM54191I, bVar);
                i18 = bVar.f64381a;
            }
            int i19 = iM54191I;
            int i24 = i18 >>> 3;
            int i25 = i18 & 7;
            if (i24 != 1) {
                if (i24 == 2 && i25 == aVar.f64507c.m55032b()) {
                    iM54192J = m55010o(bArr, i19, i15, aVar.f64507c, aVar.f64508d.getClass(), bVar);
                    obj2 = bVar.f64383c;
                } else {
                    iM54192J = C19470e.m54199Q(i18, bArr, i19, i15, bVar);
                }
            } else if (i25 == aVar.f64505a.m55032b()) {
                iM54192J = m55010o(bArr, i19, i15, aVar.f64505a, null, bVar);
                obj = bVar.f64383c;
            } else {
                iM54192J = C19470e.m54199Q(i18, bArr, i19, i15, bVar);
            }
        }
        if (iM54192J != i17) {
            throw InvalidProtocolBufferException.m54140h();
        }
        map.put(obj, obj2);
        return i17;
    }

    /* renamed from: n0 */
    public final void m55009n0(Object obj, int i14, InterfaceC19481h1 interfaceC19481h1) throws IOException {
        if (m54959A(i14)) {
            interfaceC19481h1.mo54344z(this.f64683n.mo54449e(obj, m54968X(i14)));
        } else {
            interfaceC19481h1.mo54332n(this.f64683n.mo54449e(obj, m54968X(i14)));
        }
    }

    /* renamed from: o */
    public final int m55010o(byte[] bArr, int i14, int i15, C19523v1.b bVar, Class<?> cls, C19470e.b bVar2) throws IOException {
        switch (a.f64687a[bVar.ordinal()]) {
            case 1:
                int iM54195M = C19470e.m54195M(bArr, i14, bVar2);
                bVar2.f64383c = Boolean.valueOf(bVar2.f64382b != 0);
                return iM54195M;
            case 2:
                return C19470e.m54202c(bArr, i14, bVar2);
            case 3:
                bVar2.f64383c = Double.valueOf(C19470e.m54204e(bArr, i14));
                return i14 + 8;
            case 4:
            case 5:
                bVar2.f64383c = Integer.valueOf(C19470e.m54208i(bArr, i14));
                return i14 + 4;
            case 6:
            case 7:
                bVar2.f64383c = Long.valueOf(C19470e.m54210k(bArr, i14));
                return i14 + 8;
            case 8:
                bVar2.f64383c = Float.valueOf(C19470e.m54212m(bArr, i14));
                return i14 + 4;
            case 9:
            case 10:
            case 11:
                int iM54192J = C19470e.m54192J(bArr, i14, bVar2);
                bVar2.f64383c = Integer.valueOf(bVar2.f64381a);
                return iM54192J;
            case 12:
            case 13:
                int iM54195M2 = C19470e.m54195M(bArr, i14, bVar2);
                bVar2.f64383c = Long.valueOf(bVar2.f64382b);
                return iM54195M2;
            case 14:
                return C19470e.m54216q(C19472e1.m54229a().m54231c(cls), bArr, i14, i15, bVar2);
            case 15:
                int iM54192J2 = C19470e.m54192J(bArr, i14, bVar2);
                bVar2.f64383c = Integer.valueOf(AbstractC19482i.m54345c(bVar2.f64381a));
                return iM54192J2;
            case 16:
                int iM54195M3 = C19470e.m54195M(bArr, i14, bVar2);
                bVar2.f64383c = Long.valueOf(AbstractC19482i.m54346d(bVar2.f64382b));
                return iM54195M3;
            case 17:
                return C19470e.m54189G(bArr, i14, bVar2);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    /* renamed from: p0 */
    public final void m55011p0(T t14, int i14) {
        int iM55003j0 = m55003j0(i14);
        long j14 = 1048575 & iM55003j0;
        if (j14 == 1048575) {
            return;
        }
        C19517t1.m54825T(t14, j14, (1 << (iM55003j0 >>> 20)) | C19517t1.m54808C(t14, j14));
    }

    /* renamed from: q */
    public final boolean m55012q(T t14, T t15, int i14) {
        int iM55021v0 = m55021v0(i14);
        long jM54968X = m54968X(iM55021v0);
        switch (m54979u0(iM55021v0)) {
            case 0:
                if (!m55004k(t14, t15, i14) || Double.doubleToLongBits(C19517t1.m54806A(t14, jM54968X)) != Double.doubleToLongBits(C19517t1.m54806A(t15, jM54968X))) {
                }
                break;
            case 1:
                if (!m55004k(t14, t15, i14) || Float.floatToIntBits(C19517t1.m54807B(t14, jM54968X)) != Float.floatToIntBits(C19517t1.m54807B(t15, jM54968X))) {
                }
                break;
            case 2:
                if (!m55004k(t14, t15, i14) || C19517t1.m54810E(t14, jM54968X) != C19517t1.m54810E(t15, jM54968X)) {
                }
                break;
            case 3:
                if (!m55004k(t14, t15, i14) || C19517t1.m54810E(t14, jM54968X) != C19517t1.m54810E(t15, jM54968X)) {
                }
                break;
            case 4:
                if (!m55004k(t14, t15, i14) || C19517t1.m54808C(t14, jM54968X) != C19517t1.m54808C(t15, jM54968X)) {
                }
                break;
            case 5:
                if (!m55004k(t14, t15, i14) || C19517t1.m54810E(t14, jM54968X) != C19517t1.m54810E(t15, jM54968X)) {
                }
                break;
            case 6:
                if (!m55004k(t14, t15, i14) || C19517t1.m54808C(t14, jM54968X) != C19517t1.m54808C(t15, jM54968X)) {
                }
                break;
            case 7:
                if (!m55004k(t14, t15, i14) || C19517t1.m54849t(t14, jM54968X) != C19517t1.m54849t(t15, jM54968X)) {
                }
                break;
            case 8:
                if (!m55004k(t14, t15, i14) || !C19493l1.m54582I(C19517t1.m54812G(t14, jM54968X), C19517t1.m54812G(t15, jM54968X))) {
                }
                break;
            case 9:
                if (!m55004k(t14, t15, i14) || !C19493l1.m54582I(C19517t1.m54812G(t14, jM54968X), C19517t1.m54812G(t15, jM54968X))) {
                }
                break;
            case 10:
                if (!m55004k(t14, t15, i14) || !C19493l1.m54582I(C19517t1.m54812G(t14, jM54968X), C19517t1.m54812G(t15, jM54968X))) {
                }
                break;
            case 11:
                if (!m55004k(t14, t15, i14) || C19517t1.m54808C(t14, jM54968X) != C19517t1.m54808C(t15, jM54968X)) {
                }
                break;
            case 12:
                if (!m55004k(t14, t15, i14) || C19517t1.m54808C(t14, jM54968X) != C19517t1.m54808C(t15, jM54968X)) {
                }
                break;
            case 13:
                if (!m55004k(t14, t15, i14) || C19517t1.m54808C(t14, jM54968X) != C19517t1.m54808C(t15, jM54968X)) {
                }
                break;
            case 14:
                if (!m55004k(t14, t15, i14) || C19517t1.m54810E(t14, jM54968X) != C19517t1.m54810E(t15, jM54968X)) {
                }
                break;
            case 15:
                if (!m55004k(t14, t15, i14) || C19517t1.m54808C(t14, jM54968X) != C19517t1.m54808C(t15, jM54968X)) {
                }
                break;
            case 16:
                if (!m55004k(t14, t15, i14) || C19517t1.m54810E(t14, jM54968X) != C19517t1.m54810E(t15, jM54968X)) {
                }
                break;
            case 17:
                if (!m55004k(t14, t15, i14) || !C19493l1.m54582I(C19517t1.m54812G(t14, jM54968X), C19517t1.m54812G(t15, jM54968X))) {
                }
                break;
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE /* 61 */:
            case GuestsPickerUtils.MAX_RAIL_SENIORS_AGE /* 62 */:
            case Constants.MERCH_WEB_VIEW_REQUEST_CODE /* 63 */:
            case 64:
            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
            case 66:
            case 67:
            case 68:
                if (!m54987I(t14, t15, i14) || !C19493l1.m54582I(C19517t1.m54812G(t14, jM54968X), C19517t1.m54812G(t15, jM54968X))) {
                }
                break;
        }
        return true;
    }

    /* renamed from: q0 */
    public final void m55013q0(T t14, int i14, int i15) {
        C19517t1.m54825T(t14, m55003j0(i15) & 1048575, i14);
    }

    /* renamed from: r */
    public final <UT, UB> UB m55014r(Object obj, int i14, UB ub4, AbstractC19505p1<UT, UB> abstractC19505p1, Object obj2) {
        C19531z.e eVarM55019u;
        int iM54996W = m54996W(i14);
        Object objM54812G = C19517t1.m54812G(obj, m54968X(m55021v0(i14)));
        return (objM54812G == null || (eVarM55019u = m55019u(i14)) == null) ? ub4 : (UB) m55016s(i14, iM54996W, this.f64686q.mo54678e(objM54812G), eVarM55019u, ub4, abstractC19505p1, obj2);
    }

    /* renamed from: r0 */
    public final int m55015r0(int i14, int i15) {
        int length = (this.f64670a.length / 3) - 1;
        while (i15 <= length) {
            int i16 = (length + i15) >>> 1;
            int i17 = i16 * 3;
            int iM54996W = m54996W(i17);
            if (i14 == iM54996W) {
                return i17;
            }
            if (i14 < iM54996W) {
                length = i16 - 1;
            } else {
                i15 = i16 + 1;
            }
        }
        return -1;
    }

    /* renamed from: s */
    public final <K, V, UT, UB> UB m55016s(int i14, int i15, Map<K, V> map, C19531z.e eVar, UB ub4, AbstractC19505p1<UT, UB> abstractC19505p1, Object obj) {
        C19492l0.a<?, ?> aVarMo54675b = this.f64686q.mo54675b(m55020v(i14));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!eVar.isInRange(((Integer) next.getValue()).intValue())) {
                if (ub4 == null) {
                    ub4 = abstractC19505p1.mo54710f(obj);
                }
                AbstractC19479h.h hVarM54271F = AbstractC19479h.m54271F(C19492l0.m54569b(aVarMo54675b, next.getKey(), next.getValue()));
                try {
                    C19492l0.m54571e(hVarM54271F.m54303b(), aVarMo54675b, next.getKey(), next.getValue());
                    abstractC19505p1.mo54708d(ub4, i15, hVarM54271F.m54302a());
                    it.remove();
                } catch (IOException e14) {
                    throw new RuntimeException(e14);
                }
            }
        }
        return ub4;
    }

    /* renamed from: s0 */
    public final void m55017s0(T t14, int i14, Object obj) {
        f64669s.putObject(t14, m54968X(m55021v0(i14)), obj);
        m55011p0(t14, i14);
    }

    /* renamed from: t0 */
    public final void m55018t0(T t14, int i14, int i15, Object obj) {
        f64669s.putObject(t14, m54968X(m55021v0(i15)), obj);
        m55013q0(t14, i14, i15);
    }

    /* renamed from: u */
    public final C19531z.e m55019u(int i14) {
        return (C19531z.e) this.f64671b[((i14 / 3) * 2) + 1];
    }

    /* renamed from: v */
    public final Object m55020v(int i14) {
        return this.f64671b[(i14 / 3) * 2];
    }

    /* renamed from: v0 */
    public final int m55021v0(int i14) {
        return this.f64670a[i14 + 1];
    }

    /* renamed from: w */
    public final InterfaceC19487j1 m55022w(int i14) {
        int i15 = (i14 / 3) * 2;
        InterfaceC19487j1 interfaceC19487j1 = (InterfaceC19487j1) this.f64671b[i15];
        if (interfaceC19487j1 != null) {
            return interfaceC19487j1;
        }
        InterfaceC19487j1<T> interfaceC19487j1M54231c = C19472e1.m54229a().m54231c((Class) this.f64671b[i15 + 1]);
        this.f64671b[i15] = interfaceC19487j1M54231c;
        return interfaceC19487j1M54231c;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0022  */
    /* renamed from: w0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m55023w0(T r19, com.google.protobuf.InterfaceC19526w1 r20) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C19522v0.m55023w0(java.lang.Object, com.google.protobuf.w1):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    /* renamed from: x0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m55024x0(T r11, com.google.protobuf.InterfaceC19526w1 r12) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1586
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C19522v0.m55024x0(java.lang.Object, com.google.protobuf.w1):void");
    }

    /* renamed from: y */
    public final <UT, UB> int m55025y(AbstractC19505p1<UT, UB> abstractC19505p1, T t14) {
        return abstractC19505p1.mo54712h(abstractC19505p1.mo54711g(t14));
    }

    /* renamed from: y0 */
    public final <K, V> void m55026y0(InterfaceC19526w1 interfaceC19526w1, int i14, Object obj, int i15) throws IOException {
        if (obj != null) {
            interfaceC19526w1.mo54513K(i14, this.f64686q.mo54675b(m55020v(i15)), this.f64686q.mo54680g(obj));
        }
    }

    /* renamed from: z0 */
    public final void m55027z0(int i14, Object obj, InterfaceC19526w1 interfaceC19526w1) throws IOException {
        if (obj instanceof String) {
            interfaceC19526w1.mo54527d(i14, (String) obj);
        } else {
            interfaceC19526w1.mo54512J(i14, (AbstractC19479h) obj);
        }
    }
}
