package com.google.protobuf;

import com.google.protobuf.C19515t;
import com.google.protobuf.C19531z;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: SchemaUtil.java */
/* renamed from: com.google.protobuf.l1 */
/* loaded from: classes11.dex */
public final class C19493l1 {

    /* renamed from: a */
    public static final Class<?> f64509a = m54575B();

    /* renamed from: b */
    public static final AbstractC19505p1<?, ?> f64510b = m54576C();

    /* renamed from: c */
    public static final AbstractC19505p1<?, ?> f64511c = new C19511r1();

    /* renamed from: A */
    public static <UT, UB> UB m54574A(Object obj, int i14, List<Integer> list, C19531z.e eVar, UB ub4, AbstractC19505p1<UT, UB> abstractC19505p1) {
        if (eVar == null) {
            return ub4;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                if (!eVar.isInRange(iIntValue)) {
                    ub4 = (UB) m54583J(obj, i14, iIntValue, ub4, abstractC19505p1);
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
                ub4 = (UB) m54583J(obj, i14, iIntValue2, ub4, abstractC19505p1);
            }
        }
        if (i15 != size) {
            list.subList(i15, size).clear();
        }
        return ub4;
    }

    /* renamed from: B */
    public static Class<?> m54575B() {
        try {
            return Class.forName("com.google.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: C */
    public static AbstractC19505p1<?, ?> m54576C() {
        try {
            Class<?> clsM54577D = m54577D();
            if (clsM54577D == null) {
                return null;
            }
            return (AbstractC19505p1) clsM54577D.getConstructor(null).newInstance(null);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: D */
    public static Class<?> m54577D() {
        try {
            return Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: E */
    public static <T, FT extends C19515t.b<FT>> void m54578E(AbstractC19503p<FT> abstractC19503p, T t14, T t15) {
        C19515t<T> c19515tMo54694c = abstractC19503p.mo54694c(t15);
        if (c19515tMo54694c.m54792n()) {
            return;
        }
        abstractC19503p.mo54695d(t14).m54797v(c19515tMo54694c);
    }

    /* renamed from: F */
    public static <T> void m54579F(InterfaceC19498n0 interfaceC19498n0, T t14, T t15, long j14) {
        C19517t1.m54827V(t14, j14, interfaceC19498n0.mo54674a(C19517t1.m54812G(t14, j14), C19517t1.m54812G(t15, j14)));
    }

    /* renamed from: G */
    public static <T, UT, UB> void m54580G(AbstractC19505p1<UT, UB> abstractC19505p1, T t14, T t15) {
        abstractC19505p1.mo54720p(t14, abstractC19505p1.mo54715k(abstractC19505p1.mo54711g(t14), abstractC19505p1.mo54711g(t15)));
    }

    /* renamed from: H */
    public static void m54581H(Class<?> cls) {
        Class<?> cls2;
        if (!AbstractC19527x.class.isAssignableFrom(cls) && (cls2 = f64509a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessageV3 or GeneratedMessageLite");
        }
    }

    /* renamed from: I */
    public static boolean m54582I(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* renamed from: J */
    public static <UT, UB> UB m54583J(Object obj, int i14, int i15, UB ub4, AbstractC19505p1<UT, UB> abstractC19505p1) {
        if (ub4 == null) {
            ub4 = abstractC19505p1.mo54710f(obj);
        }
        abstractC19505p1.mo54709e(ub4, i14, i15);
        return ub4;
    }

    /* renamed from: K */
    public static AbstractC19505p1<?, ?> m54584K() {
        return f64510b;
    }

    /* renamed from: L */
    public static AbstractC19505p1<?, ?> m54585L() {
        return f64511c;
    }

    /* renamed from: M */
    public static void m54586M(int i14, List<Boolean> list, InterfaceC19526w1 interfaceC19526w1, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC19526w1.mo54507E(i14, list, z14);
    }

    /* renamed from: N */
    public static void m54587N(int i14, List<AbstractC19479h> list, InterfaceC19526w1 interfaceC19526w1) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC19526w1.mo54544u(i14, list);
    }

    /* renamed from: O */
    public static void m54588O(int i14, List<Double> list, InterfaceC19526w1 interfaceC19526w1, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC19526w1.mo54543t(i14, list, z14);
    }

    /* renamed from: P */
    public static void m54589P(int i14, List<Integer> list, InterfaceC19526w1 interfaceC19526w1, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC19526w1.mo54548y(i14, list, z14);
    }

    /* renamed from: Q */
    public static void m54590Q(int i14, List<Integer> list, InterfaceC19526w1 interfaceC19526w1, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC19526w1.mo54531h(i14, list, z14);
    }

    /* renamed from: R */
    public static void m54591R(int i14, List<Long> list, InterfaceC19526w1 interfaceC19526w1, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC19526w1.mo54540q(i14, list, z14);
    }

    /* renamed from: S */
    public static void m54592S(int i14, List<Float> list, InterfaceC19526w1 interfaceC19526w1, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC19526w1.mo54524a(i14, list, z14);
    }

    /* renamed from: T */
    public static void m54593T(int i14, List<?> list, InterfaceC19526w1 interfaceC19526w1, InterfaceC19487j1 interfaceC19487j1) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC19526w1.mo54516N(i14, list, interfaceC19487j1);
    }

    /* renamed from: U */
    public static void m54594U(int i14, List<Integer> list, InterfaceC19526w1 interfaceC19526w1, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC19526w1.mo54529f(i14, list, z14);
    }

    /* renamed from: V */
    public static void m54595V(int i14, List<Long> list, InterfaceC19526w1 interfaceC19526w1, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC19526w1.mo54510H(i14, list, z14);
    }

    /* renamed from: W */
    public static void m54596W(int i14, List<?> list, InterfaceC19526w1 interfaceC19526w1, InterfaceC19487j1 interfaceC19487j1) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC19526w1.mo54514L(i14, list, interfaceC19487j1);
    }

    /* renamed from: X */
    public static void m54597X(int i14, List<Integer> list, InterfaceC19526w1 interfaceC19526w1, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC19526w1.mo54506D(i14, list, z14);
    }

    /* renamed from: Y */
    public static void m54598Y(int i14, List<Long> list, InterfaceC19526w1 interfaceC19526w1, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC19526w1.mo54503A(i14, list, z14);
    }

    /* renamed from: Z */
    public static void m54599Z(int i14, List<Integer> list, InterfaceC19526w1 interfaceC19526w1, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC19526w1.mo54542s(i14, list, z14);
    }

    /* renamed from: a */
    public static int m54600a(int i14, List<?> list, boolean z14) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z14 ? CodedOutputStream.m54034V(i14) + CodedOutputStream.m54016D(size) : size * CodedOutputStream.m54042e(i14, true);
    }

    /* renamed from: a0 */
    public static void m54601a0(int i14, List<Long> list, InterfaceC19526w1 interfaceC19526w1, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC19526w1.mo54547x(i14, list, z14);
    }

    /* renamed from: b */
    public static int m54602b(List<?> list) {
        return list.size();
    }

    /* renamed from: b0 */
    public static void m54603b0(int i14, List<String> list, InterfaceC19526w1 interfaceC19526w1) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC19526w1.mo54545v(i14, list);
    }

    /* renamed from: c */
    public static int m54604c(int i14, List<AbstractC19479h> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM54034V = size * CodedOutputStream.m54034V(i14);
        for (int i15 = 0; i15 < list.size(); i15++) {
            iM54034V += CodedOutputStream.m54049i(list.get(i15));
        }
        return iM54034V;
    }

    /* renamed from: c0 */
    public static void m54605c0(int i14, List<Integer> list, InterfaceC19526w1 interfaceC19526w1, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC19526w1.mo54532i(i14, list, z14);
    }

    /* renamed from: d */
    public static int m54606d(int i14, List<Integer> list, boolean z14) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM54608e = m54608e(list);
        return z14 ? CodedOutputStream.m54034V(i14) + CodedOutputStream.m54016D(iM54608e) : iM54608e + (size * CodedOutputStream.m54034V(i14));
    }

    /* renamed from: d0 */
    public static void m54607d0(int i14, List<Long> list, InterfaceC19526w1 interfaceC19526w1, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC19526w1.mo54535l(i14, list, z14);
    }

    /* renamed from: e */
    public static int m54608e(List<Integer> list) {
        int size = list.size();
        int i14 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C19529y)) {
            int iM54053m = 0;
            while (i14 < size) {
                iM54053m += CodedOutputStream.m54053m(list.get(i14).intValue());
                i14++;
            }
            return iM54053m;
        }
        C19529y c19529y = (C19529y) list;
        int iM54053m2 = 0;
        while (i14 < size) {
            iM54053m2 += CodedOutputStream.m54053m(c19529y.getInt(i14));
            i14++;
        }
        return iM54053m2;
    }

    /* renamed from: f */
    public static int m54609f(int i14, List<?> list, boolean z14) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z14 ? CodedOutputStream.m54034V(i14) + CodedOutputStream.m54016D(size * 4) : size * CodedOutputStream.m54054n(i14, 0);
    }

    /* renamed from: g */
    public static int m54610g(List<?> list) {
        return list.size() * 4;
    }

    /* renamed from: h */
    public static int m54611h(int i14, List<?> list, boolean z14) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z14 ? CodedOutputStream.m54034V(i14) + CodedOutputStream.m54016D(size * 8) : size * CodedOutputStream.m54056p(i14, 0L);
    }

    /* renamed from: i */
    public static int m54612i(List<?> list) {
        return list.size() * 8;
    }

    /* renamed from: j */
    public static int m54613j(int i14, List<InterfaceC19513s0> list, InterfaceC19487j1 interfaceC19487j1) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM54060t = 0;
        for (int i15 = 0; i15 < size; i15++) {
            iM54060t += CodedOutputStream.m54060t(i14, list.get(i15), interfaceC19487j1);
        }
        return iM54060t;
    }

    /* renamed from: k */
    public static int m54614k(int i14, List<Integer> list, boolean z14) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM54615l = m54615l(list);
        return z14 ? CodedOutputStream.m54034V(i14) + CodedOutputStream.m54016D(iM54615l) : iM54615l + (size * CodedOutputStream.m54034V(i14));
    }

    /* renamed from: l */
    public static int m54615l(List<Integer> list) {
        int size = list.size();
        int i14 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C19529y)) {
            int iM54064x = 0;
            while (i14 < size) {
                iM54064x += CodedOutputStream.m54064x(list.get(i14).intValue());
                i14++;
            }
            return iM54064x;
        }
        C19529y c19529y = (C19529y) list;
        int iM54064x2 = 0;
        while (i14 < size) {
            iM54064x2 += CodedOutputStream.m54064x(c19529y.getInt(i14));
            i14++;
        }
        return iM54064x2;
    }

    /* renamed from: m */
    public static int m54616m(int i14, List<Long> list, boolean z14) {
        if (list.size() == 0) {
            return 0;
        }
        int iM54617n = m54617n(list);
        return z14 ? CodedOutputStream.m54034V(i14) + CodedOutputStream.m54016D(iM54617n) : iM54617n + (list.size() * CodedOutputStream.m54034V(i14));
    }

    /* renamed from: n */
    public static int m54617n(List<Long> list) {
        int size = list.size();
        int i14 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C19486j0)) {
            int iM54066z = 0;
            while (i14 < size) {
                iM54066z += CodedOutputStream.m54066z(list.get(i14).longValue());
                i14++;
            }
            return iM54066z;
        }
        C19486j0 c19486j0 = (C19486j0) list;
        int iM54066z2 = 0;
        while (i14 < size) {
            iM54066z2 += CodedOutputStream.m54066z(c19486j0.m54488p(i14));
            i14++;
        }
        return iM54066z2;
    }

    /* renamed from: o */
    public static int m54618o(int i14, Object obj, InterfaceC19487j1 interfaceC19487j1) {
        return obj instanceof C19474f0 ? CodedOutputStream.m54014B(i14, (C19474f0) obj) : CodedOutputStream.m54019G(i14, (InterfaceC19513s0) obj, interfaceC19487j1);
    }

    /* renamed from: p */
    public static int m54619p(int i14, List<?> list, InterfaceC19487j1 interfaceC19487j1) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM54034V = CodedOutputStream.m54034V(i14) * size;
        for (int i15 = 0; i15 < size; i15++) {
            Object obj = list.get(i15);
            iM54034V += obj instanceof C19474f0 ? CodedOutputStream.m54015C((C19474f0) obj) : CodedOutputStream.m54021I((InterfaceC19513s0) obj, interfaceC19487j1);
        }
        return iM54034V;
    }

    /* renamed from: q */
    public static int m54620q(int i14, List<Integer> list, boolean z14) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM54621r = m54621r(list);
        return z14 ? CodedOutputStream.m54034V(i14) + CodedOutputStream.m54016D(iM54621r) : iM54621r + (size * CodedOutputStream.m54034V(i14));
    }

    /* renamed from: r */
    public static int m54621r(List<Integer> list) {
        int size = list.size();
        int i14 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C19529y)) {
            int iM54029Q = 0;
            while (i14 < size) {
                iM54029Q += CodedOutputStream.m54029Q(list.get(i14).intValue());
                i14++;
            }
            return iM54029Q;
        }
        C19529y c19529y = (C19529y) list;
        int iM54029Q2 = 0;
        while (i14 < size) {
            iM54029Q2 += CodedOutputStream.m54029Q(c19529y.getInt(i14));
            i14++;
        }
        return iM54029Q2;
    }

    /* renamed from: s */
    public static int m54622s(int i14, List<Long> list, boolean z14) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM54623t = m54623t(list);
        return z14 ? CodedOutputStream.m54034V(i14) + CodedOutputStream.m54016D(iM54623t) : iM54623t + (size * CodedOutputStream.m54034V(i14));
    }

    /* renamed from: t */
    public static int m54623t(List<Long> list) {
        int size = list.size();
        int i14 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C19486j0)) {
            int iM54031S = 0;
            while (i14 < size) {
                iM54031S += CodedOutputStream.m54031S(list.get(i14).longValue());
                i14++;
            }
            return iM54031S;
        }
        C19486j0 c19486j0 = (C19486j0) list;
        int iM54031S2 = 0;
        while (i14 < size) {
            iM54031S2 += CodedOutputStream.m54031S(c19486j0.m54488p(i14));
            i14++;
        }
        return iM54031S2;
    }

    /* renamed from: u */
    public static int m54624u(int i14, List<?> list) {
        int size = list.size();
        int i15 = 0;
        if (size == 0) {
            return 0;
        }
        int iM54034V = CodedOutputStream.m54034V(i14) * size;
        if (!(list instanceof InterfaceC19480h0)) {
            while (i15 < size) {
                Object obj = list.get(i15);
                iM54034V += obj instanceof AbstractC19479h ? CodedOutputStream.m54049i((AbstractC19479h) obj) : CodedOutputStream.m54033U((String) obj);
                i15++;
            }
            return iM54034V;
        }
        InterfaceC19480h0 interfaceC19480h0 = (InterfaceC19480h0) list;
        while (i15 < size) {
            Object objMo54259h = interfaceC19480h0.mo54259h(i15);
            iM54034V += objMo54259h instanceof AbstractC19479h ? CodedOutputStream.m54049i((AbstractC19479h) objMo54259h) : CodedOutputStream.m54033U((String) objMo54259h);
            i15++;
        }
        return iM54034V;
    }

    /* renamed from: v */
    public static int m54625v(int i14, List<Integer> list, boolean z14) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM54626w = m54626w(list);
        return z14 ? CodedOutputStream.m54034V(i14) + CodedOutputStream.m54016D(iM54626w) : iM54626w + (size * CodedOutputStream.m54034V(i14));
    }

    /* renamed from: w */
    public static int m54626w(List<Integer> list) {
        int size = list.size();
        int i14 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C19529y)) {
            int iM54036X = 0;
            while (i14 < size) {
                iM54036X += CodedOutputStream.m54036X(list.get(i14).intValue());
                i14++;
            }
            return iM54036X;
        }
        C19529y c19529y = (C19529y) list;
        int iM54036X2 = 0;
        while (i14 < size) {
            iM54036X2 += CodedOutputStream.m54036X(c19529y.getInt(i14));
            i14++;
        }
        return iM54036X2;
    }

    /* renamed from: x */
    public static int m54627x(int i14, List<Long> list, boolean z14) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM54628y = m54628y(list);
        return z14 ? CodedOutputStream.m54034V(i14) + CodedOutputStream.m54016D(iM54628y) : iM54628y + (size * CodedOutputStream.m54034V(i14));
    }

    /* renamed from: y */
    public static int m54628y(List<Long> list) {
        int size = list.size();
        int i14 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C19486j0)) {
            int iM54038Z = 0;
            while (i14 < size) {
                iM54038Z += CodedOutputStream.m54038Z(list.get(i14).longValue());
                i14++;
            }
            return iM54038Z;
        }
        C19486j0 c19486j0 = (C19486j0) list;
        int iM54038Z2 = 0;
        while (i14 < size) {
            iM54038Z2 += CodedOutputStream.m54038Z(c19486j0.m54488p(i14));
            i14++;
        }
        return iM54038Z2;
    }

    /* renamed from: z */
    public static <UT, UB> UB m54629z(Object obj, int i14, List<Integer> list, C19531z.d<?> dVar, UB ub4, AbstractC19505p1<UT, UB> abstractC19505p1) {
        if (dVar == null) {
            return ub4;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                if (dVar.findValueByNumber(iIntValue) == null) {
                    ub4 = (UB) m54583J(obj, i14, iIntValue, ub4, abstractC19505p1);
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
                ub4 = (UB) m54583J(obj, i14, iIntValue2, ub4, abstractC19505p1);
            }
        }
        if (i15 != size) {
            list.subList(i15, size).clear();
        }
        return ub4;
    }
}
