package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.AbstractC3886h;
import androidx.datastore.preferences.protobuf.C3890i0;
import androidx.datastore.preferences.protobuf.C3915q1;
import androidx.datastore.preferences.protobuf.C3933z;
import androidx.datastore.preferences.protobuf.InterfaceC3918r1;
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
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* compiled from: MessageSchema.java */
/* renamed from: androidx.datastore.preferences.protobuf.s0 */
/* loaded from: classes.dex */
public final class C3920s0<T> implements InterfaceC3879e1<T> {

    /* renamed from: r */
    public static final int[] f21704r = new int[0];

    /* renamed from: s */
    public static final Unsafe f21705s = C3909o1.m17591B();

    /* renamed from: a */
    public final int[] f21706a;

    /* renamed from: b */
    public final Object[] f21707b;

    /* renamed from: c */
    public final int f21708c;

    /* renamed from: d */
    public final int f21709d;

    /* renamed from: e */
    public final InterfaceC3911p0 f21710e;

    /* renamed from: f */
    public final boolean f21711f;

    /* renamed from: g */
    public final boolean f21712g;

    /* renamed from: h */
    public final boolean f21713h;

    /* renamed from: i */
    public final boolean f21714i;

    /* renamed from: j */
    public final int[] f21715j;

    /* renamed from: k */
    public final int f21716k;

    /* renamed from: l */
    public final int f21717l;

    /* renamed from: m */
    public final InterfaceC3924u0 f21718m;

    /* renamed from: n */
    public final AbstractC3881f0 f21719n;

    /* renamed from: o */
    public final AbstractC3897k1<?, ?> f21720o;

    /* renamed from: p */
    public final AbstractC3910p<?> f21721p;

    /* renamed from: q */
    public final InterfaceC3896k0 f21722q;

    public C3920s0(int[] iArr, Object[] objArr, int i14, int i15, InterfaceC3911p0 interfaceC3911p0, boolean z14, boolean z15, int[] iArr2, int i16, int i17, InterfaceC3924u0 interfaceC3924u0, AbstractC3881f0 abstractC3881f0, AbstractC3897k1<?, ?> abstractC3897k1, AbstractC3910p<?> abstractC3910p, InterfaceC3896k0 interfaceC3896k0) {
        this.f21706a = iArr;
        this.f21707b = objArr;
        this.f21708c = i14;
        this.f21709d = i15;
        this.f21712g = interfaceC3911p0 instanceof AbstractC3929x;
        this.f21713h = z14;
        this.f21711f = abstractC3910p != null && abstractC3910p.mo17655e(interfaceC3911p0);
        this.f21714i = z15;
        this.f21715j = iArr2;
        this.f21716k = i16;
        this.f21717l = i17;
        this.f21718m = interfaceC3924u0;
        this.f21719n = abstractC3881f0;
        this.f21720o = abstractC3897k1;
        this.f21721p = abstractC3910p;
        this.f21710e = interfaceC3911p0;
        this.f21722q = interfaceC3896k0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: A */
    public static boolean m17717A(Object obj, int i14, InterfaceC3879e1 interfaceC3879e1) {
        return interfaceC3879e1.mo17192b(C3909o1.m17590A(obj, m17724R(i14)));
    }

    /* renamed from: F */
    public static boolean m17718F(int i14) {
        return (i14 & 268435456) != 0;
    }

    /* renamed from: G */
    public static List<?> m17719G(Object obj, long j14) {
        return (List) C3909o1.m17590A(obj, j14);
    }

    /* renamed from: H */
    public static <T> long m17720H(T t14, long j14) {
        return C3909o1.m17631y(t14, j14);
    }

    /* renamed from: N */
    public static <T> C3920s0<T> m17721N(Class<T> cls, InterfaceC3905n0 interfaceC3905n0, InterfaceC3924u0 interfaceC3924u0, AbstractC3881f0 abstractC3881f0, AbstractC3897k1<?, ?> abstractC3897k1, AbstractC3910p<?> abstractC3910p, InterfaceC3896k0 interfaceC3896k0) {
        return interfaceC3905n0 instanceof C3873c1 ? m17723P((C3873c1) interfaceC3905n0, interfaceC3924u0, abstractC3881f0, abstractC3897k1, abstractC3910p, interfaceC3896k0) : m17722O((C3891i1) interfaceC3905n0, interfaceC3924u0, abstractC3881f0, abstractC3897k1, abstractC3910p, interfaceC3896k0);
    }

    /* renamed from: O */
    public static <T> C3920s0<T> m17722O(C3891i1 c3891i1, InterfaceC3924u0 interfaceC3924u0, AbstractC3881f0 abstractC3881f0, AbstractC3897k1<?, ?> abstractC3897k1, AbstractC3910p<?> abstractC3910p, InterfaceC3896k0 interfaceC3896k0) {
        boolean z14 = c3891i1.mo17110c() == EnumC3934z0.PROTO3;
        C3919s[] c3919sArrM17426e = c3891i1.m17426e();
        if (c3919sArrM17426e.length != 0) {
            C3919s c3919s = c3919sArrM17426e[0];
            throw null;
        }
        int length = c3919sArrM17426e.length;
        int[] iArr = new int[length * 3];
        Object[] objArr = new Object[length * 2];
        if (c3919sArrM17426e.length > 0) {
            C3919s c3919s2 = c3919sArrM17426e[0];
            throw null;
        }
        int[] iArrM17425d = c3891i1.m17425d();
        if (iArrM17425d == null) {
            iArrM17425d = f21704r;
        }
        if (c3919sArrM17426e.length > 0) {
            C3919s c3919s3 = c3919sArrM17426e[0];
            throw null;
        }
        int[] iArr2 = f21704r;
        int[] iArr3 = f21704r;
        int[] iArr4 = new int[iArrM17425d.length + iArr2.length + iArr3.length];
        System.arraycopy(iArrM17425d, 0, iArr4, 0, iArrM17425d.length);
        System.arraycopy(iArr2, 0, iArr4, iArrM17425d.length, iArr2.length);
        System.arraycopy(iArr3, 0, iArr4, iArrM17425d.length + iArr2.length, iArr3.length);
        return new C3920s0<>(iArr, objArr, 0, 0, c3891i1.mo17109b(), z14, true, iArr4, iArrM17425d.length, iArrM17425d.length + iArr2.length, interfaceC3924u0, abstractC3881f0, abstractC3897k1, abstractC3910p, interfaceC3896k0);
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x039f  */
    /* renamed from: P */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static <T> androidx.datastore.preferences.protobuf.C3920s0<T> m17723P(androidx.datastore.preferences.protobuf.C3873c1 r35, androidx.datastore.preferences.protobuf.InterfaceC3924u0 r36, androidx.datastore.preferences.protobuf.AbstractC3881f0 r37, androidx.datastore.preferences.protobuf.AbstractC3897k1<?, ?> r38, androidx.datastore.preferences.protobuf.AbstractC3910p<?> r39, androidx.datastore.preferences.protobuf.InterfaceC3896k0 r40) {
        /*
            Method dump skipped, instructions count: 1038
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.C3920s0.m17723P(androidx.datastore.preferences.protobuf.c1, androidx.datastore.preferences.protobuf.u0, androidx.datastore.preferences.protobuf.f0, androidx.datastore.preferences.protobuf.k1, androidx.datastore.preferences.protobuf.p, androidx.datastore.preferences.protobuf.k0):androidx.datastore.preferences.protobuf.s0");
    }

    /* renamed from: R */
    public static long m17724R(int i14) {
        return i14 & 1048575;
    }

    /* renamed from: S */
    public static <T> boolean m17725S(T t14, long j14) {
        return ((Boolean) C3909o1.m17590A(t14, j14)).booleanValue();
    }

    /* renamed from: T */
    public static <T> double m17726T(T t14, long j14) {
        return ((Double) C3909o1.m17590A(t14, j14)).doubleValue();
    }

    /* renamed from: U */
    public static <T> float m17727U(T t14, long j14) {
        return ((Float) C3909o1.m17590A(t14, j14)).floatValue();
    }

    /* renamed from: V */
    public static <T> int m17728V(T t14, long j14) {
        return ((Integer) C3909o1.m17590A(t14, j14)).intValue();
    }

    /* renamed from: W */
    public static <T> long m17729W(T t14, long j14) {
        return ((Long) C3909o1.m17590A(t14, j14)).longValue();
    }

    /* renamed from: d0 */
    public static Field m17730d0(Class<?> cls, String str) {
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

    /* renamed from: h0 */
    public static int m17731h0(int i14) {
        return (i14 & 267386880) >>> 20;
    }

    /* renamed from: k */
    public static <T> boolean m17732k(T t14, long j14) {
        return C3909o1.m17622p(t14, j14);
    }

    /* renamed from: l */
    public static <T> double m17733l(T t14, long j14) {
        return C3909o1.m17628v(t14, j14);
    }

    /* renamed from: p */
    public static <T> float m17734p(T t14, long j14) {
        return C3909o1.m17629w(t14, j14);
    }

    /* renamed from: w */
    public static <T> int m17735w(T t14, long j14) {
        return C3909o1.m17630x(t14, j14);
    }

    /* renamed from: x */
    public static boolean m17736x(int i14) {
        return (i14 & 536870912) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: B */
    public final <N> boolean m17737B(Object obj, int i14, int i15) {
        List list = (List) C3909o1.m17590A(obj, m17724R(i14));
        if (list.isEmpty()) {
            return true;
        }
        InterfaceC3879e1 interfaceC3879e1M17769s = m17769s(i15);
        for (int i16 = 0; i16 < list.size(); i16++) {
            if (!interfaceC3879e1M17769s.mo17192b(list.get(i16))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [androidx.datastore.preferences.protobuf.e1] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* renamed from: C */
    public final boolean m17738C(T t14, int i14, int i15) {
        Map<?, ?> mapMo17505g = this.f21722q.mo17505g(C3909o1.m17590A(t14, m17724R(i14)));
        if (mapMo17505g.isEmpty()) {
            return true;
        }
        if (this.f21722q.mo17500b(m17768r(i15)).f21594c.m17707a() != C3915q1.c.MESSAGE) {
            return true;
        }
        ?? M17084d = 0;
        for (Object obj : mapMo17505g.values()) {
            M17084d = M17084d;
            if (M17084d == 0) {
                M17084d = C3867a1.m17081a().m17084d(obj.getClass());
            }
            if (!M17084d.mo17192b(obj)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: D */
    public final boolean m17739D(T t14, T t15, int i14) {
        long jM17748Y = m17748Y(i14) & 1048575;
        return C3909o1.m17630x(t14, jM17748Y) == C3909o1.m17630x(t15, jM17748Y);
    }

    /* renamed from: E */
    public final boolean m17740E(T t14, int i14, int i15) {
        return C3909o1.m17630x(t14, (long) (m17748Y(i15) & 1048575)) == i14;
    }

    /* JADX WARN: Code restructure failed: missing block: B:334:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0083, code lost:
    
        r0 = r14.f21716k;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0087, code lost:
    
        if (r0 >= r14.f21717l) goto L331;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0089, code lost:
    
        r7 = m17763n(r9, r14.f21715j[r0], r7, r15);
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
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <UT, UB, ET extends androidx.datastore.preferences.protobuf.C3921t.b<ET>> void m17741I(androidx.datastore.preferences.protobuf.AbstractC3897k1<UT, UB> r15, androidx.datastore.preferences.protobuf.AbstractC3910p<ET> r16, T r17, androidx.datastore.preferences.protobuf.InterfaceC3876d1 r18, androidx.datastore.preferences.protobuf.C3907o r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1752
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.C3920s0.m17741I(androidx.datastore.preferences.protobuf.k1, androidx.datastore.preferences.protobuf.p, java.lang.Object, androidx.datastore.preferences.protobuf.d1, androidx.datastore.preferences.protobuf.o):void");
    }

    /* renamed from: J */
    public final <K, V> void m17742J(Object obj, int i14, Object obj2, C3907o c3907o, InterfaceC3876d1 interfaceC3876d1) throws IOException {
        long jM17724R = m17724R(m17756i0(i14));
        Object objM17590A = C3909o1.m17590A(obj, jM17724R);
        if (objM17590A == null) {
            objM17590A = this.f21722q.mo17504f(obj2);
            C3909o1.m17604O(obj, jM17724R, objM17590A);
        } else if (this.f21722q.mo17506h(objM17590A)) {
            Object objMo17504f = this.f21722q.mo17504f(obj2);
            this.f21722q.mo17499a(objMo17504f, objM17590A);
            C3909o1.m17604O(obj, jM17724R, objMo17504f);
            objM17590A = objMo17504f;
        }
        interfaceC3876d1.mo17139N(this.f21722q.mo17503e(objM17590A), this.f21722q.mo17500b(obj2), c3907o);
    }

    /* renamed from: K */
    public final void m17743K(T t14, T t15, int i14) {
        long jM17724R = m17724R(m17756i0(i14));
        if (m17773y(t15, i14)) {
            Object objM17590A = C3909o1.m17590A(t14, jM17724R);
            Object objM17590A2 = C3909o1.m17590A(t15, jM17724R);
            if (objM17590A != null && objM17590A2 != null) {
                C3909o1.m17604O(t14, jM17724R, C3933z.m17884h(objM17590A, objM17590A2));
                m17753e0(t14, i14);
            } else if (objM17590A2 != null) {
                C3909o1.m17604O(t14, jM17724R, objM17590A2);
                m17753e0(t14, i14);
            }
        }
    }

    /* renamed from: L */
    public final void m17744L(T t14, T t15, int i14) {
        int iM17756i0 = m17756i0(i14);
        int iM17746Q = m17746Q(i14);
        long jM17724R = m17724R(iM17756i0);
        if (m17740E(t15, iM17746Q, i14)) {
            Object objM17590A = C3909o1.m17590A(t14, jM17724R);
            Object objM17590A2 = C3909o1.m17590A(t15, jM17724R);
            if (objM17590A != null && objM17590A2 != null) {
                C3909o1.m17604O(t14, jM17724R, C3933z.m17884h(objM17590A, objM17590A2));
                m17754f0(t14, iM17746Q, i14);
            } else if (objM17590A2 != null) {
                C3909o1.m17604O(t14, jM17724R, objM17590A2);
                m17754f0(t14, iM17746Q, i14);
            }
        }
    }

    /* renamed from: M */
    public final void m17745M(T t14, T t15, int i14) {
        int iM17756i0 = m17756i0(i14);
        long jM17724R = m17724R(iM17756i0);
        int iM17746Q = m17746Q(i14);
        switch (m17731h0(iM17756i0)) {
            case 0:
                if (m17773y(t15, i14)) {
                    C3909o1.m17600K(t14, jM17724R, C3909o1.m17628v(t15, jM17724R));
                    m17753e0(t14, i14);
                    break;
                }
                break;
            case 1:
                if (m17773y(t15, i14)) {
                    C3909o1.m17601L(t14, jM17724R, C3909o1.m17629w(t15, jM17724R));
                    m17753e0(t14, i14);
                    break;
                }
                break;
            case 2:
                if (m17773y(t15, i14)) {
                    C3909o1.m17603N(t14, jM17724R, C3909o1.m17631y(t15, jM17724R));
                    m17753e0(t14, i14);
                    break;
                }
                break;
            case 3:
                if (m17773y(t15, i14)) {
                    C3909o1.m17603N(t14, jM17724R, C3909o1.m17631y(t15, jM17724R));
                    m17753e0(t14, i14);
                    break;
                }
                break;
            case 4:
                if (m17773y(t15, i14)) {
                    C3909o1.m17602M(t14, jM17724R, C3909o1.m17630x(t15, jM17724R));
                    m17753e0(t14, i14);
                    break;
                }
                break;
            case 5:
                if (m17773y(t15, i14)) {
                    C3909o1.m17603N(t14, jM17724R, C3909o1.m17631y(t15, jM17724R));
                    m17753e0(t14, i14);
                    break;
                }
                break;
            case 6:
                if (m17773y(t15, i14)) {
                    C3909o1.m17602M(t14, jM17724R, C3909o1.m17630x(t15, jM17724R));
                    m17753e0(t14, i14);
                    break;
                }
                break;
            case 7:
                if (m17773y(t15, i14)) {
                    C3909o1.m17594E(t14, jM17724R, C3909o1.m17622p(t15, jM17724R));
                    m17753e0(t14, i14);
                    break;
                }
                break;
            case 8:
                if (m17773y(t15, i14)) {
                    C3909o1.m17604O(t14, jM17724R, C3909o1.m17590A(t15, jM17724R));
                    m17753e0(t14, i14);
                    break;
                }
                break;
            case 9:
                m17743K(t14, t15, i14);
                break;
            case 10:
                if (m17773y(t15, i14)) {
                    C3909o1.m17604O(t14, jM17724R, C3909o1.m17590A(t15, jM17724R));
                    m17753e0(t14, i14);
                    break;
                }
                break;
            case 11:
                if (m17773y(t15, i14)) {
                    C3909o1.m17602M(t14, jM17724R, C3909o1.m17630x(t15, jM17724R));
                    m17753e0(t14, i14);
                    break;
                }
                break;
            case 12:
                if (m17773y(t15, i14)) {
                    C3909o1.m17602M(t14, jM17724R, C3909o1.m17630x(t15, jM17724R));
                    m17753e0(t14, i14);
                    break;
                }
                break;
            case 13:
                if (m17773y(t15, i14)) {
                    C3909o1.m17602M(t14, jM17724R, C3909o1.m17630x(t15, jM17724R));
                    m17753e0(t14, i14);
                    break;
                }
                break;
            case 14:
                if (m17773y(t15, i14)) {
                    C3909o1.m17603N(t14, jM17724R, C3909o1.m17631y(t15, jM17724R));
                    m17753e0(t14, i14);
                    break;
                }
                break;
            case 15:
                if (m17773y(t15, i14)) {
                    C3909o1.m17602M(t14, jM17724R, C3909o1.m17630x(t15, jM17724R));
                    m17753e0(t14, i14);
                    break;
                }
                break;
            case 16:
                if (m17773y(t15, i14)) {
                    C3909o1.m17603N(t14, jM17724R, C3909o1.m17631y(t15, jM17724R));
                    m17753e0(t14, i14);
                    break;
                }
                break;
            case 17:
                m17743K(t14, t15, i14);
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
                this.f21719n.mo17215d(t14, t15, jM17724R);
                break;
            case 50:
                C3885g1.m17238F(this.f21722q, t14, t15, jM17724R);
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
                if (m17740E(t15, iM17746Q, i14)) {
                    C3909o1.m17604O(t14, jM17724R, C3909o1.m17590A(t15, jM17724R));
                    m17754f0(t14, iM17746Q, i14);
                    break;
                }
                break;
            case 60:
                m17744L(t14, t15, i14);
                break;
            case Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE /* 61 */:
            case GuestsPickerUtils.MAX_RAIL_SENIORS_AGE /* 62 */:
            case Constants.MERCH_WEB_VIEW_REQUEST_CODE /* 63 */:
            case 64:
            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
            case 66:
            case 67:
                if (m17740E(t15, iM17746Q, i14)) {
                    C3909o1.m17604O(t14, jM17724R, C3909o1.m17590A(t15, jM17724R));
                    m17754f0(t14, iM17746Q, i14);
                    break;
                }
                break;
            case 68:
                m17744L(t14, t15, i14);
                break;
        }
    }

    /* renamed from: Q */
    public final int m17746Q(int i14) {
        return this.f21706a[i14];
    }

    /* renamed from: X */
    public final int m17747X(int i14) {
        if (i14 < this.f21708c || i14 > this.f21709d) {
            return -1;
        }
        return m17755g0(i14, 0);
    }

    /* renamed from: Y */
    public final int m17748Y(int i14) {
        return this.f21706a[i14 + 2];
    }

    /* renamed from: Z */
    public final <E> void m17749Z(Object obj, long j14, InterfaceC3876d1 interfaceC3876d1, InterfaceC3879e1<E> interfaceC3879e1, C3907o c3907o) throws IOException {
        interfaceC3876d1.mo17140O(this.f21719n.mo17216e(obj, j14), interfaceC3879e1, c3907o);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3879e1
    /* renamed from: a */
    public void mo17191a(T t14, T t15) {
        t15.getClass();
        for (int i14 = 0; i14 < this.f21706a.length; i14 += 3) {
            m17745M(t14, t15, i14);
        }
        if (this.f21713h) {
            return;
        }
        C3885g1.m17239G(this.f21720o, t14, t15);
        if (this.f21711f) {
            C3885g1.m17237E(this.f21721p, t14, t15);
        }
    }

    /* renamed from: a0 */
    public final <E> void m17750a0(Object obj, int i14, InterfaceC3876d1 interfaceC3876d1, InterfaceC3879e1<E> interfaceC3879e1, C3907o c3907o) throws IOException {
        interfaceC3876d1.mo17137L(this.f21719n.mo17216e(obj, m17724R(i14)), interfaceC3879e1, c3907o);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0078  */
    @Override // androidx.datastore.preferences.protobuf.InterfaceC3879e1
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean mo17192b(T r13) {
        /*
            r12 = this;
            r0 = -1
            r1 = 0
            r2 = r1
            r3 = r2
        L4:
            int r4 = r12.f21716k
            r5 = 1
            if (r2 >= r4) goto L94
            int[] r4 = r12.f21715j
            r4 = r4[r2]
            int r6 = r12.m17746Q(r4)
            int r7 = r12.m17756i0(r4)
            boolean r8 = r12.f21713h
            if (r8 != 0) goto L31
            int[] r8 = r12.f21706a
            int r9 = r4 + 2
            r8 = r8[r9]
            r9 = 1048575(0xfffff, float:1.469367E-39)
            r9 = r9 & r8
            int r8 = r8 >>> 20
            int r5 = r5 << r8
            if (r9 == r0) goto L32
            sun.misc.Unsafe r0 = androidx.datastore.preferences.protobuf.C3920s0.f21705s
            long r10 = (long) r9
            int r3 = r0.getInt(r13, r10)
            r0 = r9
            goto L32
        L31:
            r5 = r1
        L32:
            boolean r8 = m17718F(r7)
            if (r8 == 0) goto L3f
            boolean r8 = r12.m17774z(r13, r4, r3, r5)
            if (r8 != 0) goto L3f
            return r1
        L3f:
            int r8 = m17731h0(r7)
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
            boolean r4 = r12.m17738C(r13, r7, r4)
            if (r4 != 0) goto L90
            return r1
        L67:
            boolean r5 = r12.m17740E(r13, r6, r4)
            if (r5 == 0) goto L90
            androidx.datastore.preferences.protobuf.e1 r4 = r12.m17769s(r4)
            boolean r4 = m17717A(r13, r7, r4)
            if (r4 != 0) goto L90
            return r1
        L78:
            boolean r4 = r12.m17737B(r13, r7, r4)
            if (r4 != 0) goto L90
            return r1
        L7f:
            boolean r5 = r12.m17774z(r13, r4, r3, r5)
            if (r5 == 0) goto L90
            androidx.datastore.preferences.protobuf.e1 r4 = r12.m17769s(r4)
            boolean r4 = m17717A(r13, r7, r4)
            if (r4 != 0) goto L90
            return r1
        L90:
            int r2 = r2 + 1
            goto L4
        L94:
            boolean r0 = r12.f21711f
            if (r0 == 0) goto La5
            androidx.datastore.preferences.protobuf.p<?> r12 = r12.f21721p
            androidx.datastore.preferences.protobuf.t r12 = r12.mo17653c(r13)
            boolean r12 = r12.m17795p()
            if (r12 != 0) goto La5
            return r1
        La5:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.C3920s0.mo17192b(java.lang.Object):boolean");
    }

    /* renamed from: b0 */
    public final void m17751b0(Object obj, int i14, InterfaceC3876d1 interfaceC3876d1) throws IOException {
        if (m17736x(i14)) {
            C3909o1.m17604O(obj, m17724R(i14), interfaceC3876d1.mo17133H());
        } else if (this.f21712g) {
            C3909o1.m17604O(obj, m17724R(i14), interfaceC3876d1.mo17131F());
        } else {
            C3909o1.m17604O(obj, m17724R(i14), interfaceC3876d1.mo17147g());
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3879e1
    /* renamed from: c */
    public boolean mo17193c(T t14, T t15) {
        int length = this.f21706a.length;
        for (int i14 = 0; i14 < length; i14 += 3) {
            if (!m17761m(t14, t15, i14)) {
                return false;
            }
        }
        if (!this.f21720o.mo17513g(t14).equals(this.f21720o.mo17513g(t15))) {
            return false;
        }
        if (this.f21711f) {
            return this.f21721p.mo17653c(t14).equals(this.f21721p.mo17653c(t15));
        }
        return true;
    }

    /* renamed from: c0 */
    public final void m17752c0(Object obj, int i14, InterfaceC3876d1 interfaceC3876d1) throws IOException {
        if (m17736x(i14)) {
            interfaceC3876d1.mo17166z(this.f21719n.mo17216e(obj, m17724R(i14)));
        } else {
            interfaceC3876d1.mo17154n(this.f21719n.mo17216e(obj, m17724R(i14)));
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3879e1
    /* renamed from: d */
    public void mo17194d(T t14) {
        int i14;
        int i15 = this.f21716k;
        while (true) {
            i14 = this.f21717l;
            if (i15 >= i14) {
                break;
            }
            long jM17724R = m17724R(m17756i0(this.f21715j[i15]));
            Object objM17590A = C3909o1.m17590A(t14, jM17724R);
            if (objM17590A != null) {
                C3909o1.m17604O(t14, jM17724R, this.f21722q.mo17501c(objM17590A));
            }
            i15++;
        }
        int length = this.f21715j.length;
        while (i14 < length) {
            this.f21719n.mo17214c(t14, this.f21715j[i14]);
            i14++;
        }
        this.f21720o.mo17516j(t14);
        if (this.f21711f) {
            this.f21721p.mo17656f(t14);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3879e1
    /* renamed from: e */
    public int mo17195e(T t14) {
        return this.f21713h ? m17771u(t14) : m17770t(t14);
    }

    /* renamed from: e0 */
    public final void m17753e0(T t14, int i14) {
        if (this.f21713h) {
            return;
        }
        int iM17748Y = m17748Y(i14);
        long j14 = iM17748Y & 1048575;
        C3909o1.m17602M(t14, j14, C3909o1.m17630x(t14, j14) | (1 << (iM17748Y >>> 20)));
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3879e1
    /* renamed from: f */
    public T mo17196f() {
        return (T) this.f21718m.mo17813a(this.f21710e);
    }

    /* renamed from: f0 */
    public final void m17754f0(T t14, int i14, int i15) {
        C3909o1.m17602M(t14, m17748Y(i15) & 1048575, i14);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3879e1
    /* renamed from: g */
    public int mo17197g(T t14) {
        int i14;
        int iM17882f;
        int length = this.f21706a.length;
        int i15 = 0;
        for (int i16 = 0; i16 < length; i16 += 3) {
            int iM17756i0 = m17756i0(i16);
            int iM17746Q = m17746Q(i16);
            long jM17724R = m17724R(iM17756i0);
            int iHashCode = 37;
            switch (m17731h0(iM17756i0)) {
                case 0:
                    i14 = i15 * 53;
                    iM17882f = C3933z.m17882f(Double.doubleToLongBits(C3909o1.m17628v(t14, jM17724R)));
                    i15 = i14 + iM17882f;
                    break;
                case 1:
                    i14 = i15 * 53;
                    iM17882f = Float.floatToIntBits(C3909o1.m17629w(t14, jM17724R));
                    i15 = i14 + iM17882f;
                    break;
                case 2:
                    i14 = i15 * 53;
                    iM17882f = C3933z.m17882f(C3909o1.m17631y(t14, jM17724R));
                    i15 = i14 + iM17882f;
                    break;
                case 3:
                    i14 = i15 * 53;
                    iM17882f = C3933z.m17882f(C3909o1.m17631y(t14, jM17724R));
                    i15 = i14 + iM17882f;
                    break;
                case 4:
                    i14 = i15 * 53;
                    iM17882f = C3909o1.m17630x(t14, jM17724R);
                    i15 = i14 + iM17882f;
                    break;
                case 5:
                    i14 = i15 * 53;
                    iM17882f = C3933z.m17882f(C3909o1.m17631y(t14, jM17724R));
                    i15 = i14 + iM17882f;
                    break;
                case 6:
                    i14 = i15 * 53;
                    iM17882f = C3909o1.m17630x(t14, jM17724R);
                    i15 = i14 + iM17882f;
                    break;
                case 7:
                    i14 = i15 * 53;
                    iM17882f = C3933z.m17879c(C3909o1.m17622p(t14, jM17724R));
                    i15 = i14 + iM17882f;
                    break;
                case 8:
                    i14 = i15 * 53;
                    iM17882f = ((String) C3909o1.m17590A(t14, jM17724R)).hashCode();
                    i15 = i14 + iM17882f;
                    break;
                case 9:
                    Object objM17590A = C3909o1.m17590A(t14, jM17724R);
                    if (objM17590A != null) {
                        iHashCode = objM17590A.hashCode();
                    }
                    i15 = (i15 * 53) + iHashCode;
                    break;
                case 10:
                    i14 = i15 * 53;
                    iM17882f = C3909o1.m17590A(t14, jM17724R).hashCode();
                    i15 = i14 + iM17882f;
                    break;
                case 11:
                    i14 = i15 * 53;
                    iM17882f = C3909o1.m17630x(t14, jM17724R);
                    i15 = i14 + iM17882f;
                    break;
                case 12:
                    i14 = i15 * 53;
                    iM17882f = C3909o1.m17630x(t14, jM17724R);
                    i15 = i14 + iM17882f;
                    break;
                case 13:
                    i14 = i15 * 53;
                    iM17882f = C3909o1.m17630x(t14, jM17724R);
                    i15 = i14 + iM17882f;
                    break;
                case 14:
                    i14 = i15 * 53;
                    iM17882f = C3933z.m17882f(C3909o1.m17631y(t14, jM17724R));
                    i15 = i14 + iM17882f;
                    break;
                case 15:
                    i14 = i15 * 53;
                    iM17882f = C3909o1.m17630x(t14, jM17724R);
                    i15 = i14 + iM17882f;
                    break;
                case 16:
                    i14 = i15 * 53;
                    iM17882f = C3933z.m17882f(C3909o1.m17631y(t14, jM17724R));
                    i15 = i14 + iM17882f;
                    break;
                case 17:
                    Object objM17590A2 = C3909o1.m17590A(t14, jM17724R);
                    if (objM17590A2 != null) {
                        iHashCode = objM17590A2.hashCode();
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
                    iM17882f = C3909o1.m17590A(t14, jM17724R).hashCode();
                    i15 = i14 + iM17882f;
                    break;
                case 50:
                    i14 = i15 * 53;
                    iM17882f = C3909o1.m17590A(t14, jM17724R).hashCode();
                    i15 = i14 + iM17882f;
                    break;
                case 51:
                    if (m17740E(t14, iM17746Q, i16)) {
                        i14 = i15 * 53;
                        iM17882f = C3933z.m17882f(Double.doubleToLongBits(m17726T(t14, jM17724R)));
                        i15 = i14 + iM17882f;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (m17740E(t14, iM17746Q, i16)) {
                        i14 = i15 * 53;
                        iM17882f = Float.floatToIntBits(m17727U(t14, jM17724R));
                        i15 = i14 + iM17882f;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (m17740E(t14, iM17746Q, i16)) {
                        i14 = i15 * 53;
                        iM17882f = C3933z.m17882f(m17729W(t14, jM17724R));
                        i15 = i14 + iM17882f;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (m17740E(t14, iM17746Q, i16)) {
                        i14 = i15 * 53;
                        iM17882f = C3933z.m17882f(m17729W(t14, jM17724R));
                        i15 = i14 + iM17882f;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (m17740E(t14, iM17746Q, i16)) {
                        i14 = i15 * 53;
                        iM17882f = m17728V(t14, jM17724R);
                        i15 = i14 + iM17882f;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (m17740E(t14, iM17746Q, i16)) {
                        i14 = i15 * 53;
                        iM17882f = C3933z.m17882f(m17729W(t14, jM17724R));
                        i15 = i14 + iM17882f;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (m17740E(t14, iM17746Q, i16)) {
                        i14 = i15 * 53;
                        iM17882f = m17728V(t14, jM17724R);
                        i15 = i14 + iM17882f;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (m17740E(t14, iM17746Q, i16)) {
                        i14 = i15 * 53;
                        iM17882f = C3933z.m17879c(m17725S(t14, jM17724R));
                        i15 = i14 + iM17882f;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (m17740E(t14, iM17746Q, i16)) {
                        i14 = i15 * 53;
                        iM17882f = ((String) C3909o1.m17590A(t14, jM17724R)).hashCode();
                        i15 = i14 + iM17882f;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (m17740E(t14, iM17746Q, i16)) {
                        i14 = i15 * 53;
                        iM17882f = C3909o1.m17590A(t14, jM17724R).hashCode();
                        i15 = i14 + iM17882f;
                        break;
                    } else {
                        break;
                    }
                case Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE /* 61 */:
                    if (m17740E(t14, iM17746Q, i16)) {
                        i14 = i15 * 53;
                        iM17882f = C3909o1.m17590A(t14, jM17724R).hashCode();
                        i15 = i14 + iM17882f;
                        break;
                    } else {
                        break;
                    }
                case GuestsPickerUtils.MAX_RAIL_SENIORS_AGE /* 62 */:
                    if (m17740E(t14, iM17746Q, i16)) {
                        i14 = i15 * 53;
                        iM17882f = m17728V(t14, jM17724R);
                        i15 = i14 + iM17882f;
                        break;
                    } else {
                        break;
                    }
                case Constants.MERCH_WEB_VIEW_REQUEST_CODE /* 63 */:
                    if (m17740E(t14, iM17746Q, i16)) {
                        i14 = i15 * 53;
                        iM17882f = m17728V(t14, jM17724R);
                        i15 = i14 + iM17882f;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (m17740E(t14, iM17746Q, i16)) {
                        i14 = i15 * 53;
                        iM17882f = m17728V(t14, jM17724R);
                        i15 = i14 + iM17882f;
                        break;
                    } else {
                        break;
                    }
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (m17740E(t14, iM17746Q, i16)) {
                        i14 = i15 * 53;
                        iM17882f = C3933z.m17882f(m17729W(t14, jM17724R));
                        i15 = i14 + iM17882f;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (m17740E(t14, iM17746Q, i16)) {
                        i14 = i15 * 53;
                        iM17882f = m17728V(t14, jM17724R);
                        i15 = i14 + iM17882f;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (m17740E(t14, iM17746Q, i16)) {
                        i14 = i15 * 53;
                        iM17882f = C3933z.m17882f(m17729W(t14, jM17724R));
                        i15 = i14 + iM17882f;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (m17740E(t14, iM17746Q, i16)) {
                        i14 = i15 * 53;
                        iM17882f = C3909o1.m17590A(t14, jM17724R).hashCode();
                        i15 = i14 + iM17882f;
                        break;
                    } else {
                        break;
                    }
            }
        }
        int iHashCode2 = (i15 * 53) + this.f21720o.mo17513g(t14).hashCode();
        return this.f21711f ? (iHashCode2 * 53) + this.f21721p.mo17653c(t14).hashCode() : iHashCode2;
    }

    /* renamed from: g0 */
    public final int m17755g0(int i14, int i15) {
        int length = (this.f21706a.length / 3) - 1;
        while (i15 <= length) {
            int i16 = (length + i15) >>> 1;
            int i17 = i16 * 3;
            int iM17746Q = m17746Q(i17);
            if (i14 == iM17746Q) {
                return i17;
            }
            if (i14 < iM17746Q) {
                length = i16 - 1;
            } else {
                i15 = i16 + 1;
            }
        }
        return -1;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3879e1
    /* renamed from: h */
    public void mo17198h(T t14, InterfaceC3918r1 interfaceC3918r1) throws IOException {
        if (interfaceC3918r1.mo17453B() == InterfaceC3918r1.a.DESCENDING) {
            m17760l0(t14, interfaceC3918r1);
        } else if (this.f21713h) {
            m17759k0(t14, interfaceC3918r1);
        } else {
            m17758j0(t14, interfaceC3918r1);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3879e1
    /* renamed from: i */
    public void mo17199i(T t14, InterfaceC3876d1 interfaceC3876d1, C3907o c3907o) throws Throwable {
        c3907o.getClass();
        m17741I(this.f21720o, this.f21721p, t14, interfaceC3876d1, c3907o);
    }

    /* renamed from: i0 */
    public final int m17756i0(int i14) {
        return this.f21706a[i14 + 1];
    }

    /* renamed from: j */
    public final boolean m17757j(T t14, T t15, int i14) {
        return m17773y(t14, i14) == m17773y(t15, i14);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    /* renamed from: j0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m17758j0(T r19, androidx.datastore.preferences.protobuf.InterfaceC3918r1 r20) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1384
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.C3920s0.m17758j0(java.lang.Object, androidx.datastore.preferences.protobuf.r1):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    /* renamed from: k0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m17759k0(T r13, androidx.datastore.preferences.protobuf.InterfaceC3918r1 r14) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1584
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.C3920s0.m17759k0(java.lang.Object, androidx.datastore.preferences.protobuf.r1):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    /* renamed from: l0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m17760l0(T r11, androidx.datastore.preferences.protobuf.InterfaceC3918r1 r12) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1586
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.C3920s0.m17760l0(java.lang.Object, androidx.datastore.preferences.protobuf.r1):void");
    }

    /* renamed from: m */
    public final boolean m17761m(T t14, T t15, int i14) {
        int iM17756i0 = m17756i0(i14);
        long jM17724R = m17724R(iM17756i0);
        switch (m17731h0(iM17756i0)) {
            case 0:
                if (!m17757j(t14, t15, i14) || Double.doubleToLongBits(C3909o1.m17628v(t14, jM17724R)) != Double.doubleToLongBits(C3909o1.m17628v(t15, jM17724R))) {
                }
                break;
            case 1:
                if (!m17757j(t14, t15, i14) || Float.floatToIntBits(C3909o1.m17629w(t14, jM17724R)) != Float.floatToIntBits(C3909o1.m17629w(t15, jM17724R))) {
                }
                break;
            case 2:
                if (!m17757j(t14, t15, i14) || C3909o1.m17631y(t14, jM17724R) != C3909o1.m17631y(t15, jM17724R)) {
                }
                break;
            case 3:
                if (!m17757j(t14, t15, i14) || C3909o1.m17631y(t14, jM17724R) != C3909o1.m17631y(t15, jM17724R)) {
                }
                break;
            case 4:
                if (!m17757j(t14, t15, i14) || C3909o1.m17630x(t14, jM17724R) != C3909o1.m17630x(t15, jM17724R)) {
                }
                break;
            case 5:
                if (!m17757j(t14, t15, i14) || C3909o1.m17631y(t14, jM17724R) != C3909o1.m17631y(t15, jM17724R)) {
                }
                break;
            case 6:
                if (!m17757j(t14, t15, i14) || C3909o1.m17630x(t14, jM17724R) != C3909o1.m17630x(t15, jM17724R)) {
                }
                break;
            case 7:
                if (!m17757j(t14, t15, i14) || C3909o1.m17622p(t14, jM17724R) != C3909o1.m17622p(t15, jM17724R)) {
                }
                break;
            case 8:
                if (!m17757j(t14, t15, i14) || !C3885g1.m17243K(C3909o1.m17590A(t14, jM17724R), C3909o1.m17590A(t15, jM17724R))) {
                }
                break;
            case 9:
                if (!m17757j(t14, t15, i14) || !C3885g1.m17243K(C3909o1.m17590A(t14, jM17724R), C3909o1.m17590A(t15, jM17724R))) {
                }
                break;
            case 10:
                if (!m17757j(t14, t15, i14) || !C3885g1.m17243K(C3909o1.m17590A(t14, jM17724R), C3909o1.m17590A(t15, jM17724R))) {
                }
                break;
            case 11:
                if (!m17757j(t14, t15, i14) || C3909o1.m17630x(t14, jM17724R) != C3909o1.m17630x(t15, jM17724R)) {
                }
                break;
            case 12:
                if (!m17757j(t14, t15, i14) || C3909o1.m17630x(t14, jM17724R) != C3909o1.m17630x(t15, jM17724R)) {
                }
                break;
            case 13:
                if (!m17757j(t14, t15, i14) || C3909o1.m17630x(t14, jM17724R) != C3909o1.m17630x(t15, jM17724R)) {
                }
                break;
            case 14:
                if (!m17757j(t14, t15, i14) || C3909o1.m17631y(t14, jM17724R) != C3909o1.m17631y(t15, jM17724R)) {
                }
                break;
            case 15:
                if (!m17757j(t14, t15, i14) || C3909o1.m17630x(t14, jM17724R) != C3909o1.m17630x(t15, jM17724R)) {
                }
                break;
            case 16:
                if (!m17757j(t14, t15, i14) || C3909o1.m17631y(t14, jM17724R) != C3909o1.m17631y(t15, jM17724R)) {
                }
                break;
            case 17:
                if (!m17757j(t14, t15, i14) || !C3885g1.m17243K(C3909o1.m17590A(t14, jM17724R), C3909o1.m17590A(t15, jM17724R))) {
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
                if (!m17739D(t14, t15, i14) || !C3885g1.m17243K(C3909o1.m17590A(t14, jM17724R), C3909o1.m17590A(t15, jM17724R))) {
                }
                break;
        }
        return true;
    }

    /* renamed from: m0 */
    public final <K, V> void m17762m0(InterfaceC3918r1 interfaceC3918r1, int i14, Object obj, int i15) throws IOException {
        if (obj != null) {
            interfaceC3918r1.mo17463L(i14, this.f21722q.mo17500b(m17768r(i15)), this.f21722q.mo17505g(obj));
        }
    }

    /* renamed from: n */
    public final <UT, UB> UB m17763n(Object obj, int i14, UB ub4, AbstractC3897k1<UT, UB> abstractC3897k1) {
        C3933z.e eVarM17767q;
        int iM17746Q = m17746Q(i14);
        Object objM17590A = C3909o1.m17590A(obj, m17724R(m17756i0(i14)));
        return (objM17590A == null || (eVarM17767q = m17767q(i14)) == null) ? ub4 : (UB) m17765o(i14, iM17746Q, this.f21722q.mo17503e(objM17590A), eVarM17767q, ub4, abstractC3897k1);
    }

    /* renamed from: n0 */
    public final void m17764n0(int i14, Object obj, InterfaceC3918r1 interfaceC3918r1) throws IOException {
        if (obj instanceof String) {
            interfaceC3918r1.mo17476d(i14, (String) obj);
        } else {
            interfaceC3918r1.mo17461J(i14, (AbstractC3886h) obj);
        }
    }

    /* renamed from: o */
    public final <K, V, UT, UB> UB m17765o(int i14, int i15, Map<K, V> map, C3933z.e eVar, UB ub4, AbstractC3897k1<UT, UB> abstractC3897k1) {
        C3890i0.a<?, ?> aVarMo17500b = this.f21722q.mo17500b(m17768r(i14));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!eVar.isInRange(((Integer) next.getValue()).intValue())) {
                if (ub4 == null) {
                    ub4 = abstractC3897k1.mo17520n();
                }
                AbstractC3886h.h hVarM17299u = AbstractC3886h.m17299u(C3890i0.m17420b(aVarMo17500b, next.getKey(), next.getValue()));
                try {
                    C3890i0.m17422e(hVarM17299u.m17320b(), aVarMo17500b, next.getKey(), next.getValue());
                    abstractC3897k1.mo17510d(ub4, i15, hVarM17299u.m17319a());
                    it.remove();
                } catch (IOException e14) {
                    throw new RuntimeException(e14);
                }
            }
        }
        return ub4;
    }

    /* renamed from: o0 */
    public final <UT, UB> void m17766o0(AbstractC3897k1<UT, UB> abstractC3897k1, T t14, InterfaceC3918r1 interfaceC3918r1) throws IOException {
        abstractC3897k1.mo17526t(abstractC3897k1.mo17513g(t14), interfaceC3918r1);
    }

    /* renamed from: q */
    public final C3933z.e m17767q(int i14) {
        return (C3933z.e) this.f21707b[((i14 / 3) * 2) + 1];
    }

    /* renamed from: r */
    public final Object m17768r(int i14) {
        return this.f21707b[(i14 / 3) * 2];
    }

    /* renamed from: s */
    public final InterfaceC3879e1 m17769s(int i14) {
        int i15 = (i14 / 3) * 2;
        InterfaceC3879e1 interfaceC3879e1 = (InterfaceC3879e1) this.f21707b[i15];
        if (interfaceC3879e1 != null) {
            return interfaceC3879e1;
        }
        InterfaceC3879e1<T> interfaceC3879e1M17084d = C3867a1.m17081a().m17084d((Class) this.f21707b[i15 + 1]);
        this.f21707b[i15] = interfaceC3879e1M17084d;
        return interfaceC3879e1M17084d;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: t */
    public final int m17770t(T t14) {
        int i14;
        int i15;
        int iM16973i;
        int iM16965d;
        boolean z14;
        int iM17269f;
        int iM17272i;
        int iM16957V;
        int iM16959X;
        Unsafe unsafe = f21705s;
        int i16 = -1;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        while (i17 < this.f21706a.length) {
            int iM17756i0 = m17756i0(i17);
            int iM17746Q = m17746Q(i17);
            int iM17731h0 = m17731h0(iM17756i0);
            if (iM17731h0 <= 17) {
                i14 = this.f21706a[i17 + 2];
                int i24 = 1048575 & i14;
                int i25 = 1 << (i14 >>> 20);
                if (i24 != i16) {
                    i19 = unsafe.getInt(t14, i24);
                    i16 = i24;
                }
                i15 = i25;
            } else {
                i14 = (!this.f21714i || iM17731h0 < EnumC3923u.f21754R.m17812a() || iM17731h0 > EnumC3923u.f21784y0.m17812a()) ? 0 : this.f21706a[i17 + 2] & 1048575;
                i15 = 0;
            }
            long jM17724R = m17724R(iM17756i0);
            int i26 = i16;
            switch (iM17731h0) {
                case 0:
                    if ((i19 & i15) == 0) {
                        break;
                    } else {
                        iM16973i = CodedOutputStream.m16973i(iM17746Q, MapConstants.DEFAULT_COORDINATE);
                        i18 += iM16973i;
                        break;
                    }
                case 1:
                    if ((i19 & i15) == 0) {
                        break;
                    } else {
                        iM16973i = CodedOutputStream.m16981q(iM17746Q, 0.0f);
                        i18 += iM16973i;
                        break;
                    }
                case 2:
                    if ((i19 & i15) == 0) {
                        break;
                    } else {
                        iM16973i = CodedOutputStream.m16988x(iM17746Q, unsafe.getLong(t14, jM17724R));
                        i18 += iM16973i;
                        break;
                    }
                case 3:
                    if ((i19 & i15) == 0) {
                        break;
                    } else {
                        iM16973i = CodedOutputStream.m16960Y(iM17746Q, unsafe.getLong(t14, jM17724R));
                        i18 += iM16973i;
                        break;
                    }
                case 4:
                    if ((i19 & i15) == 0) {
                        break;
                    } else {
                        iM16973i = CodedOutputStream.m16986v(iM17746Q, unsafe.getInt(t14, jM17724R));
                        i18 += iM16973i;
                        break;
                    }
                case 5:
                    if ((i19 & i15) == 0) {
                        break;
                    } else {
                        iM16973i = CodedOutputStream.m16979o(iM17746Q, 0L);
                        i18 += iM16973i;
                        break;
                    }
                case 6:
                    if ((i19 & i15) != 0) {
                        iM16973i = CodedOutputStream.m16977m(iM17746Q, 0);
                        i18 += iM16973i;
                        break;
                    }
                    break;
                case 7:
                    if ((i19 & i15) != 0) {
                        iM16965d = CodedOutputStream.m16965d(iM17746Q, true);
                        i18 += iM16965d;
                    }
                    break;
                case 8:
                    if ((i19 & i15) != 0) {
                        Object object = unsafe.getObject(t14, jM17724R);
                        iM16965d = object instanceof AbstractC3886h ? CodedOutputStream.m16969g(iM17746Q, (AbstractC3886h) object) : CodedOutputStream.m16955T(iM17746Q, (String) object);
                        i18 += iM16965d;
                    }
                    break;
                case 9:
                    if ((i19 & i15) != 0) {
                        iM16965d = C3885g1.m17278o(iM17746Q, unsafe.getObject(t14, jM17724R), m17769s(i17));
                        i18 += iM16965d;
                    }
                    break;
                case 10:
                    if ((i19 & i15) != 0) {
                        iM16965d = CodedOutputStream.m16969g(iM17746Q, (AbstractC3886h) unsafe.getObject(t14, jM17724R));
                        i18 += iM16965d;
                    }
                    break;
                case 11:
                    if ((i19 & i15) != 0) {
                        iM16965d = CodedOutputStream.m16958W(iM17746Q, unsafe.getInt(t14, jM17724R));
                        i18 += iM16965d;
                    }
                    break;
                case 12:
                    if ((i19 & i15) != 0) {
                        iM16965d = CodedOutputStream.m16975k(iM17746Q, unsafe.getInt(t14, jM17724R));
                        i18 += iM16965d;
                    }
                    break;
                case 13:
                    if ((i19 & i15) != 0) {
                        iM16965d = CodedOutputStream.m16947L(iM17746Q, 0);
                        i18 += iM16965d;
                    }
                    break;
                case 14:
                    if ((i19 & i15) != 0) {
                        iM16965d = CodedOutputStream.m16949N(iM17746Q, 0L);
                        i18 += iM16965d;
                    }
                    break;
                case 15:
                    if ((i19 & i15) != 0) {
                        iM16965d = CodedOutputStream.m16951P(iM17746Q, unsafe.getInt(t14, jM17724R));
                        i18 += iM16965d;
                    }
                    break;
                case 16:
                    if ((i19 & i15) != 0) {
                        iM16965d = CodedOutputStream.m16953R(iM17746Q, unsafe.getLong(t14, jM17724R));
                        i18 += iM16965d;
                    }
                    break;
                case 17:
                    if ((i19 & i15) != 0) {
                        iM16965d = CodedOutputStream.m16983s(iM17746Q, (InterfaceC3911p0) unsafe.getObject(t14, jM17724R), m17769s(i17));
                        i18 += iM16965d;
                    }
                    break;
                case 18:
                    iM16965d = C3885g1.m17271h(iM17746Q, (List) unsafe.getObject(t14, jM17724R), false);
                    i18 += iM16965d;
                    break;
                case 19:
                    z14 = false;
                    iM17269f = C3885g1.m17269f(iM17746Q, (List) unsafe.getObject(t14, jM17724R), false);
                    i18 += iM17269f;
                    break;
                case 20:
                    z14 = false;
                    iM17269f = C3885g1.m17276m(iM17746Q, (List) unsafe.getObject(t14, jM17724R), false);
                    i18 += iM17269f;
                    break;
                case 21:
                    z14 = false;
                    iM17269f = C3885g1.m17287x(iM17746Q, (List) unsafe.getObject(t14, jM17724R), false);
                    i18 += iM17269f;
                    break;
                case 22:
                    z14 = false;
                    iM17269f = C3885g1.m17274k(iM17746Q, (List) unsafe.getObject(t14, jM17724R), false);
                    i18 += iM17269f;
                    break;
                case ConnectionResult.API_DISABLED /* 23 */:
                    z14 = false;
                    iM17269f = C3885g1.m17271h(iM17746Q, (List) unsafe.getObject(t14, jM17724R), false);
                    i18 += iM17269f;
                    break;
                case 24:
                    z14 = false;
                    iM17269f = C3885g1.m17269f(iM17746Q, (List) unsafe.getObject(t14, jM17724R), false);
                    i18 += iM17269f;
                    break;
                case 25:
                    z14 = false;
                    iM17269f = C3885g1.m17259a(iM17746Q, (List) unsafe.getObject(t14, jM17724R), false);
                    i18 += iM17269f;
                    break;
                case PinConfig.BITMAP_WIDTH_DP /* 26 */:
                    iM16965d = C3885g1.m17284u(iM17746Q, (List) unsafe.getObject(t14, jM17724R));
                    i18 += iM16965d;
                    break;
                case 27:
                    iM16965d = C3885g1.m17279p(iM17746Q, (List) unsafe.getObject(t14, jM17724R), m17769s(i17));
                    i18 += iM16965d;
                    break;
                case Constants.MAX_NUMBER_OF_DAYS_SELECTED /* 28 */:
                    iM16965d = C3885g1.m17263c(iM17746Q, (List) unsafe.getObject(t14, jM17724R));
                    i18 += iM16965d;
                    break;
                case 29:
                    iM16965d = C3885g1.m17285v(iM17746Q, (List) unsafe.getObject(t14, jM17724R), false);
                    i18 += iM16965d;
                    break;
                case 30:
                    z14 = false;
                    iM17269f = C3885g1.m17265d(iM17746Q, (List) unsafe.getObject(t14, jM17724R), false);
                    i18 += iM17269f;
                    break;
                case 31:
                    z14 = false;
                    iM17269f = C3885g1.m17269f(iM17746Q, (List) unsafe.getObject(t14, jM17724R), false);
                    i18 += iM17269f;
                    break;
                case 32:
                    z14 = false;
                    iM17269f = C3885g1.m17271h(iM17746Q, (List) unsafe.getObject(t14, jM17724R), false);
                    i18 += iM17269f;
                    break;
                case WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT /* 33 */:
                    z14 = false;
                    iM17269f = C3885g1.m17280q(iM17746Q, (List) unsafe.getObject(t14, jM17724R), false);
                    i18 += iM17269f;
                    break;
                case Presenter.FLAG_SKIP_ANIMATION_TIME /* 34 */:
                    z14 = false;
                    iM17269f = C3885g1.m17282s(iM17746Q, (List) unsafe.getObject(t14, jM17724R), false);
                    i18 += iM17269f;
                    break;
                case PendingPointsDialogFragment.HOTEL_DAYS /* 35 */:
                    iM17272i = C3885g1.m17272i((List) unsafe.getObject(t14, jM17724R));
                    if (iM17272i > 0) {
                        if (this.f21714i) {
                            unsafe.putInt(t14, i14, iM17272i);
                        }
                        iM16957V = CodedOutputStream.m16957V(iM17746Q);
                        iM16959X = CodedOutputStream.m16959X(iM17272i);
                        i18 += iM16957V + iM16959X + iM17272i;
                    }
                    break;
                case 36:
                    iM17272i = C3885g1.m17270g((List) unsafe.getObject(t14, jM17724R));
                    if (iM17272i > 0) {
                        if (this.f21714i) {
                            unsafe.putInt(t14, i14, iM17272i);
                        }
                        iM16957V = CodedOutputStream.m16957V(iM17746Q);
                        iM16959X = CodedOutputStream.m16959X(iM17272i);
                        i18 += iM16957V + iM16959X + iM17272i;
                    }
                    break;
                case PinConfig.BITMAP_LENGTH_DP /* 37 */:
                    iM17272i = C3885g1.m17277n((List) unsafe.getObject(t14, jM17724R));
                    if (iM17272i > 0) {
                        if (this.f21714i) {
                            unsafe.putInt(t14, i14, iM17272i);
                        }
                        iM16957V = CodedOutputStream.m16957V(iM17746Q);
                        iM16959X = CodedOutputStream.m16959X(iM17272i);
                        i18 += iM16957V + iM16959X + iM17272i;
                    }
                    break;
                case 38:
                    iM17272i = C3885g1.m17288y((List) unsafe.getObject(t14, jM17724R));
                    if (iM17272i > 0) {
                        if (this.f21714i) {
                            unsafe.putInt(t14, i14, iM17272i);
                        }
                        iM16957V = CodedOutputStream.m16957V(iM17746Q);
                        iM16959X = CodedOutputStream.m16959X(iM17272i);
                        i18 += iM16957V + iM16959X + iM17272i;
                    }
                    break;
                case 39:
                    iM17272i = C3885g1.m17275l((List) unsafe.getObject(t14, jM17724R));
                    if (iM17272i > 0) {
                        if (this.f21714i) {
                            unsafe.putInt(t14, i14, iM17272i);
                        }
                        iM16957V = CodedOutputStream.m16957V(iM17746Q);
                        iM16959X = CodedOutputStream.m16959X(iM17272i);
                        i18 += iM16957V + iM16959X + iM17272i;
                    }
                    break;
                case 40:
                    iM17272i = C3885g1.m17272i((List) unsafe.getObject(t14, jM17724R));
                    if (iM17272i > 0) {
                        if (this.f21714i) {
                            unsafe.putInt(t14, i14, iM17272i);
                        }
                        iM16957V = CodedOutputStream.m16957V(iM17746Q);
                        iM16959X = CodedOutputStream.m16959X(iM17272i);
                        i18 += iM16957V + iM16959X + iM17272i;
                    }
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    iM17272i = C3885g1.m17270g((List) unsafe.getObject(t14, jM17724R));
                    if (iM17272i > 0) {
                        if (this.f21714i) {
                            unsafe.putInt(t14, i14, iM17272i);
                        }
                        iM16957V = CodedOutputStream.m16957V(iM17746Q);
                        iM16959X = CodedOutputStream.m16959X(iM17272i);
                        i18 += iM16957V + iM16959X + iM17272i;
                    }
                    break;
                case 42:
                    iM17272i = C3885g1.m17261b((List) unsafe.getObject(t14, jM17724R));
                    if (iM17272i > 0) {
                        if (this.f21714i) {
                            unsafe.putInt(t14, i14, iM17272i);
                        }
                        iM16957V = CodedOutputStream.m16957V(iM17746Q);
                        iM16959X = CodedOutputStream.m16959X(iM17272i);
                        i18 += iM16957V + iM16959X + iM17272i;
                    }
                    break;
                case 43:
                    iM17272i = C3885g1.m17286w((List) unsafe.getObject(t14, jM17724R));
                    if (iM17272i > 0) {
                        if (this.f21714i) {
                            unsafe.putInt(t14, i14, iM17272i);
                        }
                        iM16957V = CodedOutputStream.m16957V(iM17746Q);
                        iM16959X = CodedOutputStream.m16959X(iM17272i);
                        i18 += iM16957V + iM16959X + iM17272i;
                    }
                    break;
                case 44:
                    iM17272i = C3885g1.m17267e((List) unsafe.getObject(t14, jM17724R));
                    if (iM17272i > 0) {
                        if (this.f21714i) {
                            unsafe.putInt(t14, i14, iM17272i);
                        }
                        iM16957V = CodedOutputStream.m16957V(iM17746Q);
                        iM16959X = CodedOutputStream.m16959X(iM17272i);
                        i18 += iM16957V + iM16959X + iM17272i;
                    }
                    break;
                case PendingPointsDialogFragment.CRUISE_DAYS /* 45 */:
                    iM17272i = C3885g1.m17270g((List) unsafe.getObject(t14, jM17724R));
                    if (iM17272i > 0) {
                        if (this.f21714i) {
                            unsafe.putInt(t14, i14, iM17272i);
                        }
                        iM16957V = CodedOutputStream.m16957V(iM17746Q);
                        iM16959X = CodedOutputStream.m16959X(iM17272i);
                        i18 += iM16957V + iM16959X + iM17272i;
                    }
                    break;
                case 46:
                    iM17272i = C3885g1.m17272i((List) unsafe.getObject(t14, jM17724R));
                    if (iM17272i > 0) {
                        if (this.f21714i) {
                            unsafe.putInt(t14, i14, iM17272i);
                        }
                        iM16957V = CodedOutputStream.m16957V(iM17746Q);
                        iM16959X = CodedOutputStream.m16959X(iM17272i);
                        i18 += iM16957V + iM16959X + iM17272i;
                    }
                    break;
                case 47:
                    iM17272i = C3885g1.m17281r((List) unsafe.getObject(t14, jM17724R));
                    if (iM17272i > 0) {
                        if (this.f21714i) {
                            unsafe.putInt(t14, i14, iM17272i);
                        }
                        iM16957V = CodedOutputStream.m16957V(iM17746Q);
                        iM16959X = CodedOutputStream.m16959X(iM17272i);
                        i18 += iM16957V + iM16959X + iM17272i;
                    }
                    break;
                case 48:
                    iM17272i = C3885g1.m17283t((List) unsafe.getObject(t14, jM17724R));
                    if (iM17272i > 0) {
                        if (this.f21714i) {
                            unsafe.putInt(t14, i14, iM17272i);
                        }
                        iM16957V = CodedOutputStream.m16957V(iM17746Q);
                        iM16959X = CodedOutputStream.m16959X(iM17272i);
                        i18 += iM16957V + iM16959X + iM17272i;
                    }
                    break;
                case 49:
                    iM16965d = C3885g1.m17273j(iM17746Q, (List) unsafe.getObject(t14, jM17724R), m17769s(i17));
                    i18 += iM16965d;
                    break;
                case 50:
                    iM16965d = this.f21722q.mo17502d(iM17746Q, unsafe.getObject(t14, jM17724R), m17768r(i17));
                    i18 += iM16965d;
                    break;
                case 51:
                    if (m17740E(t14, iM17746Q, i17)) {
                        iM16965d = CodedOutputStream.m16973i(iM17746Q, MapConstants.DEFAULT_COORDINATE);
                        i18 += iM16965d;
                    }
                    break;
                case 52:
                    if (m17740E(t14, iM17746Q, i17)) {
                        iM16965d = CodedOutputStream.m16981q(iM17746Q, 0.0f);
                        i18 += iM16965d;
                    }
                    break;
                case 53:
                    if (m17740E(t14, iM17746Q, i17)) {
                        iM16965d = CodedOutputStream.m16988x(iM17746Q, m17729W(t14, jM17724R));
                        i18 += iM16965d;
                    }
                    break;
                case 54:
                    if (m17740E(t14, iM17746Q, i17)) {
                        iM16965d = CodedOutputStream.m16960Y(iM17746Q, m17729W(t14, jM17724R));
                        i18 += iM16965d;
                    }
                    break;
                case 55:
                    if (m17740E(t14, iM17746Q, i17)) {
                        iM16965d = CodedOutputStream.m16986v(iM17746Q, m17728V(t14, jM17724R));
                        i18 += iM16965d;
                    }
                    break;
                case 56:
                    if (m17740E(t14, iM17746Q, i17)) {
                        iM16965d = CodedOutputStream.m16979o(iM17746Q, 0L);
                        i18 += iM16965d;
                    }
                    break;
                case 57:
                    if (m17740E(t14, iM17746Q, i17)) {
                        iM16965d = CodedOutputStream.m16977m(iM17746Q, 0);
                        i18 += iM16965d;
                    }
                    break;
                case 58:
                    if (m17740E(t14, iM17746Q, i17)) {
                        iM16965d = CodedOutputStream.m16965d(iM17746Q, true);
                        i18 += iM16965d;
                    }
                    break;
                case 59:
                    if (m17740E(t14, iM17746Q, i17)) {
                        Object object2 = unsafe.getObject(t14, jM17724R);
                        iM16965d = object2 instanceof AbstractC3886h ? CodedOutputStream.m16969g(iM17746Q, (AbstractC3886h) object2) : CodedOutputStream.m16955T(iM17746Q, (String) object2);
                        i18 += iM16965d;
                    }
                    break;
                case 60:
                    if (m17740E(t14, iM17746Q, i17)) {
                        iM16965d = C3885g1.m17278o(iM17746Q, unsafe.getObject(t14, jM17724R), m17769s(i17));
                        i18 += iM16965d;
                    }
                    break;
                case Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE /* 61 */:
                    if (m17740E(t14, iM17746Q, i17)) {
                        iM16965d = CodedOutputStream.m16969g(iM17746Q, (AbstractC3886h) unsafe.getObject(t14, jM17724R));
                        i18 += iM16965d;
                    }
                    break;
                case GuestsPickerUtils.MAX_RAIL_SENIORS_AGE /* 62 */:
                    if (m17740E(t14, iM17746Q, i17)) {
                        iM16965d = CodedOutputStream.m16958W(iM17746Q, m17728V(t14, jM17724R));
                        i18 += iM16965d;
                    }
                    break;
                case Constants.MERCH_WEB_VIEW_REQUEST_CODE /* 63 */:
                    if (m17740E(t14, iM17746Q, i17)) {
                        iM16965d = CodedOutputStream.m16975k(iM17746Q, m17728V(t14, jM17724R));
                        i18 += iM16965d;
                    }
                    break;
                case 64:
                    if (m17740E(t14, iM17746Q, i17)) {
                        iM16965d = CodedOutputStream.m16947L(iM17746Q, 0);
                        i18 += iM16965d;
                    }
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (m17740E(t14, iM17746Q, i17)) {
                        iM16965d = CodedOutputStream.m16949N(iM17746Q, 0L);
                        i18 += iM16965d;
                    }
                    break;
                case 66:
                    if (m17740E(t14, iM17746Q, i17)) {
                        iM16965d = CodedOutputStream.m16951P(iM17746Q, m17728V(t14, jM17724R));
                        i18 += iM16965d;
                    }
                    break;
                case 67:
                    if (m17740E(t14, iM17746Q, i17)) {
                        iM16965d = CodedOutputStream.m16953R(iM17746Q, m17729W(t14, jM17724R));
                        i18 += iM16965d;
                    }
                    break;
                case 68:
                    if (m17740E(t14, iM17746Q, i17)) {
                        iM16965d = CodedOutputStream.m16983s(iM17746Q, (InterfaceC3911p0) unsafe.getObject(t14, jM17724R), m17769s(i17));
                        i18 += iM16965d;
                    }
                    break;
            }
            i17 += 3;
            i16 = i26;
        }
        int iM17772v = i18 + m17772v(this.f21720o, t14);
        return this.f21711f ? iM17772v + this.f21721p.mo17653c(t14).m17792l() : iM17772v;
    }

    /* renamed from: u */
    public final int m17771u(T t14) {
        int iM16973i;
        int iM17272i;
        int iM16957V;
        int iM16959X;
        Unsafe unsafe = f21705s;
        int i14 = 0;
        for (int i15 = 0; i15 < this.f21706a.length; i15 += 3) {
            int iM17756i0 = m17756i0(i15);
            int iM17731h0 = m17731h0(iM17756i0);
            int iM17746Q = m17746Q(i15);
            long jM17724R = m17724R(iM17756i0);
            int i16 = (iM17731h0 < EnumC3923u.f21754R.m17812a() || iM17731h0 > EnumC3923u.f21784y0.m17812a()) ? 0 : this.f21706a[i15 + 2] & 1048575;
            switch (iM17731h0) {
                case 0:
                    if (m17773y(t14, i15)) {
                        iM16973i = CodedOutputStream.m16973i(iM17746Q, MapConstants.DEFAULT_COORDINATE);
                        i14 += iM16973i;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (m17773y(t14, i15)) {
                        iM16973i = CodedOutputStream.m16981q(iM17746Q, 0.0f);
                        i14 += iM16973i;
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (m17773y(t14, i15)) {
                        iM16973i = CodedOutputStream.m16988x(iM17746Q, C3909o1.m17631y(t14, jM17724R));
                        i14 += iM16973i;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (m17773y(t14, i15)) {
                        iM16973i = CodedOutputStream.m16960Y(iM17746Q, C3909o1.m17631y(t14, jM17724R));
                        i14 += iM16973i;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (m17773y(t14, i15)) {
                        iM16973i = CodedOutputStream.m16986v(iM17746Q, C3909o1.m17630x(t14, jM17724R));
                        i14 += iM16973i;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (m17773y(t14, i15)) {
                        iM16973i = CodedOutputStream.m16979o(iM17746Q, 0L);
                        i14 += iM16973i;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (m17773y(t14, i15)) {
                        iM16973i = CodedOutputStream.m16977m(iM17746Q, 0);
                        i14 += iM16973i;
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (m17773y(t14, i15)) {
                        iM16973i = CodedOutputStream.m16965d(iM17746Q, true);
                        i14 += iM16973i;
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (m17773y(t14, i15)) {
                        Object objM17590A = C3909o1.m17590A(t14, jM17724R);
                        iM16973i = objM17590A instanceof AbstractC3886h ? CodedOutputStream.m16969g(iM17746Q, (AbstractC3886h) objM17590A) : CodedOutputStream.m16955T(iM17746Q, (String) objM17590A);
                        i14 += iM16973i;
                        break;
                    } else {
                        break;
                    }
                case 9:
                    if (m17773y(t14, i15)) {
                        iM16973i = C3885g1.m17278o(iM17746Q, C3909o1.m17590A(t14, jM17724R), m17769s(i15));
                        i14 += iM16973i;
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (m17773y(t14, i15)) {
                        iM16973i = CodedOutputStream.m16969g(iM17746Q, (AbstractC3886h) C3909o1.m17590A(t14, jM17724R));
                        i14 += iM16973i;
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (m17773y(t14, i15)) {
                        iM16973i = CodedOutputStream.m16958W(iM17746Q, C3909o1.m17630x(t14, jM17724R));
                        i14 += iM16973i;
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (m17773y(t14, i15)) {
                        iM16973i = CodedOutputStream.m16975k(iM17746Q, C3909o1.m17630x(t14, jM17724R));
                        i14 += iM16973i;
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (m17773y(t14, i15)) {
                        iM16973i = CodedOutputStream.m16947L(iM17746Q, 0);
                        i14 += iM16973i;
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (m17773y(t14, i15)) {
                        iM16973i = CodedOutputStream.m16949N(iM17746Q, 0L);
                        i14 += iM16973i;
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (m17773y(t14, i15)) {
                        iM16973i = CodedOutputStream.m16951P(iM17746Q, C3909o1.m17630x(t14, jM17724R));
                        i14 += iM16973i;
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (m17773y(t14, i15)) {
                        iM16973i = CodedOutputStream.m16953R(iM17746Q, C3909o1.m17631y(t14, jM17724R));
                        i14 += iM16973i;
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (m17773y(t14, i15)) {
                        iM16973i = CodedOutputStream.m16983s(iM17746Q, (InterfaceC3911p0) C3909o1.m17590A(t14, jM17724R), m17769s(i15));
                        i14 += iM16973i;
                        break;
                    } else {
                        break;
                    }
                case 18:
                    iM16973i = C3885g1.m17271h(iM17746Q, m17719G(t14, jM17724R), false);
                    i14 += iM16973i;
                    break;
                case 19:
                    iM16973i = C3885g1.m17269f(iM17746Q, m17719G(t14, jM17724R), false);
                    i14 += iM16973i;
                    break;
                case 20:
                    iM16973i = C3885g1.m17276m(iM17746Q, m17719G(t14, jM17724R), false);
                    i14 += iM16973i;
                    break;
                case 21:
                    iM16973i = C3885g1.m17287x(iM17746Q, m17719G(t14, jM17724R), false);
                    i14 += iM16973i;
                    break;
                case 22:
                    iM16973i = C3885g1.m17274k(iM17746Q, m17719G(t14, jM17724R), false);
                    i14 += iM16973i;
                    break;
                case ConnectionResult.API_DISABLED /* 23 */:
                    iM16973i = C3885g1.m17271h(iM17746Q, m17719G(t14, jM17724R), false);
                    i14 += iM16973i;
                    break;
                case 24:
                    iM16973i = C3885g1.m17269f(iM17746Q, m17719G(t14, jM17724R), false);
                    i14 += iM16973i;
                    break;
                case 25:
                    iM16973i = C3885g1.m17259a(iM17746Q, m17719G(t14, jM17724R), false);
                    i14 += iM16973i;
                    break;
                case PinConfig.BITMAP_WIDTH_DP /* 26 */:
                    iM16973i = C3885g1.m17284u(iM17746Q, m17719G(t14, jM17724R));
                    i14 += iM16973i;
                    break;
                case 27:
                    iM16973i = C3885g1.m17279p(iM17746Q, m17719G(t14, jM17724R), m17769s(i15));
                    i14 += iM16973i;
                    break;
                case Constants.MAX_NUMBER_OF_DAYS_SELECTED /* 28 */:
                    iM16973i = C3885g1.m17263c(iM17746Q, m17719G(t14, jM17724R));
                    i14 += iM16973i;
                    break;
                case 29:
                    iM16973i = C3885g1.m17285v(iM17746Q, m17719G(t14, jM17724R), false);
                    i14 += iM16973i;
                    break;
                case 30:
                    iM16973i = C3885g1.m17265d(iM17746Q, m17719G(t14, jM17724R), false);
                    i14 += iM16973i;
                    break;
                case 31:
                    iM16973i = C3885g1.m17269f(iM17746Q, m17719G(t14, jM17724R), false);
                    i14 += iM16973i;
                    break;
                case 32:
                    iM16973i = C3885g1.m17271h(iM17746Q, m17719G(t14, jM17724R), false);
                    i14 += iM16973i;
                    break;
                case WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT /* 33 */:
                    iM16973i = C3885g1.m17280q(iM17746Q, m17719G(t14, jM17724R), false);
                    i14 += iM16973i;
                    break;
                case Presenter.FLAG_SKIP_ANIMATION_TIME /* 34 */:
                    iM16973i = C3885g1.m17282s(iM17746Q, m17719G(t14, jM17724R), false);
                    i14 += iM16973i;
                    break;
                case PendingPointsDialogFragment.HOTEL_DAYS /* 35 */:
                    iM17272i = C3885g1.m17272i((List) unsafe.getObject(t14, jM17724R));
                    if (iM17272i <= 0) {
                        break;
                    } else {
                        if (this.f21714i) {
                            unsafe.putInt(t14, i16, iM17272i);
                        }
                        iM16957V = CodedOutputStream.m16957V(iM17746Q);
                        iM16959X = CodedOutputStream.m16959X(iM17272i);
                        iM16973i = iM16957V + iM16959X + iM17272i;
                        i14 += iM16973i;
                        break;
                    }
                case 36:
                    iM17272i = C3885g1.m17270g((List) unsafe.getObject(t14, jM17724R));
                    if (iM17272i <= 0) {
                        break;
                    } else {
                        if (this.f21714i) {
                            unsafe.putInt(t14, i16, iM17272i);
                        }
                        iM16957V = CodedOutputStream.m16957V(iM17746Q);
                        iM16959X = CodedOutputStream.m16959X(iM17272i);
                        iM16973i = iM16957V + iM16959X + iM17272i;
                        i14 += iM16973i;
                        break;
                    }
                case PinConfig.BITMAP_LENGTH_DP /* 37 */:
                    iM17272i = C3885g1.m17277n((List) unsafe.getObject(t14, jM17724R));
                    if (iM17272i <= 0) {
                        break;
                    } else {
                        if (this.f21714i) {
                            unsafe.putInt(t14, i16, iM17272i);
                        }
                        iM16957V = CodedOutputStream.m16957V(iM17746Q);
                        iM16959X = CodedOutputStream.m16959X(iM17272i);
                        iM16973i = iM16957V + iM16959X + iM17272i;
                        i14 += iM16973i;
                        break;
                    }
                case 38:
                    iM17272i = C3885g1.m17288y((List) unsafe.getObject(t14, jM17724R));
                    if (iM17272i <= 0) {
                        break;
                    } else {
                        if (this.f21714i) {
                            unsafe.putInt(t14, i16, iM17272i);
                        }
                        iM16957V = CodedOutputStream.m16957V(iM17746Q);
                        iM16959X = CodedOutputStream.m16959X(iM17272i);
                        iM16973i = iM16957V + iM16959X + iM17272i;
                        i14 += iM16973i;
                        break;
                    }
                case 39:
                    iM17272i = C3885g1.m17275l((List) unsafe.getObject(t14, jM17724R));
                    if (iM17272i <= 0) {
                        break;
                    } else {
                        if (this.f21714i) {
                            unsafe.putInt(t14, i16, iM17272i);
                        }
                        iM16957V = CodedOutputStream.m16957V(iM17746Q);
                        iM16959X = CodedOutputStream.m16959X(iM17272i);
                        iM16973i = iM16957V + iM16959X + iM17272i;
                        i14 += iM16973i;
                        break;
                    }
                case 40:
                    iM17272i = C3885g1.m17272i((List) unsafe.getObject(t14, jM17724R));
                    if (iM17272i <= 0) {
                        break;
                    } else {
                        if (this.f21714i) {
                            unsafe.putInt(t14, i16, iM17272i);
                        }
                        iM16957V = CodedOutputStream.m16957V(iM17746Q);
                        iM16959X = CodedOutputStream.m16959X(iM17272i);
                        iM16973i = iM16957V + iM16959X + iM17272i;
                        i14 += iM16973i;
                        break;
                    }
                case RequestError.NO_DEV_KEY /* 41 */:
                    iM17272i = C3885g1.m17270g((List) unsafe.getObject(t14, jM17724R));
                    if (iM17272i <= 0) {
                        break;
                    } else {
                        if (this.f21714i) {
                            unsafe.putInt(t14, i16, iM17272i);
                        }
                        iM16957V = CodedOutputStream.m16957V(iM17746Q);
                        iM16959X = CodedOutputStream.m16959X(iM17272i);
                        iM16973i = iM16957V + iM16959X + iM17272i;
                        i14 += iM16973i;
                        break;
                    }
                case 42:
                    iM17272i = C3885g1.m17261b((List) unsafe.getObject(t14, jM17724R));
                    if (iM17272i <= 0) {
                        break;
                    } else {
                        if (this.f21714i) {
                            unsafe.putInt(t14, i16, iM17272i);
                        }
                        iM16957V = CodedOutputStream.m16957V(iM17746Q);
                        iM16959X = CodedOutputStream.m16959X(iM17272i);
                        iM16973i = iM16957V + iM16959X + iM17272i;
                        i14 += iM16973i;
                        break;
                    }
                case 43:
                    iM17272i = C3885g1.m17286w((List) unsafe.getObject(t14, jM17724R));
                    if (iM17272i <= 0) {
                        break;
                    } else {
                        if (this.f21714i) {
                            unsafe.putInt(t14, i16, iM17272i);
                        }
                        iM16957V = CodedOutputStream.m16957V(iM17746Q);
                        iM16959X = CodedOutputStream.m16959X(iM17272i);
                        iM16973i = iM16957V + iM16959X + iM17272i;
                        i14 += iM16973i;
                        break;
                    }
                case 44:
                    iM17272i = C3885g1.m17267e((List) unsafe.getObject(t14, jM17724R));
                    if (iM17272i <= 0) {
                        break;
                    } else {
                        if (this.f21714i) {
                            unsafe.putInt(t14, i16, iM17272i);
                        }
                        iM16957V = CodedOutputStream.m16957V(iM17746Q);
                        iM16959X = CodedOutputStream.m16959X(iM17272i);
                        iM16973i = iM16957V + iM16959X + iM17272i;
                        i14 += iM16973i;
                        break;
                    }
                case PendingPointsDialogFragment.CRUISE_DAYS /* 45 */:
                    iM17272i = C3885g1.m17270g((List) unsafe.getObject(t14, jM17724R));
                    if (iM17272i <= 0) {
                        break;
                    } else {
                        if (this.f21714i) {
                            unsafe.putInt(t14, i16, iM17272i);
                        }
                        iM16957V = CodedOutputStream.m16957V(iM17746Q);
                        iM16959X = CodedOutputStream.m16959X(iM17272i);
                        iM16973i = iM16957V + iM16959X + iM17272i;
                        i14 += iM16973i;
                        break;
                    }
                case 46:
                    iM17272i = C3885g1.m17272i((List) unsafe.getObject(t14, jM17724R));
                    if (iM17272i <= 0) {
                        break;
                    } else {
                        if (this.f21714i) {
                            unsafe.putInt(t14, i16, iM17272i);
                        }
                        iM16957V = CodedOutputStream.m16957V(iM17746Q);
                        iM16959X = CodedOutputStream.m16959X(iM17272i);
                        iM16973i = iM16957V + iM16959X + iM17272i;
                        i14 += iM16973i;
                        break;
                    }
                case 47:
                    iM17272i = C3885g1.m17281r((List) unsafe.getObject(t14, jM17724R));
                    if (iM17272i <= 0) {
                        break;
                    } else {
                        if (this.f21714i) {
                            unsafe.putInt(t14, i16, iM17272i);
                        }
                        iM16957V = CodedOutputStream.m16957V(iM17746Q);
                        iM16959X = CodedOutputStream.m16959X(iM17272i);
                        iM16973i = iM16957V + iM16959X + iM17272i;
                        i14 += iM16973i;
                        break;
                    }
                case 48:
                    iM17272i = C3885g1.m17283t((List) unsafe.getObject(t14, jM17724R));
                    if (iM17272i <= 0) {
                        break;
                    } else {
                        if (this.f21714i) {
                            unsafe.putInt(t14, i16, iM17272i);
                        }
                        iM16957V = CodedOutputStream.m16957V(iM17746Q);
                        iM16959X = CodedOutputStream.m16959X(iM17272i);
                        iM16973i = iM16957V + iM16959X + iM17272i;
                        i14 += iM16973i;
                        break;
                    }
                case 49:
                    iM16973i = C3885g1.m17273j(iM17746Q, m17719G(t14, jM17724R), m17769s(i15));
                    i14 += iM16973i;
                    break;
                case 50:
                    iM16973i = this.f21722q.mo17502d(iM17746Q, C3909o1.m17590A(t14, jM17724R), m17768r(i15));
                    i14 += iM16973i;
                    break;
                case 51:
                    if (m17740E(t14, iM17746Q, i15)) {
                        iM16973i = CodedOutputStream.m16973i(iM17746Q, MapConstants.DEFAULT_COORDINATE);
                        i14 += iM16973i;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (m17740E(t14, iM17746Q, i15)) {
                        iM16973i = CodedOutputStream.m16981q(iM17746Q, 0.0f);
                        i14 += iM16973i;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (m17740E(t14, iM17746Q, i15)) {
                        iM16973i = CodedOutputStream.m16988x(iM17746Q, m17729W(t14, jM17724R));
                        i14 += iM16973i;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (m17740E(t14, iM17746Q, i15)) {
                        iM16973i = CodedOutputStream.m16960Y(iM17746Q, m17729W(t14, jM17724R));
                        i14 += iM16973i;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (m17740E(t14, iM17746Q, i15)) {
                        iM16973i = CodedOutputStream.m16986v(iM17746Q, m17728V(t14, jM17724R));
                        i14 += iM16973i;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (m17740E(t14, iM17746Q, i15)) {
                        iM16973i = CodedOutputStream.m16979o(iM17746Q, 0L);
                        i14 += iM16973i;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (m17740E(t14, iM17746Q, i15)) {
                        iM16973i = CodedOutputStream.m16977m(iM17746Q, 0);
                        i14 += iM16973i;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (m17740E(t14, iM17746Q, i15)) {
                        iM16973i = CodedOutputStream.m16965d(iM17746Q, true);
                        i14 += iM16973i;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (m17740E(t14, iM17746Q, i15)) {
                        Object objM17590A2 = C3909o1.m17590A(t14, jM17724R);
                        iM16973i = objM17590A2 instanceof AbstractC3886h ? CodedOutputStream.m16969g(iM17746Q, (AbstractC3886h) objM17590A2) : CodedOutputStream.m16955T(iM17746Q, (String) objM17590A2);
                        i14 += iM16973i;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (m17740E(t14, iM17746Q, i15)) {
                        iM16973i = C3885g1.m17278o(iM17746Q, C3909o1.m17590A(t14, jM17724R), m17769s(i15));
                        i14 += iM16973i;
                        break;
                    } else {
                        break;
                    }
                case Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE /* 61 */:
                    if (m17740E(t14, iM17746Q, i15)) {
                        iM16973i = CodedOutputStream.m16969g(iM17746Q, (AbstractC3886h) C3909o1.m17590A(t14, jM17724R));
                        i14 += iM16973i;
                        break;
                    } else {
                        break;
                    }
                case GuestsPickerUtils.MAX_RAIL_SENIORS_AGE /* 62 */:
                    if (m17740E(t14, iM17746Q, i15)) {
                        iM16973i = CodedOutputStream.m16958W(iM17746Q, m17728V(t14, jM17724R));
                        i14 += iM16973i;
                        break;
                    } else {
                        break;
                    }
                case Constants.MERCH_WEB_VIEW_REQUEST_CODE /* 63 */:
                    if (m17740E(t14, iM17746Q, i15)) {
                        iM16973i = CodedOutputStream.m16975k(iM17746Q, m17728V(t14, jM17724R));
                        i14 += iM16973i;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (m17740E(t14, iM17746Q, i15)) {
                        iM16973i = CodedOutputStream.m16947L(iM17746Q, 0);
                        i14 += iM16973i;
                        break;
                    } else {
                        break;
                    }
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (m17740E(t14, iM17746Q, i15)) {
                        iM16973i = CodedOutputStream.m16949N(iM17746Q, 0L);
                        i14 += iM16973i;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (m17740E(t14, iM17746Q, i15)) {
                        iM16973i = CodedOutputStream.m16951P(iM17746Q, m17728V(t14, jM17724R));
                        i14 += iM16973i;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (m17740E(t14, iM17746Q, i15)) {
                        iM16973i = CodedOutputStream.m16953R(iM17746Q, m17729W(t14, jM17724R));
                        i14 += iM16973i;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (m17740E(t14, iM17746Q, i15)) {
                        iM16973i = CodedOutputStream.m16983s(iM17746Q, (InterfaceC3911p0) C3909o1.m17590A(t14, jM17724R), m17769s(i15));
                        i14 += iM16973i;
                        break;
                    } else {
                        break;
                    }
            }
        }
        return i14 + m17772v(this.f21720o, t14);
    }

    /* renamed from: v */
    public final <UT, UB> int m17772v(AbstractC3897k1<UT, UB> abstractC3897k1, T t14) {
        return abstractC3897k1.mo17514h(abstractC3897k1.mo17513g(t14));
    }

    /* renamed from: y */
    public final boolean m17773y(T t14, int i14) {
        boolean zEquals;
        if (!this.f21713h) {
            int iM17748Y = m17748Y(i14);
            return (C3909o1.m17630x(t14, (long) (iM17748Y & 1048575)) & (1 << (iM17748Y >>> 20))) != 0;
        }
        int iM17756i0 = m17756i0(i14);
        long jM17724R = m17724R(iM17756i0);
        switch (m17731h0(iM17756i0)) {
            case 0:
                return C3909o1.m17628v(t14, jM17724R) != MapConstants.DEFAULT_COORDINATE;
            case 1:
                return C3909o1.m17629w(t14, jM17724R) != 0.0f;
            case 2:
                return C3909o1.m17631y(t14, jM17724R) != 0;
            case 3:
                return C3909o1.m17631y(t14, jM17724R) != 0;
            case 4:
                return C3909o1.m17630x(t14, jM17724R) != 0;
            case 5:
                return C3909o1.m17631y(t14, jM17724R) != 0;
            case 6:
                return C3909o1.m17630x(t14, jM17724R) != 0;
            case 7:
                return C3909o1.m17622p(t14, jM17724R);
            case 8:
                Object objM17590A = C3909o1.m17590A(t14, jM17724R);
                if (objM17590A instanceof String) {
                    zEquals = ((String) objM17590A).isEmpty();
                    break;
                } else {
                    if (!(objM17590A instanceof AbstractC3886h)) {
                        throw new IllegalArgumentException();
                    }
                    zEquals = AbstractC3886h.f21531e.equals(objM17590A);
                    break;
                }
            case 9:
                return C3909o1.m17590A(t14, jM17724R) != null;
            case 10:
                zEquals = AbstractC3886h.f21531e.equals(C3909o1.m17590A(t14, jM17724R));
                break;
            case 11:
                return C3909o1.m17630x(t14, jM17724R) != 0;
            case 12:
                return C3909o1.m17630x(t14, jM17724R) != 0;
            case 13:
                return C3909o1.m17630x(t14, jM17724R) != 0;
            case 14:
                return C3909o1.m17631y(t14, jM17724R) != 0;
            case 15:
                return C3909o1.m17630x(t14, jM17724R) != 0;
            case 16:
                return C3909o1.m17631y(t14, jM17724R) != 0;
            case 17:
                return C3909o1.m17590A(t14, jM17724R) != null;
            default:
                throw new IllegalArgumentException();
        }
        return !zEquals;
    }

    /* renamed from: z */
    public final boolean m17774z(T t14, int i14, int i15, int i16) {
        return this.f21713h ? m17773y(t14, i14) : (i15 & i16) != 0;
    }
}
