package com.google.protobuf;

import com.google.protobuf.InterfaceC19526w1;
import java.io.IOException;
import java.util.Arrays;

/* compiled from: UnknownFieldSetLite.java */
/* renamed from: com.google.protobuf.q1 */
/* loaded from: classes11.dex */
public final class C19508q1 {

    /* renamed from: f */
    public static final C19508q1 f64552f = new C19508q1(0, new int[0], new Object[0], false);

    /* renamed from: a */
    public int f64553a;

    /* renamed from: b */
    public int[] f64554b;

    /* renamed from: c */
    public Object[] f64555c;

    /* renamed from: d */
    public int f64556d;

    /* renamed from: e */
    public boolean f64557e;

    public C19508q1() {
        this(0, new int[8], new Object[8], true);
    }

    /* renamed from: c */
    public static C19508q1 m54725c() {
        return f64552f;
    }

    /* renamed from: f */
    public static int m54726f(int[] iArr, int i14) {
        int i15 = 17;
        for (int i16 = 0; i16 < i14; i16++) {
            i15 = (i15 * 31) + iArr[i16];
        }
        return i15;
    }

    /* renamed from: g */
    public static int m54727g(Object[] objArr, int i14) {
        int iHashCode = 17;
        for (int i15 = 0; i15 < i14; i15++) {
            iHashCode = (iHashCode * 31) + objArr[i15].hashCode();
        }
        return iHashCode;
    }

    /* renamed from: n */
    public static C19508q1 m54728n(C19508q1 c19508q1, C19508q1 c19508q12) {
        int i14 = c19508q1.f64553a + c19508q12.f64553a;
        int[] iArrCopyOf = Arrays.copyOf(c19508q1.f64554b, i14);
        System.arraycopy(c19508q12.f64554b, 0, iArrCopyOf, c19508q1.f64553a, c19508q12.f64553a);
        Object[] objArrCopyOf = Arrays.copyOf(c19508q1.f64555c, i14);
        System.arraycopy(c19508q12.f64555c, 0, objArrCopyOf, c19508q1.f64553a, c19508q12.f64553a);
        return new C19508q1(i14, iArrCopyOf, objArrCopyOf, true);
    }

    /* renamed from: o */
    public static C19508q1 m54729o() {
        return new C19508q1();
    }

    /* renamed from: p */
    public static boolean m54730p(Object[] objArr, Object[] objArr2, int i14) {
        for (int i15 = 0; i15 < i14; i15++) {
            if (!objArr[i15].equals(objArr2[i15])) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: s */
    public static boolean m54731s(int[] iArr, int[] iArr2, int i14) {
        for (int i15 = 0; i15 < i14; i15++) {
            if (iArr[i15] != iArr2[i15]) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: u */
    public static void m54732u(int i14, Object obj, InterfaceC19526w1 interfaceC19526w1) throws IOException {
        int iM55028a = C19523v1.m55028a(i14);
        int iM55029b = C19523v1.m55029b(i14);
        if (iM55029b == 0) {
            interfaceC19526w1.mo54505C(iM55028a, ((Long) obj).longValue());
            return;
        }
        if (iM55029b == 1) {
            interfaceC19526w1.mo54536m(iM55028a, ((Long) obj).longValue());
            return;
        }
        if (iM55029b == 2) {
            interfaceC19526w1.mo54512J(iM55028a, (AbstractC19479h) obj);
            return;
        }
        if (iM55029b != 3) {
            if (iM55029b != 5) {
                throw new RuntimeException(InvalidProtocolBufferException.m54137e());
            }
            interfaceC19526w1.mo54526c(iM55028a, ((Integer) obj).intValue());
        } else if (interfaceC19526w1.mo54504B() == InterfaceC19526w1.a.ASCENDING) {
            interfaceC19526w1.mo54539p(iM55028a);
            ((C19508q1) obj).m54746v(interfaceC19526w1);
            interfaceC19526w1.mo54541r(iM55028a);
        } else {
            interfaceC19526w1.mo54541r(iM55028a);
            ((C19508q1) obj).m54746v(interfaceC19526w1);
            interfaceC19526w1.mo54539p(iM55028a);
        }
    }

    /* renamed from: a */
    public void m54733a() {
        if (!this.f64557e) {
            throw new UnsupportedOperationException();
        }
    }

    /* renamed from: b */
    public final void m54734b(int i14) {
        int[] iArr = this.f64554b;
        if (i14 > iArr.length) {
            int i15 = this.f64553a;
            int i16 = i15 + (i15 / 2);
            if (i16 >= i14) {
                i14 = i16;
            }
            if (i14 < 8) {
                i14 = 8;
            }
            this.f64554b = Arrays.copyOf(iArr, i14);
            this.f64555c = Arrays.copyOf(this.f64555c, i14);
        }
    }

    /* renamed from: d */
    public int m54735d() {
        int iM54037Y;
        int i14 = this.f64556d;
        if (i14 != -1) {
            return i14;
        }
        int i15 = 0;
        for (int i16 = 0; i16 < this.f64553a; i16++) {
            int i17 = this.f64554b[i16];
            int iM55028a = C19523v1.m55028a(i17);
            int iM55029b = C19523v1.m55029b(i17);
            if (iM55029b == 0) {
                iM54037Y = CodedOutputStream.m54037Y(iM55028a, ((Long) this.f64555c[i16]).longValue());
            } else if (iM55029b == 1) {
                iM54037Y = CodedOutputStream.m54056p(iM55028a, ((Long) this.f64555c[i16]).longValue());
            } else if (iM55029b == 2) {
                iM54037Y = CodedOutputStream.m54047h(iM55028a, (AbstractC19479h) this.f64555c[i16]);
            } else if (iM55029b == 3) {
                iM54037Y = (CodedOutputStream.m54034V(iM55028a) * 2) + ((C19508q1) this.f64555c[i16]).m54735d();
            } else {
                if (iM55029b != 5) {
                    throw new IllegalStateException(InvalidProtocolBufferException.m54137e());
                }
                iM54037Y = CodedOutputStream.m54054n(iM55028a, ((Integer) this.f64555c[i16]).intValue());
            }
            i15 += iM54037Y;
        }
        this.f64556d = i15;
        return i15;
    }

    /* renamed from: e */
    public int m54736e() {
        int i14 = this.f64556d;
        if (i14 != -1) {
            return i14;
        }
        int iM54023K = 0;
        for (int i15 = 0; i15 < this.f64553a; i15++) {
            iM54023K += CodedOutputStream.m54023K(C19523v1.m55028a(this.f64554b[i15]), (AbstractC19479h) this.f64555c[i15]);
        }
        this.f64556d = iM54023K;
        return iM54023K;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C19508q1)) {
            return false;
        }
        C19508q1 c19508q1 = (C19508q1) obj;
        int i14 = this.f64553a;
        return i14 == c19508q1.f64553a && m54731s(this.f64554b, c19508q1.f64554b, i14) && m54730p(this.f64555c, c19508q1.f64555c, this.f64553a);
    }

    /* renamed from: h */
    public void m54737h() {
        if (this.f64557e) {
            this.f64557e = false;
        }
    }

    public int hashCode() {
        int i14 = this.f64553a;
        return ((((527 + i14) * 31) + m54726f(this.f64554b, i14)) * 31) + m54727g(this.f64555c, this.f64553a);
    }

    /* renamed from: i */
    public boolean m54738i(int i14, AbstractC19482i abstractC19482i) throws IOException {
        m54733a();
        int iM55028a = C19523v1.m55028a(i14);
        int iM55029b = C19523v1.m55029b(i14);
        if (iM55029b == 0) {
            m54744r(i14, Long.valueOf(abstractC19482i.mo54381y()));
            return true;
        }
        if (iM55029b == 1) {
            m54744r(i14, Long.valueOf(abstractC19482i.mo54378v()));
            return true;
        }
        if (iM55029b == 2) {
            m54744r(i14, abstractC19482i.mo54374r());
            return true;
        }
        if (iM55029b == 3) {
            C19508q1 c19508q1 = new C19508q1();
            c19508q1.m54739j(abstractC19482i);
            abstractC19482i.mo54367a(C19523v1.m55030c(iM55028a, 4));
            m54744r(i14, c19508q1);
            return true;
        }
        if (iM55029b == 4) {
            return false;
        }
        if (iM55029b != 5) {
            throw InvalidProtocolBufferException.m54137e();
        }
        m54744r(i14, Integer.valueOf(abstractC19482i.mo54377u()));
        return true;
    }

    /* renamed from: j */
    public final C19508q1 m54739j(AbstractC19482i abstractC19482i) throws IOException {
        int iMo54362G;
        do {
            iMo54362G = abstractC19482i.mo54362G();
            if (iMo54362G == 0) {
                break;
            }
        } while (m54738i(iMo54362G, abstractC19482i));
        return this;
    }

    /* renamed from: k */
    public C19508q1 m54740k(C19508q1 c19508q1) {
        if (c19508q1.equals(m54725c())) {
            return this;
        }
        m54733a();
        int i14 = this.f64553a + c19508q1.f64553a;
        m54734b(i14);
        System.arraycopy(c19508q1.f64554b, 0, this.f64554b, this.f64553a, c19508q1.f64553a);
        System.arraycopy(c19508q1.f64555c, 0, this.f64555c, this.f64553a, c19508q1.f64553a);
        this.f64553a = i14;
        return this;
    }

    /* renamed from: l */
    public C19508q1 m54741l(int i14, AbstractC19479h abstractC19479h) {
        m54733a();
        if (i14 == 0) {
            throw new IllegalArgumentException("Zero is not a valid field number.");
        }
        m54744r(C19523v1.m55030c(i14, 2), abstractC19479h);
        return this;
    }

    /* renamed from: m */
    public C19508q1 m54742m(int i14, int i15) {
        m54733a();
        if (i14 == 0) {
            throw new IllegalArgumentException("Zero is not a valid field number.");
        }
        m54744r(C19523v1.m55030c(i14, 0), Long.valueOf(i15));
        return this;
    }

    /* renamed from: q */
    public final void m54743q(StringBuilder sb4, int i14) {
        for (int i15 = 0; i15 < this.f64553a; i15++) {
            C19519u0.m54883d(sb4, i14, String.valueOf(C19523v1.m55028a(this.f64554b[i15])), this.f64555c[i15]);
        }
    }

    /* renamed from: r */
    public void m54744r(int i14, Object obj) {
        m54733a();
        m54734b(this.f64553a + 1);
        int[] iArr = this.f64554b;
        int i15 = this.f64553a;
        iArr[i15] = i14;
        this.f64555c[i15] = obj;
        this.f64553a = i15 + 1;
    }

    /* renamed from: t */
    public void m54745t(InterfaceC19526w1 interfaceC19526w1) throws IOException {
        if (interfaceC19526w1.mo54504B() == InterfaceC19526w1.a.DESCENDING) {
            for (int i14 = this.f64553a - 1; i14 >= 0; i14--) {
                interfaceC19526w1.mo54525b(C19523v1.m55028a(this.f64554b[i14]), this.f64555c[i14]);
            }
            return;
        }
        for (int i15 = 0; i15 < this.f64553a; i15++) {
            interfaceC19526w1.mo54525b(C19523v1.m55028a(this.f64554b[i15]), this.f64555c[i15]);
        }
    }

    /* renamed from: v */
    public void m54746v(InterfaceC19526w1 interfaceC19526w1) throws IOException {
        if (this.f64553a == 0) {
            return;
        }
        if (interfaceC19526w1.mo54504B() == InterfaceC19526w1.a.ASCENDING) {
            for (int i14 = 0; i14 < this.f64553a; i14++) {
                m54732u(this.f64554b[i14], this.f64555c[i14], interfaceC19526w1);
            }
            return;
        }
        for (int i15 = this.f64553a - 1; i15 >= 0; i15--) {
            m54732u(this.f64554b[i15], this.f64555c[i15], interfaceC19526w1);
        }
    }

    public C19508q1(int i14, int[] iArr, Object[] objArr, boolean z14) {
        this.f64556d = -1;
        this.f64553a = i14;
        this.f64554b = iArr;
        this.f64555c = objArr;
        this.f64557e = z14;
    }
}
