package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.InterfaceC3918r1;
import java.io.IOException;
import java.util.Arrays;

/* compiled from: UnknownFieldSetLite.java */
/* renamed from: androidx.datastore.preferences.protobuf.l1 */
/* loaded from: classes.dex */
public final class C3900l1 {

    /* renamed from: f */
    public static final C3900l1 f21614f = new C3900l1(0, new int[0], new Object[0], false);

    /* renamed from: a */
    public int f21615a;

    /* renamed from: b */
    public int[] f21616b;

    /* renamed from: c */
    public Object[] f21617c;

    /* renamed from: d */
    public int f21618d;

    /* renamed from: e */
    public boolean f21619e;

    public C3900l1() {
        this(0, new int[8], new Object[8], true);
    }

    /* renamed from: c */
    public static boolean m17541c(int[] iArr, int[] iArr2, int i14) {
        for (int i15 = 0; i15 < i14; i15++) {
            if (iArr[i15] != iArr2[i15]) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: d */
    public static boolean m17542d(Object[] objArr, Object[] objArr2, int i14) {
        for (int i15 = 0; i15 < i14; i15++) {
            if (!objArr[i15].equals(objArr2[i15])) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: e */
    public static C3900l1 m17543e() {
        return f21614f;
    }

    /* renamed from: h */
    public static int m17544h(int[] iArr, int i14) {
        int i15 = 17;
        for (int i16 = 0; i16 < i14; i16++) {
            i15 = (i15 * 31) + iArr[i16];
        }
        return i15;
    }

    /* renamed from: i */
    public static int m17545i(Object[] objArr, int i14) {
        int iHashCode = 17;
        for (int i15 = 0; i15 < i14; i15++) {
            iHashCode = (iHashCode * 31) + objArr[i15].hashCode();
        }
        return iHashCode;
    }

    /* renamed from: k */
    public static C3900l1 m17546k(C3900l1 c3900l1, C3900l1 c3900l12) {
        int i14 = c3900l1.f21615a + c3900l12.f21615a;
        int[] iArrCopyOf = Arrays.copyOf(c3900l1.f21616b, i14);
        System.arraycopy(c3900l12.f21616b, 0, iArrCopyOf, c3900l1.f21615a, c3900l12.f21615a);
        Object[] objArrCopyOf = Arrays.copyOf(c3900l1.f21617c, i14);
        System.arraycopy(c3900l12.f21617c, 0, objArrCopyOf, c3900l1.f21615a, c3900l12.f21615a);
        return new C3900l1(i14, iArrCopyOf, objArrCopyOf, true);
    }

    /* renamed from: l */
    public static C3900l1 m17547l() {
        return new C3900l1();
    }

    /* renamed from: p */
    public static void m17548p(int i14, Object obj, InterfaceC3918r1 interfaceC3918r1) throws IOException {
        int iM17704a = C3915q1.m17704a(i14);
        int iM17705b = C3915q1.m17705b(i14);
        if (iM17705b == 0) {
            interfaceC3918r1.mo17454C(iM17704a, ((Long) obj).longValue());
            return;
        }
        if (iM17705b == 1) {
            interfaceC3918r1.mo17485m(iM17704a, ((Long) obj).longValue());
            return;
        }
        if (iM17705b == 2) {
            interfaceC3918r1.mo17461J(iM17704a, (AbstractC3886h) obj);
            return;
        }
        if (iM17705b != 3) {
            if (iM17705b != 5) {
                throw new RuntimeException(InvalidProtocolBufferException.m17058d());
            }
            interfaceC3918r1.mo17475c(iM17704a, ((Integer) obj).intValue());
        } else if (interfaceC3918r1.mo17453B() == InterfaceC3918r1.a.ASCENDING) {
            interfaceC3918r1.mo17488p(iM17704a);
            ((C3900l1) obj).m17557q(interfaceC3918r1);
            interfaceC3918r1.mo17490r(iM17704a);
        } else {
            interfaceC3918r1.mo17490r(iM17704a);
            ((C3900l1) obj).m17557q(interfaceC3918r1);
            interfaceC3918r1.mo17488p(iM17704a);
        }
    }

    /* renamed from: a */
    public void m17549a() {
        if (!this.f21619e) {
            throw new UnsupportedOperationException();
        }
    }

    /* renamed from: b */
    public final void m17550b() {
        int i14 = this.f21615a;
        int[] iArr = this.f21616b;
        if (i14 == iArr.length) {
            int i15 = i14 + (i14 < 4 ? 8 : i14 >> 1);
            this.f21616b = Arrays.copyOf(iArr, i15);
            this.f21617c = Arrays.copyOf(this.f21617c, i15);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C3900l1)) {
            return false;
        }
        C3900l1 c3900l1 = (C3900l1) obj;
        int i14 = this.f21615a;
        return i14 == c3900l1.f21615a && m17541c(this.f21616b, c3900l1.f21616b, i14) && m17542d(this.f21617c, c3900l1.f21617c, this.f21615a);
    }

    /* renamed from: f */
    public int m17551f() {
        int iM16960Y;
        int i14 = this.f21618d;
        if (i14 != -1) {
            return i14;
        }
        int i15 = 0;
        for (int i16 = 0; i16 < this.f21615a; i16++) {
            int i17 = this.f21616b[i16];
            int iM17704a = C3915q1.m17704a(i17);
            int iM17705b = C3915q1.m17705b(i17);
            if (iM17705b == 0) {
                iM16960Y = CodedOutputStream.m16960Y(iM17704a, ((Long) this.f21617c[i16]).longValue());
            } else if (iM17705b == 1) {
                iM16960Y = CodedOutputStream.m16979o(iM17704a, ((Long) this.f21617c[i16]).longValue());
            } else if (iM17705b == 2) {
                iM16960Y = CodedOutputStream.m16969g(iM17704a, (AbstractC3886h) this.f21617c[i16]);
            } else if (iM17705b == 3) {
                iM16960Y = (CodedOutputStream.m16957V(iM17704a) * 2) + ((C3900l1) this.f21617c[i16]).m17551f();
            } else {
                if (iM17705b != 5) {
                    throw new IllegalStateException(InvalidProtocolBufferException.m17058d());
                }
                iM16960Y = CodedOutputStream.m16977m(iM17704a, ((Integer) this.f21617c[i16]).intValue());
            }
            i15 += iM16960Y;
        }
        this.f21618d = i15;
        return i15;
    }

    /* renamed from: g */
    public int m17552g() {
        int i14 = this.f21618d;
        if (i14 != -1) {
            return i14;
        }
        int iM16945J = 0;
        for (int i15 = 0; i15 < this.f21615a; i15++) {
            iM16945J += CodedOutputStream.m16945J(C3915q1.m17704a(this.f21616b[i15]), (AbstractC3886h) this.f21617c[i15]);
        }
        this.f21618d = iM16945J;
        return iM16945J;
    }

    public int hashCode() {
        int i14 = this.f21615a;
        return ((((527 + i14) * 31) + m17544h(this.f21616b, i14)) * 31) + m17545i(this.f21617c, this.f21615a);
    }

    /* renamed from: j */
    public void m17553j() {
        this.f21619e = false;
    }

    /* renamed from: m */
    public final void m17554m(StringBuilder sb4, int i14) {
        for (int i15 = 0; i15 < this.f21615a; i15++) {
            C3917r0.m17714c(sb4, i14, String.valueOf(C3915q1.m17704a(this.f21616b[i15])), this.f21617c[i15]);
        }
    }

    /* renamed from: n */
    public void m17555n(int i14, Object obj) {
        m17549a();
        m17550b();
        int[] iArr = this.f21616b;
        int i15 = this.f21615a;
        iArr[i15] = i14;
        this.f21617c[i15] = obj;
        this.f21615a = i15 + 1;
    }

    /* renamed from: o */
    public void m17556o(InterfaceC3918r1 interfaceC3918r1) throws IOException {
        if (interfaceC3918r1.mo17453B() == InterfaceC3918r1.a.DESCENDING) {
            for (int i14 = this.f21615a - 1; i14 >= 0; i14--) {
                interfaceC3918r1.mo17474b(C3915q1.m17704a(this.f21616b[i14]), this.f21617c[i14]);
            }
            return;
        }
        for (int i15 = 0; i15 < this.f21615a; i15++) {
            interfaceC3918r1.mo17474b(C3915q1.m17704a(this.f21616b[i15]), this.f21617c[i15]);
        }
    }

    /* renamed from: q */
    public void m17557q(InterfaceC3918r1 interfaceC3918r1) throws IOException {
        if (this.f21615a == 0) {
            return;
        }
        if (interfaceC3918r1.mo17453B() == InterfaceC3918r1.a.ASCENDING) {
            for (int i14 = 0; i14 < this.f21615a; i14++) {
                m17548p(this.f21616b[i14], this.f21617c[i14], interfaceC3918r1);
            }
            return;
        }
        for (int i15 = this.f21615a - 1; i15 >= 0; i15--) {
            m17548p(this.f21616b[i15], this.f21617c[i15], interfaceC3918r1);
        }
    }

    public C3900l1(int i14, int[] iArr, Object[] objArr, boolean z14) {
        this.f21618d = -1;
        this.f21615a = i14;
        this.f21616b = iArr;
        this.f21617c = objArr;
        this.f21619e = z14;
    }
}
