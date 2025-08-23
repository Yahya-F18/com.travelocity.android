package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.C3921t;
import androidx.datastore.preferences.protobuf.C3933z;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: SchemaUtil.java */
/* renamed from: androidx.datastore.preferences.protobuf.g1 */
/* loaded from: classes.dex */
public final class C3885g1 {

    /* renamed from: a */
    public static final Class<?> f21527a = m17234B();

    /* renamed from: b */
    public static final AbstractC3897k1<?, ?> f21528b = m17235C(false);

    /* renamed from: c */
    public static final AbstractC3897k1<?, ?> f21529c = m17235C(true);

    /* renamed from: d */
    public static final AbstractC3897k1<?, ?> f21530d = new C3903m1();

    /* renamed from: A */
    public static <UT, UB> UB m17233A(int i14, List<Integer> list, C3933z.e eVar, UB ub4, AbstractC3897k1<UT, UB> abstractC3897k1) {
        if (eVar == null) {
            return ub4;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                if (!eVar.isInRange(iIntValue)) {
                    ub4 = (UB) m17244L(i14, iIntValue, ub4, abstractC3897k1);
                    it.remove();
                }
            }
            return ub4;
        }
        int size = list.size();
        int i15 = 0;
        for (int i16 = 0; i16 < size; i16++) {
            Integer num = list.get(i16);
            int iIntValue2 = num.intValue();
            if (eVar.isInRange(iIntValue2)) {
                if (i16 != i15) {
                    list.set(i15, num);
                }
                i15++;
            } else {
                ub4 = (UB) m17244L(i14, iIntValue2, ub4, abstractC3897k1);
            }
        }
        if (i15 != size) {
            list.subList(i15, size).clear();
        }
        return ub4;
    }

    /* renamed from: B */
    public static Class<?> m17234B() {
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: C */
    public static AbstractC3897k1<?, ?> m17235C(boolean z14) {
        try {
            Class<?> clsM17236D = m17236D();
            if (clsM17236D == null) {
                return null;
            }
            return (AbstractC3897k1) clsM17236D.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z14));
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: D */
    public static Class<?> m17236D() {
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: E */
    public static <T, FT extends C3921t.b<FT>> void m17237E(AbstractC3910p<FT> abstractC3910p, T t14, T t15) {
        C3921t<T> c3921tMo17653c = abstractC3910p.mo17653c(t15);
        if (c3921tMo17653c.m17793n()) {
            return;
        }
        abstractC3910p.mo17654d(t14).m17798u(c3921tMo17653c);
    }

    /* renamed from: F */
    public static <T> void m17238F(InterfaceC3896k0 interfaceC3896k0, T t14, T t15, long j14) {
        C3909o1.m17604O(t14, j14, interfaceC3896k0.mo17499a(C3909o1.m17590A(t14, j14), C3909o1.m17590A(t15, j14)));
    }

    /* renamed from: G */
    public static <T, UT, UB> void m17239G(AbstractC3897k1<UT, UB> abstractC3897k1, T t14, T t15) {
        abstractC3897k1.mo17522p(t14, abstractC3897k1.mo17517k(abstractC3897k1.mo17513g(t14), abstractC3897k1.mo17513g(t15)));
    }

    /* renamed from: H */
    public static AbstractC3897k1<?, ?> m17240H() {
        return f21528b;
    }

    /* renamed from: I */
    public static AbstractC3897k1<?, ?> m17241I() {
        return f21529c;
    }

    /* renamed from: J */
    public static void m17242J(Class<?> cls) {
        Class<?> cls2;
        if (!AbstractC3929x.class.isAssignableFrom(cls) && (cls2 = f21527a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    /* renamed from: K */
    public static boolean m17243K(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* renamed from: L */
    public static <UT, UB> UB m17244L(int i14, int i15, UB ub4, AbstractC3897k1<UT, UB> abstractC3897k1) {
        if (ub4 == null) {
            ub4 = abstractC3897k1.mo17520n();
        }
        abstractC3897k1.mo17511e(ub4, i14, i15);
        return ub4;
    }

    /* renamed from: M */
    public static AbstractC3897k1<?, ?> m17245M() {
        return f21530d;
    }

    /* renamed from: N */
    public static void m17246N(int i14, List<Boolean> list, InterfaceC3918r1 interfaceC3918r1, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC3918r1.mo17456E(i14, list, z14);
    }

    /* renamed from: O */
    public static void m17247O(int i14, List<AbstractC3886h> list, InterfaceC3918r1 interfaceC3918r1) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC3918r1.mo17493u(i14, list);
    }

    /* renamed from: P */
    public static void m17248P(int i14, List<Double> list, InterfaceC3918r1 interfaceC3918r1, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC3918r1.mo17492t(i14, list, z14);
    }

    /* renamed from: Q */
    public static void m17249Q(int i14, List<Integer> list, InterfaceC3918r1 interfaceC3918r1, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC3918r1.mo17497y(i14, list, z14);
    }

    /* renamed from: R */
    public static void m17250R(int i14, List<Integer> list, InterfaceC3918r1 interfaceC3918r1, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC3918r1.mo17480h(i14, list, z14);
    }

    /* renamed from: S */
    public static void m17251S(int i14, List<Long> list, InterfaceC3918r1 interfaceC3918r1, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC3918r1.mo17489q(i14, list, z14);
    }

    /* renamed from: T */
    public static void m17252T(int i14, List<Float> list, InterfaceC3918r1 interfaceC3918r1, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC3918r1.mo17473a(i14, list, z14);
    }

    /* renamed from: U */
    public static void m17253U(int i14, List<?> list, InterfaceC3918r1 interfaceC3918r1, InterfaceC3879e1 interfaceC3879e1) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC3918r1.mo17464M(i14, list, interfaceC3879e1);
    }

    /* renamed from: V */
    public static void m17254V(int i14, List<Integer> list, InterfaceC3918r1 interfaceC3918r1, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC3918r1.mo17478f(i14, list, z14);
    }

    /* renamed from: W */
    public static void m17255W(int i14, List<Long> list, InterfaceC3918r1 interfaceC3918r1, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC3918r1.mo17459H(i14, list, z14);
    }

    /* renamed from: X */
    public static void m17256X(int i14, List<?> list, InterfaceC3918r1 interfaceC3918r1, InterfaceC3879e1 interfaceC3879e1) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC3918r1.mo17466O(i14, list, interfaceC3879e1);
    }

    /* renamed from: Y */
    public static void m17257Y(int i14, List<Integer> list, InterfaceC3918r1 interfaceC3918r1, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC3918r1.mo17455D(i14, list, z14);
    }

    /* renamed from: Z */
    public static void m17258Z(int i14, List<Long> list, InterfaceC3918r1 interfaceC3918r1, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC3918r1.mo17452A(i14, list, z14);
    }

    /* renamed from: a */
    public static int m17259a(int i14, List<?> list, boolean z14) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z14 ? CodedOutputStream.m16957V(i14) + CodedOutputStream.m16938C(size) : size * CodedOutputStream.m16965d(i14, true);
    }

    /* renamed from: a0 */
    public static void m17260a0(int i14, List<Integer> list, InterfaceC3918r1 interfaceC3918r1, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC3918r1.mo17491s(i14, list, z14);
    }

    /* renamed from: b */
    public static int m17261b(List<?> list) {
        return list.size();
    }

    /* renamed from: b0 */
    public static void m17262b0(int i14, List<Long> list, InterfaceC3918r1 interfaceC3918r1, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC3918r1.mo17496x(i14, list, z14);
    }

    /* renamed from: c */
    public static int m17263c(int i14, List<AbstractC3886h> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM16957V = size * CodedOutputStream.m16957V(i14);
        for (int i15 = 0; i15 < list.size(); i15++) {
            iM16957V += CodedOutputStream.m16971h(list.get(i15));
        }
        return iM16957V;
    }

    /* renamed from: c0 */
    public static void m17264c0(int i14, List<String> list, InterfaceC3918r1 interfaceC3918r1) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC3918r1.mo17494v(i14, list);
    }

    /* renamed from: d */
    public static int m17265d(int i14, List<Integer> list, boolean z14) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM17267e = m17267e(list);
        return z14 ? CodedOutputStream.m16957V(i14) + CodedOutputStream.m16938C(iM17267e) : iM17267e + (size * CodedOutputStream.m16957V(i14));
    }

    /* renamed from: d0 */
    public static void m17266d0(int i14, List<Integer> list, InterfaceC3918r1 interfaceC3918r1, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC3918r1.mo17481i(i14, list, z14);
    }

    /* renamed from: e */
    public static int m17267e(List<Integer> list) {
        int size = list.size();
        int i14 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C3931y)) {
            int iM16976l = 0;
            while (i14 < size) {
                iM16976l += CodedOutputStream.m16976l(list.get(i14).intValue());
                i14++;
            }
            return iM16976l;
        }
        C3931y c3931y = (C3931y) list;
        int iM16976l2 = 0;
        while (i14 < size) {
            iM16976l2 += CodedOutputStream.m16976l(c3931y.getInt(i14));
            i14++;
        }
        return iM16976l2;
    }

    /* renamed from: e0 */
    public static void m17268e0(int i14, List<Long> list, InterfaceC3918r1 interfaceC3918r1, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC3918r1.mo17484l(i14, list, z14);
    }

    /* renamed from: f */
    public static int m17269f(int i14, List<?> list, boolean z14) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z14 ? CodedOutputStream.m16957V(i14) + CodedOutputStream.m16938C(size * 4) : size * CodedOutputStream.m16977m(i14, 0);
    }

    /* renamed from: g */
    public static int m17270g(List<?> list) {
        return list.size() * 4;
    }

    /* renamed from: h */
    public static int m17271h(int i14, List<?> list, boolean z14) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z14 ? CodedOutputStream.m16957V(i14) + CodedOutputStream.m16938C(size * 8) : size * CodedOutputStream.m16979o(i14, 0L);
    }

    /* renamed from: i */
    public static int m17272i(List<?> list) {
        return list.size() * 8;
    }

    /* renamed from: j */
    public static int m17273j(int i14, List<InterfaceC3911p0> list, InterfaceC3879e1 interfaceC3879e1) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM16983s = 0;
        for (int i15 = 0; i15 < size; i15++) {
            iM16983s += CodedOutputStream.m16983s(i14, list.get(i15), interfaceC3879e1);
        }
        return iM16983s;
    }

    /* renamed from: k */
    public static int m17274k(int i14, List<Integer> list, boolean z14) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM17275l = m17275l(list);
        return z14 ? CodedOutputStream.m16957V(i14) + CodedOutputStream.m16938C(iM17275l) : iM17275l + (size * CodedOutputStream.m16957V(i14));
    }

    /* renamed from: l */
    public static int m17275l(List<Integer> list) {
        int size = list.size();
        int i14 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C3931y)) {
            int iM16987w = 0;
            while (i14 < size) {
                iM16987w += CodedOutputStream.m16987w(list.get(i14).intValue());
                i14++;
            }
            return iM16987w;
        }
        C3931y c3931y = (C3931y) list;
        int iM16987w2 = 0;
        while (i14 < size) {
            iM16987w2 += CodedOutputStream.m16987w(c3931y.getInt(i14));
            i14++;
        }
        return iM16987w2;
    }

    /* renamed from: m */
    public static int m17276m(int i14, List<Long> list, boolean z14) {
        if (list.size() == 0) {
            return 0;
        }
        int iM17277n = m17277n(list);
        return z14 ? CodedOutputStream.m16957V(i14) + CodedOutputStream.m16938C(iM17277n) : iM17277n + (list.size() * CodedOutputStream.m16957V(i14));
    }

    /* renamed from: n */
    public static int m17277n(List<Long> list) {
        int size = list.size();
        int i14 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C3884g0)) {
            int iM16989y = 0;
            while (i14 < size) {
                iM16989y += CodedOutputStream.m16989y(list.get(i14).longValue());
                i14++;
            }
            return iM16989y;
        }
        C3884g0 c3884g0 = (C3884g0) list;
        int iM16989y2 = 0;
        while (i14 < size) {
            iM16989y2 += CodedOutputStream.m16989y(c3884g0.m17228o(i14));
            i14++;
        }
        return iM16989y2;
    }

    /* renamed from: o */
    public static int m17278o(int i14, Object obj, InterfaceC3879e1 interfaceC3879e1) {
        return obj instanceof C3872c0 ? CodedOutputStream.m16936A(i14, (C3872c0) obj) : CodedOutputStream.m16941F(i14, (InterfaceC3911p0) obj, interfaceC3879e1);
    }

    /* renamed from: p */
    public static int m17279p(int i14, List<?> list, InterfaceC3879e1 interfaceC3879e1) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM16957V = CodedOutputStream.m16957V(i14) * size;
        for (int i15 = 0; i15 < size; i15++) {
            Object obj = list.get(i15);
            iM16957V += obj instanceof C3872c0 ? CodedOutputStream.m16937B((C3872c0) obj) : CodedOutputStream.m16943H((InterfaceC3911p0) obj, interfaceC3879e1);
        }
        return iM16957V;
    }

    /* renamed from: q */
    public static int m17280q(int i14, List<Integer> list, boolean z14) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM17281r = m17281r(list);
        return z14 ? CodedOutputStream.m16957V(i14) + CodedOutputStream.m16938C(iM17281r) : iM17281r + (size * CodedOutputStream.m16957V(i14));
    }

    /* renamed from: r */
    public static int m17281r(List<Integer> list) {
        int size = list.size();
        int i14 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C3931y)) {
            int iM16952Q = 0;
            while (i14 < size) {
                iM16952Q += CodedOutputStream.m16952Q(list.get(i14).intValue());
                i14++;
            }
            return iM16952Q;
        }
        C3931y c3931y = (C3931y) list;
        int iM16952Q2 = 0;
        while (i14 < size) {
            iM16952Q2 += CodedOutputStream.m16952Q(c3931y.getInt(i14));
            i14++;
        }
        return iM16952Q2;
    }

    /* renamed from: s */
    public static int m17282s(int i14, List<Long> list, boolean z14) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM17283t = m17283t(list);
        return z14 ? CodedOutputStream.m16957V(i14) + CodedOutputStream.m16938C(iM17283t) : iM17283t + (size * CodedOutputStream.m16957V(i14));
    }

    /* renamed from: t */
    public static int m17283t(List<Long> list) {
        int size = list.size();
        int i14 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C3884g0)) {
            int iM16954S = 0;
            while (i14 < size) {
                iM16954S += CodedOutputStream.m16954S(list.get(i14).longValue());
                i14++;
            }
            return iM16954S;
        }
        C3884g0 c3884g0 = (C3884g0) list;
        int iM16954S2 = 0;
        while (i14 < size) {
            iM16954S2 += CodedOutputStream.m16954S(c3884g0.m17228o(i14));
            i14++;
        }
        return iM16954S2;
    }

    /* renamed from: u */
    public static int m17284u(int i14, List<?> list) {
        int size = list.size();
        int i15 = 0;
        if (size == 0) {
            return 0;
        }
        int iM16957V = CodedOutputStream.m16957V(i14) * size;
        if (!(list instanceof InterfaceC3878e0)) {
            while (i15 < size) {
                Object obj = list.get(i15);
                iM16957V += obj instanceof AbstractC3886h ? CodedOutputStream.m16971h((AbstractC3886h) obj) : CodedOutputStream.m16956U((String) obj);
                i15++;
            }
            return iM16957V;
        }
        InterfaceC3878e0 interfaceC3878e0 = (InterfaceC3878e0) list;
        while (i15 < size) {
            Object objMo17119h = interfaceC3878e0.mo17119h(i15);
            iM16957V += objMo17119h instanceof AbstractC3886h ? CodedOutputStream.m16971h((AbstractC3886h) objMo17119h) : CodedOutputStream.m16956U((String) objMo17119h);
            i15++;
        }
        return iM16957V;
    }

    /* renamed from: v */
    public static int m17285v(int i14, List<Integer> list, boolean z14) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM17286w = m17286w(list);
        return z14 ? CodedOutputStream.m16957V(i14) + CodedOutputStream.m16938C(iM17286w) : iM17286w + (size * CodedOutputStream.m16957V(i14));
    }

    /* renamed from: w */
    public static int m17286w(List<Integer> list) {
        int size = list.size();
        int i14 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C3931y)) {
            int iM16959X = 0;
            while (i14 < size) {
                iM16959X += CodedOutputStream.m16959X(list.get(i14).intValue());
                i14++;
            }
            return iM16959X;
        }
        C3931y c3931y = (C3931y) list;
        int iM16959X2 = 0;
        while (i14 < size) {
            iM16959X2 += CodedOutputStream.m16959X(c3931y.getInt(i14));
            i14++;
        }
        return iM16959X2;
    }

    /* renamed from: x */
    public static int m17287x(int i14, List<Long> list, boolean z14) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM17288y = m17288y(list);
        return z14 ? CodedOutputStream.m16957V(i14) + CodedOutputStream.m16938C(iM17288y) : iM17288y + (size * CodedOutputStream.m16957V(i14));
    }

    /* renamed from: y */
    public static int m17288y(List<Long> list) {
        int size = list.size();
        int i14 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C3884g0)) {
            int iM16961Z = 0;
            while (i14 < size) {
                iM16961Z += CodedOutputStream.m16961Z(list.get(i14).longValue());
                i14++;
            }
            return iM16961Z;
        }
        C3884g0 c3884g0 = (C3884g0) list;
        int iM16961Z2 = 0;
        while (i14 < size) {
            iM16961Z2 += CodedOutputStream.m16961Z(c3884g0.m17228o(i14));
            i14++;
        }
        return iM16961Z2;
    }

    /* renamed from: z */
    public static <UT, UB> UB m17289z(int i14, List<Integer> list, C3933z.d<?> dVar, UB ub4, AbstractC3897k1<UT, UB> abstractC3897k1) {
        if (dVar == null) {
            return ub4;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                if (dVar.findValueByNumber(iIntValue) == null) {
                    ub4 = (UB) m17244L(i14, iIntValue, ub4, abstractC3897k1);
                    it.remove();
                }
            }
            return ub4;
        }
        int size = list.size();
        int i15 = 0;
        for (int i16 = 0; i16 < size; i16++) {
            Integer num = list.get(i16);
            int iIntValue2 = num.intValue();
            if (dVar.findValueByNumber(iIntValue2) != null) {
                if (i16 != i15) {
                    list.set(i15, num);
                }
                i15++;
            } else {
                ub4 = (UB) m17244L(i14, iIntValue2, ub4, abstractC3897k1);
            }
        }
        if (i15 != size) {
            list.subList(i15, size).clear();
        }
        return ub4;
    }
}
