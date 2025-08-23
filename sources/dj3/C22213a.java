package dj3;

import bj3.AbstractC6657h;
import bj3.AbstractC6658i;
import bj3.C6650a;
import bj3.C6656g;
import bj3.EnumC6659j;
import dj3.C22214b;
import hj3.C32266j;
import java.io.IOException;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.math.BigInteger;

/* compiled from: FilteringParserDelegate.java */
/* renamed from: dj3.a */
/* loaded from: classes9.dex */
public class C22213a extends C32266j {

    /* renamed from: g */
    public C22214b f76753g;

    /* renamed from: h */
    public boolean f76754h;

    /* renamed from: i */
    public C22214b.a f76755i;

    /* renamed from: j */
    public EnumC6659j f76756j;

    /* renamed from: k */
    public EnumC6659j f76757k;

    /* renamed from: l */
    public C22215c f76758l;

    /* renamed from: m */
    public C22215c f76759m;

    /* renamed from: n */
    public C22214b f76760n;

    /* renamed from: o */
    public int f76761o;

    public C22213a(AbstractC6657h abstractC6657h, C22214b c22214b, C22214b.a aVar, boolean z14) {
        super(abstractC6657h);
        this.f76753g = c22214b;
        this.f76760n = c22214b;
        this.f76758l = C22215c.m65041o(c22214b);
        this.f76755i = aVar;
        this.f76754h = z14;
    }

    @Override // hj3.C32266j, bj3.AbstractC6657h
    @Deprecated
    /* renamed from: A */
    public final int mo28913A() {
        return mo28931h();
    }

    @Override // hj3.C32266j, bj3.AbstractC6657h
    /* renamed from: E0 */
    public int mo28914E0() throws IOException {
        return this.f121282f.mo28914E0();
    }

    @Override // hj3.C32266j, bj3.AbstractC6657h
    /* renamed from: I */
    public BigDecimal mo4105I() throws IOException {
        return this.f121282f.mo4105I();
    }

    @Override // hj3.C32266j, bj3.AbstractC6657h
    /* renamed from: J */
    public double mo4106J() throws IOException {
        return this.f121282f.mo4106J();
    }

    @Override // hj3.C32266j, bj3.AbstractC6657h
    /* renamed from: J0 */
    public int mo28915J0(int i14) throws IOException {
        return this.f121282f.mo28915J0(i14);
    }

    @Override // hj3.C32266j, bj3.AbstractC6657h
    /* renamed from: K0 */
    public long mo28916K0() throws IOException {
        return this.f121282f.mo28916K0();
    }

    @Override // hj3.C32266j, bj3.AbstractC6657h
    /* renamed from: L0 */
    public long mo28917L0(long j14) throws IOException {
        return this.f121282f.mo28917L0(j14);
    }

    @Override // hj3.C32266j, bj3.AbstractC6657h
    /* renamed from: N0 */
    public String mo28918N0() throws IOException {
        return this.f76756j == EnumC6659j.FIELD_NAME ? mo4122f() : this.f121282f.mo28918N0();
    }

    @Override // hj3.C32266j, bj3.AbstractC6657h
    /* renamed from: O */
    public Object mo4107O() throws IOException {
        return this.f121282f.mo4107O();
    }

    @Override // hj3.C32266j, bj3.AbstractC6657h
    /* renamed from: Q */
    public float mo4108Q() throws IOException {
        return this.f121282f.mo4108Q();
    }

    @Override // hj3.C32266j, bj3.AbstractC6657h
    /* renamed from: V0 */
    public String mo28919V0(String str) throws IOException {
        return this.f76756j == EnumC6659j.FIELD_NAME ? mo4122f() : this.f121282f.mo28919V0(str);
    }

    @Override // hj3.C32266j, bj3.AbstractC6657h
    /* renamed from: W0 */
    public boolean mo28920W0() {
        return this.f76756j != null;
    }

    @Override // hj3.C32266j, bj3.AbstractC6657h
    /* renamed from: Y */
    public int mo4111Y() throws IOException {
        return this.f121282f.mo4111Y();
    }

    @Override // hj3.C32266j, bj3.AbstractC6657h
    /* renamed from: Z */
    public long mo4113Z() throws IOException {
        return this.f121282f.mo4113Z();
    }

    @Override // hj3.C32266j, bj3.AbstractC6657h
    /* renamed from: Z0 */
    public boolean mo4114Z0() {
        if (this.f76756j == EnumC6659j.FIELD_NAME) {
            return false;
        }
        return this.f121282f.mo4114Z0();
    }

    @Override // hj3.C32266j, bj3.AbstractC6657h
    /* renamed from: b1 */
    public final boolean mo28923b1(EnumC6659j enumC6659j) {
        return this.f76756j == enumC6659j;
    }

    @Override // hj3.C32266j, bj3.AbstractC6657h
    /* renamed from: c0 */
    public AbstractC6657h.b mo4119c0() throws IOException {
        return this.f121282f.mo4119c0();
    }

    @Override // hj3.C32266j, bj3.AbstractC6657h
    /* renamed from: c1 */
    public boolean mo28924c1(int i14) {
        EnumC6659j enumC6659j = this.f76756j;
        return enumC6659j == null ? i14 == 0 : enumC6659j.m28959i() == i14;
    }

    @Override // hj3.C32266j, bj3.AbstractC6657h
    /* renamed from: e */
    public void mo28926e() {
        EnumC6659j enumC6659j = this.f76756j;
        if (enumC6659j != null) {
            this.f76757k = enumC6659j;
            this.f76756j = null;
        }
    }

    @Override // hj3.C32266j, bj3.AbstractC6657h
    /* renamed from: f */
    public String mo4122f() throws IOException {
        AbstractC6658i abstractC6658iM65028v1 = m65028v1();
        EnumC6659j enumC6659j = this.f76756j;
        if (enumC6659j != EnumC6659j.START_OBJECT && enumC6659j != EnumC6659j.START_ARRAY) {
            return abstractC6658iM65028v1.mo4160b();
        }
        AbstractC6658i abstractC6658iMo4162e = abstractC6658iM65028v1.mo4162e();
        if (abstractC6658iMo4162e == null) {
            return null;
        }
        return abstractC6658iMo4162e.mo4160b();
    }

    @Override // hj3.C32266j, bj3.AbstractC6657h
    /* renamed from: f1 */
    public boolean mo28928f1() {
        return this.f76756j == EnumC6659j.START_ARRAY;
    }

    @Override // hj3.C32266j, bj3.AbstractC6657h
    /* renamed from: g */
    public EnumC6659j mo28929g() {
        return this.f76756j;
    }

    @Override // hj3.C32266j, bj3.AbstractC6657h
    /* renamed from: g1 */
    public boolean mo28930g1() {
        return this.f76756j == EnumC6659j.START_OBJECT;
    }

    @Override // hj3.C32266j, bj3.AbstractC6657h
    /* renamed from: h */
    public final int mo28931h() {
        EnumC6659j enumC6659j = this.f76756j;
        if (enumC6659j == null) {
            return 0;
        }
        return enumC6659j.m28959i();
    }

    @Override // hj3.C32266j, bj3.AbstractC6657h
    /* renamed from: i0 */
    public Number mo4124i0() throws IOException {
        return this.f121282f.mo4124i0();
    }

    @Override // hj3.C32266j, bj3.AbstractC6657h
    /* renamed from: l */
    public BigInteger mo4126l() throws IOException {
        return this.f121282f.mo4126l();
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0179  */
    @Override // bj3.AbstractC6657h
    /* renamed from: l1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public bj3.EnumC6659j mo4128l1() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 524
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dj3.C22213a.mo4128l1():bj3.j");
    }

    @Override // hj3.C32266j, bj3.AbstractC6657h
    /* renamed from: m0 */
    public AbstractC6658i mo4129m0() {
        return m65028v1();
    }

    @Override // hj3.C32266j, bj3.AbstractC6657h
    /* renamed from: m1 */
    public EnumC6659j mo28936m1() throws IOException {
        EnumC6659j enumC6659jMo4128l1 = mo4128l1();
        return enumC6659jMo4128l1 == EnumC6659j.FIELD_NAME ? mo4128l1() : enumC6659jMo4128l1;
    }

    @Override // hj3.C32266j, bj3.AbstractC6657h
    /* renamed from: o0 */
    public short mo28938o0() throws IOException {
        return this.f121282f.mo28938o0();
    }

    @Override // hj3.C32266j, bj3.AbstractC6657h
    /* renamed from: p1 */
    public int mo4131p1(C6650a c6650a, OutputStream outputStream) throws IOException {
        return this.f121282f.mo4131p1(c6650a, outputStream);
    }

    @Override // hj3.C32266j, bj3.AbstractC6657h
    /* renamed from: q0 */
    public String mo4132q0() throws IOException {
        return this.f76756j == EnumC6659j.FIELD_NAME ? mo4122f() : this.f121282f.mo4132q0();
    }

    @Override // hj3.C32266j, bj3.AbstractC6657h
    /* renamed from: r */
    public byte[] mo4133r(C6650a c6650a) throws IOException {
        return this.f121282f.mo4133r(c6650a);
    }

    @Override // hj3.C32266j, bj3.AbstractC6657h
    /* renamed from: s */
    public byte mo28942s() throws IOException {
        return this.f121282f.mo28942s();
    }

    @Override // hj3.C32266j, bj3.AbstractC6657h
    /* renamed from: t0 */
    public char[] mo4134t0() throws IOException {
        return this.f76756j == EnumC6659j.FIELD_NAME ? mo4122f().toCharArray() : this.f121282f.mo4134t0();
    }

    @Override // bj3.AbstractC6657h
    /* renamed from: u1 */
    public AbstractC6657h mo28945u1() throws IOException {
        EnumC6659j enumC6659j = this.f76756j;
        if (enumC6659j == EnumC6659j.START_OBJECT || enumC6659j == EnumC6659j.START_ARRAY) {
            int i14 = 1;
            while (true) {
                EnumC6659j enumC6659jMo4128l1 = mo4128l1();
                if (enumC6659jMo4128l1 == null) {
                    break;
                }
                if (!enumC6659jMo4128l1.m28963q()) {
                    if (enumC6659jMo4128l1.m28962p() && i14 - 1 == 0) {
                        break;
                    }
                } else {
                    i14++;
                }
            }
        }
        return this;
    }

    /* renamed from: v1 */
    public AbstractC6658i m65028v1() {
        C22215c c22215c = this.f76759m;
        return c22215c != null ? c22215c : this.f76758l;
    }

    @Override // hj3.C32266j, bj3.AbstractC6657h
    /* renamed from: w0 */
    public int mo4136w0() throws IOException {
        return this.f76756j == EnumC6659j.FIELD_NAME ? mo4122f().length() : this.f121282f.mo4136w0();
    }

    /* renamed from: w1 */
    public final EnumC6659j m65029w1(C22215c c22215c) throws IOException {
        this.f76759m = c22215c;
        EnumC6659j enumC6659jM65050t = c22215c.m65050t();
        if (enumC6659jM65050t != null) {
            return enumC6659jM65050t;
        }
        while (c22215c != this.f76758l) {
            c22215c = this.f76759m.m65046p(c22215c);
            this.f76759m = c22215c;
            if (c22215c == null) {
                throw m28921a("Unexpected problem: chain of filtered context broken");
            }
            EnumC6659j enumC6659jM65050t2 = c22215c.m65050t();
            if (enumC6659jM65050t2 != null) {
                return enumC6659jM65050t2;
            }
        }
        throw m28921a("Internal error: failed to locate expected buffered tokens");
    }

    @Override // hj3.C32266j, bj3.AbstractC6657h
    /* renamed from: x */
    public C6656g mo4137x() {
        return this.f121282f.mo4137x();
    }

    /* renamed from: x1 */
    public final EnumC6659j m65030x1() throws IOException {
        C22214b c22214bM65043l;
        EnumC6659j enumC6659jM65031y1;
        EnumC6659j enumC6659jM65031y12;
        EnumC6659j enumC6659jM65031y13;
        while (true) {
            EnumC6659j enumC6659jMo4128l1 = this.f121282f.mo4128l1();
            if (enumC6659jMo4128l1 == null) {
                this.f76756j = enumC6659jMo4128l1;
                return enumC6659jMo4128l1;
            }
            int iM28959i = enumC6659jMo4128l1.m28959i();
            if (iM28959i != 1) {
                if (iM28959i != 2) {
                    if (iM28959i == 3) {
                        C22214b c22214b = this.f76760n;
                        C22214b c22214b2 = C22214b.f76762a;
                        if (c22214b == c22214b2) {
                            this.f76758l = this.f76758l.m65044m(c22214b, true);
                            this.f76756j = enumC6659jMo4128l1;
                            return enumC6659jMo4128l1;
                        }
                        if (c22214b == null) {
                            this.f121282f.mo28945u1();
                        } else {
                            C22214b c22214bM65043l2 = this.f76758l.m65043l(c22214b);
                            if (c22214bM65043l2 == null) {
                                this.f121282f.mo28945u1();
                            } else {
                                if (c22214bM65043l2 != c22214b2) {
                                    c22214bM65043l2 = c22214bM65043l2.m65035c();
                                }
                                this.f76760n = c22214bM65043l2;
                                if (c22214bM65043l2 == c22214b2) {
                                    this.f76758l = this.f76758l.m65044m(c22214bM65043l2, true);
                                    this.f76756j = enumC6659jMo4128l1;
                                    return enumC6659jMo4128l1;
                                }
                                if (c22214bM65043l2 != null && this.f76755i == C22214b.a.INCLUDE_NON_NULL) {
                                    this.f76758l = this.f76758l.m65044m(c22214bM65043l2, true);
                                    this.f76756j = enumC6659jMo4128l1;
                                    return enumC6659jMo4128l1;
                                }
                                C22215c c22215cM65044m = this.f76758l.m65044m(c22214bM65043l2, false);
                                this.f76758l = c22215cM65044m;
                                if (this.f76755i == C22214b.a.INCLUDE_ALL_AND_PATH && (enumC6659jM65031y12 = m65031y1(c22215cM65044m)) != null) {
                                    this.f76756j = enumC6659jM65031y12;
                                    return enumC6659jM65031y12;
                                }
                            }
                        }
                    } else if (iM28959i != 4) {
                        if (iM28959i != 5) {
                            C22214b c22214b3 = this.f76760n;
                            C22214b c22214b4 = C22214b.f76762a;
                            if (c22214b3 == c22214b4) {
                                this.f76756j = enumC6659jMo4128l1;
                                return enumC6659jMo4128l1;
                            }
                            if (c22214b3 != null && ((c22214bM65043l = this.f76758l.m65043l(c22214b3)) == c22214b4 || (c22214bM65043l != null && c22214bM65043l.m65040h(this.f121282f)))) {
                                if (m65032z1()) {
                                    this.f76756j = enumC6659jMo4128l1;
                                    return enumC6659jMo4128l1;
                                }
                            }
                        } else {
                            String strMo4138y = this.f121282f.mo4138y();
                            C22214b c22214bM65052v = this.f76758l.m65052v(strMo4138y);
                            C22214b c22214b5 = C22214b.f76762a;
                            if (c22214bM65052v == c22214b5) {
                                this.f76760n = c22214bM65052v;
                                this.f76756j = enumC6659jMo4128l1;
                                return enumC6659jMo4128l1;
                            }
                            if (c22214bM65052v == null) {
                                this.f121282f.mo4128l1();
                                this.f121282f.mo28945u1();
                            } else {
                                C22214b c22214bM65038f = c22214bM65052v.m65038f(strMo4138y);
                                if (c22214bM65038f == null) {
                                    this.f121282f.mo4128l1();
                                    this.f121282f.mo28945u1();
                                } else {
                                    this.f76760n = c22214bM65038f;
                                    if (c22214bM65038f == c22214b5) {
                                        if (!m65032z1()) {
                                            this.f121282f.mo4128l1();
                                            this.f121282f.mo28945u1();
                                        } else if (this.f76755i == C22214b.a.INCLUDE_ALL_AND_PATH) {
                                            this.f76756j = enumC6659jMo4128l1;
                                            return enumC6659jMo4128l1;
                                        }
                                    } else if (this.f76755i != C22214b.a.ONLY_INCLUDE_ALL && (enumC6659jM65031y1 = m65031y1(this.f76758l)) != null) {
                                        this.f76756j = enumC6659jM65031y1;
                                        return enumC6659jM65031y1;
                                    }
                                }
                            }
                        }
                    }
                }
                boolean zM65049s = this.f76758l.m65049s();
                C22214b c22214bM65047q = this.f76758l.m65047q();
                if (c22214bM65047q != null && c22214bM65047q != C22214b.f76762a) {
                    c22214bM65047q.m65034b();
                }
                C22215c c22215cMo4162e = this.f76758l.mo4162e();
                this.f76758l = c22215cMo4162e;
                this.f76760n = c22215cMo4162e.m65047q();
                if (zM65049s) {
                    this.f76756j = enumC6659jMo4128l1;
                    return enumC6659jMo4128l1;
                }
            } else {
                C22214b c22214b6 = this.f76760n;
                C22214b c22214b7 = C22214b.f76762a;
                if (c22214b6 == c22214b7) {
                    this.f76758l = this.f76758l.m65045n(c22214b6, true);
                    this.f76756j = enumC6659jMo4128l1;
                    return enumC6659jMo4128l1;
                }
                if (c22214b6 == null) {
                    this.f121282f.mo28945u1();
                } else {
                    C22214b c22214bM65043l3 = this.f76758l.m65043l(c22214b6);
                    if (c22214bM65043l3 == null) {
                        this.f121282f.mo28945u1();
                    } else {
                        if (c22214bM65043l3 != c22214b7) {
                            c22214bM65043l3 = c22214bM65043l3.m65036d();
                        }
                        this.f76760n = c22214bM65043l3;
                        if (c22214bM65043l3 == c22214b7) {
                            this.f76758l = this.f76758l.m65045n(c22214bM65043l3, true);
                            this.f76756j = enumC6659jMo4128l1;
                            return enumC6659jMo4128l1;
                        }
                        if (c22214bM65043l3 != null && this.f76755i == C22214b.a.INCLUDE_NON_NULL) {
                            this.f76758l = this.f76758l.m65045n(c22214bM65043l3, true);
                            this.f76756j = enumC6659jMo4128l1;
                            return enumC6659jMo4128l1;
                        }
                        C22215c c22215cM65045n = this.f76758l.m65045n(c22214bM65043l3, false);
                        this.f76758l = c22215cM65045n;
                        if (this.f76755i == C22214b.a.INCLUDE_ALL_AND_PATH && (enumC6659jM65031y13 = m65031y1(c22215cM65045n)) != null) {
                            this.f76756j = enumC6659jM65031y13;
                            return enumC6659jM65031y13;
                        }
                    }
                }
            }
        }
    }

    @Override // hj3.C32266j, bj3.AbstractC6657h
    /* renamed from: y */
    public String mo4138y() throws IOException {
        AbstractC6658i abstractC6658iM65028v1 = m65028v1();
        EnumC6659j enumC6659j = this.f76756j;
        if (enumC6659j != EnumC6659j.START_OBJECT && enumC6659j != EnumC6659j.START_ARRAY) {
            return abstractC6658iM65028v1.mo4160b();
        }
        AbstractC6658i abstractC6658iMo4162e = abstractC6658iM65028v1.mo4162e();
        if (abstractC6658iMo4162e == null) {
            return null;
        }
        return abstractC6658iMo4162e.mo4160b();
    }

    @Override // hj3.C32266j, bj3.AbstractC6657h
    /* renamed from: y0 */
    public int mo4139y0() throws IOException {
        if (this.f76756j == EnumC6659j.FIELD_NAME) {
            return 0;
        }
        return this.f121282f.mo4139y0();
    }

    /* renamed from: y1 */
    public final EnumC6659j m65031y1(C22215c c22215c) throws IOException {
        C22214b c22214bM65043l;
        while (true) {
            EnumC6659j enumC6659jMo4128l1 = this.f121282f.mo4128l1();
            if (enumC6659jMo4128l1 == null) {
                return enumC6659jMo4128l1;
            }
            int iM28959i = enumC6659jMo4128l1.m28959i();
            boolean z14 = false;
            if (iM28959i != 1) {
                if (iM28959i != 2) {
                    if (iM28959i == 3) {
                        C22214b c22214bM65043l2 = this.f76758l.m65043l(this.f76760n);
                        if (c22214bM65043l2 == null) {
                            this.f121282f.mo28945u1();
                        } else {
                            C22214b c22214b = C22214b.f76762a;
                            if (c22214bM65043l2 != c22214b) {
                                c22214bM65043l2 = c22214bM65043l2.m65035c();
                            }
                            this.f76760n = c22214bM65043l2;
                            if (c22214bM65043l2 == c22214b) {
                                this.f76758l = this.f76758l.m65044m(c22214bM65043l2, true);
                                return m65029w1(c22215c);
                            }
                            if (c22214bM65043l2 != null && this.f76755i == C22214b.a.INCLUDE_NON_NULL) {
                                this.f76758l = this.f76758l.m65044m(c22214bM65043l2, true);
                                return m65029w1(c22215c);
                            }
                            this.f76758l = this.f76758l.m65044m(c22214bM65043l2, false);
                        }
                    } else if (iM28959i != 4) {
                        if (iM28959i != 5) {
                            C22214b c22214b2 = this.f76760n;
                            C22214b c22214b3 = C22214b.f76762a;
                            if (c22214b2 == c22214b3) {
                                return m65029w1(c22215c);
                            }
                            if (c22214b2 != null && ((c22214bM65043l = this.f76758l.m65043l(c22214b2)) == c22214b3 || (c22214bM65043l != null && c22214bM65043l.m65040h(this.f121282f)))) {
                                if (m65032z1()) {
                                    return m65029w1(c22215c);
                                }
                            }
                        } else {
                            String strMo4138y = this.f121282f.mo4138y();
                            C22214b c22214bM65052v = this.f76758l.m65052v(strMo4138y);
                            C22214b c22214b4 = C22214b.f76762a;
                            if (c22214bM65052v == c22214b4) {
                                this.f76760n = c22214bM65052v;
                                return m65029w1(c22215c);
                            }
                            if (c22214bM65052v == null) {
                                this.f121282f.mo4128l1();
                                this.f121282f.mo28945u1();
                            } else {
                                C22214b c22214bM65038f = c22214bM65052v.m65038f(strMo4138y);
                                if (c22214bM65038f == null) {
                                    this.f121282f.mo4128l1();
                                    this.f121282f.mo28945u1();
                                } else {
                                    this.f76760n = c22214bM65038f;
                                    if (c22214bM65038f != c22214b4) {
                                        continue;
                                    } else {
                                        if (m65032z1()) {
                                            return m65029w1(c22215c);
                                        }
                                        this.f76760n = this.f76758l.m65052v(strMo4138y);
                                    }
                                }
                            }
                        }
                    }
                }
                C22214b c22214bM65047q = this.f76758l.m65047q();
                if (c22214bM65047q != null && c22214bM65047q != C22214b.f76762a) {
                    c22214bM65047q.m65034b();
                }
                C22215c c22215c2 = this.f76758l;
                if (c22215c2 == c22215c && c22215c2.m65049s()) {
                    z14 = true;
                }
                C22215c c22215cMo4162e = this.f76758l.mo4162e();
                this.f76758l = c22215cMo4162e;
                this.f76760n = c22215cMo4162e.m65047q();
                if (z14) {
                    return enumC6659jMo4128l1;
                }
            } else {
                C22214b c22214b5 = this.f76760n;
                C22214b c22214b6 = C22214b.f76762a;
                if (c22214b5 == c22214b6) {
                    this.f76758l = this.f76758l.m65045n(c22214b5, true);
                    return enumC6659jMo4128l1;
                }
                if (c22214b5 == null) {
                    this.f121282f.mo28945u1();
                } else {
                    C22214b c22214bM65043l3 = this.f76758l.m65043l(c22214b5);
                    if (c22214bM65043l3 == null) {
                        this.f121282f.mo28945u1();
                    } else {
                        if (c22214bM65043l3 != c22214b6) {
                            c22214bM65043l3 = c22214bM65043l3.m65036d();
                        }
                        this.f76760n = c22214bM65043l3;
                        if (c22214bM65043l3 == c22214b6) {
                            this.f76758l = this.f76758l.m65045n(c22214bM65043l3, true);
                            return m65029w1(c22215c);
                        }
                        if (c22214bM65043l3 != null && this.f76755i == C22214b.a.INCLUDE_NON_NULL) {
                            this.f76758l = this.f76758l.m65044m(c22214bM65043l3, true);
                            return m65029w1(c22215c);
                        }
                        this.f76758l = this.f76758l.m65045n(c22214bM65043l3, false);
                    }
                }
            }
        }
    }

    @Override // hj3.C32266j, bj3.AbstractC6657h
    /* renamed from: z */
    public EnumC6659j mo28946z() {
        return this.f76756j;
    }

    @Override // hj3.C32266j, bj3.AbstractC6657h
    /* renamed from: z0 */
    public C6656g mo4141z0() {
        return this.f121282f.mo4141z0();
    }

    /* renamed from: z1 */
    public final boolean m65032z1() throws IOException {
        int i14 = this.f76761o;
        if (i14 != 0 && !this.f76754h) {
            return false;
        }
        this.f76761o = i14 + 1;
        return true;
    }
}
