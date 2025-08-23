package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.C19245j0;
import com.google.crypto.tink.shaded.protobuf.C19270r1;
import com.google.crypto.tink.shaded.protobuf.InterfaceC19273s1;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* compiled from: CodedOutputStreamWriter.java */
/* renamed from: com.google.crypto.tink.shaded.protobuf.l */
/* loaded from: classes10.dex */
public final class C19250l implements InterfaceC19273s1 {

    /* renamed from: a */
    public final CodedOutputStream f63569a;

    /* compiled from: CodedOutputStreamWriter.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.l$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f63570a;

        static {
            int[] iArr = new int[C19270r1.b.values().length];
            f63570a = iArr;
            try {
                iArr[C19270r1.b.f63633m.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f63570a[C19270r1.b.f63632l.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f63570a[C19270r1.b.f63630j.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f63570a[C19270r1.b.f63640t.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f63570a[C19270r1.b.f63642v.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f63570a[C19270r1.b.f63638r.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f63570a[C19270r1.b.f63631k.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f63570a[C19270r1.b.f63628h.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f63570a[C19270r1.b.f63641u.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f63570a[C19270r1.b.f63643w.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f63570a[C19270r1.b.f63629i.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f63570a[C19270r1.b.f63634n.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    public C19250l(CodedOutputStream codedOutputStream) {
        CodedOutputStream codedOutputStream2 = (CodedOutputStream) C19218a0.m52413b(codedOutputStream, "output");
        this.f63569a = codedOutputStream2;
        codedOutputStream2.f63427a = this;
    }

    /* renamed from: P */
    public static C19250l m52811P(CodedOutputStream codedOutputStream) {
        C19250l c19250l = codedOutputStream.f63427a;
        return c19250l != null ? c19250l : new C19250l(codedOutputStream);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19273s1
    /* renamed from: A */
    public void mo52812A(int i14, List<Long> list, boolean z14) throws IOException {
        int i15 = 0;
        if (!z14) {
            while (i15 < list.size()) {
                this.f63569a.m52350F0(i14, list.get(i15).longValue());
                i15++;
            }
            return;
        }
        this.f63569a.mo52357M0(i14, 2);
        int iM52305N = 0;
        for (int i16 = 0; i16 < list.size(); i16++) {
            iM52305N += CodedOutputStream.m52305N(list.get(i16).longValue());
        }
        this.f63569a.mo52359O0(iM52305N);
        while (i15 < list.size()) {
            this.f63569a.m52351G0(list.get(i15).longValue());
            i15++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19273s1
    /* renamed from: B */
    public InterfaceC19273s1.a mo52813B() {
        return InterfaceC19273s1.a.ASCENDING;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19273s1
    /* renamed from: C */
    public void mo52814C(int i14, long j14) throws IOException {
        this.f63569a.m52385y0(i14, j14);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19273s1
    /* renamed from: D */
    public void mo52815D(int i14, List<Integer> list, boolean z14) throws IOException {
        int i15 = 0;
        if (!z14) {
            while (i15 < list.size()) {
                this.f63569a.m52348D0(i14, list.get(i15).intValue());
                i15++;
            }
            return;
        }
        this.f63569a.mo52357M0(i14, 2);
        int iM52303L = 0;
        for (int i16 = 0; i16 < list.size(); i16++) {
            iM52303L += CodedOutputStream.m52303L(list.get(i16).intValue());
        }
        this.f63569a.mo52359O0(iM52303L);
        while (i15 < list.size()) {
            this.f63569a.m52349E0(list.get(i15).intValue());
            i15++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19273s1
    /* renamed from: E */
    public void mo52816E(int i14, List<Boolean> list, boolean z14) throws IOException {
        int i15 = 0;
        if (!z14) {
            while (i15 < list.size()) {
                this.f63569a.mo52368h0(i14, list.get(i15).booleanValue());
                i15++;
            }
            return;
        }
        this.f63569a.mo52357M0(i14, 2);
        int iM52322e = 0;
        for (int i16 = 0; i16 < list.size(); i16++) {
            iM52322e += CodedOutputStream.m52322e(list.get(i16).booleanValue());
        }
        this.f63569a.mo52359O0(iM52322e);
        while (i15 < list.size()) {
            this.f63569a.m52369i0(list.get(i15).booleanValue());
            i15++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19273s1
    /* renamed from: F */
    public void mo52817F(int i14, float f14) throws IOException {
        this.f63569a.m52379s0(i14, f14);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19273s1
    /* renamed from: G */
    public void mo52818G(int i14, int i15) throws IOException {
        this.f63569a.m52373m0(i14, i15);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19273s1
    /* renamed from: H */
    public void mo52819H(int i14, List<Long> list, boolean z14) throws IOException {
        int i15 = 0;
        if (!z14) {
            while (i15 < list.size()) {
                this.f63569a.m52385y0(i14, list.get(i15).longValue());
                i15++;
            }
            return;
        }
        this.f63569a.mo52357M0(i14, 2);
        int iM52343y = 0;
        for (int i16 = 0; i16 < list.size(); i16++) {
            iM52343y += CodedOutputStream.m52343y(list.get(i16).longValue());
        }
        this.f63569a.mo52359O0(iM52343y);
        while (i15 < list.size()) {
            this.f63569a.m52386z0(list.get(i15).longValue());
            i15++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19273s1
    /* renamed from: I */
    public void mo52820I(int i14, int i15) throws IOException {
        this.f63569a.m52352H0(i14, i15);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19273s1
    /* renamed from: J */
    public <K, V> void mo52821J(int i14, C19245j0.a<K, V> aVar, Map<K, V> map) throws IOException {
        if (this.f63569a.m52365c0()) {
            m52827Q(i14, aVar, map);
            return;
        }
        for (Map.Entry<K, V> entry : map.entrySet()) {
            this.f63569a.mo52357M0(i14, 2);
            this.f63569a.mo52359O0(C19245j0.m52782b(aVar, entry.getKey(), entry.getValue()));
            C19245j0.m52783d(this.f63569a, aVar, entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19273s1
    /* renamed from: K */
    public void mo52822K(int i14, Object obj, InterfaceC19234f1 interfaceC19234f1) throws IOException {
        this.f63569a.m52381u0(i14, (InterfaceC19266q0) obj, interfaceC19234f1);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19273s1
    /* renamed from: L */
    public void mo52823L(int i14, List<?> list, InterfaceC19234f1 interfaceC19234f1) throws IOException {
        for (int i15 = 0; i15 < list.size(); i15++) {
            mo52824M(i14, list.get(i15), interfaceC19234f1);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19273s1
    /* renamed from: M */
    public void mo52824M(int i14, Object obj, InterfaceC19234f1 interfaceC19234f1) throws IOException {
        this.f63569a.mo52345A0(i14, (InterfaceC19266q0) obj, interfaceC19234f1);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19273s1
    /* renamed from: N */
    public void mo52825N(int i14, List<?> list, InterfaceC19234f1 interfaceC19234f1) throws IOException {
        for (int i15 = 0; i15 < list.size(); i15++) {
            mo52822K(i14, list.get(i15), interfaceC19234f1);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19273s1
    /* renamed from: O */
    public void mo52826O(int i14, AbstractC19241i abstractC19241i) throws IOException {
        this.f63569a.mo52370j0(i14, abstractC19241i);
    }

    /* renamed from: Q */
    public final <K, V> void m52827Q(int i14, C19245j0.a<K, V> aVar, Map<K, V> map) throws IOException {
        int[] iArr = a.f63570a;
        throw null;
    }

    /* renamed from: R */
    public final void m52828R(int i14, Object obj) throws IOException {
        if (obj instanceof String) {
            this.f63569a.mo52356L0(i14, (String) obj);
        } else {
            this.f63569a.mo52370j0(i14, (AbstractC19241i) obj);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19273s1
    /* renamed from: a */
    public void mo52829a(int i14, List<Float> list, boolean z14) throws IOException {
        int i15 = 0;
        if (!z14) {
            while (i15 < list.size()) {
                this.f63569a.m52379s0(i14, list.get(i15).floatValue());
                i15++;
            }
            return;
        }
        this.f63569a.mo52357M0(i14, 2);
        int iM52336r = 0;
        for (int i16 = 0; i16 < list.size(); i16++) {
            iM52336r += CodedOutputStream.m52336r(list.get(i16).floatValue());
        }
        this.f63569a.mo52359O0(iM52336r);
        while (i15 < list.size()) {
            this.f63569a.m52380t0(list.get(i15).floatValue());
            i15++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19273s1
    /* renamed from: b */
    public final void mo52830b(int i14, Object obj) throws IOException {
        if (obj instanceof AbstractC19241i) {
            this.f63569a.mo52347C0(i14, (AbstractC19241i) obj);
        } else {
            this.f63569a.mo52346B0(i14, (InterfaceC19266q0) obj);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19273s1
    /* renamed from: c */
    public void mo52831c(int i14, int i15) throws IOException {
        this.f63569a.mo52375o0(i14, i15);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19273s1
    /* renamed from: d */
    public void mo52832d(int i14, String str) throws IOException {
        this.f63569a.mo52356L0(i14, str);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19273s1
    /* renamed from: e */
    public void mo52833e(int i14, long j14) throws IOException {
        this.f63569a.mo52360P0(i14, j14);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19273s1
    /* renamed from: f */
    public void mo52834f(int i14, List<Integer> list, boolean z14) throws IOException {
        int i15 = 0;
        if (!z14) {
            while (i15 < list.size()) {
                this.f63569a.mo52383w0(i14, list.get(i15).intValue());
                i15++;
            }
            return;
        }
        this.f63569a.mo52357M0(i14, 2);
        int iM52341w = 0;
        for (int i16 = 0; i16 < list.size(); i16++) {
            iM52341w += CodedOutputStream.m52341w(list.get(i16).intValue());
        }
        this.f63569a.mo52359O0(iM52341w);
        while (i15 < list.size()) {
            this.f63569a.mo52384x0(list.get(i15).intValue());
            i15++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19273s1
    /* renamed from: g */
    public void mo52835g(int i14, int i15) throws IOException {
        this.f63569a.mo52383w0(i14, i15);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19273s1
    /* renamed from: h */
    public void mo52836h(int i14, List<Integer> list, boolean z14) throws IOException {
        int i15 = 0;
        if (!z14) {
            while (i15 < list.size()) {
                this.f63569a.mo52375o0(i14, list.get(i15).intValue());
                i15++;
            }
            return;
        }
        this.f63569a.mo52357M0(i14, 2);
        int iM52332n = 0;
        for (int i16 = 0; i16 < list.size(); i16++) {
            iM52332n += CodedOutputStream.m52332n(list.get(i16).intValue());
        }
        this.f63569a.mo52359O0(iM52332n);
        while (i15 < list.size()) {
            this.f63569a.mo52376p0(list.get(i15).intValue());
            i15++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19273s1
    /* renamed from: i */
    public void mo52837i(int i14, List<Integer> list, boolean z14) throws IOException {
        int i15 = 0;
        if (!z14) {
            while (i15 < list.size()) {
                this.f63569a.mo52358N0(i14, list.get(i15).intValue());
                i15++;
            }
            return;
        }
        this.f63569a.mo52357M0(i14, 2);
        int iM52314W = 0;
        for (int i16 = 0; i16 < list.size(); i16++) {
            iM52314W += CodedOutputStream.m52314W(list.get(i16).intValue());
        }
        this.f63569a.mo52359O0(iM52314W);
        while (i15 < list.size()) {
            this.f63569a.mo52359O0(list.get(i15).intValue());
            i15++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19273s1
    /* renamed from: j */
    public void mo52838j(int i14, long j14) throws IOException {
        this.f63569a.m52354J0(i14, j14);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19273s1
    /* renamed from: k */
    public void mo52839k(int i14, int i15) throws IOException {
        this.f63569a.mo52358N0(i14, i15);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19273s1
    /* renamed from: l */
    public void mo52840l(int i14, List<Long> list, boolean z14) throws IOException {
        int i15 = 0;
        if (!z14) {
            while (i15 < list.size()) {
                this.f63569a.mo52360P0(i14, list.get(i15).longValue());
                i15++;
            }
            return;
        }
        this.f63569a.mo52357M0(i14, 2);
        int iM52316Y = 0;
        for (int i16 = 0; i16 < list.size(); i16++) {
            iM52316Y += CodedOutputStream.m52316Y(list.get(i16).longValue());
        }
        this.f63569a.mo52359O0(iM52316Y);
        while (i15 < list.size()) {
            this.f63569a.mo52361Q0(list.get(i15).longValue());
            i15++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19273s1
    /* renamed from: m */
    public void mo52841m(int i14, long j14) throws IOException {
        this.f63569a.mo52377q0(i14, j14);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19273s1
    /* renamed from: n */
    public void mo52842n(int i14, boolean z14) throws IOException {
        this.f63569a.mo52368h0(i14, z14);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19273s1
    /* renamed from: o */
    public void mo52843o(int i14, int i15) throws IOException {
        this.f63569a.m52348D0(i14, i15);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19273s1
    /* renamed from: p */
    public void mo52844p(int i14) throws IOException {
        this.f63569a.mo52357M0(i14, 3);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19273s1
    /* renamed from: q */
    public void mo52845q(int i14, List<Long> list, boolean z14) throws IOException {
        int i15 = 0;
        if (!z14) {
            while (i15 < list.size()) {
                this.f63569a.mo52377q0(i14, list.get(i15).longValue());
                i15++;
            }
            return;
        }
        this.f63569a.mo52357M0(i14, 2);
        int iM52334p = 0;
        for (int i16 = 0; i16 < list.size(); i16++) {
            iM52334p += CodedOutputStream.m52334p(list.get(i16).longValue());
        }
        this.f63569a.mo52359O0(iM52334p);
        while (i15 < list.size()) {
            this.f63569a.mo52378r0(list.get(i15).longValue());
            i15++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19273s1
    /* renamed from: r */
    public void mo52846r(int i14) throws IOException {
        this.f63569a.mo52357M0(i14, 4);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19273s1
    /* renamed from: s */
    public void mo52847s(int i14, List<Integer> list, boolean z14) throws IOException {
        int i15 = 0;
        if (!z14) {
            while (i15 < list.size()) {
                this.f63569a.m52352H0(i14, list.get(i15).intValue());
                i15++;
            }
            return;
        }
        this.f63569a.mo52357M0(i14, 2);
        int iM52307P = 0;
        for (int i16 = 0; i16 < list.size(); i16++) {
            iM52307P += CodedOutputStream.m52307P(list.get(i16).intValue());
        }
        this.f63569a.mo52359O0(iM52307P);
        while (i15 < list.size()) {
            this.f63569a.m52353I0(list.get(i15).intValue());
            i15++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19273s1
    /* renamed from: t */
    public void mo52848t(int i14, List<Double> list, boolean z14) throws IOException {
        int i15 = 0;
        if (!z14) {
            while (i15 < list.size()) {
                this.f63569a.m52371k0(i14, list.get(i15).doubleValue());
                i15++;
            }
            return;
        }
        this.f63569a.mo52357M0(i14, 2);
        int iM52328j = 0;
        for (int i16 = 0; i16 < list.size(); i16++) {
            iM52328j += CodedOutputStream.m52328j(list.get(i16).doubleValue());
        }
        this.f63569a.mo52359O0(iM52328j);
        while (i15 < list.size()) {
            this.f63569a.m52372l0(list.get(i15).doubleValue());
            i15++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19273s1
    /* renamed from: u */
    public void mo52849u(int i14, List<AbstractC19241i> list) throws IOException {
        for (int i15 = 0; i15 < list.size(); i15++) {
            this.f63569a.mo52370j0(i14, list.get(i15));
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19273s1
    /* renamed from: v */
    public void mo52850v(int i14, List<String> list) throws IOException {
        int i15 = 0;
        if (!(list instanceof InterfaceC19233f0)) {
            while (i15 < list.size()) {
                this.f63569a.mo52356L0(i14, list.get(i15));
                i15++;
            }
        } else {
            InterfaceC19233f0 interfaceC19233f0 = (InterfaceC19233f0) list;
            while (i15 < list.size()) {
                m52828R(i14, interfaceC19233f0.mo52502h(i15));
                i15++;
            }
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19273s1
    /* renamed from: w */
    public void mo52851w(int i14, long j14) throws IOException {
        this.f63569a.m52350F0(i14, j14);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19273s1
    /* renamed from: x */
    public void mo52852x(int i14, List<Long> list, boolean z14) throws IOException {
        int i15 = 0;
        if (!z14) {
            while (i15 < list.size()) {
                this.f63569a.m52354J0(i14, list.get(i15).longValue());
                i15++;
            }
            return;
        }
        this.f63569a.mo52357M0(i14, 2);
        int iM52309R = 0;
        for (int i16 = 0; i16 < list.size(); i16++) {
            iM52309R += CodedOutputStream.m52309R(list.get(i16).longValue());
        }
        this.f63569a.mo52359O0(iM52309R);
        while (i15 < list.size()) {
            this.f63569a.m52355K0(list.get(i15).longValue());
            i15++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19273s1
    /* renamed from: y */
    public void mo52853y(int i14, List<Integer> list, boolean z14) throws IOException {
        int i15 = 0;
        if (!z14) {
            while (i15 < list.size()) {
                this.f63569a.m52373m0(i14, list.get(i15).intValue());
                i15++;
            }
            return;
        }
        this.f63569a.mo52357M0(i14, 2);
        int iM52330l = 0;
        for (int i16 = 0; i16 < list.size(); i16++) {
            iM52330l += CodedOutputStream.m52330l(list.get(i16).intValue());
        }
        this.f63569a.mo52359O0(iM52330l);
        while (i15 < list.size()) {
            this.f63569a.m52374n0(list.get(i15).intValue());
            i15++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19273s1
    /* renamed from: z */
    public void mo52854z(int i14, double d14) throws IOException {
        this.f63569a.m52371k0(i14, d14);
    }
}
