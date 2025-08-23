package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.C3890i0;
import androidx.datastore.preferences.protobuf.C3915q1;
import androidx.datastore.preferences.protobuf.InterfaceC3918r1;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: CodedOutputStreamWriter.java */
/* renamed from: androidx.datastore.preferences.protobuf.k */
/* loaded from: classes.dex */
public final class C3895k implements InterfaceC3918r1 {

    /* renamed from: a */
    public final CodedOutputStream f21609a;

    /* compiled from: CodedOutputStreamWriter.java */
    /* renamed from: androidx.datastore.preferences.protobuf.k$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f21610a;

        static {
            int[] iArr = new int[C3915q1.b.values().length];
            f21610a = iArr;
            try {
                iArr[C3915q1.b.f21674m.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f21610a[C3915q1.b.f21673l.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f21610a[C3915q1.b.f21671j.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f21610a[C3915q1.b.f21681t.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f21610a[C3915q1.b.f21683v.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f21610a[C3915q1.b.f21679r.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f21610a[C3915q1.b.f21672k.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f21610a[C3915q1.b.f21669h.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f21610a[C3915q1.b.f21682u.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f21610a[C3915q1.b.f21684w.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f21610a[C3915q1.b.f21670i.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f21610a[C3915q1.b.f21675n.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    public C3895k(CodedOutputStream codedOutputStream) {
        CodedOutputStream codedOutputStream2 = (CodedOutputStream) C3933z.m17878b(codedOutputStream, "output");
        this.f21609a = codedOutputStream2;
        codedOutputStream2.f21458a = this;
    }

    /* renamed from: P */
    public static C3895k m17451P(CodedOutputStream codedOutputStream) {
        C3895k c3895k = codedOutputStream.f21458a;
        return c3895k != null ? c3895k : new C3895k(codedOutputStream);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3918r1
    /* renamed from: A */
    public void mo17452A(int i14, List<Long> list, boolean z14) throws IOException {
        int i15 = 0;
        if (!z14) {
            while (i15 < list.size()) {
                this.f21609a.m17005O0(i14, list.get(i15).longValue());
                i15++;
            }
            return;
        }
        this.f21609a.mo17013W0(i14, 2);
        int iM16950O = 0;
        for (int i16 = 0; i16 < list.size(); i16++) {
            iM16950O += CodedOutputStream.m16950O(list.get(i16).longValue());
        }
        this.f21609a.mo17015Y0(iM16950O);
        while (i15 < list.size()) {
            this.f21609a.m17006P0(list.get(i15).longValue());
            i15++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3918r1
    /* renamed from: B */
    public InterfaceC3918r1.a mo17453B() {
        return InterfaceC3918r1.a.ASCENDING;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3918r1
    /* renamed from: C */
    public void mo17454C(int i14, long j14) throws IOException {
        this.f21609a.m16997G0(i14, j14);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3918r1
    /* renamed from: D */
    public void mo17455D(int i14, List<Integer> list, boolean z14) throws IOException {
        int i15 = 0;
        if (!z14) {
            while (i15 < list.size()) {
                this.f21609a.m17003M0(i14, list.get(i15).intValue());
                i15++;
            }
            return;
        }
        this.f21609a.mo17013W0(i14, 2);
        int iM16948M = 0;
        for (int i16 = 0; i16 < list.size(); i16++) {
            iM16948M += CodedOutputStream.m16948M(list.get(i16).intValue());
        }
        this.f21609a.mo17015Y0(iM16948M);
        while (i15 < list.size()) {
            this.f21609a.m17004N0(list.get(i15).intValue());
            i15++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3918r1
    /* renamed from: E */
    public void mo17456E(int i14, List<Boolean> list, boolean z14) throws IOException {
        int i15 = 0;
        if (!z14) {
            while (i15 < list.size()) {
                this.f21609a.mo17025k0(i14, list.get(i15).booleanValue());
                i15++;
            }
            return;
        }
        this.f21609a.mo17013W0(i14, 2);
        int iM16966e = 0;
        for (int i16 = 0; i16 < list.size(); i16++) {
            iM16966e += CodedOutputStream.m16966e(list.get(i16).booleanValue());
        }
        this.f21609a.mo17015Y0(iM16966e);
        while (i15 < list.size()) {
            this.f21609a.m17026l0(list.get(i15).booleanValue());
            i15++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3918r1
    /* renamed from: F */
    public void mo17457F(int i14, float f14) throws IOException {
        this.f21609a.m17039y0(i14, f14);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3918r1
    /* renamed from: G */
    public void mo17458G(int i14, int i15) throws IOException {
        this.f21609a.m17033s0(i14, i15);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3918r1
    /* renamed from: H */
    public void mo17459H(int i14, List<Long> list, boolean z14) throws IOException {
        int i15 = 0;
        if (!z14) {
            while (i15 < list.size()) {
                this.f21609a.m16997G0(i14, list.get(i15).longValue());
                i15++;
            }
            return;
        }
        this.f21609a.mo17013W0(i14, 2);
        int iM16989y = 0;
        for (int i16 = 0; i16 < list.size(); i16++) {
            iM16989y += CodedOutputStream.m16989y(list.get(i16).longValue());
        }
        this.f21609a.mo17015Y0(iM16989y);
        while (i15 < list.size()) {
            this.f21609a.m16998H0(list.get(i15).longValue());
            i15++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3918r1
    /* renamed from: I */
    public void mo17460I(int i14, int i15) throws IOException {
        this.f21609a.m17007Q0(i14, i15);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3918r1
    /* renamed from: J */
    public void mo17461J(int i14, AbstractC3886h abstractC3886h) throws IOException {
        this.f21609a.mo17029o0(i14, abstractC3886h);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3918r1
    /* renamed from: K */
    public void mo17462K(int i14, Object obj, InterfaceC3879e1 interfaceC3879e1) throws IOException {
        this.f21609a.mo16999I0(i14, (InterfaceC3911p0) obj, interfaceC3879e1);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3918r1
    /* renamed from: L */
    public <K, V> void mo17463L(int i14, C3890i0.a<K, V> aVar, Map<K, V> map) throws IOException {
        if (this.f21609a.m17022e0()) {
            m17470T(i14, aVar, map);
            return;
        }
        for (Map.Entry<K, V> entry : map.entrySet()) {
            this.f21609a.mo17013W0(i14, 2);
            this.f21609a.mo17015Y0(C3890i0.m17420b(aVar, entry.getKey(), entry.getValue()));
            C3890i0.m17422e(this.f21609a, aVar, entry.getKey(), entry.getValue());
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3918r1
    /* renamed from: M */
    public void mo17464M(int i14, List<?> list, InterfaceC3879e1 interfaceC3879e1) throws IOException {
        for (int i15 = 0; i15 < list.size(); i15++) {
            mo17465N(i14, list.get(i15), interfaceC3879e1);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3918r1
    /* renamed from: N */
    public void mo17465N(int i14, Object obj, InterfaceC3879e1 interfaceC3879e1) throws IOException {
        this.f21609a.m16992B0(i14, (InterfaceC3911p0) obj, interfaceC3879e1);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3918r1
    /* renamed from: O */
    public void mo17466O(int i14, List<?> list, InterfaceC3879e1 interfaceC3879e1) throws IOException {
        for (int i15 = 0; i15 < list.size(); i15++) {
            mo17462K(i14, list.get(i15), interfaceC3879e1);
        }
    }

    /* renamed from: Q */
    public final <V> void m17467Q(int i14, boolean z14, V v14, C3890i0.a<Boolean, V> aVar) throws IOException {
        this.f21609a.mo17013W0(i14, 2);
        this.f21609a.mo17015Y0(C3890i0.m17420b(aVar, Boolean.valueOf(z14), v14));
        C3890i0.m17422e(this.f21609a, aVar, Boolean.valueOf(z14), v14);
    }

    /* renamed from: R */
    public final <V> void m17468R(int i14, C3890i0.a<Integer, V> aVar, Map<Integer, V> map) throws IOException {
        int size = map.size();
        int[] iArr = new int[size];
        Iterator<Integer> it = map.keySet().iterator();
        int i15 = 0;
        while (it.hasNext()) {
            iArr[i15] = it.next().intValue();
            i15++;
        }
        Arrays.sort(iArr);
        for (int i16 = 0; i16 < size; i16++) {
            int i17 = iArr[i16];
            V v14 = map.get(Integer.valueOf(i17));
            this.f21609a.mo17013W0(i14, 2);
            this.f21609a.mo17015Y0(C3890i0.m17420b(aVar, Integer.valueOf(i17), v14));
            C3890i0.m17422e(this.f21609a, aVar, Integer.valueOf(i17), v14);
        }
    }

    /* renamed from: S */
    public final <V> void m17469S(int i14, C3890i0.a<Long, V> aVar, Map<Long, V> map) throws IOException {
        int size = map.size();
        long[] jArr = new long[size];
        Iterator<Long> it = map.keySet().iterator();
        int i15 = 0;
        while (it.hasNext()) {
            jArr[i15] = it.next().longValue();
            i15++;
        }
        Arrays.sort(jArr);
        for (int i16 = 0; i16 < size; i16++) {
            long j14 = jArr[i16];
            V v14 = map.get(Long.valueOf(j14));
            this.f21609a.mo17013W0(i14, 2);
            this.f21609a.mo17015Y0(C3890i0.m17420b(aVar, Long.valueOf(j14), v14));
            C3890i0.m17422e(this.f21609a, aVar, Long.valueOf(j14), v14);
        }
    }

    /* renamed from: T */
    public final <K, V> void m17470T(int i14, C3890i0.a<K, V> aVar, Map<K, V> map) throws IOException {
        switch (a.f21610a[aVar.f21592a.ordinal()]) {
            case 1:
                V v14 = map.get(Boolean.FALSE);
                if (v14 != null) {
                    m17467Q(i14, false, v14, aVar);
                }
                V v15 = map.get(Boolean.TRUE);
                if (v15 != null) {
                    m17467Q(i14, true, v15, aVar);
                    return;
                }
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                m17468R(i14, aVar, map);
                return;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                m17469S(i14, aVar, map);
                return;
            case 12:
                m17471U(i14, aVar, map);
                return;
            default:
                throw new IllegalArgumentException("does not support key type: " + aVar.f21592a);
        }
    }

    /* renamed from: U */
    public final <V> void m17471U(int i14, C3890i0.a<String, V> aVar, Map<String, V> map) throws IOException {
        int size = map.size();
        String[] strArr = new String[size];
        Iterator<String> it = map.keySet().iterator();
        int i15 = 0;
        while (it.hasNext()) {
            strArr[i15] = it.next();
            i15++;
        }
        Arrays.sort(strArr);
        for (int i16 = 0; i16 < size; i16++) {
            String str = strArr[i16];
            V v14 = map.get(str);
            this.f21609a.mo17013W0(i14, 2);
            this.f21609a.mo17015Y0(C3890i0.m17420b(aVar, str, v14));
            C3890i0.m17422e(this.f21609a, aVar, str, v14);
        }
    }

    /* renamed from: V */
    public final void m17472V(int i14, Object obj) throws IOException {
        if (obj instanceof String) {
            this.f21609a.mo17011U0(i14, (String) obj);
        } else {
            this.f21609a.mo17029o0(i14, (AbstractC3886h) obj);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3918r1
    /* renamed from: a */
    public void mo17473a(int i14, List<Float> list, boolean z14) throws IOException {
        int i15 = 0;
        if (!z14) {
            while (i15 < list.size()) {
                this.f21609a.m17039y0(i14, list.get(i15).floatValue());
                i15++;
            }
            return;
        }
        this.f21609a.mo17013W0(i14, 2);
        int iM16982r = 0;
        for (int i16 = 0; i16 < list.size(); i16++) {
            iM16982r += CodedOutputStream.m16982r(list.get(i16).floatValue());
        }
        this.f21609a.mo17015Y0(iM16982r);
        while (i15 < list.size()) {
            this.f21609a.m17040z0(list.get(i15).floatValue());
            i15++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3918r1
    /* renamed from: b */
    public final void mo17474b(int i14, Object obj) throws IOException {
        if (obj instanceof AbstractC3886h) {
            this.f21609a.mo17002L0(i14, (AbstractC3886h) obj);
        } else {
            this.f21609a.mo17001K0(i14, (InterfaceC3911p0) obj);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3918r1
    /* renamed from: c */
    public void mo17475c(int i14, int i15) throws IOException {
        this.f21609a.mo17035u0(i14, i15);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3918r1
    /* renamed from: d */
    public void mo17476d(int i14, String str) throws IOException {
        this.f21609a.mo17011U0(i14, str);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3918r1
    /* renamed from: e */
    public void mo17477e(int i14, long j14) throws IOException {
        this.f21609a.mo17016Z0(i14, j14);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3918r1
    /* renamed from: f */
    public void mo17478f(int i14, List<Integer> list, boolean z14) throws IOException {
        int i15 = 0;
        if (!z14) {
            while (i15 < list.size()) {
                this.f21609a.mo16995E0(i14, list.get(i15).intValue());
                i15++;
            }
            return;
        }
        this.f21609a.mo17013W0(i14, 2);
        int iM16987w = 0;
        for (int i16 = 0; i16 < list.size(); i16++) {
            iM16987w += CodedOutputStream.m16987w(list.get(i16).intValue());
        }
        this.f21609a.mo17015Y0(iM16987w);
        while (i15 < list.size()) {
            this.f21609a.mo16996F0(list.get(i15).intValue());
            i15++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3918r1
    /* renamed from: g */
    public void mo17479g(int i14, int i15) throws IOException {
        this.f21609a.mo16995E0(i14, i15);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3918r1
    /* renamed from: h */
    public void mo17480h(int i14, List<Integer> list, boolean z14) throws IOException {
        int i15 = 0;
        if (!z14) {
            while (i15 < list.size()) {
                this.f21609a.mo17035u0(i14, list.get(i15).intValue());
                i15++;
            }
            return;
        }
        this.f21609a.mo17013W0(i14, 2);
        int iM16978n = 0;
        for (int i16 = 0; i16 < list.size(); i16++) {
            iM16978n += CodedOutputStream.m16978n(list.get(i16).intValue());
        }
        this.f21609a.mo17015Y0(iM16978n);
        while (i15 < list.size()) {
            this.f21609a.mo17036v0(list.get(i15).intValue());
            i15++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3918r1
    /* renamed from: i */
    public void mo17481i(int i14, List<Integer> list, boolean z14) throws IOException {
        int i15 = 0;
        if (!z14) {
            while (i15 < list.size()) {
                this.f21609a.mo17014X0(i14, list.get(i15).intValue());
                i15++;
            }
            return;
        }
        this.f21609a.mo17013W0(i14, 2);
        int iM16959X = 0;
        for (int i16 = 0; i16 < list.size(); i16++) {
            iM16959X += CodedOutputStream.m16959X(list.get(i16).intValue());
        }
        this.f21609a.mo17015Y0(iM16959X);
        while (i15 < list.size()) {
            this.f21609a.mo17015Y0(list.get(i15).intValue());
            i15++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3918r1
    /* renamed from: j */
    public void mo17482j(int i14, long j14) throws IOException {
        this.f21609a.m17009S0(i14, j14);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3918r1
    /* renamed from: k */
    public void mo17483k(int i14, int i15) throws IOException {
        this.f21609a.mo17014X0(i14, i15);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3918r1
    /* renamed from: l */
    public void mo17484l(int i14, List<Long> list, boolean z14) throws IOException {
        int i15 = 0;
        if (!z14) {
            while (i15 < list.size()) {
                this.f21609a.mo17016Z0(i14, list.get(i15).longValue());
                i15++;
            }
            return;
        }
        this.f21609a.mo17013W0(i14, 2);
        int iM16961Z = 0;
        for (int i16 = 0; i16 < list.size(); i16++) {
            iM16961Z += CodedOutputStream.m16961Z(list.get(i16).longValue());
        }
        this.f21609a.mo17015Y0(iM16961Z);
        while (i15 < list.size()) {
            this.f21609a.mo17018a1(list.get(i15).longValue());
            i15++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3918r1
    /* renamed from: m */
    public void mo17485m(int i14, long j14) throws IOException {
        this.f21609a.mo17037w0(i14, j14);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3918r1
    /* renamed from: n */
    public void mo17486n(int i14, boolean z14) throws IOException {
        this.f21609a.mo17025k0(i14, z14);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3918r1
    /* renamed from: o */
    public void mo17487o(int i14, int i15) throws IOException {
        this.f21609a.m17003M0(i14, i15);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3918r1
    /* renamed from: p */
    public void mo17488p(int i14) throws IOException {
        this.f21609a.mo17013W0(i14, 3);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3918r1
    /* renamed from: q */
    public void mo17489q(int i14, List<Long> list, boolean z14) throws IOException {
        int i15 = 0;
        if (!z14) {
            while (i15 < list.size()) {
                this.f21609a.mo17037w0(i14, list.get(i15).longValue());
                i15++;
            }
            return;
        }
        this.f21609a.mo17013W0(i14, 2);
        int iM16980p = 0;
        for (int i16 = 0; i16 < list.size(); i16++) {
            iM16980p += CodedOutputStream.m16980p(list.get(i16).longValue());
        }
        this.f21609a.mo17015Y0(iM16980p);
        while (i15 < list.size()) {
            this.f21609a.mo17038x0(list.get(i15).longValue());
            i15++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3918r1
    /* renamed from: r */
    public void mo17490r(int i14) throws IOException {
        this.f21609a.mo17013W0(i14, 4);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3918r1
    /* renamed from: s */
    public void mo17491s(int i14, List<Integer> list, boolean z14) throws IOException {
        int i15 = 0;
        if (!z14) {
            while (i15 < list.size()) {
                this.f21609a.m17007Q0(i14, list.get(i15).intValue());
                i15++;
            }
            return;
        }
        this.f21609a.mo17013W0(i14, 2);
        int iM16952Q = 0;
        for (int i16 = 0; i16 < list.size(); i16++) {
            iM16952Q += CodedOutputStream.m16952Q(list.get(i16).intValue());
        }
        this.f21609a.mo17015Y0(iM16952Q);
        while (i15 < list.size()) {
            this.f21609a.m17008R0(list.get(i15).intValue());
            i15++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3918r1
    /* renamed from: t */
    public void mo17492t(int i14, List<Double> list, boolean z14) throws IOException {
        int i15 = 0;
        if (!z14) {
            while (i15 < list.size()) {
                this.f21609a.m17031q0(i14, list.get(i15).doubleValue());
                i15++;
            }
            return;
        }
        this.f21609a.mo17013W0(i14, 2);
        int iM16974j = 0;
        for (int i16 = 0; i16 < list.size(); i16++) {
            iM16974j += CodedOutputStream.m16974j(list.get(i16).doubleValue());
        }
        this.f21609a.mo17015Y0(iM16974j);
        while (i15 < list.size()) {
            this.f21609a.m17032r0(list.get(i15).doubleValue());
            i15++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3918r1
    /* renamed from: u */
    public void mo17493u(int i14, List<AbstractC3886h> list) throws IOException {
        for (int i15 = 0; i15 < list.size(); i15++) {
            this.f21609a.mo17029o0(i14, list.get(i15));
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3918r1
    /* renamed from: v */
    public void mo17494v(int i14, List<String> list) throws IOException {
        int i15 = 0;
        if (!(list instanceof InterfaceC3878e0)) {
            while (i15 < list.size()) {
                this.f21609a.mo17011U0(i14, list.get(i15));
                i15++;
            }
        } else {
            InterfaceC3878e0 interfaceC3878e0 = (InterfaceC3878e0) list;
            while (i15 < list.size()) {
                m17472V(i14, interfaceC3878e0.mo17119h(i15));
                i15++;
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3918r1
    /* renamed from: w */
    public void mo17495w(int i14, long j14) throws IOException {
        this.f21609a.m17005O0(i14, j14);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3918r1
    /* renamed from: x */
    public void mo17496x(int i14, List<Long> list, boolean z14) throws IOException {
        int i15 = 0;
        if (!z14) {
            while (i15 < list.size()) {
                this.f21609a.m17009S0(i14, list.get(i15).longValue());
                i15++;
            }
            return;
        }
        this.f21609a.mo17013W0(i14, 2);
        int iM16954S = 0;
        for (int i16 = 0; i16 < list.size(); i16++) {
            iM16954S += CodedOutputStream.m16954S(list.get(i16).longValue());
        }
        this.f21609a.mo17015Y0(iM16954S);
        while (i15 < list.size()) {
            this.f21609a.m17010T0(list.get(i15).longValue());
            i15++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3918r1
    /* renamed from: y */
    public void mo17497y(int i14, List<Integer> list, boolean z14) throws IOException {
        int i15 = 0;
        if (!z14) {
            while (i15 < list.size()) {
                this.f21609a.m17033s0(i14, list.get(i15).intValue());
                i15++;
            }
            return;
        }
        this.f21609a.mo17013W0(i14, 2);
        int iM16976l = 0;
        for (int i16 = 0; i16 < list.size(); i16++) {
            iM16976l += CodedOutputStream.m16976l(list.get(i16).intValue());
        }
        this.f21609a.mo17015Y0(iM16976l);
        while (i15 < list.size()) {
            this.f21609a.m17034t0(list.get(i15).intValue());
            i15++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3918r1
    /* renamed from: z */
    public void mo17498z(int i14, double d14) throws IOException {
        this.f21609a.m17031q0(i14, d14);
    }
}
