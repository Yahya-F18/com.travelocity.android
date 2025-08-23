package com.google.protobuf;

import com.google.protobuf.C19492l0;
import com.google.protobuf.C19523v1;
import com.google.protobuf.InterfaceC19526w1;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: CodedOutputStreamWriter.java */
/* renamed from: com.google.protobuf.k */
/* loaded from: classes11.dex */
public final class C19488k implements InterfaceC19526w1 {

    /* renamed from: a */
    public final CodedOutputStream f64493a;

    /* compiled from: CodedOutputStreamWriter.java */
    /* renamed from: com.google.protobuf.k$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f64494a;

        static {
            int[] iArr = new int[C19523v1.b.values().length];
            f64494a = iArr;
            try {
                iArr[C19523v1.b.f64699m.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f64494a[C19523v1.b.f64698l.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f64494a[C19523v1.b.f64696j.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f64494a[C19523v1.b.f64706t.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f64494a[C19523v1.b.f64708v.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f64494a[C19523v1.b.f64704r.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f64494a[C19523v1.b.f64697k.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f64494a[C19523v1.b.f64694h.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f64494a[C19523v1.b.f64707u.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f64494a[C19523v1.b.f64709w.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f64494a[C19523v1.b.f64695i.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f64494a[C19523v1.b.f64700n.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    public C19488k(CodedOutputStream codedOutputStream) {
        CodedOutputStream codedOutputStream2 = (CodedOutputStream) C19531z.m55060b(codedOutputStream, "output");
        this.f64493a = codedOutputStream2;
        codedOutputStream2.f64331a = this;
    }

    /* renamed from: P */
    public static C19488k m54502P(CodedOutputStream codedOutputStream) {
        C19488k c19488k = codedOutputStream.f64331a;
        return c19488k != null ? c19488k : new C19488k(codedOutputStream);
    }

    @Override // com.google.protobuf.InterfaceC19526w1
    /* renamed from: A */
    public void mo54503A(int i14, List<Long> list, boolean z14) throws IOException {
        int i15 = 0;
        if (!z14) {
            while (i15 < list.size()) {
                this.f64493a.m54081O0(i14, list.get(i15).longValue());
                i15++;
            }
            return;
        }
        this.f64493a.mo54089W0(i14, 2);
        int iM54027O = 0;
        for (int i16 = 0; i16 < list.size(); i16++) {
            iM54027O += CodedOutputStream.m54027O(list.get(i16).longValue());
        }
        this.f64493a.mo54091Y0(iM54027O);
        while (i15 < list.size()) {
            this.f64493a.m54082P0(list.get(i15).longValue());
            i15++;
        }
    }

    @Override // com.google.protobuf.InterfaceC19526w1
    /* renamed from: B */
    public InterfaceC19526w1.a mo54504B() {
        return InterfaceC19526w1.a.ASCENDING;
    }

    @Override // com.google.protobuf.InterfaceC19526w1
    /* renamed from: C */
    public void mo54505C(int i14, long j14) throws IOException {
        this.f64493a.m54073G0(i14, j14);
    }

    @Override // com.google.protobuf.InterfaceC19526w1
    /* renamed from: D */
    public void mo54506D(int i14, List<Integer> list, boolean z14) throws IOException {
        int i15 = 0;
        if (!z14) {
            while (i15 < list.size()) {
                this.f64493a.m54079M0(i14, list.get(i15).intValue());
                i15++;
            }
            return;
        }
        this.f64493a.mo54089W0(i14, 2);
        int iM54025M = 0;
        for (int i16 = 0; i16 < list.size(); i16++) {
            iM54025M += CodedOutputStream.m54025M(list.get(i16).intValue());
        }
        this.f64493a.mo54091Y0(iM54025M);
        while (i15 < list.size()) {
            this.f64493a.m54080N0(list.get(i15).intValue());
            i15++;
        }
    }

    @Override // com.google.protobuf.InterfaceC19526w1
    /* renamed from: E */
    public void mo54507E(int i14, List<Boolean> list, boolean z14) throws IOException {
        int i15 = 0;
        if (!z14) {
            while (i15 < list.size()) {
                this.f64493a.mo54101k0(i14, list.get(i15).booleanValue());
                i15++;
            }
            return;
        }
        this.f64493a.mo54089W0(i14, 2);
        int iM54043f = 0;
        for (int i16 = 0; i16 < list.size(); i16++) {
            iM54043f += CodedOutputStream.m54043f(list.get(i16).booleanValue());
        }
        this.f64493a.mo54091Y0(iM54043f);
        while (i15 < list.size()) {
            this.f64493a.m54102l0(list.get(i15).booleanValue());
            i15++;
        }
    }

    @Override // com.google.protobuf.InterfaceC19526w1
    /* renamed from: F */
    public void mo54508F(int i14, float f14) throws IOException {
        this.f64493a.m54115y0(i14, f14);
    }

    @Override // com.google.protobuf.InterfaceC19526w1
    /* renamed from: G */
    public void mo54509G(int i14, int i15) throws IOException {
        this.f64493a.m54109s0(i14, i15);
    }

    @Override // com.google.protobuf.InterfaceC19526w1
    /* renamed from: H */
    public void mo54510H(int i14, List<Long> list, boolean z14) throws IOException {
        int i15 = 0;
        if (!z14) {
            while (i15 < list.size()) {
                this.f64493a.m54073G0(i14, list.get(i15).longValue());
                i15++;
            }
            return;
        }
        this.f64493a.mo54089W0(i14, 2);
        int iM54066z = 0;
        for (int i16 = 0; i16 < list.size(); i16++) {
            iM54066z += CodedOutputStream.m54066z(list.get(i16).longValue());
        }
        this.f64493a.mo54091Y0(iM54066z);
        while (i15 < list.size()) {
            this.f64493a.m54074H0(list.get(i15).longValue());
            i15++;
        }
    }

    @Override // com.google.protobuf.InterfaceC19526w1
    /* renamed from: I */
    public void mo54511I(int i14, int i15) throws IOException {
        this.f64493a.m54083Q0(i14, i15);
    }

    @Override // com.google.protobuf.InterfaceC19526w1
    /* renamed from: J */
    public void mo54512J(int i14, AbstractC19479h abstractC19479h) throws IOException {
        this.f64493a.mo54105o0(i14, abstractC19479h);
    }

    @Override // com.google.protobuf.InterfaceC19526w1
    /* renamed from: K */
    public <K, V> void mo54513K(int i14, C19492l0.a<K, V> aVar, Map<K, V> map) throws IOException {
        if (this.f64493a.m54098e0()) {
            m54521T(i14, aVar, map);
            return;
        }
        for (Map.Entry<K, V> entry : map.entrySet()) {
            this.f64493a.mo54089W0(i14, 2);
            this.f64493a.mo54091Y0(C19492l0.m54569b(aVar, entry.getKey(), entry.getValue()));
            C19492l0.m54571e(this.f64493a, aVar, entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.protobuf.InterfaceC19526w1
    /* renamed from: L */
    public void mo54514L(int i14, List<?> list, InterfaceC19487j1 interfaceC19487j1) throws IOException {
        for (int i15 = 0; i15 < list.size(); i15++) {
            mo54517O(i14, list.get(i15), interfaceC19487j1);
        }
    }

    @Override // com.google.protobuf.InterfaceC19526w1
    /* renamed from: M */
    public void mo54515M(int i14, Object obj, InterfaceC19487j1 interfaceC19487j1) throws IOException {
        this.f64493a.m54068B0(i14, (InterfaceC19513s0) obj, interfaceC19487j1);
    }

    @Override // com.google.protobuf.InterfaceC19526w1
    /* renamed from: N */
    public void mo54516N(int i14, List<?> list, InterfaceC19487j1 interfaceC19487j1) throws IOException {
        for (int i15 = 0; i15 < list.size(); i15++) {
            mo54515M(i14, list.get(i15), interfaceC19487j1);
        }
    }

    @Override // com.google.protobuf.InterfaceC19526w1
    /* renamed from: O */
    public void mo54517O(int i14, Object obj, InterfaceC19487j1 interfaceC19487j1) throws IOException {
        this.f64493a.mo54075I0(i14, (InterfaceC19513s0) obj, interfaceC19487j1);
    }

    /* renamed from: Q */
    public final <V> void m54518Q(int i14, boolean z14, V v14, C19492l0.a<Boolean, V> aVar) throws IOException {
        this.f64493a.mo54089W0(i14, 2);
        this.f64493a.mo54091Y0(C19492l0.m54569b(aVar, Boolean.valueOf(z14), v14));
        C19492l0.m54571e(this.f64493a, aVar, Boolean.valueOf(z14), v14);
    }

    /* renamed from: R */
    public final <V> void m54519R(int i14, C19492l0.a<Integer, V> aVar, Map<Integer, V> map) throws IOException {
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
            this.f64493a.mo54089W0(i14, 2);
            this.f64493a.mo54091Y0(C19492l0.m54569b(aVar, Integer.valueOf(i17), v14));
            C19492l0.m54571e(this.f64493a, aVar, Integer.valueOf(i17), v14);
        }
    }

    /* renamed from: S */
    public final <V> void m54520S(int i14, C19492l0.a<Long, V> aVar, Map<Long, V> map) throws IOException {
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
            this.f64493a.mo54089W0(i14, 2);
            this.f64493a.mo54091Y0(C19492l0.m54569b(aVar, Long.valueOf(j14), v14));
            C19492l0.m54571e(this.f64493a, aVar, Long.valueOf(j14), v14);
        }
    }

    /* renamed from: T */
    public final <K, V> void m54521T(int i14, C19492l0.a<K, V> aVar, Map<K, V> map) throws IOException {
        switch (a.f64494a[aVar.f64505a.ordinal()]) {
            case 1:
                V v14 = map.get(Boolean.FALSE);
                if (v14 != null) {
                    m54518Q(i14, false, v14, aVar);
                }
                V v15 = map.get(Boolean.TRUE);
                if (v15 != null) {
                    m54518Q(i14, true, v15, aVar);
                    return;
                }
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                m54519R(i14, aVar, map);
                return;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                m54520S(i14, aVar, map);
                return;
            case 12:
                m54522U(i14, aVar, map);
                return;
            default:
                throw new IllegalArgumentException("does not support key type: " + aVar.f64505a);
        }
    }

    /* renamed from: U */
    public final <V> void m54522U(int i14, C19492l0.a<String, V> aVar, Map<String, V> map) throws IOException {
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
            this.f64493a.mo54089W0(i14, 2);
            this.f64493a.mo54091Y0(C19492l0.m54569b(aVar, str, v14));
            C19492l0.m54571e(this.f64493a, aVar, str, v14);
        }
    }

    /* renamed from: V */
    public final void m54523V(int i14, Object obj) throws IOException {
        if (obj instanceof String) {
            this.f64493a.mo54087U0(i14, (String) obj);
        } else {
            this.f64493a.mo54105o0(i14, (AbstractC19479h) obj);
        }
    }

    @Override // com.google.protobuf.InterfaceC19526w1
    /* renamed from: a */
    public void mo54524a(int i14, List<Float> list, boolean z14) throws IOException {
        int i15 = 0;
        if (!z14) {
            while (i15 < list.size()) {
                this.f64493a.m54115y0(i14, list.get(i15).floatValue());
                i15++;
            }
            return;
        }
        this.f64493a.mo54089W0(i14, 2);
        int iM54059s = 0;
        for (int i16 = 0; i16 < list.size(); i16++) {
            iM54059s += CodedOutputStream.m54059s(list.get(i16).floatValue());
        }
        this.f64493a.mo54091Y0(iM54059s);
        while (i15 < list.size()) {
            this.f64493a.m54116z0(list.get(i15).floatValue());
            i15++;
        }
    }

    @Override // com.google.protobuf.InterfaceC19526w1
    /* renamed from: b */
    public final void mo54525b(int i14, Object obj) throws IOException {
        if (obj instanceof AbstractC19479h) {
            this.f64493a.mo54078L0(i14, (AbstractC19479h) obj);
        } else {
            this.f64493a.mo54077K0(i14, (InterfaceC19513s0) obj);
        }
    }

    @Override // com.google.protobuf.InterfaceC19526w1
    /* renamed from: c */
    public void mo54526c(int i14, int i15) throws IOException {
        this.f64493a.mo54111u0(i14, i15);
    }

    @Override // com.google.protobuf.InterfaceC19526w1
    /* renamed from: d */
    public void mo54527d(int i14, String str) throws IOException {
        this.f64493a.mo54087U0(i14, str);
    }

    @Override // com.google.protobuf.InterfaceC19526w1
    /* renamed from: e */
    public void mo54528e(int i14, long j14) throws IOException {
        this.f64493a.mo54092Z0(i14, j14);
    }

    @Override // com.google.protobuf.InterfaceC19526w1
    /* renamed from: f */
    public void mo54529f(int i14, List<Integer> list, boolean z14) throws IOException {
        int i15 = 0;
        if (!z14) {
            while (i15 < list.size()) {
                this.f64493a.mo54071E0(i14, list.get(i15).intValue());
                i15++;
            }
            return;
        }
        this.f64493a.mo54089W0(i14, 2);
        int iM54064x = 0;
        for (int i16 = 0; i16 < list.size(); i16++) {
            iM54064x += CodedOutputStream.m54064x(list.get(i16).intValue());
        }
        this.f64493a.mo54091Y0(iM54064x);
        while (i15 < list.size()) {
            this.f64493a.mo54072F0(list.get(i15).intValue());
            i15++;
        }
    }

    @Override // com.google.protobuf.InterfaceC19526w1
    /* renamed from: g */
    public void mo54530g(int i14, int i15) throws IOException {
        this.f64493a.mo54071E0(i14, i15);
    }

    @Override // com.google.protobuf.InterfaceC19526w1
    /* renamed from: h */
    public void mo54531h(int i14, List<Integer> list, boolean z14) throws IOException {
        int i15 = 0;
        if (!z14) {
            while (i15 < list.size()) {
                this.f64493a.mo54111u0(i14, list.get(i15).intValue());
                i15++;
            }
            return;
        }
        this.f64493a.mo54089W0(i14, 2);
        int iM54055o = 0;
        for (int i16 = 0; i16 < list.size(); i16++) {
            iM54055o += CodedOutputStream.m54055o(list.get(i16).intValue());
        }
        this.f64493a.mo54091Y0(iM54055o);
        while (i15 < list.size()) {
            this.f64493a.mo54112v0(list.get(i15).intValue());
            i15++;
        }
    }

    @Override // com.google.protobuf.InterfaceC19526w1
    /* renamed from: i */
    public void mo54532i(int i14, List<Integer> list, boolean z14) throws IOException {
        int i15 = 0;
        if (!z14) {
            while (i15 < list.size()) {
                this.f64493a.mo54090X0(i14, list.get(i15).intValue());
                i15++;
            }
            return;
        }
        this.f64493a.mo54089W0(i14, 2);
        int iM54036X = 0;
        for (int i16 = 0; i16 < list.size(); i16++) {
            iM54036X += CodedOutputStream.m54036X(list.get(i16).intValue());
        }
        this.f64493a.mo54091Y0(iM54036X);
        while (i15 < list.size()) {
            this.f64493a.mo54091Y0(list.get(i15).intValue());
            i15++;
        }
    }

    @Override // com.google.protobuf.InterfaceC19526w1
    /* renamed from: j */
    public void mo54533j(int i14, long j14) throws IOException {
        this.f64493a.m54085S0(i14, j14);
    }

    @Override // com.google.protobuf.InterfaceC19526w1
    /* renamed from: k */
    public void mo54534k(int i14, int i15) throws IOException {
        this.f64493a.mo54090X0(i14, i15);
    }

    @Override // com.google.protobuf.InterfaceC19526w1
    /* renamed from: l */
    public void mo54535l(int i14, List<Long> list, boolean z14) throws IOException {
        int i15 = 0;
        if (!z14) {
            while (i15 < list.size()) {
                this.f64493a.mo54092Z0(i14, list.get(i15).longValue());
                i15++;
            }
            return;
        }
        this.f64493a.mo54089W0(i14, 2);
        int iM54038Z = 0;
        for (int i16 = 0; i16 < list.size(); i16++) {
            iM54038Z += CodedOutputStream.m54038Z(list.get(i16).longValue());
        }
        this.f64493a.mo54091Y0(iM54038Z);
        while (i15 < list.size()) {
            this.f64493a.mo54093a1(list.get(i15).longValue());
            i15++;
        }
    }

    @Override // com.google.protobuf.InterfaceC19526w1
    /* renamed from: m */
    public void mo54536m(int i14, long j14) throws IOException {
        this.f64493a.mo54113w0(i14, j14);
    }

    @Override // com.google.protobuf.InterfaceC19526w1
    /* renamed from: n */
    public void mo54537n(int i14, boolean z14) throws IOException {
        this.f64493a.mo54101k0(i14, z14);
    }

    @Override // com.google.protobuf.InterfaceC19526w1
    /* renamed from: o */
    public void mo54538o(int i14, int i15) throws IOException {
        this.f64493a.m54079M0(i14, i15);
    }

    @Override // com.google.protobuf.InterfaceC19526w1
    @Deprecated
    /* renamed from: p */
    public void mo54539p(int i14) throws IOException {
        this.f64493a.mo54089W0(i14, 3);
    }

    @Override // com.google.protobuf.InterfaceC19526w1
    /* renamed from: q */
    public void mo54540q(int i14, List<Long> list, boolean z14) throws IOException {
        int i15 = 0;
        if (!z14) {
            while (i15 < list.size()) {
                this.f64493a.mo54113w0(i14, list.get(i15).longValue());
                i15++;
            }
            return;
        }
        this.f64493a.mo54089W0(i14, 2);
        int iM54057q = 0;
        for (int i16 = 0; i16 < list.size(); i16++) {
            iM54057q += CodedOutputStream.m54057q(list.get(i16).longValue());
        }
        this.f64493a.mo54091Y0(iM54057q);
        while (i15 < list.size()) {
            this.f64493a.mo54114x0(list.get(i15).longValue());
            i15++;
        }
    }

    @Override // com.google.protobuf.InterfaceC19526w1
    @Deprecated
    /* renamed from: r */
    public void mo54541r(int i14) throws IOException {
        this.f64493a.mo54089W0(i14, 4);
    }

    @Override // com.google.protobuf.InterfaceC19526w1
    /* renamed from: s */
    public void mo54542s(int i14, List<Integer> list, boolean z14) throws IOException {
        int i15 = 0;
        if (!z14) {
            while (i15 < list.size()) {
                this.f64493a.m54083Q0(i14, list.get(i15).intValue());
                i15++;
            }
            return;
        }
        this.f64493a.mo54089W0(i14, 2);
        int iM54029Q = 0;
        for (int i16 = 0; i16 < list.size(); i16++) {
            iM54029Q += CodedOutputStream.m54029Q(list.get(i16).intValue());
        }
        this.f64493a.mo54091Y0(iM54029Q);
        while (i15 < list.size()) {
            this.f64493a.m54084R0(list.get(i15).intValue());
            i15++;
        }
    }

    @Override // com.google.protobuf.InterfaceC19526w1
    /* renamed from: t */
    public void mo54543t(int i14, List<Double> list, boolean z14) throws IOException {
        int i15 = 0;
        if (!z14) {
            while (i15 < list.size()) {
                this.f64493a.m54107q0(i14, list.get(i15).doubleValue());
                i15++;
            }
            return;
        }
        this.f64493a.mo54089W0(i14, 2);
        int iM54051k = 0;
        for (int i16 = 0; i16 < list.size(); i16++) {
            iM54051k += CodedOutputStream.m54051k(list.get(i16).doubleValue());
        }
        this.f64493a.mo54091Y0(iM54051k);
        while (i15 < list.size()) {
            this.f64493a.m54108r0(list.get(i15).doubleValue());
            i15++;
        }
    }

    @Override // com.google.protobuf.InterfaceC19526w1
    /* renamed from: u */
    public void mo54544u(int i14, List<AbstractC19479h> list) throws IOException {
        for (int i15 = 0; i15 < list.size(); i15++) {
            this.f64493a.mo54105o0(i14, list.get(i15));
        }
    }

    @Override // com.google.protobuf.InterfaceC19526w1
    /* renamed from: v */
    public void mo54545v(int i14, List<String> list) throws IOException {
        int i15 = 0;
        if (!(list instanceof InterfaceC19480h0)) {
            while (i15 < list.size()) {
                this.f64493a.mo54087U0(i14, list.get(i15));
                i15++;
            }
        } else {
            InterfaceC19480h0 interfaceC19480h0 = (InterfaceC19480h0) list;
            while (i15 < list.size()) {
                m54523V(i14, interfaceC19480h0.mo54259h(i15));
                i15++;
            }
        }
    }

    @Override // com.google.protobuf.InterfaceC19526w1
    /* renamed from: w */
    public void mo54546w(int i14, long j14) throws IOException {
        this.f64493a.m54081O0(i14, j14);
    }

    @Override // com.google.protobuf.InterfaceC19526w1
    /* renamed from: x */
    public void mo54547x(int i14, List<Long> list, boolean z14) throws IOException {
        int i15 = 0;
        if (!z14) {
            while (i15 < list.size()) {
                this.f64493a.m54085S0(i14, list.get(i15).longValue());
                i15++;
            }
            return;
        }
        this.f64493a.mo54089W0(i14, 2);
        int iM54031S = 0;
        for (int i16 = 0; i16 < list.size(); i16++) {
            iM54031S += CodedOutputStream.m54031S(list.get(i16).longValue());
        }
        this.f64493a.mo54091Y0(iM54031S);
        while (i15 < list.size()) {
            this.f64493a.m54086T0(list.get(i15).longValue());
            i15++;
        }
    }

    @Override // com.google.protobuf.InterfaceC19526w1
    /* renamed from: y */
    public void mo54548y(int i14, List<Integer> list, boolean z14) throws IOException {
        int i15 = 0;
        if (!z14) {
            while (i15 < list.size()) {
                this.f64493a.m54109s0(i14, list.get(i15).intValue());
                i15++;
            }
            return;
        }
        this.f64493a.mo54089W0(i14, 2);
        int iM54053m = 0;
        for (int i16 = 0; i16 < list.size(); i16++) {
            iM54053m += CodedOutputStream.m54053m(list.get(i16).intValue());
        }
        this.f64493a.mo54091Y0(iM54053m);
        while (i15 < list.size()) {
            this.f64493a.m54110t0(list.get(i15).intValue());
            i15++;
        }
    }

    @Override // com.google.protobuf.InterfaceC19526w1
    /* renamed from: z */
    public void mo54549z(int i14, double d14) throws IOException {
        this.f64493a.m54107q0(i14, d14);
    }
}
