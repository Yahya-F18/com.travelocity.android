package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.InterfaceC19273s1;
import java.io.IOException;
import java.util.Arrays;

/* compiled from: UnknownFieldSetLite.java */
/* renamed from: com.google.crypto.tink.shaded.protobuf.m1 */
/* loaded from: classes10.dex */
public final class C19255m1 {

    /* renamed from: f */
    public static final C19255m1 f63574f = new C19255m1(0, new int[0], new Object[0], false);

    /* renamed from: a */
    public int f63575a;

    /* renamed from: b */
    public int[] f63576b;

    /* renamed from: c */
    public Object[] f63577c;

    /* renamed from: d */
    public int f63578d;

    /* renamed from: e */
    public boolean f63579e;

    public C19255m1() {
        this(0, new int[8], new Object[8], true);
    }

    /* renamed from: c */
    public static boolean m52897c(int[] iArr, int[] iArr2, int i14) {
        for (int i15 = 0; i15 < i14; i15++) {
            if (iArr[i15] != iArr2[i15]) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: d */
    public static boolean m52898d(Object[] objArr, Object[] objArr2, int i14) {
        for (int i15 = 0; i15 < i14; i15++) {
            if (!objArr[i15].equals(objArr2[i15])) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: e */
    public static C19255m1 m52899e() {
        return f63574f;
    }

    /* renamed from: h */
    public static int m52900h(int[] iArr, int i14) {
        int i15 = 17;
        for (int i16 = 0; i16 < i14; i16++) {
            i15 = (i15 * 31) + iArr[i16];
        }
        return i15;
    }

    /* renamed from: i */
    public static int m52901i(Object[] objArr, int i14) {
        int iHashCode = 17;
        for (int i15 = 0; i15 < i14; i15++) {
            iHashCode = (iHashCode * 31) + objArr[i15].hashCode();
        }
        return iHashCode;
    }

    /* renamed from: k */
    public static C19255m1 m52902k(C19255m1 c19255m1, C19255m1 c19255m12) {
        int i14 = c19255m1.f63575a + c19255m12.f63575a;
        int[] iArrCopyOf = Arrays.copyOf(c19255m1.f63576b, i14);
        System.arraycopy(c19255m12.f63576b, 0, iArrCopyOf, c19255m1.f63575a, c19255m12.f63575a);
        Object[] objArrCopyOf = Arrays.copyOf(c19255m1.f63577c, i14);
        System.arraycopy(c19255m12.f63577c, 0, objArrCopyOf, c19255m1.f63575a, c19255m12.f63575a);
        return new C19255m1(i14, iArrCopyOf, objArrCopyOf, true);
    }

    /* renamed from: l */
    public static C19255m1 m52903l() {
        return new C19255m1();
    }

    /* renamed from: p */
    public static void m52904p(int i14, Object obj, InterfaceC19273s1 interfaceC19273s1) throws IOException {
        int iM53059a = C19270r1.m53059a(i14);
        int iM53060b = C19270r1.m53060b(i14);
        if (iM53060b == 0) {
            interfaceC19273s1.mo52814C(iM53059a, ((Long) obj).longValue());
            return;
        }
        if (iM53060b == 1) {
            interfaceC19273s1.mo52841m(iM53059a, ((Long) obj).longValue());
            return;
        }
        if (iM53060b == 2) {
            interfaceC19273s1.mo52826O(iM53059a, (AbstractC19241i) obj);
            return;
        }
        if (iM53060b != 3) {
            if (iM53060b != 5) {
                throw new RuntimeException(InvalidProtocolBufferException.m52395d());
            }
            interfaceC19273s1.mo52831c(iM53059a, ((Integer) obj).intValue());
        } else if (interfaceC19273s1.mo52813B() == InterfaceC19273s1.a.ASCENDING) {
            interfaceC19273s1.mo52844p(iM53059a);
            ((C19255m1) obj).m52913q(interfaceC19273s1);
            interfaceC19273s1.mo52846r(iM53059a);
        } else {
            interfaceC19273s1.mo52846r(iM53059a);
            ((C19255m1) obj).m52913q(interfaceC19273s1);
            interfaceC19273s1.mo52844p(iM53059a);
        }
    }

    /* renamed from: a */
    public void m52905a() {
        if (!this.f63579e) {
            throw new UnsupportedOperationException();
        }
    }

    /* renamed from: b */
    public final void m52906b() {
        int i14 = this.f63575a;
        int[] iArr = this.f63576b;
        if (i14 == iArr.length) {
            int i15 = i14 + (i14 < 4 ? 8 : i14 >> 1);
            this.f63576b = Arrays.copyOf(iArr, i15);
            this.f63577c = Arrays.copyOf(this.f63577c, i15);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C19255m1)) {
            return false;
        }
        C19255m1 c19255m1 = (C19255m1) obj;
        int i14 = this.f63575a;
        return i14 == c19255m1.f63575a && m52897c(this.f63576b, c19255m1.f63576b, i14) && m52898d(this.f63577c, c19255m1.f63577c, this.f63575a);
    }

    /* renamed from: f */
    public int m52907f() {
        int iM52315X;
        int i14 = this.f63578d;
        if (i14 != -1) {
            return i14;
        }
        int i15 = 0;
        for (int i16 = 0; i16 < this.f63575a; i16++) {
            int i17 = this.f63576b[i16];
            int iM53059a = C19270r1.m53059a(i17);
            int iM53060b = C19270r1.m53060b(i17);
            if (iM53060b == 0) {
                iM52315X = CodedOutputStream.m52315X(iM53059a, ((Long) this.f63577c[i16]).longValue());
            } else if (iM53060b == 1) {
                iM52315X = CodedOutputStream.m52333o(iM53059a, ((Long) this.f63577c[i16]).longValue());
            } else if (iM53060b == 2) {
                iM52315X = CodedOutputStream.m52325g(iM53059a, (AbstractC19241i) this.f63577c[i16]);
            } else if (iM53060b == 3) {
                iM52315X = (CodedOutputStream.m52312U(iM53059a) * 2) + ((C19255m1) this.f63577c[i16]).m52907f();
            } else {
                if (iM53060b != 5) {
                    throw new IllegalStateException(InvalidProtocolBufferException.m52395d());
                }
                iM52315X = CodedOutputStream.m52331m(iM53059a, ((Integer) this.f63577c[i16]).intValue());
            }
            i15 += iM52315X;
        }
        this.f63578d = i15;
        return i15;
    }

    /* renamed from: g */
    public int m52908g() {
        int i14 = this.f63578d;
        if (i14 != -1) {
            return i14;
        }
        int iM52300I = 0;
        for (int i15 = 0; i15 < this.f63575a; i15++) {
            iM52300I += CodedOutputStream.m52300I(C19270r1.m53059a(this.f63576b[i15]), (AbstractC19241i) this.f63577c[i15]);
        }
        this.f63578d = iM52300I;
        return iM52300I;
    }

    public int hashCode() {
        int i14 = this.f63575a;
        return ((((527 + i14) * 31) + m52900h(this.f63576b, i14)) * 31) + m52901i(this.f63577c, this.f63575a);
    }

    /* renamed from: j */
    public void m52909j() {
        this.f63579e = false;
    }

    /* renamed from: m */
    public final void m52910m(StringBuilder sb4, int i14) {
        for (int i15 = 0; i15 < this.f63575a; i15++) {
            C19272s0.m53068c(sb4, i14, String.valueOf(C19270r1.m53059a(this.f63576b[i15])), this.f63577c[i15]);
        }
    }

    /* renamed from: n */
    public void m52911n(int i14, Object obj) {
        m52905a();
        m52906b();
        int[] iArr = this.f63576b;
        int i15 = this.f63575a;
        iArr[i15] = i14;
        this.f63577c[i15] = obj;
        this.f63575a = i15 + 1;
    }

    /* renamed from: o */
    public void m52912o(InterfaceC19273s1 interfaceC19273s1) throws IOException {
        if (interfaceC19273s1.mo52813B() == InterfaceC19273s1.a.DESCENDING) {
            for (int i14 = this.f63575a - 1; i14 >= 0; i14--) {
                interfaceC19273s1.mo52830b(C19270r1.m53059a(this.f63576b[i14]), this.f63577c[i14]);
            }
            return;
        }
        for (int i15 = 0; i15 < this.f63575a; i15++) {
            interfaceC19273s1.mo52830b(C19270r1.m53059a(this.f63576b[i15]), this.f63577c[i15]);
        }
    }

    /* renamed from: q */
    public void m52913q(InterfaceC19273s1 interfaceC19273s1) throws IOException {
        if (this.f63575a == 0) {
            return;
        }
        if (interfaceC19273s1.mo52813B() == InterfaceC19273s1.a.ASCENDING) {
            for (int i14 = 0; i14 < this.f63575a; i14++) {
                m52904p(this.f63576b[i14], this.f63577c[i14], interfaceC19273s1);
            }
            return;
        }
        for (int i15 = this.f63575a - 1; i15 >= 0; i15--) {
            m52904p(this.f63576b[i15], this.f63577c[i15], interfaceC19273s1);
        }
    }

    public C19255m1(int i14, int[] iArr, Object[] objArr, boolean z14) {
        this.f63578d = -1;
        this.f63575a = i14;
        this.f63576b = iArr;
        this.f63577c = objArr;
        this.f63579e = z14;
    }
}
