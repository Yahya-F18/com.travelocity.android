package com.google.crypto.tink.shaded.protobuf;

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
import com.google.crypto.tink.shaded.protobuf.AbstractC19241i;
import com.google.crypto.tink.shaded.protobuf.C19218a0;
import com.google.crypto.tink.shaded.protobuf.C19229e;
import com.google.crypto.tink.shaded.protobuf.C19245j0;
import com.google.crypto.tink.shaded.protobuf.InterfaceC19273s1;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* compiled from: MessageSchema.java */
/* renamed from: com.google.crypto.tink.shaded.protobuf.t0 */
/* loaded from: classes10.dex */
public final class C19275t0<T> implements InterfaceC19234f1<T> {

    /* renamed from: r */
    public static final int[] f63663r = new int[0];

    /* renamed from: s */
    public static final Unsafe f63664s = C19264p1.m52946B();

    /* renamed from: a */
    public final int[] f63665a;

    /* renamed from: b */
    public final Object[] f63666b;

    /* renamed from: c */
    public final int f63667c;

    /* renamed from: d */
    public final int f63668d;

    /* renamed from: e */
    public final InterfaceC19266q0 f63669e;

    /* renamed from: f */
    public final boolean f63670f;

    /* renamed from: g */
    public final boolean f63671g;

    /* renamed from: h */
    public final boolean f63672h;

    /* renamed from: i */
    public final boolean f63673i;

    /* renamed from: j */
    public final int[] f63674j;

    /* renamed from: k */
    public final int f63675k;

    /* renamed from: l */
    public final int f63676l;

    /* renamed from: m */
    public final InterfaceC19279v0 f63677m;

    /* renamed from: n */
    public final AbstractC19236g0 f63678n;

    /* renamed from: o */
    public final AbstractC19252l1<?, ?> f63679o;

    /* renamed from: p */
    public final AbstractC19265q<?> f63680p;

    /* renamed from: q */
    public final InterfaceC19251l0 f63681q;

    public C19275t0(int[] iArr, Object[] objArr, int i14, int i15, InterfaceC19266q0 interfaceC19266q0, boolean z14, boolean z15, int[] iArr2, int i16, int i17, InterfaceC19279v0 interfaceC19279v0, AbstractC19236g0 abstractC19236g0, AbstractC19252l1<?, ?> abstractC19252l1, AbstractC19265q<?> abstractC19265q, InterfaceC19251l0 interfaceC19251l0) {
        this.f63665a = iArr;
        this.f63666b = objArr;
        this.f63667c = i14;
        this.f63668d = i15;
        this.f63671g = interfaceC19266q0 instanceof AbstractC19284y;
        this.f63672h = z14;
        this.f63670f = abstractC19265q != null && abstractC19265q.mo53010e(interfaceC19266q0);
        this.f63673i = z15;
        this.f63674j = iArr2;
        this.f63675k = i16;
        this.f63676l = i17;
        this.f63677m = interfaceC19279v0;
        this.f63678n = abstractC19236g0;
        this.f63679o = abstractC19252l1;
        this.f63680p = abstractC19265q;
        this.f63669e = interfaceC19266q0;
        this.f63681q = interfaceC19251l0;
    }

    /* renamed from: A */
    public static boolean m53071A(int i14) {
        return (i14 & 536870912) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: D */
    public static boolean m53072D(Object obj, int i14, InterfaceC19234f1 interfaceC19234f1) {
        return interfaceC19234f1.mo52573b(C19264p1.m52945A(obj, m53079U(i14)));
    }

    /* renamed from: I */
    public static boolean m53073I(int i14) {
        return (i14 & 268435456) != 0;
    }

    /* renamed from: J */
    public static List<?> m53074J(Object obj, long j14) {
        return (List) C19264p1.m52945A(obj, j14);
    }

    /* renamed from: K */
    public static <T> long m53075K(T t14, long j14) {
        return C19264p1.m52986y(t14, j14);
    }

    /* renamed from: Q */
    public static <T> C19275t0<T> m53076Q(Class<T> cls, InterfaceC19260o0 interfaceC19260o0, InterfaceC19279v0 interfaceC19279v0, AbstractC19236g0 abstractC19236g0, AbstractC19252l1<?, ?> abstractC19252l1, AbstractC19265q<?> abstractC19265q, InterfaceC19251l0 interfaceC19251l0) {
        return interfaceC19260o0 instanceof C19228d1 ? m53078S((C19228d1) interfaceC19260o0, interfaceC19279v0, abstractC19236g0, abstractC19252l1, abstractC19265q, interfaceC19251l0) : m53077R((C19246j1) interfaceC19260o0, interfaceC19279v0, abstractC19236g0, abstractC19252l1, abstractC19265q, interfaceC19251l0);
    }

    /* renamed from: R */
    public static <T> C19275t0<T> m53077R(C19246j1 c19246j1, InterfaceC19279v0 interfaceC19279v0, AbstractC19236g0 abstractC19236g0, AbstractC19252l1<?, ?> abstractC19252l1, AbstractC19265q<?> abstractC19265q, InterfaceC19251l0 interfaceC19251l0) {
        boolean z14 = c19246j1.mo52455c() == EnumC19219a1.PROTO3;
        C19274t[] c19274tArrM52787e = c19246j1.m52787e();
        if (c19274tArrM52787e.length != 0) {
            C19274t c19274t = c19274tArrM52787e[0];
            throw null;
        }
        int length = c19274tArrM52787e.length;
        int[] iArr = new int[length * 3];
        Object[] objArr = new Object[length * 2];
        if (c19274tArrM52787e.length > 0) {
            C19274t c19274t2 = c19274tArrM52787e[0];
            throw null;
        }
        int[] iArrM52786d = c19246j1.m52786d();
        if (iArrM52786d == null) {
            iArrM52786d = f63663r;
        }
        if (c19274tArrM52787e.length > 0) {
            C19274t c19274t3 = c19274tArrM52787e[0];
            throw null;
        }
        int[] iArr2 = f63663r;
        int[] iArr3 = f63663r;
        int[] iArr4 = new int[iArrM52786d.length + iArr2.length + iArr3.length];
        System.arraycopy(iArrM52786d, 0, iArr4, 0, iArrM52786d.length);
        System.arraycopy(iArr2, 0, iArr4, iArrM52786d.length, iArr2.length);
        System.arraycopy(iArr3, 0, iArr4, iArrM52786d.length + iArr2.length, iArr3.length);
        return new C19275t0<>(iArr, objArr, 0, 0, c19246j1.mo52454b(), z14, true, iArr4, iArrM52786d.length, iArrM52786d.length + iArr2.length, interfaceC19279v0, abstractC19236g0, abstractC19252l1, abstractC19265q, interfaceC19251l0);
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x039f  */
    /* renamed from: S */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static <T> com.google.crypto.tink.shaded.protobuf.C19275t0<T> m53078S(com.google.crypto.tink.shaded.protobuf.C19228d1 r35, com.google.crypto.tink.shaded.protobuf.InterfaceC19279v0 r36, com.google.crypto.tink.shaded.protobuf.AbstractC19236g0 r37, com.google.crypto.tink.shaded.protobuf.AbstractC19252l1<?, ?> r38, com.google.crypto.tink.shaded.protobuf.AbstractC19265q<?> r39, com.google.crypto.tink.shaded.protobuf.InterfaceC19251l0 r40) {
        /*
            Method dump skipped, instructions count: 1038
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.C19275t0.m53078S(com.google.crypto.tink.shaded.protobuf.d1, com.google.crypto.tink.shaded.protobuf.v0, com.google.crypto.tink.shaded.protobuf.g0, com.google.crypto.tink.shaded.protobuf.l1, com.google.crypto.tink.shaded.protobuf.q, com.google.crypto.tink.shaded.protobuf.l0):com.google.crypto.tink.shaded.protobuf.t0");
    }

    /* renamed from: U */
    public static long m53079U(int i14) {
        return i14 & 1048575;
    }

    /* renamed from: V */
    public static <T> boolean m53080V(T t14, long j14) {
        return ((Boolean) C19264p1.m52945A(t14, j14)).booleanValue();
    }

    /* renamed from: W */
    public static <T> double m53081W(T t14, long j14) {
        return ((Double) C19264p1.m52945A(t14, j14)).doubleValue();
    }

    /* renamed from: X */
    public static <T> float m53082X(T t14, long j14) {
        return ((Float) C19264p1.m52945A(t14, j14)).floatValue();
    }

    /* renamed from: Y */
    public static <T> int m53083Y(T t14, long j14) {
        return ((Integer) C19264p1.m52945A(t14, j14)).intValue();
    }

    /* renamed from: Z */
    public static <T> long m53084Z(T t14, long j14) {
        return ((Long) C19264p1.m52945A(t14, j14)).longValue();
    }

    /* renamed from: l */
    public static <T> boolean m53085l(T t14, long j14) {
        return C19264p1.m52977p(t14, j14);
    }

    /* renamed from: m0 */
    public static Field m53086m0(Class<?> cls, String str) {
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

    /* renamed from: n */
    public static <T> double m53087n(T t14, long j14) {
        return C19264p1.m52983v(t14, j14);
    }

    /* renamed from: q0 */
    public static int m53088q0(int i14) {
        return (i14 & 267386880) >>> 20;
    }

    /* renamed from: r */
    public static <T> float m53089r(T t14, long j14) {
        return C19264p1.m52984w(t14, j14);
    }

    /* renamed from: v */
    public static C19255m1 m53090v(Object obj) {
        AbstractC19284y abstractC19284y = (AbstractC19284y) obj;
        C19255m1 c19255m1 = abstractC19284y.unknownFields;
        if (c19255m1 != C19255m1.m52899e()) {
            return c19255m1;
        }
        C19255m1 c19255m1M52903l = C19255m1.m52903l();
        abstractC19284y.unknownFields = c19255m1M52903l;
        return c19255m1M52903l;
    }

    /* renamed from: z */
    public static <T> int m53091z(T t14, long j14) {
        return C19264p1.m52985x(t14, j14);
    }

    /* renamed from: B */
    public final boolean m53092B(T t14, int i14) {
        boolean zEquals;
        if (!this.f63672h) {
            int iM53111h0 = m53111h0(i14);
            return (C19264p1.m52985x(t14, (long) (iM53111h0 & 1048575)) & (1 << (iM53111h0 >>> 20))) != 0;
        }
        int iM53124r0 = m53124r0(i14);
        long jM53079U = m53079U(iM53124r0);
        switch (m53088q0(iM53124r0)) {
            case 0:
                return C19264p1.m52983v(t14, jM53079U) != MapConstants.DEFAULT_COORDINATE;
            case 1:
                return C19264p1.m52984w(t14, jM53079U) != 0.0f;
            case 2:
                return C19264p1.m52986y(t14, jM53079U) != 0;
            case 3:
                return C19264p1.m52986y(t14, jM53079U) != 0;
            case 4:
                return C19264p1.m52985x(t14, jM53079U) != 0;
            case 5:
                return C19264p1.m52986y(t14, jM53079U) != 0;
            case 6:
                return C19264p1.m52985x(t14, jM53079U) != 0;
            case 7:
                return C19264p1.m52977p(t14, jM53079U);
            case 8:
                Object objM52945A = C19264p1.m52945A(t14, jM53079U);
                if (objM52945A instanceof String) {
                    zEquals = ((String) objM52945A).isEmpty();
                    break;
                } else {
                    if (!(objM52945A instanceof AbstractC19241i)) {
                        throw new IllegalArgumentException();
                    }
                    zEquals = AbstractC19241i.f63507e.equals(objM52945A);
                    break;
                }
            case 9:
                return C19264p1.m52945A(t14, jM53079U) != null;
            case 10:
                zEquals = AbstractC19241i.f63507e.equals(C19264p1.m52945A(t14, jM53079U));
                break;
            case 11:
                return C19264p1.m52985x(t14, jM53079U) != 0;
            case 12:
                return C19264p1.m52985x(t14, jM53079U) != 0;
            case 13:
                return C19264p1.m52985x(t14, jM53079U) != 0;
            case 14:
                return C19264p1.m52986y(t14, jM53079U) != 0;
            case 15:
                return C19264p1.m52985x(t14, jM53079U) != 0;
            case 16:
                return C19264p1.m52986y(t14, jM53079U) != 0;
            case 17:
                return C19264p1.m52945A(t14, jM53079U) != null;
            default:
                throw new IllegalArgumentException();
        }
        return !zEquals;
    }

    /* renamed from: C */
    public final boolean m53093C(T t14, int i14, int i15, int i16) {
        return this.f63672h ? m53092B(t14, i14) : (i15 & i16) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: E */
    public final <N> boolean m53094E(Object obj, int i14, int i15) {
        List list = (List) C19264p1.m52945A(obj, m53079U(i14));
        if (list.isEmpty()) {
            return true;
        }
        InterfaceC19234f1 interfaceC19234f1M53129u = m53129u(i15);
        for (int i16 = 0; i16 < list.size(); i16++) {
            if (!interfaceC19234f1M53129u.mo52573b(list.get(i16))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: F */
    public final boolean m53095F(T t14, int i14, int i15) {
        if (this.f63681q.mo52861g(C19264p1.m52945A(t14, m53079U(i14))).isEmpty()) {
            return true;
        }
        this.f63681q.mo52856b(m53127t(i15));
        throw null;
    }

    /* renamed from: G */
    public final boolean m53096G(T t14, T t15, int i14) {
        long jM53111h0 = m53111h0(i14) & 1048575;
        return C19264p1.m52985x(t14, jM53111h0) == C19264p1.m52985x(t15, jM53111h0);
    }

    /* renamed from: H */
    public final boolean m53097H(T t14, int i14, int i15) {
        return C19264p1.m52985x(t14, (long) (m53111h0(i15) & 1048575)) == i14;
    }

    /* JADX WARN: Code restructure failed: missing block: B:334:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0083, code lost:
    
        r0 = r14.f63675k;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0087, code lost:
    
        if (r0 >= r14.f63676l) goto L331;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0089, code lost:
    
        r7 = m53121p(r9, r14.f63674j[r0], r7, r15);
        r0 = r0 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0094, code lost:
    
        if (r7 == null) goto L334;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0638 A[LOOP:3: B:197:0x0634->B:199:0x0638, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0645  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x060f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:312:0x05f4 A[SYNTHETIC] */
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <UT, UB, ET extends com.google.crypto.tink.shaded.protobuf.C19276u.b<ET>> void m53098L(com.google.crypto.tink.shaded.protobuf.AbstractC19252l1<UT, UB> r15, com.google.crypto.tink.shaded.protobuf.AbstractC19265q<ET> r16, T r17, com.google.crypto.tink.shaded.protobuf.InterfaceC19231e1 r18, com.google.crypto.tink.shaded.protobuf.C19262p r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1752
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.C19275t0.m53098L(com.google.crypto.tink.shaded.protobuf.l1, com.google.crypto.tink.shaded.protobuf.q, java.lang.Object, com.google.crypto.tink.shaded.protobuf.e1, com.google.crypto.tink.shaded.protobuf.p):void");
    }

    /* renamed from: M */
    public final <K, V> void m53099M(Object obj, int i14, Object obj2, C19262p c19262p, InterfaceC19231e1 interfaceC19231e1) throws IOException {
        long jM53079U = m53079U(m53124r0(i14));
        Object objM52945A = C19264p1.m52945A(obj, jM53079U);
        if (objM52945A == null) {
            objM52945A = this.f63681q.mo52860f(obj2);
            C19264p1.m52959O(obj, jM53079U, objM52945A);
        } else if (this.f63681q.mo52862h(objM52945A)) {
            Object objMo52860f = this.f63681q.mo52860f(obj2);
            this.f63681q.mo52855a(objMo52860f, objM52945A);
            C19264p1.m52959O(obj, jM53079U, objMo52860f);
            objM52945A = objMo52860f;
        }
        Map<?, ?> mapMo52859e = this.f63681q.mo52859e(objM52945A);
        this.f63681q.mo52856b(obj2);
        interfaceC19231e1.mo52518K(mapMo52859e, null, c19262p);
    }

    /* renamed from: N */
    public final void m53100N(T t14, T t15, int i14) {
        long jM53079U = m53079U(m53124r0(i14));
        if (m53092B(t15, i14)) {
            Object objM52945A = C19264p1.m52945A(t14, jM53079U);
            Object objM52945A2 = C19264p1.m52945A(t15, jM53079U);
            if (objM52945A != null && objM52945A2 != null) {
                C19264p1.m52959O(t14, jM53079U, C19218a0.m52419h(objM52945A, objM52945A2));
                m53118n0(t14, i14);
            } else if (objM52945A2 != null) {
                C19264p1.m52959O(t14, jM53079U, objM52945A2);
                m53118n0(t14, i14);
            }
        }
    }

    /* renamed from: O */
    public final void m53101O(T t14, T t15, int i14) {
        int iM53124r0 = m53124r0(i14);
        int iM53103T = m53103T(i14);
        long jM53079U = m53079U(iM53124r0);
        if (m53097H(t15, iM53103T, i14)) {
            Object objM52945A = C19264p1.m52945A(t14, jM53079U);
            Object objM52945A2 = C19264p1.m52945A(t15, jM53079U);
            if (objM52945A != null && objM52945A2 != null) {
                C19264p1.m52959O(t14, jM53079U, C19218a0.m52419h(objM52945A, objM52945A2));
                m53120o0(t14, iM53103T, i14);
            } else if (objM52945A2 != null) {
                C19264p1.m52959O(t14, jM53079U, objM52945A2);
                m53120o0(t14, iM53103T, i14);
            }
        }
    }

    /* renamed from: P */
    public final void m53102P(T t14, T t15, int i14) {
        int iM53124r0 = m53124r0(i14);
        long jM53079U = m53079U(iM53124r0);
        int iM53103T = m53103T(i14);
        switch (m53088q0(iM53124r0)) {
            case 0:
                if (m53092B(t15, i14)) {
                    C19264p1.m52955K(t14, jM53079U, C19264p1.m52983v(t15, jM53079U));
                    m53118n0(t14, i14);
                    break;
                }
                break;
            case 1:
                if (m53092B(t15, i14)) {
                    C19264p1.m52956L(t14, jM53079U, C19264p1.m52984w(t15, jM53079U));
                    m53118n0(t14, i14);
                    break;
                }
                break;
            case 2:
                if (m53092B(t15, i14)) {
                    C19264p1.m52958N(t14, jM53079U, C19264p1.m52986y(t15, jM53079U));
                    m53118n0(t14, i14);
                    break;
                }
                break;
            case 3:
                if (m53092B(t15, i14)) {
                    C19264p1.m52958N(t14, jM53079U, C19264p1.m52986y(t15, jM53079U));
                    m53118n0(t14, i14);
                    break;
                }
                break;
            case 4:
                if (m53092B(t15, i14)) {
                    C19264p1.m52957M(t14, jM53079U, C19264p1.m52985x(t15, jM53079U));
                    m53118n0(t14, i14);
                    break;
                }
                break;
            case 5:
                if (m53092B(t15, i14)) {
                    C19264p1.m52958N(t14, jM53079U, C19264p1.m52986y(t15, jM53079U));
                    m53118n0(t14, i14);
                    break;
                }
                break;
            case 6:
                if (m53092B(t15, i14)) {
                    C19264p1.m52957M(t14, jM53079U, C19264p1.m52985x(t15, jM53079U));
                    m53118n0(t14, i14);
                    break;
                }
                break;
            case 7:
                if (m53092B(t15, i14)) {
                    C19264p1.m52949E(t14, jM53079U, C19264p1.m52977p(t15, jM53079U));
                    m53118n0(t14, i14);
                    break;
                }
                break;
            case 8:
                if (m53092B(t15, i14)) {
                    C19264p1.m52959O(t14, jM53079U, C19264p1.m52945A(t15, jM53079U));
                    m53118n0(t14, i14);
                    break;
                }
                break;
            case 9:
                m53100N(t14, t15, i14);
                break;
            case 10:
                if (m53092B(t15, i14)) {
                    C19264p1.m52959O(t14, jM53079U, C19264p1.m52945A(t15, jM53079U));
                    m53118n0(t14, i14);
                    break;
                }
                break;
            case 11:
                if (m53092B(t15, i14)) {
                    C19264p1.m52957M(t14, jM53079U, C19264p1.m52985x(t15, jM53079U));
                    m53118n0(t14, i14);
                    break;
                }
                break;
            case 12:
                if (m53092B(t15, i14)) {
                    C19264p1.m52957M(t14, jM53079U, C19264p1.m52985x(t15, jM53079U));
                    m53118n0(t14, i14);
                    break;
                }
                break;
            case 13:
                if (m53092B(t15, i14)) {
                    C19264p1.m52957M(t14, jM53079U, C19264p1.m52985x(t15, jM53079U));
                    m53118n0(t14, i14);
                    break;
                }
                break;
            case 14:
                if (m53092B(t15, i14)) {
                    C19264p1.m52958N(t14, jM53079U, C19264p1.m52986y(t15, jM53079U));
                    m53118n0(t14, i14);
                    break;
                }
                break;
            case 15:
                if (m53092B(t15, i14)) {
                    C19264p1.m52957M(t14, jM53079U, C19264p1.m52985x(t15, jM53079U));
                    m53118n0(t14, i14);
                    break;
                }
                break;
            case 16:
                if (m53092B(t15, i14)) {
                    C19264p1.m52958N(t14, jM53079U, C19264p1.m52986y(t15, jM53079U));
                    m53118n0(t14, i14);
                    break;
                }
                break;
            case 17:
                m53100N(t14, t15, i14);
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
                this.f63678n.mo52597d(t14, t15, jM53079U);
                break;
            case 50:
                C19240h1.m52620F(this.f63681q, t14, t15, jM53079U);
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
                if (m53097H(t15, iM53103T, i14)) {
                    C19264p1.m52959O(t14, jM53079U, C19264p1.m52945A(t15, jM53079U));
                    m53120o0(t14, iM53103T, i14);
                    break;
                }
                break;
            case 60:
                m53101O(t14, t15, i14);
                break;
            case Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE /* 61 */:
            case GuestsPickerUtils.MAX_RAIL_SENIORS_AGE /* 62 */:
            case Constants.MERCH_WEB_VIEW_REQUEST_CODE /* 63 */:
            case 64:
            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
            case 66:
            case 67:
                if (m53097H(t15, iM53103T, i14)) {
                    C19264p1.m52959O(t14, jM53079U, C19264p1.m52945A(t15, jM53079U));
                    m53120o0(t14, iM53103T, i14);
                    break;
                }
                break;
            case 68:
                m53101O(t14, t15, i14);
                break;
        }
    }

    /* renamed from: T */
    public final int m53103T(int i14) {
        return this.f63665a[i14];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19234f1
    /* renamed from: a */
    public void mo52572a(T t14, T t15) {
        t15.getClass();
        for (int i14 = 0; i14 < this.f63665a.length; i14 += 3) {
            m53102P(t14, t15, i14);
        }
        C19240h1.m52621G(this.f63679o, t14, t15);
        if (this.f63670f) {
            C19240h1.m52619E(this.f63680p, t14, t15);
        }
    }

    /* renamed from: a0 */
    public final <K, V> int m53104a0(T t14, byte[] bArr, int i14, int i15, int i16, long j14, C19229e.b bVar) throws IOException {
        Unsafe unsafe = f63664s;
        Object objM53127t = m53127t(i16);
        Object object = unsafe.getObject(t14, j14);
        if (this.f63681q.mo52862h(object)) {
            Object objMo52860f = this.f63681q.mo52860f(objM53127t);
            this.f63681q.mo52855a(objMo52860f, object);
            unsafe.putObject(t14, j14, objMo52860f);
            object = objMo52860f;
        }
        this.f63681q.mo52856b(objM53127t);
        return m53117m(bArr, i14, i15, null, this.f63681q.mo52859e(object), bVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0078  */
    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19234f1
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean mo52573b(T r13) {
        /*
            r12 = this;
            r0 = -1
            r1 = 0
            r2 = r1
            r3 = r2
        L4:
            int r4 = r12.f63675k
            r5 = 1
            if (r2 >= r4) goto L94
            int[] r4 = r12.f63674j
            r4 = r4[r2]
            int r6 = r12.m53103T(r4)
            int r7 = r12.m53124r0(r4)
            boolean r8 = r12.f63672h
            if (r8 != 0) goto L31
            int[] r8 = r12.f63665a
            int r9 = r4 + 2
            r8 = r8[r9]
            r9 = 1048575(0xfffff, float:1.469367E-39)
            r9 = r9 & r8
            int r8 = r8 >>> 20
            int r5 = r5 << r8
            if (r9 == r0) goto L32
            sun.misc.Unsafe r0 = com.google.crypto.tink.shaded.protobuf.C19275t0.f63664s
            long r10 = (long) r9
            int r3 = r0.getInt(r13, r10)
            r0 = r9
            goto L32
        L31:
            r5 = r1
        L32:
            boolean r8 = m53073I(r7)
            if (r8 == 0) goto L3f
            boolean r8 = r12.m53093C(r13, r4, r3, r5)
            if (r8 != 0) goto L3f
            return r1
        L3f:
            int r8 = m53088q0(r7)
            r9 = 9
            if (r8 == r9) goto L7f
            r9 = 17
            if (r8 == r9) goto L7f
            r5 = 27
            if (r8 == r5) goto L78
            r5 = 60
            if (r8 == r5) goto L67
            r5 = 68
            if (r8 == r5) goto L67
            r5 = 49
            if (r8 == r5) goto L78
            r5 = 50
            if (r8 == r5) goto L60
            goto L90
        L60:
            boolean r4 = r12.m53095F(r13, r7, r4)
            if (r4 != 0) goto L90
            return r1
        L67:
            boolean r5 = r12.m53097H(r13, r6, r4)
            if (r5 == 0) goto L90
            com.google.crypto.tink.shaded.protobuf.f1 r4 = r12.m53129u(r4)
            boolean r4 = m53072D(r13, r7, r4)
            if (r4 != 0) goto L90
            return r1
        L78:
            boolean r4 = r12.m53094E(r13, r7, r4)
            if (r4 != 0) goto L90
            return r1
        L7f:
            boolean r5 = r12.m53093C(r13, r4, r3, r5)
            if (r5 == 0) goto L90
            com.google.crypto.tink.shaded.protobuf.f1 r4 = r12.m53129u(r4)
            boolean r4 = m53072D(r13, r7, r4)
            if (r4 != 0) goto L90
            return r1
        L90:
            int r2 = r2 + 1
            goto L4
        L94:
            boolean r0 = r12.f63670f
            if (r0 == 0) goto La5
            com.google.crypto.tink.shaded.protobuf.q<?> r12 = r12.f63680p
            com.google.crypto.tink.shaded.protobuf.u r12 = r12.mo53008c(r13)
            boolean r12 = r12.m53154o()
            if (r12 != 0) goto La5
            return r1
        La5:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.C19275t0.mo52573b(java.lang.Object):boolean");
    }

    /* renamed from: b0 */
    public final int m53105b0(T t14, byte[] bArr, int i14, int i15, int i16, int i17, int i18, int i19, int i24, long j14, int i25, C19229e.b bVar) throws IOException {
        Object object;
        Unsafe unsafe = f63664s;
        long j15 = this.f63665a[i25 + 2] & 1048575;
        switch (i24) {
            case 51:
                if (i18 != 1) {
                    return i14;
                }
                unsafe.putObject(t14, j14, Double.valueOf(C19229e.m52475d(bArr, i14)));
                int i26 = i14 + 8;
                unsafe.putInt(t14, j15, i17);
                return i26;
            case 52:
                if (i18 != 5) {
                    return i14;
                }
                unsafe.putObject(t14, j14, Float.valueOf(C19229e.m52483l(bArr, i14)));
                int i27 = i14 + 4;
                unsafe.putInt(t14, j15, i17);
                return i27;
            case 53:
            case 54:
                if (i18 != 0) {
                    return i14;
                }
                int iM52469L = C19229e.m52469L(bArr, i14, bVar);
                unsafe.putObject(t14, j14, Long.valueOf(bVar.f63481b));
                unsafe.putInt(t14, j15, i17);
                return iM52469L;
            case 55:
            case GuestsPickerUtils.MAX_RAIL_SENIORS_AGE /* 62 */:
                if (i18 != 0) {
                    return i14;
                }
                int iM52466I = C19229e.m52466I(bArr, i14, bVar);
                unsafe.putObject(t14, j14, Integer.valueOf(bVar.f63480a));
                unsafe.putInt(t14, j15, i17);
                return iM52466I;
            case 56:
            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                if (i18 != 1) {
                    return i14;
                }
                unsafe.putObject(t14, j14, Long.valueOf(C19229e.m52481j(bArr, i14)));
                int i28 = i14 + 8;
                unsafe.putInt(t14, j15, i17);
                return i28;
            case 57:
            case 64:
                if (i18 != 5) {
                    return i14;
                }
                unsafe.putObject(t14, j14, Integer.valueOf(C19229e.m52479h(bArr, i14)));
                int i29 = i14 + 4;
                unsafe.putInt(t14, j15, i17);
                return i29;
            case 58:
                if (i18 != 0) {
                    return i14;
                }
                int iM52469L2 = C19229e.m52469L(bArr, i14, bVar);
                unsafe.putObject(t14, j14, Boolean.valueOf(bVar.f63481b != 0));
                unsafe.putInt(t14, j15, i17);
                return iM52469L2;
            case 59:
                if (i18 != 2) {
                    return i14;
                }
                int iM52466I2 = C19229e.m52466I(bArr, i14, bVar);
                int i34 = bVar.f63480a;
                if (i34 == 0) {
                    unsafe.putObject(t14, j14, "");
                } else {
                    if ((i19 & 536870912) != 0 && !C19267q1.m53030n(bArr, iM52466I2, iM52466I2 + i34)) {
                        throw InvalidProtocolBufferException.m52394c();
                    }
                    unsafe.putObject(t14, j14, new String(bArr, iM52466I2, i34, C19218a0.f63435a));
                    iM52466I2 += i34;
                }
                unsafe.putInt(t14, j15, i17);
                return iM52466I2;
            case 60:
                if (i18 != 2) {
                    return i14;
                }
                int iM52487p = C19229e.m52487p(m53129u(i25), bArr, i14, i15, bVar);
                object = unsafe.getInt(t14, j15) == i17 ? unsafe.getObject(t14, j14) : null;
                if (object == null) {
                    unsafe.putObject(t14, j14, bVar.f63482c);
                } else {
                    unsafe.putObject(t14, j14, C19218a0.m52419h(object, bVar.f63482c));
                }
                unsafe.putInt(t14, j15, i17);
                return iM52487p;
            case Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE /* 61 */:
                if (i18 != 2) {
                    return i14;
                }
                int iM52473b = C19229e.m52473b(bArr, i14, bVar);
                unsafe.putObject(t14, j14, bVar.f63482c);
                unsafe.putInt(t14, j15, i17);
                return iM52473b;
            case Constants.MERCH_WEB_VIEW_REQUEST_CODE /* 63 */:
                if (i18 != 0) {
                    return i14;
                }
                int iM52466I3 = C19229e.m52466I(bArr, i14, bVar);
                int i35 = bVar.f63480a;
                C19218a0.e eVarM53125s = m53125s(i25);
                if (eVarM53125s != null && !eVarM53125s.isInRange(i35)) {
                    m53090v(t14).m52911n(i16, Long.valueOf(i35));
                    return iM52466I3;
                }
                unsafe.putObject(t14, j14, Integer.valueOf(i35));
                unsafe.putInt(t14, j15, i17);
                return iM52466I3;
            case 66:
                if (i18 != 0) {
                    return i14;
                }
                int iM52466I4 = C19229e.m52466I(bArr, i14, bVar);
                unsafe.putObject(t14, j14, Integer.valueOf(AbstractC19244j.m52740b(bVar.f63480a)));
                unsafe.putInt(t14, j15, i17);
                return iM52466I4;
            case 67:
                if (i18 != 0) {
                    return i14;
                }
                int iM52469L3 = C19229e.m52469L(bArr, i14, bVar);
                unsafe.putObject(t14, j14, Long.valueOf(AbstractC19244j.m52741c(bVar.f63481b)));
                unsafe.putInt(t14, j15, i17);
                return iM52469L3;
            case 68:
                if (i18 == 3) {
                    int iM52485n = C19229e.m52485n(m53129u(i25), bArr, i14, i15, (i16 & (-8)) | 4, bVar);
                    object = unsafe.getInt(t14, j15) == i17 ? unsafe.getObject(t14, j14) : null;
                    if (object == null) {
                        unsafe.putObject(t14, j14, bVar.f63482c);
                    } else {
                        unsafe.putObject(t14, j14, C19218a0.m52419h(object, bVar.f63482c));
                    }
                    unsafe.putInt(t14, j15, i17);
                    return iM52485n;
                }
                break;
        }
        return i14;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19234f1
    /* renamed from: c */
    public boolean mo52574c(T t14, T t15) {
        int length = this.f63665a.length;
        for (int i14 = 0; i14 < length; i14 += 3) {
            if (!m53119o(t14, t15, i14)) {
                return false;
            }
        }
        if (!this.f63679o.mo52869g(t14).equals(this.f63679o.mo52869g(t15))) {
            return false;
        }
        if (this.f63670f) {
            return this.f63680p.mo53008c(t14).equals(this.f63680p.mo53008c(t15));
        }
        return true;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:23:0x0090. Please report as an issue. */
    /* renamed from: c0 */
    public int m53106c0(T t14, byte[] bArr, int i14, int i15, int i16, C19229e.b bVar) throws IOException {
        T t15;
        Unsafe unsafe;
        C19275t0<T> c19275t0;
        int i17;
        int i18;
        int i19;
        C19229e.b bVar2;
        int i24;
        int i25;
        T t16;
        int iM52464G;
        int i26;
        int i27;
        int i28;
        int i29;
        int i34;
        int i35;
        int i36;
        int i37;
        T t17;
        Unsafe unsafe2;
        byte[] bArr2;
        int i38;
        Unsafe unsafe3;
        byte[] bArr3;
        int iM52466I;
        int i39;
        int i44;
        byte[] bArr4;
        int iM52487p;
        C19275t0<T> c19275t02 = this;
        T t18 = t14;
        byte[] bArr5 = bArr;
        int i45 = i15;
        C19229e.b bVar3 = bVar;
        Unsafe unsafe4 = f63664s;
        int i46 = -1;
        int i47 = i14;
        int i48 = -1;
        int i49 = -1;
        int i54 = 0;
        int i55 = 0;
        int i56 = 0;
        while (true) {
            if (i47 < i45) {
                int iM52465H = i47 + 1;
                int i57 = bArr5[i47];
                if (i57 < 0) {
                    iM52465H = C19229e.m52465H(i57, bArr5, iM52465H, bVar3);
                    i57 = bVar3.f63480a;
                }
                int i58 = iM52465H;
                i56 = i57;
                int i59 = i56 >>> 3;
                int i64 = i56 & 7;
                int iM53110g0 = i59 > i48 ? c19275t02.m53110g0(i59, i54 / 3) : c19275t02.m53109f0(i59);
                if (iM53110g0 == i46) {
                    i17 = i58;
                    unsafe = unsafe4;
                    i18 = i49;
                    i19 = i59;
                    bVar2 = bVar;
                    c19275t0 = c19275t02;
                    i24 = i56;
                    i25 = 0;
                } else {
                    int i65 = c19275t02.f63665a[iM53110g0 + 1];
                    int iM53088q0 = m53088q0(i65);
                    int i66 = i49;
                    long jM53079U = m53079U(i65);
                    if (iM53088q0 <= 17) {
                        int i67 = c19275t02.f63665a[iM53110g0 + 2];
                        int i68 = 1 << (i67 >>> 20);
                        int i69 = i67 & 1048575;
                        i19 = i59;
                        if (i69 != i66) {
                            i29 = iM53088q0;
                            if (i66 != -1) {
                                unsafe4.putInt(t18, i66, i55);
                            }
                            i35 = i69;
                            i34 = unsafe4.getInt(t18, i69);
                        } else {
                            i29 = iM53088q0;
                            i34 = i55;
                            i35 = i66;
                        }
                        switch (i29) {
                            case 0:
                                i36 = iM53110g0;
                                i37 = i58;
                                bVar2 = bVar;
                                t17 = t18;
                                unsafe2 = unsafe4;
                                bArr2 = bArr;
                                if (i64 == 1) {
                                    C19264p1.m52955K(t17, jM53079U, C19229e.m52475d(bArr2, i37));
                                    i47 = i37 + 8;
                                    i38 = i34 | i68;
                                    i45 = i15;
                                    bVar3 = bVar2;
                                    i49 = i35;
                                    i54 = i36;
                                    i48 = i19;
                                    i55 = i38;
                                    bArr5 = bArr2;
                                    unsafe4 = unsafe2;
                                    t18 = t17;
                                    i46 = -1;
                                    break;
                                } else {
                                    c19275t0 = c19275t02;
                                    unsafe = unsafe2;
                                    i17 = i37;
                                    i18 = i35;
                                    i24 = i56;
                                    i55 = i34;
                                    i25 = i36;
                                    break;
                                }
                            case 1:
                                i36 = iM53110g0;
                                i37 = i58;
                                bVar2 = bVar;
                                t17 = t18;
                                unsafe2 = unsafe4;
                                bArr2 = bArr;
                                if (i64 == 5) {
                                    C19264p1.m52956L(t17, jM53079U, C19229e.m52483l(bArr2, i37));
                                    i47 = i37 + 4;
                                    i38 = i34 | i68;
                                    i45 = i15;
                                    bVar3 = bVar2;
                                    i49 = i35;
                                    i54 = i36;
                                    i48 = i19;
                                    i55 = i38;
                                    bArr5 = bArr2;
                                    unsafe4 = unsafe2;
                                    t18 = t17;
                                    i46 = -1;
                                    break;
                                } else {
                                    c19275t0 = c19275t02;
                                    unsafe = unsafe2;
                                    i17 = i37;
                                    i18 = i35;
                                    i24 = i56;
                                    i55 = i34;
                                    i25 = i36;
                                    break;
                                }
                            case 2:
                            case 3:
                                i36 = iM53110g0;
                                unsafe3 = unsafe4;
                                i37 = i58;
                                bArr2 = bArr;
                                bVar2 = bVar;
                                if (i64 == 0) {
                                    int iM52469L = C19229e.m52469L(bArr2, i37, bVar2);
                                    T t19 = t18;
                                    unsafe2 = unsafe3;
                                    unsafe2.putLong(t19, jM53079U, bVar2.f63481b);
                                    t17 = t19;
                                    i38 = i34 | i68;
                                    i45 = i15;
                                    i47 = iM52469L;
                                    bVar3 = bVar2;
                                    i49 = i35;
                                    i54 = i36;
                                    i48 = i19;
                                    i55 = i38;
                                    bArr5 = bArr2;
                                    unsafe4 = unsafe2;
                                    t18 = t17;
                                    i46 = -1;
                                    break;
                                } else {
                                    unsafe2 = unsafe3;
                                    c19275t0 = c19275t02;
                                    unsafe = unsafe2;
                                    i17 = i37;
                                    i18 = i35;
                                    i24 = i56;
                                    i55 = i34;
                                    i25 = i36;
                                    break;
                                }
                            case 4:
                            case 11:
                                i36 = iM53110g0;
                                unsafe3 = unsafe4;
                                i37 = i58;
                                bArr3 = bArr;
                                bVar2 = bVar;
                                if (i64 == 0) {
                                    iM52466I = C19229e.m52466I(bArr3, i37, bVar2);
                                    unsafe3.putInt(t18, jM53079U, bVar2.f63480a);
                                    Unsafe unsafe5 = unsafe3;
                                    i47 = iM52466I;
                                    bArr5 = bArr3;
                                    unsafe4 = unsafe5;
                                    bVar3 = bVar2;
                                    i49 = i35;
                                    i54 = i36;
                                    i48 = i19;
                                    i46 = -1;
                                    i55 = i34 | i68;
                                    i45 = i15;
                                    break;
                                } else {
                                    unsafe2 = unsafe3;
                                    c19275t0 = c19275t02;
                                    unsafe = unsafe2;
                                    i17 = i37;
                                    i18 = i35;
                                    i24 = i56;
                                    i55 = i34;
                                    i25 = i36;
                                    break;
                                }
                            case 5:
                            case 14:
                                i36 = iM53110g0;
                                unsafe3 = unsafe4;
                                bArr3 = bArr;
                                bVar2 = bVar;
                                if (i64 == 1) {
                                    T t24 = t18;
                                    unsafe3.putLong(t24, jM53079U, C19229e.m52481j(bArr3, i58));
                                    unsafe3 = unsafe3;
                                    t18 = t24;
                                    iM52466I = i58 + 8;
                                    Unsafe unsafe52 = unsafe3;
                                    i47 = iM52466I;
                                    bArr5 = bArr3;
                                    unsafe4 = unsafe52;
                                    bVar3 = bVar2;
                                    i49 = i35;
                                    i54 = i36;
                                    i48 = i19;
                                    i46 = -1;
                                    i55 = i34 | i68;
                                    i45 = i15;
                                    break;
                                } else {
                                    i37 = i58;
                                    unsafe2 = unsafe3;
                                    c19275t0 = c19275t02;
                                    unsafe = unsafe2;
                                    i17 = i37;
                                    i18 = i35;
                                    i24 = i56;
                                    i55 = i34;
                                    i25 = i36;
                                    break;
                                }
                            case 6:
                            case 13:
                                i36 = iM53110g0;
                                unsafe3 = unsafe4;
                                i39 = i58;
                                bArr3 = bArr;
                                bVar2 = bVar;
                                if (i64 == 5) {
                                    unsafe3.putInt(t18, jM53079U, C19229e.m52479h(bArr3, i39));
                                    iM52466I = i39 + 4;
                                    Unsafe unsafe522 = unsafe3;
                                    i47 = iM52466I;
                                    bArr5 = bArr3;
                                    unsafe4 = unsafe522;
                                    bVar3 = bVar2;
                                    i49 = i35;
                                    i54 = i36;
                                    i48 = i19;
                                    i46 = -1;
                                    i55 = i34 | i68;
                                    i45 = i15;
                                    break;
                                } else {
                                    unsafe2 = unsafe3;
                                    i37 = i39;
                                    c19275t0 = c19275t02;
                                    unsafe = unsafe2;
                                    i17 = i37;
                                    i18 = i35;
                                    i24 = i56;
                                    i55 = i34;
                                    i25 = i36;
                                    break;
                                }
                            case 7:
                                i36 = iM53110g0;
                                unsafe3 = unsafe4;
                                i39 = i58;
                                bArr3 = bArr;
                                bVar2 = bVar;
                                if (i64 == 0) {
                                    iM52466I = C19229e.m52469L(bArr3, i39, bVar2);
                                    C19264p1.m52949E(t18, jM53079U, bVar2.f63481b != 0);
                                    Unsafe unsafe5222 = unsafe3;
                                    i47 = iM52466I;
                                    bArr5 = bArr3;
                                    unsafe4 = unsafe5222;
                                    bVar3 = bVar2;
                                    i49 = i35;
                                    i54 = i36;
                                    i48 = i19;
                                    i46 = -1;
                                    i55 = i34 | i68;
                                    i45 = i15;
                                    break;
                                } else {
                                    unsafe2 = unsafe3;
                                    i37 = i39;
                                    c19275t0 = c19275t02;
                                    unsafe = unsafe2;
                                    i17 = i37;
                                    i18 = i35;
                                    i24 = i56;
                                    i55 = i34;
                                    i25 = i36;
                                    break;
                                }
                            case 8:
                                i36 = iM53110g0;
                                unsafe3 = unsafe4;
                                i39 = i58;
                                bArr3 = bArr;
                                bVar2 = bVar;
                                if (i64 == 2) {
                                    iM52466I = (i65 & 536870912) == 0 ? C19229e.m52460C(bArr3, i39, bVar2) : C19229e.m52463F(bArr3, i39, bVar2);
                                    unsafe3.putObject(t18, jM53079U, bVar2.f63482c);
                                    Unsafe unsafe52222 = unsafe3;
                                    i47 = iM52466I;
                                    bArr5 = bArr3;
                                    unsafe4 = unsafe52222;
                                    bVar3 = bVar2;
                                    i49 = i35;
                                    i54 = i36;
                                    i48 = i19;
                                    i46 = -1;
                                    i55 = i34 | i68;
                                    i45 = i15;
                                    break;
                                } else {
                                    unsafe2 = unsafe3;
                                    i37 = i39;
                                    c19275t0 = c19275t02;
                                    unsafe = unsafe2;
                                    i17 = i37;
                                    i18 = i35;
                                    i24 = i56;
                                    i55 = i34;
                                    i25 = i36;
                                    break;
                                }
                            case 9:
                                i44 = i45;
                                bVar2 = bVar;
                                i36 = iM53110g0;
                                unsafe3 = unsafe4;
                                i39 = i58;
                                bArr4 = bArr;
                                if (i64 == 2) {
                                    iM52487p = C19229e.m52487p(c19275t02.m53129u(i36), bArr4, i39, i44, bVar2);
                                    if ((i34 & i68) == 0) {
                                        unsafe3.putObject(t18, jM53079U, bVar2.f63482c);
                                    } else {
                                        unsafe3.putObject(t18, jM53079U, C19218a0.m52419h(unsafe3.getObject(t18, jM53079U), bVar2.f63482c));
                                    }
                                    Unsafe unsafe6 = unsafe3;
                                    i47 = iM52487p;
                                    bArr5 = bArr4;
                                    unsafe4 = unsafe6;
                                    bVar3 = bVar2;
                                    i49 = i35;
                                    i54 = i36;
                                    i48 = i19;
                                    i55 = i34 | i68;
                                    i45 = i44;
                                    i46 = -1;
                                    break;
                                } else {
                                    unsafe2 = unsafe3;
                                    i37 = i39;
                                    c19275t0 = c19275t02;
                                    unsafe = unsafe2;
                                    i17 = i37;
                                    i18 = i35;
                                    i24 = i56;
                                    i55 = i34;
                                    i25 = i36;
                                    break;
                                }
                            case 10:
                                i44 = i45;
                                bVar2 = bVar;
                                i36 = iM53110g0;
                                unsafe3 = unsafe4;
                                i39 = i58;
                                bArr4 = bArr;
                                if (i64 == 2) {
                                    iM52487p = C19229e.m52473b(bArr4, i39, bVar2);
                                    unsafe3.putObject(t18, jM53079U, bVar2.f63482c);
                                    Unsafe unsafe62 = unsafe3;
                                    i47 = iM52487p;
                                    bArr5 = bArr4;
                                    unsafe4 = unsafe62;
                                    bVar3 = bVar2;
                                    i49 = i35;
                                    i54 = i36;
                                    i48 = i19;
                                    i55 = i34 | i68;
                                    i45 = i44;
                                    i46 = -1;
                                    break;
                                } else {
                                    unsafe2 = unsafe3;
                                    i37 = i39;
                                    c19275t0 = c19275t02;
                                    unsafe = unsafe2;
                                    i17 = i37;
                                    i18 = i35;
                                    i24 = i56;
                                    i55 = i34;
                                    i25 = i36;
                                    break;
                                }
                            case 12:
                                i36 = iM53110g0;
                                unsafe3 = unsafe4;
                                i39 = i58;
                                bArr4 = bArr;
                                bVar2 = bVar;
                                i44 = i45;
                                if (i64 != 0) {
                                    unsafe2 = unsafe3;
                                    i37 = i39;
                                    c19275t0 = c19275t02;
                                    unsafe = unsafe2;
                                    i17 = i37;
                                    i18 = i35;
                                    i24 = i56;
                                    i55 = i34;
                                    i25 = i36;
                                    break;
                                } else {
                                    iM52487p = C19229e.m52466I(bArr4, i39, bVar2);
                                    int i74 = bVar2.f63480a;
                                    C19218a0.e eVarM53125s = c19275t02.m53125s(i36);
                                    if (eVarM53125s == null || eVarM53125s.isInRange(i74)) {
                                        unsafe3.putInt(t18, jM53079U, i74);
                                        Unsafe unsafe622 = unsafe3;
                                        i47 = iM52487p;
                                        bArr5 = bArr4;
                                        unsafe4 = unsafe622;
                                        bVar3 = bVar2;
                                        i49 = i35;
                                        i54 = i36;
                                        i48 = i19;
                                        i55 = i34 | i68;
                                        i45 = i44;
                                        i46 = -1;
                                        break;
                                    } else {
                                        m53090v(t18).m52911n(i56, Long.valueOf(i74));
                                        i47 = iM52487p;
                                        bArr5 = bArr4;
                                        unsafe4 = unsafe3;
                                        i45 = i44;
                                        bVar3 = bVar2;
                                        i49 = i35;
                                        i55 = i34;
                                        i54 = i36;
                                        i48 = i19;
                                        i46 = -1;
                                    }
                                }
                                break;
                            case 15:
                                i36 = iM53110g0;
                                unsafe3 = unsafe4;
                                i39 = i58;
                                bArr4 = bArr;
                                bVar2 = bVar;
                                i44 = i45;
                                if (i64 == 0) {
                                    iM52487p = C19229e.m52466I(bArr4, i39, bVar2);
                                    unsafe3.putInt(t18, jM53079U, AbstractC19244j.m52740b(bVar2.f63480a));
                                    Unsafe unsafe6222 = unsafe3;
                                    i47 = iM52487p;
                                    bArr5 = bArr4;
                                    unsafe4 = unsafe6222;
                                    bVar3 = bVar2;
                                    i49 = i35;
                                    i54 = i36;
                                    i48 = i19;
                                    i55 = i34 | i68;
                                    i45 = i44;
                                    i46 = -1;
                                    break;
                                } else {
                                    unsafe2 = unsafe3;
                                    i37 = i39;
                                    c19275t0 = c19275t02;
                                    unsafe = unsafe2;
                                    i17 = i37;
                                    i18 = i35;
                                    i24 = i56;
                                    i55 = i34;
                                    i25 = i36;
                                    break;
                                }
                            case 16:
                                i36 = iM53110g0;
                                i39 = i58;
                                if (i64 == 0) {
                                    int iM52469L2 = C19229e.m52469L(bArr, i39, bVar);
                                    T t25 = t18;
                                    Unsafe unsafe7 = unsafe4;
                                    unsafe7.putLong(t25, jM53079U, AbstractC19244j.m52741c(bVar.f63481b));
                                    t18 = t25;
                                    int i75 = i35;
                                    i55 = i34 | i68;
                                    bArr5 = bArr;
                                    unsafe4 = unsafe7;
                                    i47 = iM52469L2;
                                    bVar3 = bVar;
                                    i49 = i75;
                                    i45 = i15;
                                    i54 = i36;
                                    i48 = i19;
                                    i46 = -1;
                                    break;
                                } else {
                                    unsafe3 = unsafe4;
                                    bVar2 = bVar;
                                    unsafe2 = unsafe3;
                                    i37 = i39;
                                    c19275t0 = c19275t02;
                                    unsafe = unsafe2;
                                    i17 = i37;
                                    i18 = i35;
                                    i24 = i56;
                                    i55 = i34;
                                    i25 = i36;
                                    break;
                                }
                            case 17:
                                if (i64 == 3) {
                                    int i76 = iM53110g0;
                                    int iM52485n = C19229e.m52485n(c19275t02.m53129u(iM53110g0), bArr, i58, i45, (i19 << 3) | 4, bVar);
                                    if ((i34 & i68) == 0) {
                                        unsafe4.putObject(t18, jM53079U, bVar.f63482c);
                                    } else {
                                        unsafe4.putObject(t18, jM53079U, C19218a0.m52419h(unsafe4.getObject(t18, jM53079U), bVar.f63482c));
                                    }
                                    i47 = iM52485n;
                                    bArr5 = bArr;
                                    bVar3 = bVar;
                                    i49 = i35;
                                    i54 = i76;
                                    i46 = -1;
                                    i45 = i15;
                                    i55 = i34 | i68;
                                    i48 = i19;
                                    break;
                                } else {
                                    i36 = iM53110g0;
                                    bVar2 = bVar;
                                    unsafe2 = unsafe4;
                                    i37 = i58;
                                    c19275t0 = c19275t02;
                                    unsafe = unsafe2;
                                    i17 = i37;
                                    i18 = i35;
                                    i24 = i56;
                                    i55 = i34;
                                    i25 = i36;
                                    break;
                                }
                            default:
                                bVar2 = bVar;
                                i36 = iM53110g0;
                                unsafe2 = unsafe4;
                                i37 = i58;
                                c19275t0 = c19275t02;
                                unsafe = unsafe2;
                                i17 = i37;
                                i18 = i35;
                                i24 = i56;
                                i55 = i34;
                                i25 = i36;
                                break;
                        }
                    } else {
                        int i77 = iM53110g0;
                        i19 = i59;
                        T t26 = t18;
                        Unsafe unsafe8 = unsafe4;
                        i18 = i66;
                        if (iM53088q0 == 27) {
                            if (i64 == 2) {
                                C19218a0.i iVarMo52422a = (C19218a0.i) unsafe8.getObject(t26, jM53079U);
                                if (!iVarMo52422a.mo52424g()) {
                                    int size = iVarMo52422a.size();
                                    iVarMo52422a = iVarMo52422a.mo52422a(size == 0 ? 10 : size * 2);
                                    unsafe8.putObject(t26, jM53079U, iVarMo52422a);
                                }
                                unsafe4 = unsafe8;
                                int iM52488q = C19229e.m52488q(c19275t02.m53129u(i77), i56, bArr, i58, i15, iVarMo52422a, bVar);
                                bArr5 = bArr;
                                i45 = i15;
                                bVar3 = bVar;
                                i47 = iM52488q;
                                t18 = t26;
                                i54 = i77;
                                i48 = i19;
                                i49 = i18;
                                i46 = -1;
                            } else {
                                unsafe = unsafe8;
                                i28 = i58;
                                i26 = i55;
                                i27 = i56;
                                i25 = i77;
                                c19275t0 = this;
                                bVar2 = bVar;
                                i17 = i28;
                                i24 = i27;
                            }
                        } else if (iM53088q0 <= 49) {
                            unsafe = unsafe8;
                            i26 = i55;
                            int iM53108e0 = c19275t02.m53108e0(t14, bArr, i58, i15, i56, i19, i64, i77, i65, iM53088q0, jM53079U, bVar);
                            i27 = i56;
                            i25 = i77;
                            if (iM53108e0 != i58) {
                                c19275t02 = this;
                                t18 = t14;
                                bArr5 = bArr;
                                i45 = i15;
                                i47 = iM53108e0;
                                i54 = i25;
                                i55 = i26;
                                i48 = i19;
                                i49 = i18;
                                unsafe4 = unsafe;
                                bVar3 = bVar;
                                i56 = i27;
                                i46 = -1;
                            } else {
                                c19275t0 = this;
                                bVar2 = bVar;
                                i17 = iM53108e0;
                                i24 = i27;
                            }
                        } else {
                            unsafe = unsafe8;
                            i26 = i55;
                            i27 = i56;
                            i25 = i77;
                            i28 = i58;
                            if (iM53088q0 != 50) {
                                int iM53105b0 = m53105b0(t14, bArr, i28, i15, i27, i19, i64, i65, iM53088q0, jM53079U, i25, bVar);
                                c19275t0 = this;
                                i24 = i27;
                                bVar2 = bVar;
                                if (iM53105b0 != i28) {
                                    t18 = t14;
                                    bArr5 = bArr;
                                    i45 = i15;
                                    i47 = iM53105b0;
                                    bVar3 = bVar2;
                                    i54 = i25;
                                    i55 = i26;
                                    i48 = i19;
                                    i49 = i18;
                                    i46 = -1;
                                    i56 = i24;
                                    c19275t02 = c19275t0;
                                    unsafe4 = unsafe;
                                } else {
                                    i17 = iM53105b0;
                                }
                            } else if (i64 == 2) {
                                int iM53104a0 = m53104a0(t14, bArr, i28, i15, i25, jM53079U, bVar);
                                if (iM53104a0 != i28) {
                                    c19275t02 = this;
                                    t18 = t14;
                                    bArr5 = bArr;
                                    i45 = i15;
                                    bVar3 = bVar;
                                    i47 = iM53104a0;
                                    i54 = i25;
                                    i55 = i26;
                                    i48 = i19;
                                    i49 = i18;
                                    unsafe4 = unsafe;
                                    i56 = i27;
                                    i46 = -1;
                                } else {
                                    c19275t0 = this;
                                    bVar2 = bVar;
                                    i17 = iM53104a0;
                                    i24 = i27;
                                }
                            } else {
                                c19275t0 = this;
                                bVar2 = bVar;
                                i17 = i28;
                                i24 = i27;
                            }
                        }
                        i55 = i26;
                    }
                }
                if (i24 != i16 || i16 == 0) {
                    if (!c19275t0.f63670f || bVar2.f63483d == C19262p.m52943b()) {
                        t16 = t14;
                        iM52464G = C19229e.m52464G(i24, bArr, i17, i15, m53090v(t16), bVar);
                        i45 = i15;
                    } else {
                        iM52464G = C19229e.m52478g(i24, bArr, i17, i15, t14, c19275t0.f63669e, c19275t0.f63679o, bVar2);
                        t16 = t14;
                        i45 = i15;
                    }
                    i47 = iM52464G;
                    bArr5 = bArr;
                    bVar3 = bVar;
                    t18 = t16;
                    i54 = i25;
                    i48 = i19;
                    i49 = i18;
                    i46 = -1;
                    i56 = i24;
                    c19275t02 = c19275t0;
                    unsafe4 = unsafe;
                } else {
                    t15 = t14;
                    i45 = i15;
                    i56 = i24;
                    i47 = i17;
                    i49 = i18;
                }
            } else {
                t15 = t18;
                unsafe = unsafe4;
                c19275t0 = c19275t02;
            }
        }
        if (i49 != -1) {
            unsafe.putInt(t15, i49, i55);
        }
        C19255m1 c19255m1 = null;
        for (int i78 = c19275t0.f63675k; i78 < c19275t0.f63676l; i78++) {
            c19255m1 = (C19255m1) c19275t0.m53121p(t15, c19275t0.f63674j[i78], c19255m1, c19275t0.f63679o);
        }
        if (c19255m1 != null) {
            c19275t0.f63679o.mo52877o(t15, c19255m1);
        }
        if (i16 == 0) {
            if (i47 != i45) {
                throw InvalidProtocolBufferException.m52398g();
            }
        } else if (i47 > i45 || i56 != i16) {
            throw InvalidProtocolBufferException.m52398g();
        }
        return i47;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19234f1
    /* renamed from: d */
    public void mo52575d(T t14) {
        int i14;
        int i15 = this.f63675k;
        while (true) {
            i14 = this.f63676l;
            if (i15 >= i14) {
                break;
            }
            long jM53079U = m53079U(m53124r0(this.f63674j[i15]));
            Object objM52945A = C19264p1.m52945A(t14, jM53079U);
            if (objM52945A != null) {
                C19264p1.m52959O(t14, jM53079U, this.f63681q.mo52857c(objM52945A));
            }
            i15++;
        }
        int length = this.f63674j.length;
        while (i14 < length) {
            this.f63678n.mo52596c(t14, this.f63674j[i14]);
            i14++;
        }
        this.f63679o.mo52872j(t14);
        if (this.f63670f) {
            this.f63680p.mo53011f(t14);
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:16:0x0053. Please report as an issue. */
    /* renamed from: d0 */
    public final int m53107d0(T t14, byte[] bArr, int i14, int i15, C19229e.b bVar) throws IOException {
        Unsafe unsafe;
        int i16;
        int i17;
        int i18;
        Unsafe unsafe2;
        int iM52469L;
        int i19;
        int i24;
        int i25;
        C19275t0<T> c19275t0 = this;
        byte[] bArr2 = bArr;
        int i26 = i15;
        C19229e.b bVar2 = bVar;
        Unsafe unsafe3 = f63664s;
        int i27 = -1;
        int iM52464G = i14;
        int i28 = -1;
        int i29 = 0;
        while (iM52464G < i26) {
            int iM52465H = iM52464G + 1;
            int i34 = bArr2[iM52464G];
            if (i34 < 0) {
                iM52465H = C19229e.m52465H(i34, bArr2, iM52465H, bVar2);
                i34 = bVar2.f63480a;
            }
            int i35 = iM52465H;
            int i36 = i34;
            int i37 = i36 >>> 3;
            int i38 = i36 & 7;
            int iM53110g0 = i37 > i28 ? c19275t0.m53110g0(i37, i29 / 3) : c19275t0.m53109f0(i37);
            if (iM53110g0 == i27) {
                unsafe = unsafe3;
                i16 = i35;
                i17 = i37;
                iM53110g0 = 0;
            } else {
                int i39 = c19275t0.f63665a[iM53110g0 + 1];
                int iM53088q0 = m53088q0(i39);
                long jM53079U = m53079U(i39);
                if (iM53088q0 <= 17) {
                    switch (iM53088q0) {
                        case 0:
                            i18 = i36;
                            if (i38 == 1) {
                                C19264p1.m52955K(t14, jM53079U, C19229e.m52475d(bArr2, i35));
                                iM52464G = i35 + 8;
                                i28 = i37;
                                i29 = iM53110g0;
                                break;
                            }
                            unsafe = unsafe3;
                            i19 = i35;
                            i24 = i37;
                            i25 = i18;
                            i16 = i19;
                            i17 = i24;
                            i36 = i25;
                            break;
                        case 1:
                            i18 = i36;
                            if (i38 == 5) {
                                C19264p1.m52956L(t14, jM53079U, C19229e.m52483l(bArr2, i35));
                                iM52464G = i35 + 4;
                                i28 = i37;
                                i29 = iM53110g0;
                                break;
                            }
                            unsafe = unsafe3;
                            i19 = i35;
                            i24 = i37;
                            i25 = i18;
                            i16 = i19;
                            i17 = i24;
                            i36 = i25;
                            break;
                        case 2:
                        case 3:
                            i18 = i36;
                            unsafe2 = unsafe3;
                            if (i38 != 0) {
                                unsafe = unsafe2;
                                i19 = i35;
                                i24 = i37;
                                i25 = i18;
                                i16 = i19;
                                i17 = i24;
                                i36 = i25;
                                break;
                            } else {
                                iM52469L = C19229e.m52469L(bArr2, i35, bVar2);
                                unsafe3 = unsafe2;
                                unsafe3.putLong(t14, jM53079U, bVar2.f63481b);
                                iM52464G = iM52469L;
                                i28 = i37;
                                i29 = iM53110g0;
                                break;
                            }
                        case 4:
                        case 11:
                            i18 = i36;
                            unsafe2 = unsafe3;
                            if (i38 == 0) {
                                iM52464G = C19229e.m52466I(bArr2, i35, bVar2);
                                unsafe2.putInt(t14, jM53079U, bVar2.f63480a);
                                unsafe3 = unsafe2;
                                i28 = i37;
                                i29 = iM53110g0;
                                break;
                            }
                            unsafe = unsafe2;
                            i19 = i35;
                            i24 = i37;
                            i25 = i18;
                            i16 = i19;
                            i17 = i24;
                            i36 = i25;
                            break;
                        case 5:
                        case 14:
                            i18 = i36;
                            unsafe2 = unsafe3;
                            if (i38 == 1) {
                                unsafe2.putLong(t14, jM53079U, C19229e.m52481j(bArr2, i35));
                                unsafe2 = unsafe2;
                                iM52464G = i35 + 8;
                                unsafe3 = unsafe2;
                                i28 = i37;
                                i29 = iM53110g0;
                                break;
                            }
                            unsafe = unsafe2;
                            i19 = i35;
                            i24 = i37;
                            i25 = i18;
                            i16 = i19;
                            i17 = i24;
                            i36 = i25;
                            break;
                        case 6:
                        case 13:
                            i18 = i36;
                            unsafe2 = unsafe3;
                            if (i38 == 5) {
                                unsafe2.putInt(t14, jM53079U, C19229e.m52479h(bArr2, i35));
                                iM52464G = i35 + 4;
                                unsafe3 = unsafe2;
                                i28 = i37;
                                i29 = iM53110g0;
                                break;
                            }
                            unsafe = unsafe2;
                            i19 = i35;
                            i24 = i37;
                            i25 = i18;
                            i16 = i19;
                            i17 = i24;
                            i36 = i25;
                            break;
                        case 7:
                            i18 = i36;
                            unsafe2 = unsafe3;
                            if (i38 == 0) {
                                iM52464G = C19229e.m52469L(bArr2, i35, bVar2);
                                C19264p1.m52949E(t14, jM53079U, bVar2.f63481b != 0);
                                unsafe3 = unsafe2;
                                i28 = i37;
                                i29 = iM53110g0;
                                break;
                            }
                            unsafe = unsafe2;
                            i19 = i35;
                            i24 = i37;
                            i25 = i18;
                            i16 = i19;
                            i17 = i24;
                            i36 = i25;
                            break;
                        case 8:
                            i18 = i36;
                            unsafe2 = unsafe3;
                            if (i38 == 2) {
                                iM52464G = (536870912 & i39) == 0 ? C19229e.m52460C(bArr2, i35, bVar2) : C19229e.m52463F(bArr2, i35, bVar2);
                                unsafe2.putObject(t14, jM53079U, bVar2.f63482c);
                                unsafe3 = unsafe2;
                                i28 = i37;
                                i29 = iM53110g0;
                                break;
                            }
                            unsafe = unsafe2;
                            i19 = i35;
                            i24 = i37;
                            i25 = i18;
                            i16 = i19;
                            i17 = i24;
                            i36 = i25;
                            break;
                        case 9:
                            i18 = i36;
                            unsafe2 = unsafe3;
                            if (i38 == 2) {
                                iM52464G = C19229e.m52487p(c19275t0.m53129u(iM53110g0), bArr2, i35, i26, bVar2);
                                Object object = unsafe2.getObject(t14, jM53079U);
                                if (object == null) {
                                    unsafe2.putObject(t14, jM53079U, bVar2.f63482c);
                                } else {
                                    unsafe2.putObject(t14, jM53079U, C19218a0.m52419h(object, bVar2.f63482c));
                                }
                                unsafe3 = unsafe2;
                                i28 = i37;
                                i29 = iM53110g0;
                                break;
                            }
                            unsafe = unsafe2;
                            i19 = i35;
                            i24 = i37;
                            i25 = i18;
                            i16 = i19;
                            i17 = i24;
                            i36 = i25;
                            break;
                        case 10:
                            i18 = i36;
                            unsafe2 = unsafe3;
                            if (i38 == 2) {
                                iM52464G = C19229e.m52473b(bArr2, i35, bVar2);
                                unsafe2.putObject(t14, jM53079U, bVar2.f63482c);
                                unsafe3 = unsafe2;
                                i28 = i37;
                                i29 = iM53110g0;
                                break;
                            }
                            unsafe = unsafe2;
                            i19 = i35;
                            i24 = i37;
                            i25 = i18;
                            i16 = i19;
                            i17 = i24;
                            i36 = i25;
                            break;
                        case 12:
                            unsafe2 = unsafe3;
                            if (i38 == 0) {
                                iM52464G = C19229e.m52466I(bArr2, i35, bVar2);
                                unsafe2.putInt(t14, jM53079U, bVar2.f63480a);
                                unsafe3 = unsafe2;
                                i28 = i37;
                                i29 = iM53110g0;
                                break;
                            }
                            unsafe = unsafe2;
                            i19 = i35;
                            i24 = i37;
                            i25 = i36;
                            i16 = i19;
                            i17 = i24;
                            i36 = i25;
                            break;
                        case 15:
                            unsafe2 = unsafe3;
                            if (i38 == 0) {
                                iM52464G = C19229e.m52466I(bArr2, i35, bVar2);
                                unsafe2.putInt(t14, jM53079U, AbstractC19244j.m52740b(bVar2.f63480a));
                                unsafe3 = unsafe2;
                                i28 = i37;
                                i29 = iM53110g0;
                                break;
                            }
                            unsafe = unsafe2;
                            i19 = i35;
                            i24 = i37;
                            i25 = i36;
                            i16 = i19;
                            i17 = i24;
                            i36 = i25;
                            break;
                        case 16:
                            if (i38 != 0) {
                                unsafe2 = unsafe3;
                                unsafe = unsafe2;
                                i19 = i35;
                                i24 = i37;
                                i25 = i36;
                                i16 = i19;
                                i17 = i24;
                                i36 = i25;
                                break;
                            } else {
                                iM52469L = C19229e.m52469L(bArr2, i35, bVar2);
                                unsafe3.putLong(t14, jM53079U, AbstractC19244j.m52741c(bVar2.f63481b));
                                unsafe3 = unsafe3;
                                iM52464G = iM52469L;
                                i28 = i37;
                                i29 = iM53110g0;
                                break;
                            }
                        default:
                            unsafe = unsafe3;
                            i19 = i35;
                            i24 = i37;
                            i25 = i36;
                            i16 = i19;
                            i17 = i24;
                            i36 = i25;
                            break;
                    }
                } else {
                    i18 = i36;
                    if (iM53088q0 == 27) {
                        if (i38 == 2) {
                            C19218a0.i iVarMo52422a = (C19218a0.i) unsafe3.getObject(t14, jM53079U);
                            if (!iVarMo52422a.mo52424g()) {
                                int size = iVarMo52422a.size();
                                iVarMo52422a = iVarMo52422a.mo52422a(size == 0 ? 10 : size * 2);
                                unsafe3.putObject(t14, jM53079U, iVarMo52422a);
                            }
                            unsafe = unsafe3;
                            iM52464G = C19229e.m52488q(c19275t0.m53129u(iM53110g0), i18, bArr2, i35, i26, iVarMo52422a, bVar2);
                            bArr2 = bArr;
                            i26 = i15;
                            bVar2 = bVar;
                            i28 = i37;
                        }
                        unsafe = unsafe3;
                        i19 = i35;
                        i24 = i37;
                        i25 = i18;
                        i16 = i19;
                        i17 = i24;
                        i36 = i25;
                    } else {
                        unsafe = unsafe3;
                        if (iM53088q0 <= 49) {
                            int iM53108e0 = c19275t0.m53108e0(t14, bArr, i35, i15, i18, i37, i38, iM53110g0, i39, iM53088q0, jM53079U, bVar);
                            i25 = i18;
                            i24 = i37;
                            iM53110g0 = iM53110g0;
                            if (iM53108e0 != i35) {
                                c19275t0 = this;
                                i26 = i15;
                                bVar2 = bVar;
                                iM52464G = iM53108e0;
                                i28 = i24;
                                i29 = iM53110g0;
                                unsafe3 = unsafe;
                                i27 = -1;
                                bArr2 = bArr;
                            } else {
                                i16 = iM53108e0;
                                i17 = i24;
                                i36 = i25;
                            }
                        } else {
                            i24 = i37;
                            i25 = i18;
                            i19 = i35;
                            if (iM53088q0 == 50) {
                                if (i38 == 2) {
                                    int iM53104a0 = m53104a0(t14, bArr, i19, i15, iM53110g0, jM53079U, bVar);
                                    if (iM53104a0 != i19) {
                                        c19275t0 = this;
                                        bArr2 = bArr;
                                        i26 = i15;
                                        bVar2 = bVar;
                                        iM52464G = iM53104a0;
                                        i28 = i24;
                                    } else {
                                        i16 = iM53104a0;
                                    }
                                } else {
                                    i16 = i19;
                                }
                                i17 = i24;
                                i36 = i25;
                            } else {
                                i17 = i24;
                                i36 = i25;
                                int iM53105b0 = m53105b0(t14, bArr, i19, i15, i36, i17, i38, i39, iM53088q0, jM53079U, iM53110g0, bVar);
                                if (iM53105b0 != i19) {
                                    c19275t0 = this;
                                    i26 = i15;
                                    bVar2 = bVar;
                                    i28 = i17;
                                    iM52464G = iM53105b0;
                                    i29 = iM53110g0;
                                    unsafe3 = unsafe;
                                    i27 = -1;
                                    bArr2 = bArr;
                                } else {
                                    i16 = iM53105b0;
                                }
                            }
                        }
                    }
                    i29 = iM53110g0;
                    unsafe3 = unsafe;
                }
                i27 = -1;
            }
            iM52464G = C19229e.m52464G(i36, bArr, i16, i15, m53090v(t14), bVar);
            c19275t0 = this;
            bArr2 = bArr;
            bVar2 = bVar;
            i26 = i15;
            i28 = i17;
            i29 = iM53110g0;
            unsafe3 = unsafe;
            i27 = -1;
        }
        if (iM52464G == i26) {
            return iM52464G;
        }
        throw InvalidProtocolBufferException.m52398g();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19234f1
    /* renamed from: e */
    public int mo52576e(T t14) {
        return this.f63672h ? m53134x(t14) : m53132w(t14);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e0 */
    public final int m53108e0(T t14, byte[] bArr, int i14, int i15, int i16, int i17, int i18, int i19, long j14, int i24, long j15, C19229e.b bVar) throws IOException {
        int iM52467J;
        Unsafe unsafe = f63664s;
        C19218a0.i iVarMo52422a = (C19218a0.i) unsafe.getObject(t14, j15);
        if (!iVarMo52422a.mo52424g()) {
            int size = iVarMo52422a.size();
            iVarMo52422a = iVarMo52422a.mo52422a(size == 0 ? 10 : size * 2);
            unsafe.putObject(t14, j15, iVarMo52422a);
        }
        C19218a0.i iVar = iVarMo52422a;
        switch (i24) {
            case 18:
            case PendingPointsDialogFragment.HOTEL_DAYS /* 35 */:
                if (i18 == 2) {
                    return C19229e.m52490s(bArr, i14, iVar, bVar);
                }
                if (i18 == 1) {
                    return C19229e.m52476e(i16, bArr, i14, i15, iVar, bVar);
                }
                return i14;
            case 19:
            case 36:
                if (i18 == 2) {
                    return C19229e.m52493v(bArr, i14, iVar, bVar);
                }
                if (i18 == 5) {
                    return C19229e.m52484m(i16, bArr, i14, i15, iVar, bVar);
                }
                return i14;
            case 20:
            case 21:
            case PinConfig.BITMAP_LENGTH_DP /* 37 */:
            case 38:
                if (i18 == 2) {
                    return C19229e.m52497z(bArr, i14, iVar, bVar);
                }
                if (i18 == 0) {
                    return C19229e.m52470M(i16, bArr, i14, i15, iVar, bVar);
                }
                return i14;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i18 == 2) {
                    return C19229e.m52496y(bArr, i14, iVar, bVar);
                }
                if (i18 == 0) {
                    return C19229e.m52467J(i16, bArr, i14, i15, iVar, bVar);
                }
                return i14;
            case ConnectionResult.API_DISABLED /* 23 */:
            case 32:
            case 40:
            case 46:
                if (i18 == 2) {
                    return C19229e.m52492u(bArr, i14, iVar, bVar);
                }
                if (i18 == 1) {
                    return C19229e.m52482k(i16, bArr, i14, i15, iVar, bVar);
                }
                return i14;
            case 24:
            case 31:
            case RequestError.NO_DEV_KEY /* 41 */:
            case PendingPointsDialogFragment.CRUISE_DAYS /* 45 */:
                if (i18 == 2) {
                    return C19229e.m52491t(bArr, i14, iVar, bVar);
                }
                if (i18 == 5) {
                    return C19229e.m52480i(i16, bArr, i14, i15, iVar, bVar);
                }
                return i14;
            case 25:
            case 42:
                if (i18 == 2) {
                    return C19229e.m52489r(bArr, i14, iVar, bVar);
                }
                if (i18 == 0) {
                    return C19229e.m52472a(i16, bArr, i14, i15, iVar, bVar);
                }
                return i14;
            case PinConfig.BITMAP_WIDTH_DP /* 26 */:
                if (i18 == 2) {
                    return (j14 & 536870912) == 0 ? C19229e.m52461D(i16, bArr, i14, i15, iVar, bVar) : C19229e.m52462E(i16, bArr, i14, i15, iVar, bVar);
                }
                return i14;
            case 27:
                if (i18 == 2) {
                    return C19229e.m52488q(m53129u(i19), i16, bArr, i14, i15, iVar, bVar);
                }
                return i14;
            case Constants.MAX_NUMBER_OF_DAYS_SELECTED /* 28 */:
                if (i18 == 2) {
                    return C19229e.m52474c(i16, bArr, i14, i15, iVar, bVar);
                }
                return i14;
            case 30:
            case 44:
                if (i18 != 2) {
                    if (i18 == 0) {
                        iM52467J = C19229e.m52467J(i16, bArr, i14, i15, iVar, bVar);
                    }
                    return i14;
                }
                iM52467J = C19229e.m52496y(bArr, i14, iVar, bVar);
                AbstractC19284y abstractC19284y = (AbstractC19284y) t14;
                C19255m1 c19255m1 = abstractC19284y.unknownFields;
                if (c19255m1 == C19255m1.m52899e()) {
                    c19255m1 = null;
                }
                C19255m1 c19255m12 = (C19255m1) C19240h1.m52615A(i17, iVar, m53125s(i19), c19255m1, this.f63679o);
                if (c19255m12 != null) {
                    abstractC19284y.unknownFields = c19255m12;
                }
                return iM52467J;
            case WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT /* 33 */:
            case 47:
                if (i18 == 2) {
                    return C19229e.m52494w(bArr, i14, iVar, bVar);
                }
                if (i18 == 0) {
                    return C19229e.m52458A(i16, bArr, i14, i15, iVar, bVar);
                }
                return i14;
            case Presenter.FLAG_SKIP_ANIMATION_TIME /* 34 */:
            case 48:
                if (i18 == 2) {
                    return C19229e.m52495x(bArr, i14, iVar, bVar);
                }
                if (i18 == 0) {
                    return C19229e.m52459B(i16, bArr, i14, i15, iVar, bVar);
                }
                return i14;
            case 49:
                if (i18 == 3) {
                    return C19229e.m52486o(m53129u(i19), i16, bArr, i14, i15, iVar, bVar);
                }
                return i14;
            default:
                return i14;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19234f1
    /* renamed from: f */
    public T mo52577f() {
        return (T) this.f63677m.mo53172a(this.f63669e);
    }

    /* renamed from: f0 */
    public final int m53109f0(int i14) {
        if (i14 < this.f63667c || i14 > this.f63668d) {
            return -1;
        }
        return m53122p0(i14, 0);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19234f1
    /* renamed from: g */
    public int mo52578g(T t14) {
        int i14;
        int iM52417f;
        int length = this.f63665a.length;
        int i15 = 0;
        for (int i16 = 0; i16 < length; i16 += 3) {
            int iM53124r0 = m53124r0(i16);
            int iM53103T = m53103T(i16);
            long jM53079U = m53079U(iM53124r0);
            int iHashCode = 37;
            switch (m53088q0(iM53124r0)) {
                case 0:
                    i14 = i15 * 53;
                    iM52417f = C19218a0.m52417f(Double.doubleToLongBits(C19264p1.m52983v(t14, jM53079U)));
                    i15 = i14 + iM52417f;
                    break;
                case 1:
                    i14 = i15 * 53;
                    iM52417f = Float.floatToIntBits(C19264p1.m52984w(t14, jM53079U));
                    i15 = i14 + iM52417f;
                    break;
                case 2:
                    i14 = i15 * 53;
                    iM52417f = C19218a0.m52417f(C19264p1.m52986y(t14, jM53079U));
                    i15 = i14 + iM52417f;
                    break;
                case 3:
                    i14 = i15 * 53;
                    iM52417f = C19218a0.m52417f(C19264p1.m52986y(t14, jM53079U));
                    i15 = i14 + iM52417f;
                    break;
                case 4:
                    i14 = i15 * 53;
                    iM52417f = C19264p1.m52985x(t14, jM53079U);
                    i15 = i14 + iM52417f;
                    break;
                case 5:
                    i14 = i15 * 53;
                    iM52417f = C19218a0.m52417f(C19264p1.m52986y(t14, jM53079U));
                    i15 = i14 + iM52417f;
                    break;
                case 6:
                    i14 = i15 * 53;
                    iM52417f = C19264p1.m52985x(t14, jM53079U);
                    i15 = i14 + iM52417f;
                    break;
                case 7:
                    i14 = i15 * 53;
                    iM52417f = C19218a0.m52414c(C19264p1.m52977p(t14, jM53079U));
                    i15 = i14 + iM52417f;
                    break;
                case 8:
                    i14 = i15 * 53;
                    iM52417f = ((String) C19264p1.m52945A(t14, jM53079U)).hashCode();
                    i15 = i14 + iM52417f;
                    break;
                case 9:
                    Object objM52945A = C19264p1.m52945A(t14, jM53079U);
                    if (objM52945A != null) {
                        iHashCode = objM52945A.hashCode();
                    }
                    i15 = (i15 * 53) + iHashCode;
                    break;
                case 10:
                    i14 = i15 * 53;
                    iM52417f = C19264p1.m52945A(t14, jM53079U).hashCode();
                    i15 = i14 + iM52417f;
                    break;
                case 11:
                    i14 = i15 * 53;
                    iM52417f = C19264p1.m52985x(t14, jM53079U);
                    i15 = i14 + iM52417f;
                    break;
                case 12:
                    i14 = i15 * 53;
                    iM52417f = C19264p1.m52985x(t14, jM53079U);
                    i15 = i14 + iM52417f;
                    break;
                case 13:
                    i14 = i15 * 53;
                    iM52417f = C19264p1.m52985x(t14, jM53079U);
                    i15 = i14 + iM52417f;
                    break;
                case 14:
                    i14 = i15 * 53;
                    iM52417f = C19218a0.m52417f(C19264p1.m52986y(t14, jM53079U));
                    i15 = i14 + iM52417f;
                    break;
                case 15:
                    i14 = i15 * 53;
                    iM52417f = C19264p1.m52985x(t14, jM53079U);
                    i15 = i14 + iM52417f;
                    break;
                case 16:
                    i14 = i15 * 53;
                    iM52417f = C19218a0.m52417f(C19264p1.m52986y(t14, jM53079U));
                    i15 = i14 + iM52417f;
                    break;
                case 17:
                    Object objM52945A2 = C19264p1.m52945A(t14, jM53079U);
                    if (objM52945A2 != null) {
                        iHashCode = objM52945A2.hashCode();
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
                    iM52417f = C19264p1.m52945A(t14, jM53079U).hashCode();
                    i15 = i14 + iM52417f;
                    break;
                case 50:
                    i14 = i15 * 53;
                    iM52417f = C19264p1.m52945A(t14, jM53079U).hashCode();
                    i15 = i14 + iM52417f;
                    break;
                case 51:
                    if (m53097H(t14, iM53103T, i16)) {
                        i14 = i15 * 53;
                        iM52417f = C19218a0.m52417f(Double.doubleToLongBits(m53081W(t14, jM53079U)));
                        i15 = i14 + iM52417f;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (m53097H(t14, iM53103T, i16)) {
                        i14 = i15 * 53;
                        iM52417f = Float.floatToIntBits(m53082X(t14, jM53079U));
                        i15 = i14 + iM52417f;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (m53097H(t14, iM53103T, i16)) {
                        i14 = i15 * 53;
                        iM52417f = C19218a0.m52417f(m53084Z(t14, jM53079U));
                        i15 = i14 + iM52417f;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (m53097H(t14, iM53103T, i16)) {
                        i14 = i15 * 53;
                        iM52417f = C19218a0.m52417f(m53084Z(t14, jM53079U));
                        i15 = i14 + iM52417f;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (m53097H(t14, iM53103T, i16)) {
                        i14 = i15 * 53;
                        iM52417f = m53083Y(t14, jM53079U);
                        i15 = i14 + iM52417f;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (m53097H(t14, iM53103T, i16)) {
                        i14 = i15 * 53;
                        iM52417f = C19218a0.m52417f(m53084Z(t14, jM53079U));
                        i15 = i14 + iM52417f;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (m53097H(t14, iM53103T, i16)) {
                        i14 = i15 * 53;
                        iM52417f = m53083Y(t14, jM53079U);
                        i15 = i14 + iM52417f;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (m53097H(t14, iM53103T, i16)) {
                        i14 = i15 * 53;
                        iM52417f = C19218a0.m52414c(m53080V(t14, jM53079U));
                        i15 = i14 + iM52417f;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (m53097H(t14, iM53103T, i16)) {
                        i14 = i15 * 53;
                        iM52417f = ((String) C19264p1.m52945A(t14, jM53079U)).hashCode();
                        i15 = i14 + iM52417f;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (m53097H(t14, iM53103T, i16)) {
                        i14 = i15 * 53;
                        iM52417f = C19264p1.m52945A(t14, jM53079U).hashCode();
                        i15 = i14 + iM52417f;
                        break;
                    } else {
                        break;
                    }
                case Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE /* 61 */:
                    if (m53097H(t14, iM53103T, i16)) {
                        i14 = i15 * 53;
                        iM52417f = C19264p1.m52945A(t14, jM53079U).hashCode();
                        i15 = i14 + iM52417f;
                        break;
                    } else {
                        break;
                    }
                case GuestsPickerUtils.MAX_RAIL_SENIORS_AGE /* 62 */:
                    if (m53097H(t14, iM53103T, i16)) {
                        i14 = i15 * 53;
                        iM52417f = m53083Y(t14, jM53079U);
                        i15 = i14 + iM52417f;
                        break;
                    } else {
                        break;
                    }
                case Constants.MERCH_WEB_VIEW_REQUEST_CODE /* 63 */:
                    if (m53097H(t14, iM53103T, i16)) {
                        i14 = i15 * 53;
                        iM52417f = m53083Y(t14, jM53079U);
                        i15 = i14 + iM52417f;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (m53097H(t14, iM53103T, i16)) {
                        i14 = i15 * 53;
                        iM52417f = m53083Y(t14, jM53079U);
                        i15 = i14 + iM52417f;
                        break;
                    } else {
                        break;
                    }
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (m53097H(t14, iM53103T, i16)) {
                        i14 = i15 * 53;
                        iM52417f = C19218a0.m52417f(m53084Z(t14, jM53079U));
                        i15 = i14 + iM52417f;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (m53097H(t14, iM53103T, i16)) {
                        i14 = i15 * 53;
                        iM52417f = m53083Y(t14, jM53079U);
                        i15 = i14 + iM52417f;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (m53097H(t14, iM53103T, i16)) {
                        i14 = i15 * 53;
                        iM52417f = C19218a0.m52417f(m53084Z(t14, jM53079U));
                        i15 = i14 + iM52417f;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (m53097H(t14, iM53103T, i16)) {
                        i14 = i15 * 53;
                        iM52417f = C19264p1.m52945A(t14, jM53079U).hashCode();
                        i15 = i14 + iM52417f;
                        break;
                    } else {
                        break;
                    }
            }
        }
        int iHashCode2 = (i15 * 53) + this.f63679o.mo52869g(t14).hashCode();
        return this.f63670f ? (iHashCode2 * 53) + this.f63680p.mo53008c(t14).hashCode() : iHashCode2;
    }

    /* renamed from: g0 */
    public final int m53110g0(int i14, int i15) {
        if (i14 < this.f63667c || i14 > this.f63668d) {
            return -1;
        }
        return m53122p0(i14, i15);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19234f1
    /* renamed from: h */
    public void mo52579h(T t14, byte[] bArr, int i14, int i15, C19229e.b bVar) throws IOException {
        if (this.f63672h) {
            m53107d0(t14, bArr, i14, i15, bVar);
        } else {
            m53106c0(t14, bArr, i14, i15, 0, bVar);
        }
    }

    /* renamed from: h0 */
    public final int m53111h0(int i14) {
        return this.f63665a[i14 + 2];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19234f1
    /* renamed from: i */
    public void mo52580i(T t14, InterfaceC19231e1 interfaceC19231e1, C19262p c19262p) throws Throwable {
        c19262p.getClass();
        m53098L(this.f63679o, this.f63680p, t14, interfaceC19231e1, c19262p);
    }

    /* renamed from: i0 */
    public final <E> void m53112i0(Object obj, long j14, InterfaceC19231e1 interfaceC19231e1, InterfaceC19234f1<E> interfaceC19234f1, C19262p c19262p) throws IOException {
        interfaceC19231e1.mo52522O(this.f63678n.mo52598e(obj, j14), interfaceC19234f1, c19262p);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19234f1
    /* renamed from: j */
    public void mo52581j(T t14, InterfaceC19273s1 interfaceC19273s1) throws IOException {
        if (interfaceC19273s1.mo52813B() == InterfaceC19273s1.a.DESCENDING) {
            m53130u0(t14, interfaceC19273s1);
        } else if (this.f63672h) {
            m53128t0(t14, interfaceC19273s1);
        } else {
            m53126s0(t14, interfaceC19273s1);
        }
    }

    /* renamed from: j0 */
    public final <E> void m53113j0(Object obj, int i14, InterfaceC19231e1 interfaceC19231e1, InterfaceC19234f1<E> interfaceC19234f1, C19262p c19262p) throws IOException {
        interfaceC19231e1.mo52519L(this.f63678n.mo52598e(obj, m53079U(i14)), interfaceC19234f1, c19262p);
    }

    /* renamed from: k */
    public final boolean m53114k(T t14, T t15, int i14) {
        return m53092B(t14, i14) == m53092B(t15, i14);
    }

    /* renamed from: k0 */
    public final void m53115k0(Object obj, int i14, InterfaceC19231e1 interfaceC19231e1) throws IOException {
        if (m53071A(i14)) {
            C19264p1.m52959O(obj, m53079U(i14), interfaceC19231e1.mo52515H());
        } else if (this.f63671g) {
            C19264p1.m52959O(obj, m53079U(i14), interfaceC19231e1.mo52513F());
        } else {
            C19264p1.m52959O(obj, m53079U(i14), interfaceC19231e1.mo52529g());
        }
    }

    /* renamed from: l0 */
    public final void m53116l0(Object obj, int i14, InterfaceC19231e1 interfaceC19231e1) throws IOException {
        if (m53071A(i14)) {
            interfaceC19231e1.mo52548z(this.f63678n.mo52598e(obj, m53079U(i14)));
        } else {
            interfaceC19231e1.mo52536n(this.f63678n.mo52598e(obj, m53079U(i14)));
        }
    }

    /* renamed from: m */
    public final <K, V> int m53117m(byte[] bArr, int i14, int i15, C19245j0.a<K, V> aVar, Map<K, V> map, C19229e.b bVar) throws IOException {
        int iM52466I = C19229e.m52466I(bArr, i14, bVar);
        int i16 = bVar.f63480a;
        if (i16 < 0 || i16 > i15 - iM52466I) {
            throw InvalidProtocolBufferException.m52400j();
        }
        throw null;
    }

    /* renamed from: n0 */
    public final void m53118n0(T t14, int i14) {
        if (this.f63672h) {
            return;
        }
        int iM53111h0 = m53111h0(i14);
        long j14 = iM53111h0 & 1048575;
        C19264p1.m52957M(t14, j14, C19264p1.m52985x(t14, j14) | (1 << (iM53111h0 >>> 20)));
    }

    /* renamed from: o */
    public final boolean m53119o(T t14, T t15, int i14) {
        int iM53124r0 = m53124r0(i14);
        long jM53079U = m53079U(iM53124r0);
        switch (m53088q0(iM53124r0)) {
            case 0:
                if (!m53114k(t14, t15, i14) || Double.doubleToLongBits(C19264p1.m52983v(t14, jM53079U)) != Double.doubleToLongBits(C19264p1.m52983v(t15, jM53079U))) {
                }
                break;
            case 1:
                if (!m53114k(t14, t15, i14) || Float.floatToIntBits(C19264p1.m52984w(t14, jM53079U)) != Float.floatToIntBits(C19264p1.m52984w(t15, jM53079U))) {
                }
                break;
            case 2:
                if (!m53114k(t14, t15, i14) || C19264p1.m52986y(t14, jM53079U) != C19264p1.m52986y(t15, jM53079U)) {
                }
                break;
            case 3:
                if (!m53114k(t14, t15, i14) || C19264p1.m52986y(t14, jM53079U) != C19264p1.m52986y(t15, jM53079U)) {
                }
                break;
            case 4:
                if (!m53114k(t14, t15, i14) || C19264p1.m52985x(t14, jM53079U) != C19264p1.m52985x(t15, jM53079U)) {
                }
                break;
            case 5:
                if (!m53114k(t14, t15, i14) || C19264p1.m52986y(t14, jM53079U) != C19264p1.m52986y(t15, jM53079U)) {
                }
                break;
            case 6:
                if (!m53114k(t14, t15, i14) || C19264p1.m52985x(t14, jM53079U) != C19264p1.m52985x(t15, jM53079U)) {
                }
                break;
            case 7:
                if (!m53114k(t14, t15, i14) || C19264p1.m52977p(t14, jM53079U) != C19264p1.m52977p(t15, jM53079U)) {
                }
                break;
            case 8:
                if (!m53114k(t14, t15, i14) || !C19240h1.m52625K(C19264p1.m52945A(t14, jM53079U), C19264p1.m52945A(t15, jM53079U))) {
                }
                break;
            case 9:
                if (!m53114k(t14, t15, i14) || !C19240h1.m52625K(C19264p1.m52945A(t14, jM53079U), C19264p1.m52945A(t15, jM53079U))) {
                }
                break;
            case 10:
                if (!m53114k(t14, t15, i14) || !C19240h1.m52625K(C19264p1.m52945A(t14, jM53079U), C19264p1.m52945A(t15, jM53079U))) {
                }
                break;
            case 11:
                if (!m53114k(t14, t15, i14) || C19264p1.m52985x(t14, jM53079U) != C19264p1.m52985x(t15, jM53079U)) {
                }
                break;
            case 12:
                if (!m53114k(t14, t15, i14) || C19264p1.m52985x(t14, jM53079U) != C19264p1.m52985x(t15, jM53079U)) {
                }
                break;
            case 13:
                if (!m53114k(t14, t15, i14) || C19264p1.m52985x(t14, jM53079U) != C19264p1.m52985x(t15, jM53079U)) {
                }
                break;
            case 14:
                if (!m53114k(t14, t15, i14) || C19264p1.m52986y(t14, jM53079U) != C19264p1.m52986y(t15, jM53079U)) {
                }
                break;
            case 15:
                if (!m53114k(t14, t15, i14) || C19264p1.m52985x(t14, jM53079U) != C19264p1.m52985x(t15, jM53079U)) {
                }
                break;
            case 16:
                if (!m53114k(t14, t15, i14) || C19264p1.m52986y(t14, jM53079U) != C19264p1.m52986y(t15, jM53079U)) {
                }
                break;
            case 17:
                if (!m53114k(t14, t15, i14) || !C19240h1.m52625K(C19264p1.m52945A(t14, jM53079U), C19264p1.m52945A(t15, jM53079U))) {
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
                if (!m53096G(t14, t15, i14) || !C19240h1.m52625K(C19264p1.m52945A(t14, jM53079U), C19264p1.m52945A(t15, jM53079U))) {
                }
                break;
        }
        return true;
    }

    /* renamed from: o0 */
    public final void m53120o0(T t14, int i14, int i15) {
        C19264p1.m52957M(t14, m53111h0(i15) & 1048575, i14);
    }

    /* renamed from: p */
    public final <UT, UB> UB m53121p(Object obj, int i14, UB ub4, AbstractC19252l1<UT, UB> abstractC19252l1) {
        C19218a0.e eVarM53125s;
        int iM53103T = m53103T(i14);
        Object objM52945A = C19264p1.m52945A(obj, m53079U(m53124r0(i14)));
        return (objM52945A == null || (eVarM53125s = m53125s(i14)) == null) ? ub4 : (UB) m53123q(i14, iM53103T, this.f63681q.mo52859e(objM52945A), eVarM53125s, ub4, abstractC19252l1);
    }

    /* renamed from: p0 */
    public final int m53122p0(int i14, int i15) {
        int length = (this.f63665a.length / 3) - 1;
        while (i15 <= length) {
            int i16 = (length + i15) >>> 1;
            int i17 = i16 * 3;
            int iM53103T = m53103T(i17);
            if (i14 == iM53103T) {
                return i17;
            }
            if (i14 < iM53103T) {
                length = i16 - 1;
            } else {
                i15 = i16 + 1;
            }
        }
        return -1;
    }

    /* renamed from: q */
    public final <K, V, UT, UB> UB m53123q(int i14, int i15, Map<K, V> map, C19218a0.e eVar, UB ub4, AbstractC19252l1<UT, UB> abstractC19252l1) {
        this.f63681q.mo52856b(m53127t(i14));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!eVar.isInRange(((Integer) next.getValue()).intValue())) {
                if (ub4 == null) {
                    ub4 = abstractC19252l1.mo52876n();
                }
                AbstractC19241i.h hVarM52681u = AbstractC19241i.m52681u(C19245j0.m52782b(null, next.getKey(), next.getValue()));
                try {
                    C19245j0.m52783d(hVarM52681u.m52703b(), null, next.getKey(), next.getValue());
                    abstractC19252l1.mo52866d(ub4, i15, hVarM52681u.m52702a());
                    it.remove();
                } catch (IOException e14) {
                    throw new RuntimeException(e14);
                }
            }
        }
        return ub4;
    }

    /* renamed from: r0 */
    public final int m53124r0(int i14) {
        return this.f63665a[i14 + 1];
    }

    /* renamed from: s */
    public final C19218a0.e m53125s(int i14) {
        return (C19218a0.e) this.f63666b[((i14 / 3) * 2) + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    /* renamed from: s0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m53126s0(T r19, com.google.crypto.tink.shaded.protobuf.InterfaceC19273s1 r20) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1384
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.C19275t0.m53126s0(java.lang.Object, com.google.crypto.tink.shaded.protobuf.s1):void");
    }

    /* renamed from: t */
    public final Object m53127t(int i14) {
        return this.f63666b[(i14 / 3) * 2];
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    /* renamed from: t0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m53128t0(T r13, com.google.crypto.tink.shaded.protobuf.InterfaceC19273s1 r14) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1584
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.C19275t0.m53128t0(java.lang.Object, com.google.crypto.tink.shaded.protobuf.s1):void");
    }

    /* renamed from: u */
    public final InterfaceC19234f1 m53129u(int i14) {
        int i15 = (i14 / 3) * 2;
        InterfaceC19234f1 interfaceC19234f1 = (InterfaceC19234f1) this.f63666b[i15];
        if (interfaceC19234f1 != null) {
            return interfaceC19234f1;
        }
        InterfaceC19234f1<T> interfaceC19234f1M52434d = C19222b1.m52431a().m52434d((Class) this.f63666b[i15 + 1]);
        this.f63666b[i15] = interfaceC19234f1M52434d;
        return interfaceC19234f1M52434d;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    /* renamed from: u0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m53130u0(T r11, com.google.crypto.tink.shaded.protobuf.InterfaceC19273s1 r12) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1586
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.C19275t0.m53130u0(java.lang.Object, com.google.crypto.tink.shaded.protobuf.s1):void");
    }

    /* renamed from: v0 */
    public final <K, V> void m53131v0(InterfaceC19273s1 interfaceC19273s1, int i14, Object obj, int i15) throws IOException {
        if (obj != null) {
            this.f63681q.mo52856b(m53127t(i15));
            interfaceC19273s1.mo52821J(i14, null, this.f63681q.mo52861g(obj));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: w */
    public final int m53132w(T t14) {
        int i14;
        int i15;
        int iM52327i;
        int iM52320d;
        boolean z14;
        int iM52651f;
        int iM52654i;
        int iM52312U;
        int iM52314W;
        Unsafe unsafe = f63664s;
        int i16 = -1;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        while (i17 < this.f63665a.length) {
            int iM53124r0 = m53124r0(i17);
            int iM53103T = m53103T(i17);
            int iM53088q0 = m53088q0(iM53124r0);
            if (iM53088q0 <= 17) {
                i14 = this.f63665a[i17 + 2];
                int i24 = 1048575 & i14;
                int i25 = 1 << (i14 >>> 20);
                if (i24 != i16) {
                    i19 = unsafe.getInt(t14, i24);
                    i16 = i24;
                }
                i15 = i25;
            } else {
                i14 = (!this.f63673i || iM53088q0 < EnumC19278v.f63713R.m53171a() || iM53088q0 > EnumC19278v.f63743y0.m53171a()) ? 0 : this.f63665a[i17 + 2] & 1048575;
                i15 = 0;
            }
            long jM53079U = m53079U(iM53124r0);
            int i26 = i16;
            switch (iM53088q0) {
                case 0:
                    if ((i19 & i15) == 0) {
                        break;
                    } else {
                        iM52327i = CodedOutputStream.m52327i(iM53103T, MapConstants.DEFAULT_COORDINATE);
                        i18 += iM52327i;
                        break;
                    }
                case 1:
                    if ((i19 & i15) == 0) {
                        break;
                    } else {
                        iM52327i = CodedOutputStream.m52335q(iM53103T, 0.0f);
                        i18 += iM52327i;
                        break;
                    }
                case 2:
                    if ((i19 & i15) == 0) {
                        break;
                    } else {
                        iM52327i = CodedOutputStream.m52342x(iM53103T, unsafe.getLong(t14, jM53079U));
                        i18 += iM52327i;
                        break;
                    }
                case 3:
                    if ((i19 & i15) == 0) {
                        break;
                    } else {
                        iM52327i = CodedOutputStream.m52315X(iM53103T, unsafe.getLong(t14, jM53079U));
                        i18 += iM52327i;
                        break;
                    }
                case 4:
                    if ((i19 & i15) == 0) {
                        break;
                    } else {
                        iM52327i = CodedOutputStream.m52340v(iM53103T, unsafe.getInt(t14, jM53079U));
                        i18 += iM52327i;
                        break;
                    }
                case 5:
                    if ((i19 & i15) == 0) {
                        break;
                    } else {
                        iM52327i = CodedOutputStream.m52333o(iM53103T, 0L);
                        i18 += iM52327i;
                        break;
                    }
                case 6:
                    if ((i19 & i15) != 0) {
                        iM52327i = CodedOutputStream.m52331m(iM53103T, 0);
                        i18 += iM52327i;
                        break;
                    }
                    break;
                case 7:
                    if ((i19 & i15) != 0) {
                        iM52320d = CodedOutputStream.m52320d(iM53103T, true);
                        i18 += iM52320d;
                    }
                    break;
                case 8:
                    if ((i19 & i15) != 0) {
                        Object object = unsafe.getObject(t14, jM53079U);
                        iM52320d = object instanceof AbstractC19241i ? CodedOutputStream.m52325g(iM53103T, (AbstractC19241i) object) : CodedOutputStream.m52310S(iM53103T, (String) object);
                        i18 += iM52320d;
                    }
                    break;
                case 9:
                    if ((i19 & i15) != 0) {
                        iM52320d = C19240h1.m52660o(iM53103T, unsafe.getObject(t14, jM53079U), m53129u(i17));
                        i18 += iM52320d;
                    }
                    break;
                case 10:
                    if ((i19 & i15) != 0) {
                        iM52320d = CodedOutputStream.m52325g(iM53103T, (AbstractC19241i) unsafe.getObject(t14, jM53079U));
                        i18 += iM52320d;
                    }
                    break;
                case 11:
                    if ((i19 & i15) != 0) {
                        iM52320d = CodedOutputStream.m52313V(iM53103T, unsafe.getInt(t14, jM53079U));
                        i18 += iM52320d;
                    }
                    break;
                case 12:
                    if ((i19 & i15) != 0) {
                        iM52320d = CodedOutputStream.m52329k(iM53103T, unsafe.getInt(t14, jM53079U));
                        i18 += iM52320d;
                    }
                    break;
                case 13:
                    if ((i19 & i15) != 0) {
                        iM52320d = CodedOutputStream.m52302K(iM53103T, 0);
                        i18 += iM52320d;
                    }
                    break;
                case 14:
                    if ((i19 & i15) != 0) {
                        iM52320d = CodedOutputStream.m52304M(iM53103T, 0L);
                        i18 += iM52320d;
                    }
                    break;
                case 15:
                    if ((i19 & i15) != 0) {
                        iM52320d = CodedOutputStream.m52306O(iM53103T, unsafe.getInt(t14, jM53079U));
                        i18 += iM52320d;
                    }
                    break;
                case 16:
                    if ((i19 & i15) != 0) {
                        iM52320d = CodedOutputStream.m52308Q(iM53103T, unsafe.getLong(t14, jM53079U));
                        i18 += iM52320d;
                    }
                    break;
                case 17:
                    if ((i19 & i15) != 0) {
                        iM52320d = CodedOutputStream.m52337s(iM53103T, (InterfaceC19266q0) unsafe.getObject(t14, jM53079U), m53129u(i17));
                        i18 += iM52320d;
                    }
                    break;
                case 18:
                    iM52320d = C19240h1.m52653h(iM53103T, (List) unsafe.getObject(t14, jM53079U), false);
                    i18 += iM52320d;
                    break;
                case 19:
                    z14 = false;
                    iM52651f = C19240h1.m52651f(iM53103T, (List) unsafe.getObject(t14, jM53079U), false);
                    i18 += iM52651f;
                    break;
                case 20:
                    z14 = false;
                    iM52651f = C19240h1.m52658m(iM53103T, (List) unsafe.getObject(t14, jM53079U), false);
                    i18 += iM52651f;
                    break;
                case 21:
                    z14 = false;
                    iM52651f = C19240h1.m52669x(iM53103T, (List) unsafe.getObject(t14, jM53079U), false);
                    i18 += iM52651f;
                    break;
                case 22:
                    z14 = false;
                    iM52651f = C19240h1.m52656k(iM53103T, (List) unsafe.getObject(t14, jM53079U), false);
                    i18 += iM52651f;
                    break;
                case ConnectionResult.API_DISABLED /* 23 */:
                    z14 = false;
                    iM52651f = C19240h1.m52653h(iM53103T, (List) unsafe.getObject(t14, jM53079U), false);
                    i18 += iM52651f;
                    break;
                case 24:
                    z14 = false;
                    iM52651f = C19240h1.m52651f(iM53103T, (List) unsafe.getObject(t14, jM53079U), false);
                    i18 += iM52651f;
                    break;
                case 25:
                    z14 = false;
                    iM52651f = C19240h1.m52641a(iM53103T, (List) unsafe.getObject(t14, jM53079U), false);
                    i18 += iM52651f;
                    break;
                case PinConfig.BITMAP_WIDTH_DP /* 26 */:
                    iM52320d = C19240h1.m52666u(iM53103T, (List) unsafe.getObject(t14, jM53079U));
                    i18 += iM52320d;
                    break;
                case 27:
                    iM52320d = C19240h1.m52661p(iM53103T, (List) unsafe.getObject(t14, jM53079U), m53129u(i17));
                    i18 += iM52320d;
                    break;
                case Constants.MAX_NUMBER_OF_DAYS_SELECTED /* 28 */:
                    iM52320d = C19240h1.m52645c(iM53103T, (List) unsafe.getObject(t14, jM53079U));
                    i18 += iM52320d;
                    break;
                case 29:
                    iM52320d = C19240h1.m52667v(iM53103T, (List) unsafe.getObject(t14, jM53079U), false);
                    i18 += iM52320d;
                    break;
                case 30:
                    z14 = false;
                    iM52651f = C19240h1.m52647d(iM53103T, (List) unsafe.getObject(t14, jM53079U), false);
                    i18 += iM52651f;
                    break;
                case 31:
                    z14 = false;
                    iM52651f = C19240h1.m52651f(iM53103T, (List) unsafe.getObject(t14, jM53079U), false);
                    i18 += iM52651f;
                    break;
                case 32:
                    z14 = false;
                    iM52651f = C19240h1.m52653h(iM53103T, (List) unsafe.getObject(t14, jM53079U), false);
                    i18 += iM52651f;
                    break;
                case WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT /* 33 */:
                    z14 = false;
                    iM52651f = C19240h1.m52662q(iM53103T, (List) unsafe.getObject(t14, jM53079U), false);
                    i18 += iM52651f;
                    break;
                case Presenter.FLAG_SKIP_ANIMATION_TIME /* 34 */:
                    z14 = false;
                    iM52651f = C19240h1.m52664s(iM53103T, (List) unsafe.getObject(t14, jM53079U), false);
                    i18 += iM52651f;
                    break;
                case PendingPointsDialogFragment.HOTEL_DAYS /* 35 */:
                    iM52654i = C19240h1.m52654i((List) unsafe.getObject(t14, jM53079U));
                    if (iM52654i > 0) {
                        if (this.f63673i) {
                            unsafe.putInt(t14, i14, iM52654i);
                        }
                        iM52312U = CodedOutputStream.m52312U(iM53103T);
                        iM52314W = CodedOutputStream.m52314W(iM52654i);
                        i18 += iM52312U + iM52314W + iM52654i;
                    }
                    break;
                case 36:
                    iM52654i = C19240h1.m52652g((List) unsafe.getObject(t14, jM53079U));
                    if (iM52654i > 0) {
                        if (this.f63673i) {
                            unsafe.putInt(t14, i14, iM52654i);
                        }
                        iM52312U = CodedOutputStream.m52312U(iM53103T);
                        iM52314W = CodedOutputStream.m52314W(iM52654i);
                        i18 += iM52312U + iM52314W + iM52654i;
                    }
                    break;
                case PinConfig.BITMAP_LENGTH_DP /* 37 */:
                    iM52654i = C19240h1.m52659n((List) unsafe.getObject(t14, jM53079U));
                    if (iM52654i > 0) {
                        if (this.f63673i) {
                            unsafe.putInt(t14, i14, iM52654i);
                        }
                        iM52312U = CodedOutputStream.m52312U(iM53103T);
                        iM52314W = CodedOutputStream.m52314W(iM52654i);
                        i18 += iM52312U + iM52314W + iM52654i;
                    }
                    break;
                case 38:
                    iM52654i = C19240h1.m52670y((List) unsafe.getObject(t14, jM53079U));
                    if (iM52654i > 0) {
                        if (this.f63673i) {
                            unsafe.putInt(t14, i14, iM52654i);
                        }
                        iM52312U = CodedOutputStream.m52312U(iM53103T);
                        iM52314W = CodedOutputStream.m52314W(iM52654i);
                        i18 += iM52312U + iM52314W + iM52654i;
                    }
                    break;
                case 39:
                    iM52654i = C19240h1.m52657l((List) unsafe.getObject(t14, jM53079U));
                    if (iM52654i > 0) {
                        if (this.f63673i) {
                            unsafe.putInt(t14, i14, iM52654i);
                        }
                        iM52312U = CodedOutputStream.m52312U(iM53103T);
                        iM52314W = CodedOutputStream.m52314W(iM52654i);
                        i18 += iM52312U + iM52314W + iM52654i;
                    }
                    break;
                case 40:
                    iM52654i = C19240h1.m52654i((List) unsafe.getObject(t14, jM53079U));
                    if (iM52654i > 0) {
                        if (this.f63673i) {
                            unsafe.putInt(t14, i14, iM52654i);
                        }
                        iM52312U = CodedOutputStream.m52312U(iM53103T);
                        iM52314W = CodedOutputStream.m52314W(iM52654i);
                        i18 += iM52312U + iM52314W + iM52654i;
                    }
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    iM52654i = C19240h1.m52652g((List) unsafe.getObject(t14, jM53079U));
                    if (iM52654i > 0) {
                        if (this.f63673i) {
                            unsafe.putInt(t14, i14, iM52654i);
                        }
                        iM52312U = CodedOutputStream.m52312U(iM53103T);
                        iM52314W = CodedOutputStream.m52314W(iM52654i);
                        i18 += iM52312U + iM52314W + iM52654i;
                    }
                    break;
                case 42:
                    iM52654i = C19240h1.m52643b((List) unsafe.getObject(t14, jM53079U));
                    if (iM52654i > 0) {
                        if (this.f63673i) {
                            unsafe.putInt(t14, i14, iM52654i);
                        }
                        iM52312U = CodedOutputStream.m52312U(iM53103T);
                        iM52314W = CodedOutputStream.m52314W(iM52654i);
                        i18 += iM52312U + iM52314W + iM52654i;
                    }
                    break;
                case 43:
                    iM52654i = C19240h1.m52668w((List) unsafe.getObject(t14, jM53079U));
                    if (iM52654i > 0) {
                        if (this.f63673i) {
                            unsafe.putInt(t14, i14, iM52654i);
                        }
                        iM52312U = CodedOutputStream.m52312U(iM53103T);
                        iM52314W = CodedOutputStream.m52314W(iM52654i);
                        i18 += iM52312U + iM52314W + iM52654i;
                    }
                    break;
                case 44:
                    iM52654i = C19240h1.m52649e((List) unsafe.getObject(t14, jM53079U));
                    if (iM52654i > 0) {
                        if (this.f63673i) {
                            unsafe.putInt(t14, i14, iM52654i);
                        }
                        iM52312U = CodedOutputStream.m52312U(iM53103T);
                        iM52314W = CodedOutputStream.m52314W(iM52654i);
                        i18 += iM52312U + iM52314W + iM52654i;
                    }
                    break;
                case PendingPointsDialogFragment.CRUISE_DAYS /* 45 */:
                    iM52654i = C19240h1.m52652g((List) unsafe.getObject(t14, jM53079U));
                    if (iM52654i > 0) {
                        if (this.f63673i) {
                            unsafe.putInt(t14, i14, iM52654i);
                        }
                        iM52312U = CodedOutputStream.m52312U(iM53103T);
                        iM52314W = CodedOutputStream.m52314W(iM52654i);
                        i18 += iM52312U + iM52314W + iM52654i;
                    }
                    break;
                case 46:
                    iM52654i = C19240h1.m52654i((List) unsafe.getObject(t14, jM53079U));
                    if (iM52654i > 0) {
                        if (this.f63673i) {
                            unsafe.putInt(t14, i14, iM52654i);
                        }
                        iM52312U = CodedOutputStream.m52312U(iM53103T);
                        iM52314W = CodedOutputStream.m52314W(iM52654i);
                        i18 += iM52312U + iM52314W + iM52654i;
                    }
                    break;
                case 47:
                    iM52654i = C19240h1.m52663r((List) unsafe.getObject(t14, jM53079U));
                    if (iM52654i > 0) {
                        if (this.f63673i) {
                            unsafe.putInt(t14, i14, iM52654i);
                        }
                        iM52312U = CodedOutputStream.m52312U(iM53103T);
                        iM52314W = CodedOutputStream.m52314W(iM52654i);
                        i18 += iM52312U + iM52314W + iM52654i;
                    }
                    break;
                case 48:
                    iM52654i = C19240h1.m52665t((List) unsafe.getObject(t14, jM53079U));
                    if (iM52654i > 0) {
                        if (this.f63673i) {
                            unsafe.putInt(t14, i14, iM52654i);
                        }
                        iM52312U = CodedOutputStream.m52312U(iM53103T);
                        iM52314W = CodedOutputStream.m52314W(iM52654i);
                        i18 += iM52312U + iM52314W + iM52654i;
                    }
                    break;
                case 49:
                    iM52320d = C19240h1.m52655j(iM53103T, (List) unsafe.getObject(t14, jM53079U), m53129u(i17));
                    i18 += iM52320d;
                    break;
                case 50:
                    iM52320d = this.f63681q.mo52858d(iM53103T, unsafe.getObject(t14, jM53079U), m53127t(i17));
                    i18 += iM52320d;
                    break;
                case 51:
                    if (m53097H(t14, iM53103T, i17)) {
                        iM52320d = CodedOutputStream.m52327i(iM53103T, MapConstants.DEFAULT_COORDINATE);
                        i18 += iM52320d;
                    }
                    break;
                case 52:
                    if (m53097H(t14, iM53103T, i17)) {
                        iM52320d = CodedOutputStream.m52335q(iM53103T, 0.0f);
                        i18 += iM52320d;
                    }
                    break;
                case 53:
                    if (m53097H(t14, iM53103T, i17)) {
                        iM52320d = CodedOutputStream.m52342x(iM53103T, m53084Z(t14, jM53079U));
                        i18 += iM52320d;
                    }
                    break;
                case 54:
                    if (m53097H(t14, iM53103T, i17)) {
                        iM52320d = CodedOutputStream.m52315X(iM53103T, m53084Z(t14, jM53079U));
                        i18 += iM52320d;
                    }
                    break;
                case 55:
                    if (m53097H(t14, iM53103T, i17)) {
                        iM52320d = CodedOutputStream.m52340v(iM53103T, m53083Y(t14, jM53079U));
                        i18 += iM52320d;
                    }
                    break;
                case 56:
                    if (m53097H(t14, iM53103T, i17)) {
                        iM52320d = CodedOutputStream.m52333o(iM53103T, 0L);
                        i18 += iM52320d;
                    }
                    break;
                case 57:
                    if (m53097H(t14, iM53103T, i17)) {
                        iM52320d = CodedOutputStream.m52331m(iM53103T, 0);
                        i18 += iM52320d;
                    }
                    break;
                case 58:
                    if (m53097H(t14, iM53103T, i17)) {
                        iM52320d = CodedOutputStream.m52320d(iM53103T, true);
                        i18 += iM52320d;
                    }
                    break;
                case 59:
                    if (m53097H(t14, iM53103T, i17)) {
                        Object object2 = unsafe.getObject(t14, jM53079U);
                        iM52320d = object2 instanceof AbstractC19241i ? CodedOutputStream.m52325g(iM53103T, (AbstractC19241i) object2) : CodedOutputStream.m52310S(iM53103T, (String) object2);
                        i18 += iM52320d;
                    }
                    break;
                case 60:
                    if (m53097H(t14, iM53103T, i17)) {
                        iM52320d = C19240h1.m52660o(iM53103T, unsafe.getObject(t14, jM53079U), m53129u(i17));
                        i18 += iM52320d;
                    }
                    break;
                case Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE /* 61 */:
                    if (m53097H(t14, iM53103T, i17)) {
                        iM52320d = CodedOutputStream.m52325g(iM53103T, (AbstractC19241i) unsafe.getObject(t14, jM53079U));
                        i18 += iM52320d;
                    }
                    break;
                case GuestsPickerUtils.MAX_RAIL_SENIORS_AGE /* 62 */:
                    if (m53097H(t14, iM53103T, i17)) {
                        iM52320d = CodedOutputStream.m52313V(iM53103T, m53083Y(t14, jM53079U));
                        i18 += iM52320d;
                    }
                    break;
                case Constants.MERCH_WEB_VIEW_REQUEST_CODE /* 63 */:
                    if (m53097H(t14, iM53103T, i17)) {
                        iM52320d = CodedOutputStream.m52329k(iM53103T, m53083Y(t14, jM53079U));
                        i18 += iM52320d;
                    }
                    break;
                case 64:
                    if (m53097H(t14, iM53103T, i17)) {
                        iM52320d = CodedOutputStream.m52302K(iM53103T, 0);
                        i18 += iM52320d;
                    }
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (m53097H(t14, iM53103T, i17)) {
                        iM52320d = CodedOutputStream.m52304M(iM53103T, 0L);
                        i18 += iM52320d;
                    }
                    break;
                case 66:
                    if (m53097H(t14, iM53103T, i17)) {
                        iM52320d = CodedOutputStream.m52306O(iM53103T, m53083Y(t14, jM53079U));
                        i18 += iM52320d;
                    }
                    break;
                case 67:
                    if (m53097H(t14, iM53103T, i17)) {
                        iM52320d = CodedOutputStream.m52308Q(iM53103T, m53084Z(t14, jM53079U));
                        i18 += iM52320d;
                    }
                    break;
                case 68:
                    if (m53097H(t14, iM53103T, i17)) {
                        iM52320d = CodedOutputStream.m52337s(iM53103T, (InterfaceC19266q0) unsafe.getObject(t14, jM53079U), m53129u(i17));
                        i18 += iM52320d;
                    }
                    break;
            }
            i17 += 3;
            i16 = i26;
        }
        int iM53136y = i18 + m53136y(this.f63679o, t14);
        return this.f63670f ? iM53136y + this.f63680p.mo53008c(t14).m53151l() : iM53136y;
    }

    /* renamed from: w0 */
    public final void m53133w0(int i14, Object obj, InterfaceC19273s1 interfaceC19273s1) throws IOException {
        if (obj instanceof String) {
            interfaceC19273s1.mo52832d(i14, (String) obj);
        } else {
            interfaceC19273s1.mo52826O(i14, (AbstractC19241i) obj);
        }
    }

    /* renamed from: x */
    public final int m53134x(T t14) {
        int iM52327i;
        int iM52654i;
        int iM52312U;
        int iM52314W;
        Unsafe unsafe = f63664s;
        int i14 = 0;
        for (int i15 = 0; i15 < this.f63665a.length; i15 += 3) {
            int iM53124r0 = m53124r0(i15);
            int iM53088q0 = m53088q0(iM53124r0);
            int iM53103T = m53103T(i15);
            long jM53079U = m53079U(iM53124r0);
            int i16 = (iM53088q0 < EnumC19278v.f63713R.m53171a() || iM53088q0 > EnumC19278v.f63743y0.m53171a()) ? 0 : this.f63665a[i15 + 2] & 1048575;
            switch (iM53088q0) {
                case 0:
                    if (m53092B(t14, i15)) {
                        iM52327i = CodedOutputStream.m52327i(iM53103T, MapConstants.DEFAULT_COORDINATE);
                        i14 += iM52327i;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (m53092B(t14, i15)) {
                        iM52327i = CodedOutputStream.m52335q(iM53103T, 0.0f);
                        i14 += iM52327i;
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (m53092B(t14, i15)) {
                        iM52327i = CodedOutputStream.m52342x(iM53103T, C19264p1.m52986y(t14, jM53079U));
                        i14 += iM52327i;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (m53092B(t14, i15)) {
                        iM52327i = CodedOutputStream.m52315X(iM53103T, C19264p1.m52986y(t14, jM53079U));
                        i14 += iM52327i;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (m53092B(t14, i15)) {
                        iM52327i = CodedOutputStream.m52340v(iM53103T, C19264p1.m52985x(t14, jM53079U));
                        i14 += iM52327i;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (m53092B(t14, i15)) {
                        iM52327i = CodedOutputStream.m52333o(iM53103T, 0L);
                        i14 += iM52327i;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (m53092B(t14, i15)) {
                        iM52327i = CodedOutputStream.m52331m(iM53103T, 0);
                        i14 += iM52327i;
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (m53092B(t14, i15)) {
                        iM52327i = CodedOutputStream.m52320d(iM53103T, true);
                        i14 += iM52327i;
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (m53092B(t14, i15)) {
                        Object objM52945A = C19264p1.m52945A(t14, jM53079U);
                        iM52327i = objM52945A instanceof AbstractC19241i ? CodedOutputStream.m52325g(iM53103T, (AbstractC19241i) objM52945A) : CodedOutputStream.m52310S(iM53103T, (String) objM52945A);
                        i14 += iM52327i;
                        break;
                    } else {
                        break;
                    }
                case 9:
                    if (m53092B(t14, i15)) {
                        iM52327i = C19240h1.m52660o(iM53103T, C19264p1.m52945A(t14, jM53079U), m53129u(i15));
                        i14 += iM52327i;
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (m53092B(t14, i15)) {
                        iM52327i = CodedOutputStream.m52325g(iM53103T, (AbstractC19241i) C19264p1.m52945A(t14, jM53079U));
                        i14 += iM52327i;
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (m53092B(t14, i15)) {
                        iM52327i = CodedOutputStream.m52313V(iM53103T, C19264p1.m52985x(t14, jM53079U));
                        i14 += iM52327i;
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (m53092B(t14, i15)) {
                        iM52327i = CodedOutputStream.m52329k(iM53103T, C19264p1.m52985x(t14, jM53079U));
                        i14 += iM52327i;
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (m53092B(t14, i15)) {
                        iM52327i = CodedOutputStream.m52302K(iM53103T, 0);
                        i14 += iM52327i;
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (m53092B(t14, i15)) {
                        iM52327i = CodedOutputStream.m52304M(iM53103T, 0L);
                        i14 += iM52327i;
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (m53092B(t14, i15)) {
                        iM52327i = CodedOutputStream.m52306O(iM53103T, C19264p1.m52985x(t14, jM53079U));
                        i14 += iM52327i;
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (m53092B(t14, i15)) {
                        iM52327i = CodedOutputStream.m52308Q(iM53103T, C19264p1.m52986y(t14, jM53079U));
                        i14 += iM52327i;
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (m53092B(t14, i15)) {
                        iM52327i = CodedOutputStream.m52337s(iM53103T, (InterfaceC19266q0) C19264p1.m52945A(t14, jM53079U), m53129u(i15));
                        i14 += iM52327i;
                        break;
                    } else {
                        break;
                    }
                case 18:
                    iM52327i = C19240h1.m52653h(iM53103T, m53074J(t14, jM53079U), false);
                    i14 += iM52327i;
                    break;
                case 19:
                    iM52327i = C19240h1.m52651f(iM53103T, m53074J(t14, jM53079U), false);
                    i14 += iM52327i;
                    break;
                case 20:
                    iM52327i = C19240h1.m52658m(iM53103T, m53074J(t14, jM53079U), false);
                    i14 += iM52327i;
                    break;
                case 21:
                    iM52327i = C19240h1.m52669x(iM53103T, m53074J(t14, jM53079U), false);
                    i14 += iM52327i;
                    break;
                case 22:
                    iM52327i = C19240h1.m52656k(iM53103T, m53074J(t14, jM53079U), false);
                    i14 += iM52327i;
                    break;
                case ConnectionResult.API_DISABLED /* 23 */:
                    iM52327i = C19240h1.m52653h(iM53103T, m53074J(t14, jM53079U), false);
                    i14 += iM52327i;
                    break;
                case 24:
                    iM52327i = C19240h1.m52651f(iM53103T, m53074J(t14, jM53079U), false);
                    i14 += iM52327i;
                    break;
                case 25:
                    iM52327i = C19240h1.m52641a(iM53103T, m53074J(t14, jM53079U), false);
                    i14 += iM52327i;
                    break;
                case PinConfig.BITMAP_WIDTH_DP /* 26 */:
                    iM52327i = C19240h1.m52666u(iM53103T, m53074J(t14, jM53079U));
                    i14 += iM52327i;
                    break;
                case 27:
                    iM52327i = C19240h1.m52661p(iM53103T, m53074J(t14, jM53079U), m53129u(i15));
                    i14 += iM52327i;
                    break;
                case Constants.MAX_NUMBER_OF_DAYS_SELECTED /* 28 */:
                    iM52327i = C19240h1.m52645c(iM53103T, m53074J(t14, jM53079U));
                    i14 += iM52327i;
                    break;
                case 29:
                    iM52327i = C19240h1.m52667v(iM53103T, m53074J(t14, jM53079U), false);
                    i14 += iM52327i;
                    break;
                case 30:
                    iM52327i = C19240h1.m52647d(iM53103T, m53074J(t14, jM53079U), false);
                    i14 += iM52327i;
                    break;
                case 31:
                    iM52327i = C19240h1.m52651f(iM53103T, m53074J(t14, jM53079U), false);
                    i14 += iM52327i;
                    break;
                case 32:
                    iM52327i = C19240h1.m52653h(iM53103T, m53074J(t14, jM53079U), false);
                    i14 += iM52327i;
                    break;
                case WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT /* 33 */:
                    iM52327i = C19240h1.m52662q(iM53103T, m53074J(t14, jM53079U), false);
                    i14 += iM52327i;
                    break;
                case Presenter.FLAG_SKIP_ANIMATION_TIME /* 34 */:
                    iM52327i = C19240h1.m52664s(iM53103T, m53074J(t14, jM53079U), false);
                    i14 += iM52327i;
                    break;
                case PendingPointsDialogFragment.HOTEL_DAYS /* 35 */:
                    iM52654i = C19240h1.m52654i((List) unsafe.getObject(t14, jM53079U));
                    if (iM52654i <= 0) {
                        break;
                    } else {
                        if (this.f63673i) {
                            unsafe.putInt(t14, i16, iM52654i);
                        }
                        iM52312U = CodedOutputStream.m52312U(iM53103T);
                        iM52314W = CodedOutputStream.m52314W(iM52654i);
                        iM52327i = iM52312U + iM52314W + iM52654i;
                        i14 += iM52327i;
                        break;
                    }
                case 36:
                    iM52654i = C19240h1.m52652g((List) unsafe.getObject(t14, jM53079U));
                    if (iM52654i <= 0) {
                        break;
                    } else {
                        if (this.f63673i) {
                            unsafe.putInt(t14, i16, iM52654i);
                        }
                        iM52312U = CodedOutputStream.m52312U(iM53103T);
                        iM52314W = CodedOutputStream.m52314W(iM52654i);
                        iM52327i = iM52312U + iM52314W + iM52654i;
                        i14 += iM52327i;
                        break;
                    }
                case PinConfig.BITMAP_LENGTH_DP /* 37 */:
                    iM52654i = C19240h1.m52659n((List) unsafe.getObject(t14, jM53079U));
                    if (iM52654i <= 0) {
                        break;
                    } else {
                        if (this.f63673i) {
                            unsafe.putInt(t14, i16, iM52654i);
                        }
                        iM52312U = CodedOutputStream.m52312U(iM53103T);
                        iM52314W = CodedOutputStream.m52314W(iM52654i);
                        iM52327i = iM52312U + iM52314W + iM52654i;
                        i14 += iM52327i;
                        break;
                    }
                case 38:
                    iM52654i = C19240h1.m52670y((List) unsafe.getObject(t14, jM53079U));
                    if (iM52654i <= 0) {
                        break;
                    } else {
                        if (this.f63673i) {
                            unsafe.putInt(t14, i16, iM52654i);
                        }
                        iM52312U = CodedOutputStream.m52312U(iM53103T);
                        iM52314W = CodedOutputStream.m52314W(iM52654i);
                        iM52327i = iM52312U + iM52314W + iM52654i;
                        i14 += iM52327i;
                        break;
                    }
                case 39:
                    iM52654i = C19240h1.m52657l((List) unsafe.getObject(t14, jM53079U));
                    if (iM52654i <= 0) {
                        break;
                    } else {
                        if (this.f63673i) {
                            unsafe.putInt(t14, i16, iM52654i);
                        }
                        iM52312U = CodedOutputStream.m52312U(iM53103T);
                        iM52314W = CodedOutputStream.m52314W(iM52654i);
                        iM52327i = iM52312U + iM52314W + iM52654i;
                        i14 += iM52327i;
                        break;
                    }
                case 40:
                    iM52654i = C19240h1.m52654i((List) unsafe.getObject(t14, jM53079U));
                    if (iM52654i <= 0) {
                        break;
                    } else {
                        if (this.f63673i) {
                            unsafe.putInt(t14, i16, iM52654i);
                        }
                        iM52312U = CodedOutputStream.m52312U(iM53103T);
                        iM52314W = CodedOutputStream.m52314W(iM52654i);
                        iM52327i = iM52312U + iM52314W + iM52654i;
                        i14 += iM52327i;
                        break;
                    }
                case RequestError.NO_DEV_KEY /* 41 */:
                    iM52654i = C19240h1.m52652g((List) unsafe.getObject(t14, jM53079U));
                    if (iM52654i <= 0) {
                        break;
                    } else {
                        if (this.f63673i) {
                            unsafe.putInt(t14, i16, iM52654i);
                        }
                        iM52312U = CodedOutputStream.m52312U(iM53103T);
                        iM52314W = CodedOutputStream.m52314W(iM52654i);
                        iM52327i = iM52312U + iM52314W + iM52654i;
                        i14 += iM52327i;
                        break;
                    }
                case 42:
                    iM52654i = C19240h1.m52643b((List) unsafe.getObject(t14, jM53079U));
                    if (iM52654i <= 0) {
                        break;
                    } else {
                        if (this.f63673i) {
                            unsafe.putInt(t14, i16, iM52654i);
                        }
                        iM52312U = CodedOutputStream.m52312U(iM53103T);
                        iM52314W = CodedOutputStream.m52314W(iM52654i);
                        iM52327i = iM52312U + iM52314W + iM52654i;
                        i14 += iM52327i;
                        break;
                    }
                case 43:
                    iM52654i = C19240h1.m52668w((List) unsafe.getObject(t14, jM53079U));
                    if (iM52654i <= 0) {
                        break;
                    } else {
                        if (this.f63673i) {
                            unsafe.putInt(t14, i16, iM52654i);
                        }
                        iM52312U = CodedOutputStream.m52312U(iM53103T);
                        iM52314W = CodedOutputStream.m52314W(iM52654i);
                        iM52327i = iM52312U + iM52314W + iM52654i;
                        i14 += iM52327i;
                        break;
                    }
                case 44:
                    iM52654i = C19240h1.m52649e((List) unsafe.getObject(t14, jM53079U));
                    if (iM52654i <= 0) {
                        break;
                    } else {
                        if (this.f63673i) {
                            unsafe.putInt(t14, i16, iM52654i);
                        }
                        iM52312U = CodedOutputStream.m52312U(iM53103T);
                        iM52314W = CodedOutputStream.m52314W(iM52654i);
                        iM52327i = iM52312U + iM52314W + iM52654i;
                        i14 += iM52327i;
                        break;
                    }
                case PendingPointsDialogFragment.CRUISE_DAYS /* 45 */:
                    iM52654i = C19240h1.m52652g((List) unsafe.getObject(t14, jM53079U));
                    if (iM52654i <= 0) {
                        break;
                    } else {
                        if (this.f63673i) {
                            unsafe.putInt(t14, i16, iM52654i);
                        }
                        iM52312U = CodedOutputStream.m52312U(iM53103T);
                        iM52314W = CodedOutputStream.m52314W(iM52654i);
                        iM52327i = iM52312U + iM52314W + iM52654i;
                        i14 += iM52327i;
                        break;
                    }
                case 46:
                    iM52654i = C19240h1.m52654i((List) unsafe.getObject(t14, jM53079U));
                    if (iM52654i <= 0) {
                        break;
                    } else {
                        if (this.f63673i) {
                            unsafe.putInt(t14, i16, iM52654i);
                        }
                        iM52312U = CodedOutputStream.m52312U(iM53103T);
                        iM52314W = CodedOutputStream.m52314W(iM52654i);
                        iM52327i = iM52312U + iM52314W + iM52654i;
                        i14 += iM52327i;
                        break;
                    }
                case 47:
                    iM52654i = C19240h1.m52663r((List) unsafe.getObject(t14, jM53079U));
                    if (iM52654i <= 0) {
                        break;
                    } else {
                        if (this.f63673i) {
                            unsafe.putInt(t14, i16, iM52654i);
                        }
                        iM52312U = CodedOutputStream.m52312U(iM53103T);
                        iM52314W = CodedOutputStream.m52314W(iM52654i);
                        iM52327i = iM52312U + iM52314W + iM52654i;
                        i14 += iM52327i;
                        break;
                    }
                case 48:
                    iM52654i = C19240h1.m52665t((List) unsafe.getObject(t14, jM53079U));
                    if (iM52654i <= 0) {
                        break;
                    } else {
                        if (this.f63673i) {
                            unsafe.putInt(t14, i16, iM52654i);
                        }
                        iM52312U = CodedOutputStream.m52312U(iM53103T);
                        iM52314W = CodedOutputStream.m52314W(iM52654i);
                        iM52327i = iM52312U + iM52314W + iM52654i;
                        i14 += iM52327i;
                        break;
                    }
                case 49:
                    iM52327i = C19240h1.m52655j(iM53103T, m53074J(t14, jM53079U), m53129u(i15));
                    i14 += iM52327i;
                    break;
                case 50:
                    iM52327i = this.f63681q.mo52858d(iM53103T, C19264p1.m52945A(t14, jM53079U), m53127t(i15));
                    i14 += iM52327i;
                    break;
                case 51:
                    if (m53097H(t14, iM53103T, i15)) {
                        iM52327i = CodedOutputStream.m52327i(iM53103T, MapConstants.DEFAULT_COORDINATE);
                        i14 += iM52327i;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (m53097H(t14, iM53103T, i15)) {
                        iM52327i = CodedOutputStream.m52335q(iM53103T, 0.0f);
                        i14 += iM52327i;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (m53097H(t14, iM53103T, i15)) {
                        iM52327i = CodedOutputStream.m52342x(iM53103T, m53084Z(t14, jM53079U));
                        i14 += iM52327i;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (m53097H(t14, iM53103T, i15)) {
                        iM52327i = CodedOutputStream.m52315X(iM53103T, m53084Z(t14, jM53079U));
                        i14 += iM52327i;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (m53097H(t14, iM53103T, i15)) {
                        iM52327i = CodedOutputStream.m52340v(iM53103T, m53083Y(t14, jM53079U));
                        i14 += iM52327i;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (m53097H(t14, iM53103T, i15)) {
                        iM52327i = CodedOutputStream.m52333o(iM53103T, 0L);
                        i14 += iM52327i;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (m53097H(t14, iM53103T, i15)) {
                        iM52327i = CodedOutputStream.m52331m(iM53103T, 0);
                        i14 += iM52327i;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (m53097H(t14, iM53103T, i15)) {
                        iM52327i = CodedOutputStream.m52320d(iM53103T, true);
                        i14 += iM52327i;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (m53097H(t14, iM53103T, i15)) {
                        Object objM52945A2 = C19264p1.m52945A(t14, jM53079U);
                        iM52327i = objM52945A2 instanceof AbstractC19241i ? CodedOutputStream.m52325g(iM53103T, (AbstractC19241i) objM52945A2) : CodedOutputStream.m52310S(iM53103T, (String) objM52945A2);
                        i14 += iM52327i;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (m53097H(t14, iM53103T, i15)) {
                        iM52327i = C19240h1.m52660o(iM53103T, C19264p1.m52945A(t14, jM53079U), m53129u(i15));
                        i14 += iM52327i;
                        break;
                    } else {
                        break;
                    }
                case Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE /* 61 */:
                    if (m53097H(t14, iM53103T, i15)) {
                        iM52327i = CodedOutputStream.m52325g(iM53103T, (AbstractC19241i) C19264p1.m52945A(t14, jM53079U));
                        i14 += iM52327i;
                        break;
                    } else {
                        break;
                    }
                case GuestsPickerUtils.MAX_RAIL_SENIORS_AGE /* 62 */:
                    if (m53097H(t14, iM53103T, i15)) {
                        iM52327i = CodedOutputStream.m52313V(iM53103T, m53083Y(t14, jM53079U));
                        i14 += iM52327i;
                        break;
                    } else {
                        break;
                    }
                case Constants.MERCH_WEB_VIEW_REQUEST_CODE /* 63 */:
                    if (m53097H(t14, iM53103T, i15)) {
                        iM52327i = CodedOutputStream.m52329k(iM53103T, m53083Y(t14, jM53079U));
                        i14 += iM52327i;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (m53097H(t14, iM53103T, i15)) {
                        iM52327i = CodedOutputStream.m52302K(iM53103T, 0);
                        i14 += iM52327i;
                        break;
                    } else {
                        break;
                    }
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (m53097H(t14, iM53103T, i15)) {
                        iM52327i = CodedOutputStream.m52304M(iM53103T, 0L);
                        i14 += iM52327i;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (m53097H(t14, iM53103T, i15)) {
                        iM52327i = CodedOutputStream.m52306O(iM53103T, m53083Y(t14, jM53079U));
                        i14 += iM52327i;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (m53097H(t14, iM53103T, i15)) {
                        iM52327i = CodedOutputStream.m52308Q(iM53103T, m53084Z(t14, jM53079U));
                        i14 += iM52327i;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (m53097H(t14, iM53103T, i15)) {
                        iM52327i = CodedOutputStream.m52337s(iM53103T, (InterfaceC19266q0) C19264p1.m52945A(t14, jM53079U), m53129u(i15));
                        i14 += iM52327i;
                        break;
                    } else {
                        break;
                    }
            }
        }
        return i14 + m53136y(this.f63679o, t14);
    }

    /* renamed from: x0 */
    public final <UT, UB> void m53135x0(AbstractC19252l1<UT, UB> abstractC19252l1, T t14, InterfaceC19273s1 interfaceC19273s1) throws IOException {
        abstractC19252l1.mo52882t(abstractC19252l1.mo52869g(t14), interfaceC19273s1);
    }

    /* renamed from: y */
    public final <UT, UB> int m53136y(AbstractC19252l1<UT, UB> abstractC19252l1, T t14) {
        return abstractC19252l1.mo52870h(abstractC19252l1.mo52869g(t14));
    }
}
