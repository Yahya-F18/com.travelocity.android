package p660v2;

import java.util.HashSet;
import p660v2.C77131e;
import p690w2.C78682b;

/* compiled from: VirtualLayout.java */
/* renamed from: v2.l */
/* loaded from: classes.dex */
public class C77138l extends C77136j {

    /* renamed from: N0 */
    public int f313465N0 = 0;

    /* renamed from: O0 */
    public int f313466O0 = 0;

    /* renamed from: P0 */
    public int f313467P0 = 0;

    /* renamed from: Q0 */
    public int f313468Q0 = 0;

    /* renamed from: R0 */
    public int f313469R0 = 0;

    /* renamed from: S0 */
    public int f313470S0 = 0;

    /* renamed from: T0 */
    public int f313471T0 = 0;

    /* renamed from: U0 */
    public int f313472U0 = 0;

    /* renamed from: V0 */
    public boolean f313473V0 = false;

    /* renamed from: W0 */
    public int f313474W0 = 0;

    /* renamed from: X0 */
    public int f313475X0 = 0;

    /* renamed from: Y0 */
    public C78682b.a f313476Y0 = new C78682b.a();

    /* renamed from: Z0 */
    public C78682b.b f313477Z0 = null;

    /* renamed from: A1 */
    public int m242167A1() {
        return this.f313466O0;
    }

    /* renamed from: B1 */
    public int m242168B1() {
        return this.f313471T0;
    }

    /* renamed from: C1 */
    public int m242169C1() {
        return this.f313472U0;
    }

    /* renamed from: D1 */
    public int m242170D1() {
        return this.f313465N0;
    }

    /* renamed from: F1 */
    public void m242171F1(C77131e c77131e, C77131e.b bVar, int i14, C77131e.b bVar2, int i15) {
        while (this.f313477Z0 == null && m241965L() != null) {
            this.f313477Z0 = ((C77132f) m241965L()).m242071L1();
        }
        C78682b.a aVar = this.f313476Y0;
        aVar.f322612a = bVar;
        aVar.f322613b = bVar2;
        aVar.f322614c = i14;
        aVar.f322615d = i15;
        this.f313477Z0.mo15710b(c77131e, aVar);
        c77131e.m242028m1(this.f313476Y0.f322616e);
        c77131e.m241970N0(this.f313476Y0.f322617f);
        c77131e.m241968M0(this.f313476Y0.f322619h);
        c77131e.m241948C0(this.f313476Y0.f322618g);
    }

    /* renamed from: G1 */
    public boolean m242172G1() {
        C77131e c77131e = this.f313322a0;
        C78682b.b bVarM242071L1 = c77131e != null ? ((C77132f) c77131e).m242071L1() : null;
        if (bVarM242071L1 == null) {
            return false;
        }
        for (int i14 = 0; i14 < this.f313463M0; i14++) {
            C77131e c77131e2 = this.f313462L0[i14];
            if (c77131e2 != null && !(c77131e2 instanceof C77134h)) {
                C77131e.b bVarM242047u = c77131e2.m242047u(0);
                C77131e.b bVarM242047u2 = c77131e2.m242047u(1);
                C77131e.b bVar = C77131e.b.MATCH_CONSTRAINT;
                if (bVarM242047u != bVar || c77131e2.f313365w == 1 || bVarM242047u2 != bVar || c77131e2.f313367x == 1) {
                    if (bVarM242047u == bVar) {
                        bVarM242047u = C77131e.b.WRAP_CONTENT;
                    }
                    if (bVarM242047u2 == bVar) {
                        bVarM242047u2 = C77131e.b.WRAP_CONTENT;
                    }
                    C78682b.a aVar = this.f313476Y0;
                    aVar.f322612a = bVarM242047u;
                    aVar.f322613b = bVarM242047u2;
                    aVar.f322614c = c77131e2.m241991Y();
                    this.f313476Y0.f322615d = c77131e2.m242053x();
                    bVarM242071L1.mo15710b(c77131e2, this.f313476Y0);
                    c77131e2.m242028m1(this.f313476Y0.f322616e);
                    c77131e2.m241970N0(this.f313476Y0.f322617f);
                    c77131e2.m241948C0(this.f313476Y0.f322618g);
                }
            }
        }
        return true;
    }

    /* renamed from: H1 */
    public boolean m242173H1() {
        return this.f313473V0;
    }

    /* renamed from: I1 */
    public void m242174I1(boolean z14) {
        this.f313473V0 = z14;
    }

    /* renamed from: J1 */
    public void m242175J1(int i14, int i15) {
        this.f313474W0 = i14;
        this.f313475X0 = i15;
    }

    /* renamed from: K1 */
    public void m242176K1(int i14) {
        this.f313467P0 = i14;
        this.f313465N0 = i14;
        this.f313468Q0 = i14;
        this.f313466O0 = i14;
        this.f313469R0 = i14;
        this.f313470S0 = i14;
    }

    /* renamed from: L1 */
    public void m242177L1(int i14) {
        this.f313466O0 = i14;
    }

    /* renamed from: M1 */
    public void m242178M1(int i14) {
        this.f313470S0 = i14;
    }

    /* renamed from: N1 */
    public void m242179N1(int i14) {
        this.f313467P0 = i14;
        this.f313471T0 = i14;
    }

    /* renamed from: O1 */
    public void m242180O1(int i14) {
        this.f313468Q0 = i14;
        this.f313472U0 = i14;
    }

    /* renamed from: P1 */
    public void m242181P1(int i14) {
        this.f313469R0 = i14;
        this.f313471T0 = i14;
        this.f313472U0 = i14;
    }

    /* renamed from: Q1 */
    public void m242182Q1(int i14) {
        this.f313465N0 = i14;
    }

    @Override // p660v2.C77136j, p660v2.InterfaceC77135i
    /* renamed from: c */
    public void mo242162c(C77132f c77132f) {
        m242184w1();
    }

    /* renamed from: v1 */
    public void m242183v1(boolean z14) {
        int i14 = this.f313469R0;
        if (i14 > 0 || this.f313470S0 > 0) {
            if (z14) {
                this.f313471T0 = this.f313470S0;
                this.f313472U0 = i14;
            } else {
                this.f313471T0 = i14;
                this.f313472U0 = this.f313470S0;
            }
        }
    }

    /* renamed from: w1 */
    public void m242184w1() {
        for (int i14 = 0; i14 < this.f313463M0; i14++) {
            C77131e c77131e = this.f313462L0[i14];
            if (c77131e != null) {
                c77131e.m241988W0(true);
            }
        }
    }

    /* renamed from: x1 */
    public boolean m242185x1(HashSet<C77131e> hashSet) {
        for (int i14 = 0; i14 < this.f313463M0; i14++) {
            if (hashSet.contains(this.f313462L0[i14])) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: y1 */
    public int m242186y1() {
        return this.f313475X0;
    }

    /* renamed from: z1 */
    public int m242187z1() {
        return this.f313474W0;
    }

    /* renamed from: E1 */
    public void mo242117E1(int i14, int i15, int i16, int i17) {
    }
}
