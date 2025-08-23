package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.C19218a0;
import com.google.crypto.tink.shaded.protobuf.C19276u;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: SchemaUtil.java */
/* renamed from: com.google.crypto.tink.shaded.protobuf.h1 */
/* loaded from: classes10.dex */
public final class C19240h1 {

    /* renamed from: a */
    public static final Class<?> f63503a = m52616B();

    /* renamed from: b */
    public static final AbstractC19252l1<?, ?> f63504b = m52617C(false);

    /* renamed from: c */
    public static final AbstractC19252l1<?, ?> f63505c = m52617C(true);

    /* renamed from: d */
    public static final AbstractC19252l1<?, ?> f63506d = new C19258n1();

    /* renamed from: A */
    public static <UT, UB> UB m52615A(int i14, List<Integer> list, C19218a0.e eVar, UB ub4, AbstractC19252l1<UT, UB> abstractC19252l1) {
        if (eVar == null) {
            return ub4;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                if (!eVar.isInRange(iIntValue)) {
                    ub4 = (UB) m52626L(i14, iIntValue, ub4, abstractC19252l1);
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
                ub4 = (UB) m52626L(i14, iIntValue2, ub4, abstractC19252l1);
            }
        }
        if (i15 != size) {
            list.subList(i15, size).clear();
        }
        return ub4;
    }

    /* renamed from: B */
    public static Class<?> m52616B() {
        try {
            return Class.forName("com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: C */
    public static AbstractC19252l1<?, ?> m52617C(boolean z14) {
        try {
            Class<?> clsM52618D = m52618D();
            if (clsM52618D == null) {
                return null;
            }
            return (AbstractC19252l1) clsM52618D.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z14));
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: D */
    public static Class<?> m52618D() {
        try {
            return Class.forName("com.google.crypto.tink.shaded.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: E */
    public static <T, FT extends C19276u.b<FT>> void m52619E(AbstractC19265q<FT> abstractC19265q, T t14, T t15) {
        C19276u<T> c19276uMo53008c = abstractC19265q.mo53008c(t15);
        if (c19276uMo53008c.m53152m()) {
            return;
        }
        abstractC19265q.mo53009d(t14).m53157t(c19276uMo53008c);
    }

    /* renamed from: F */
    public static <T> void m52620F(InterfaceC19251l0 interfaceC19251l0, T t14, T t15, long j14) {
        C19264p1.m52959O(t14, j14, interfaceC19251l0.mo52855a(C19264p1.m52945A(t14, j14), C19264p1.m52945A(t15, j14)));
    }

    /* renamed from: G */
    public static <T, UT, UB> void m52621G(AbstractC19252l1<UT, UB> abstractC19252l1, T t14, T t15) {
        abstractC19252l1.mo52878p(t14, abstractC19252l1.mo52873k(abstractC19252l1.mo52869g(t14), abstractC19252l1.mo52869g(t15)));
    }

    /* renamed from: H */
    public static AbstractC19252l1<?, ?> m52622H() {
        return f63504b;
    }

    /* renamed from: I */
    public static AbstractC19252l1<?, ?> m52623I() {
        return f63505c;
    }

    /* renamed from: J */
    public static void m52624J(Class<?> cls) {
        Class<?> cls2;
        if (!AbstractC19284y.class.isAssignableFrom(cls) && (cls2 = f63503a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    /* renamed from: K */
    public static boolean m52625K(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* renamed from: L */
    public static <UT, UB> UB m52626L(int i14, int i15, UB ub4, AbstractC19252l1<UT, UB> abstractC19252l1) {
        if (ub4 == null) {
            ub4 = abstractC19252l1.mo52876n();
        }
        abstractC19252l1.mo52867e(ub4, i14, i15);
        return ub4;
    }

    /* renamed from: M */
    public static AbstractC19252l1<?, ?> m52627M() {
        return f63506d;
    }

    /* renamed from: N */
    public static void m52628N(int i14, List<Boolean> list, InterfaceC19273s1 interfaceC19273s1, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC19273s1.mo52816E(i14, list, z14);
    }

    /* renamed from: O */
    public static void m52629O(int i14, List<AbstractC19241i> list, InterfaceC19273s1 interfaceC19273s1) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC19273s1.mo52849u(i14, list);
    }

    /* renamed from: P */
    public static void m52630P(int i14, List<Double> list, InterfaceC19273s1 interfaceC19273s1, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC19273s1.mo52848t(i14, list, z14);
    }

    /* renamed from: Q */
    public static void m52631Q(int i14, List<Integer> list, InterfaceC19273s1 interfaceC19273s1, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC19273s1.mo52853y(i14, list, z14);
    }

    /* renamed from: R */
    public static void m52632R(int i14, List<Integer> list, InterfaceC19273s1 interfaceC19273s1, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC19273s1.mo52836h(i14, list, z14);
    }

    /* renamed from: S */
    public static void m52633S(int i14, List<Long> list, InterfaceC19273s1 interfaceC19273s1, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC19273s1.mo52845q(i14, list, z14);
    }

    /* renamed from: T */
    public static void m52634T(int i14, List<Float> list, InterfaceC19273s1 interfaceC19273s1, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC19273s1.mo52829a(i14, list, z14);
    }

    /* renamed from: U */
    public static void m52635U(int i14, List<?> list, InterfaceC19273s1 interfaceC19273s1, InterfaceC19234f1 interfaceC19234f1) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC19273s1.mo52825N(i14, list, interfaceC19234f1);
    }

    /* renamed from: V */
    public static void m52636V(int i14, List<Integer> list, InterfaceC19273s1 interfaceC19273s1, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC19273s1.mo52834f(i14, list, z14);
    }

    /* renamed from: W */
    public static void m52637W(int i14, List<Long> list, InterfaceC19273s1 interfaceC19273s1, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC19273s1.mo52819H(i14, list, z14);
    }

    /* renamed from: X */
    public static void m52638X(int i14, List<?> list, InterfaceC19273s1 interfaceC19273s1, InterfaceC19234f1 interfaceC19234f1) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC19273s1.mo52823L(i14, list, interfaceC19234f1);
    }

    /* renamed from: Y */
    public static void m52639Y(int i14, List<Integer> list, InterfaceC19273s1 interfaceC19273s1, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC19273s1.mo52815D(i14, list, z14);
    }

    /* renamed from: Z */
    public static void m52640Z(int i14, List<Long> list, InterfaceC19273s1 interfaceC19273s1, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC19273s1.mo52812A(i14, list, z14);
    }

    /* renamed from: a */
    public static int m52641a(int i14, List<?> list, boolean z14) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z14 ? CodedOutputStream.m52312U(i14) + CodedOutputStream.m52294C(size) : size * CodedOutputStream.m52320d(i14, true);
    }

    /* renamed from: a0 */
    public static void m52642a0(int i14, List<Integer> list, InterfaceC19273s1 interfaceC19273s1, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC19273s1.mo52847s(i14, list, z14);
    }

    /* renamed from: b */
    public static int m52643b(List<?> list) {
        return list.size();
    }

    /* renamed from: b0 */
    public static void m52644b0(int i14, List<Long> list, InterfaceC19273s1 interfaceC19273s1, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC19273s1.mo52852x(i14, list, z14);
    }

    /* renamed from: c */
    public static int m52645c(int i14, List<AbstractC19241i> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM52312U = size * CodedOutputStream.m52312U(i14);
        for (int i15 = 0; i15 < list.size(); i15++) {
            iM52312U += CodedOutputStream.m52326h(list.get(i15));
        }
        return iM52312U;
    }

    /* renamed from: c0 */
    public static void m52646c0(int i14, List<String> list, InterfaceC19273s1 interfaceC19273s1) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC19273s1.mo52850v(i14, list);
    }

    /* renamed from: d */
    public static int m52647d(int i14, List<Integer> list, boolean z14) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM52649e = m52649e(list);
        return z14 ? CodedOutputStream.m52312U(i14) + CodedOutputStream.m52294C(iM52649e) : iM52649e + (size * CodedOutputStream.m52312U(i14));
    }

    /* renamed from: d0 */
    public static void m52648d0(int i14, List<Integer> list, InterfaceC19273s1 interfaceC19273s1, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC19273s1.mo52837i(i14, list, z14);
    }

    /* renamed from: e */
    public static int m52649e(List<Integer> list) {
        int size = list.size();
        int i14 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C19286z)) {
            int iM52330l = 0;
            while (i14 < size) {
                iM52330l += CodedOutputStream.m52330l(list.get(i14).intValue());
                i14++;
            }
            return iM52330l;
        }
        C19286z c19286z = (C19286z) list;
        int iM52330l2 = 0;
        while (i14 < size) {
            iM52330l2 += CodedOutputStream.m52330l(c19286z.getInt(i14));
            i14++;
        }
        return iM52330l2;
    }

    /* renamed from: e0 */
    public static void m52650e0(int i14, List<Long> list, InterfaceC19273s1 interfaceC19273s1, boolean z14) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC19273s1.mo52840l(i14, list, z14);
    }

    /* renamed from: f */
    public static int m52651f(int i14, List<?> list, boolean z14) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z14 ? CodedOutputStream.m52312U(i14) + CodedOutputStream.m52294C(size * 4) : size * CodedOutputStream.m52331m(i14, 0);
    }

    /* renamed from: g */
    public static int m52652g(List<?> list) {
        return list.size() * 4;
    }

    /* renamed from: h */
    public static int m52653h(int i14, List<?> list, boolean z14) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z14 ? CodedOutputStream.m52312U(i14) + CodedOutputStream.m52294C(size * 8) : size * CodedOutputStream.m52333o(i14, 0L);
    }

    /* renamed from: i */
    public static int m52654i(List<?> list) {
        return list.size() * 8;
    }

    /* renamed from: j */
    public static int m52655j(int i14, List<InterfaceC19266q0> list, InterfaceC19234f1 interfaceC19234f1) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM52337s = 0;
        for (int i15 = 0; i15 < size; i15++) {
            iM52337s += CodedOutputStream.m52337s(i14, list.get(i15), interfaceC19234f1);
        }
        return iM52337s;
    }

    /* renamed from: k */
    public static int m52656k(int i14, List<Integer> list, boolean z14) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM52657l = m52657l(list);
        return z14 ? CodedOutputStream.m52312U(i14) + CodedOutputStream.m52294C(iM52657l) : iM52657l + (size * CodedOutputStream.m52312U(i14));
    }

    /* renamed from: l */
    public static int m52657l(List<Integer> list) {
        int size = list.size();
        int i14 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C19286z)) {
            int iM52341w = 0;
            while (i14 < size) {
                iM52341w += CodedOutputStream.m52341w(list.get(i14).intValue());
                i14++;
            }
            return iM52341w;
        }
        C19286z c19286z = (C19286z) list;
        int iM52341w2 = 0;
        while (i14 < size) {
            iM52341w2 += CodedOutputStream.m52341w(c19286z.getInt(i14));
            i14++;
        }
        return iM52341w2;
    }

    /* renamed from: m */
    public static int m52658m(int i14, List<Long> list, boolean z14) {
        if (list.size() == 0) {
            return 0;
        }
        int iM52659n = m52659n(list);
        return z14 ? CodedOutputStream.m52312U(i14) + CodedOutputStream.m52294C(iM52659n) : iM52659n + (list.size() * CodedOutputStream.m52312U(i14));
    }

    /* renamed from: n */
    public static int m52659n(List<Long> list) {
        int size = list.size();
        int i14 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C19239h0)) {
            int iM52343y = 0;
            while (i14 < size) {
                iM52343y += CodedOutputStream.m52343y(list.get(i14).longValue());
                i14++;
            }
            return iM52343y;
        }
        C19239h0 c19239h0 = (C19239h0) list;
        int iM52343y2 = 0;
        while (i14 < size) {
            iM52343y2 += CodedOutputStream.m52343y(c19239h0.m52610o(i14));
            i14++;
        }
        return iM52343y2;
    }

    /* renamed from: o */
    public static int m52660o(int i14, Object obj, InterfaceC19234f1 interfaceC19234f1) {
        return obj instanceof C19227d0 ? CodedOutputStream.m52292A(i14, (C19227d0) obj) : CodedOutputStream.m52297F(i14, (InterfaceC19266q0) obj, interfaceC19234f1);
    }

    /* renamed from: p */
    public static int m52661p(int i14, List<?> list, InterfaceC19234f1 interfaceC19234f1) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM52312U = CodedOutputStream.m52312U(i14) * size;
        for (int i15 = 0; i15 < size; i15++) {
            Object obj = list.get(i15);
            iM52312U += obj instanceof C19227d0 ? CodedOutputStream.m52293B((C19227d0) obj) : CodedOutputStream.m52299H((InterfaceC19266q0) obj, interfaceC19234f1);
        }
        return iM52312U;
    }

    /* renamed from: q */
    public static int m52662q(int i14, List<Integer> list, boolean z14) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM52663r = m52663r(list);
        return z14 ? CodedOutputStream.m52312U(i14) + CodedOutputStream.m52294C(iM52663r) : iM52663r + (size * CodedOutputStream.m52312U(i14));
    }

    /* renamed from: r */
    public static int m52663r(List<Integer> list) {
        int size = list.size();
        int i14 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C19286z)) {
            int iM52307P = 0;
            while (i14 < size) {
                iM52307P += CodedOutputStream.m52307P(list.get(i14).intValue());
                i14++;
            }
            return iM52307P;
        }
        C19286z c19286z = (C19286z) list;
        int iM52307P2 = 0;
        while (i14 < size) {
            iM52307P2 += CodedOutputStream.m52307P(c19286z.getInt(i14));
            i14++;
        }
        return iM52307P2;
    }

    /* renamed from: s */
    public static int m52664s(int i14, List<Long> list, boolean z14) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM52665t = m52665t(list);
        return z14 ? CodedOutputStream.m52312U(i14) + CodedOutputStream.m52294C(iM52665t) : iM52665t + (size * CodedOutputStream.m52312U(i14));
    }

    /* renamed from: t */
    public static int m52665t(List<Long> list) {
        int size = list.size();
        int i14 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C19239h0)) {
            int iM52309R = 0;
            while (i14 < size) {
                iM52309R += CodedOutputStream.m52309R(list.get(i14).longValue());
                i14++;
            }
            return iM52309R;
        }
        C19239h0 c19239h0 = (C19239h0) list;
        int iM52309R2 = 0;
        while (i14 < size) {
            iM52309R2 += CodedOutputStream.m52309R(c19239h0.m52610o(i14));
            i14++;
        }
        return iM52309R2;
    }

    /* renamed from: u */
    public static int m52666u(int i14, List<?> list) {
        int size = list.size();
        int i15 = 0;
        if (size == 0) {
            return 0;
        }
        int iM52312U = CodedOutputStream.m52312U(i14) * size;
        if (!(list instanceof InterfaceC19233f0)) {
            while (i15 < size) {
                Object obj = list.get(i15);
                iM52312U += obj instanceof AbstractC19241i ? CodedOutputStream.m52326h((AbstractC19241i) obj) : CodedOutputStream.m52311T((String) obj);
                i15++;
            }
            return iM52312U;
        }
        InterfaceC19233f0 interfaceC19233f0 = (InterfaceC19233f0) list;
        while (i15 < size) {
            Object objMo52502h = interfaceC19233f0.mo52502h(i15);
            iM52312U += objMo52502h instanceof AbstractC19241i ? CodedOutputStream.m52326h((AbstractC19241i) objMo52502h) : CodedOutputStream.m52311T((String) objMo52502h);
            i15++;
        }
        return iM52312U;
    }

    /* renamed from: v */
    public static int m52667v(int i14, List<Integer> list, boolean z14) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM52668w = m52668w(list);
        return z14 ? CodedOutputStream.m52312U(i14) + CodedOutputStream.m52294C(iM52668w) : iM52668w + (size * CodedOutputStream.m52312U(i14));
    }

    /* renamed from: w */
    public static int m52668w(List<Integer> list) {
        int size = list.size();
        int i14 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C19286z)) {
            int iM52314W = 0;
            while (i14 < size) {
                iM52314W += CodedOutputStream.m52314W(list.get(i14).intValue());
                i14++;
            }
            return iM52314W;
        }
        C19286z c19286z = (C19286z) list;
        int iM52314W2 = 0;
        while (i14 < size) {
            iM52314W2 += CodedOutputStream.m52314W(c19286z.getInt(i14));
            i14++;
        }
        return iM52314W2;
    }

    /* renamed from: x */
    public static int m52669x(int i14, List<Long> list, boolean z14) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iM52670y = m52670y(list);
        return z14 ? CodedOutputStream.m52312U(i14) + CodedOutputStream.m52294C(iM52670y) : iM52670y + (size * CodedOutputStream.m52312U(i14));
    }

    /* renamed from: y */
    public static int m52670y(List<Long> list) {
        int size = list.size();
        int i14 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C19239h0)) {
            int iM52316Y = 0;
            while (i14 < size) {
                iM52316Y += CodedOutputStream.m52316Y(list.get(i14).longValue());
                i14++;
            }
            return iM52316Y;
        }
        C19239h0 c19239h0 = (C19239h0) list;
        int iM52316Y2 = 0;
        while (i14 < size) {
            iM52316Y2 += CodedOutputStream.m52316Y(c19239h0.m52610o(i14));
            i14++;
        }
        return iM52316Y2;
    }

    /* renamed from: z */
    public static <UT, UB> UB m52671z(int i14, List<Integer> list, C19218a0.d<?> dVar, UB ub4, AbstractC19252l1<UT, UB> abstractC19252l1) {
        if (dVar == null) {
            return ub4;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                if (dVar.findValueByNumber(iIntValue) == null) {
                    ub4 = (UB) m52626L(i14, iIntValue, ub4, abstractC19252l1);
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
                ub4 = (UB) m52626L(i14, iIntValue2, ub4, abstractC19252l1);
            }
        }
        if (i15 != size) {
            list.subList(i15, size).clear();
        }
        return ub4;
    }
}
