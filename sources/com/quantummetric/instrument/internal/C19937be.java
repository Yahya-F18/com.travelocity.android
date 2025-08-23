package com.quantummetric.instrument.internal;

import androidx.annotation.NonNull;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import com.expedia.flights.shared.FlightsConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingElement;
import java.util.HashMap;
import p165d1.C21063i;

/* renamed from: com.quantummetric.instrument.internal.be */
/* loaded from: classes11.dex */
public final class C19937be implements InterfaceC20017ea {

    /* renamed from: a */
    public C19937be f66941a;

    /* renamed from: b */
    public boolean f66942b;

    /* renamed from: c */
    int f66943c;

    /* renamed from: d */
    boolean f66944d;

    /* renamed from: e */
    public int f66945e;

    /* renamed from: f */
    public int f66946f;

    /* renamed from: g */
    public int f66947g;

    /* renamed from: h */
    public int f66948h;

    /* renamed from: i */
    public int f66949i;

    /* renamed from: j */
    public float f66950j;

    /* renamed from: k */
    public float f66951k;

    /* renamed from: l */
    int f66952l;

    /* renamed from: m */
    private int f66953m;

    /* renamed from: n */
    private int f66954n;

    /* renamed from: o */
    private boolean f66955o;

    /* renamed from: p */
    private C20001dm f66956p;

    public C19937be(InterfaceC3348w interfaceC3348w) {
        this(interfaceC3348w, (int[]) null);
        this.f66942b = true;
    }

    /* renamed from: k */
    private boolean m56480k() {
        if (this.f66950j != 1.0f || this.f66947g + this.f66948h + this.f66949i + this.f66951k != 0.0f) {
            return false;
        }
        C20001dm c20001dm = this.f66956p;
        return c20001dm == null || c20001dm.m57022a();
    }

    /* renamed from: l */
    private String m56481l() {
        return C19989da.m56874d(this.f66954n) + FlightsConstants.MINUS_OPERATOR + this.f66953m;
    }

    @Override // com.quantummetric.instrument.internal.InterfaceC20017ea
    /* renamed from: a */
    public final int mo56317a() {
        return this.f66945e;
    }

    @Override // com.quantummetric.instrument.internal.InterfaceC20017ea
    /* renamed from: b */
    public final int mo56323b() {
        return this.f66946f;
    }

    @Override // com.quantummetric.instrument.internal.InterfaceC20017ea
    /* renamed from: c */
    public final int mo56325c() {
        return this.f66948h;
    }

    @Override // com.quantummetric.instrument.internal.InterfaceC20017ea
    /* renamed from: d */
    public final int mo56327d() {
        return this.f66947g;
    }

    @Override // com.quantummetric.instrument.internal.InterfaceC20017ea
    /* renamed from: e */
    public final int mo56329e() {
        return this.f66949i;
    }

    @Override // com.quantummetric.instrument.internal.InterfaceC20017ea
    /* renamed from: f */
    public final float mo56331f() {
        return this.f66950j;
    }

    @Override // com.quantummetric.instrument.internal.InterfaceC20017ea
    /* renamed from: g */
    public final float mo56332g() {
        return this.f66951k;
    }

    @Override // com.quantummetric.instrument.internal.InterfaceC20017ea
    /* renamed from: h */
    public final C20001dm mo56333h() {
        if (this.f66956p == null) {
            this.f66956p = new C20001dm();
        }
        return this.f66956p;
    }

    @Override // com.quantummetric.instrument.internal.InterfaceC20017ea
    /* renamed from: i */
    public final boolean mo56334i() {
        return this.f66955o;
    }

    /* renamed from: j */
    public final void m56485j() {
        if (this.f66956p == null) {
            this.f66956p = new C20001dm();
        }
        C20001dm c20001dm = this.f66956p;
        if (c20001dm.m57023a(HeadingElement.JSON_PROPERTY_OVERFLOW)) {
            return;
        }
        c20001dm.m57009a(HeadingElement.JSON_PROPERTY_OVERFLOW, "hidden");
    }

    @NonNull
    public final String toString() {
        StringBuilder sb4 = new StringBuilder("[" + this.f66947g + "," + this.f66948h + ";w=" + this.f66945e + "h=" + this.f66946f + ";emp=" + m56480k() + ";root=" + this.f66942b);
        C19937be c19937be = this.f66941a;
        if (c19937be != null) {
            sb4.append(c19937be);
        }
        sb4.append("]");
        return sb4.toString();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C19937be(InterfaceC3348w interfaceC3348w, int[] iArr) {
        this(C20023g.m57274a(interfaceC3348w, false), iArr);
        C19985cy.m56806a().m56837w();
    }

    @Override // com.quantummetric.instrument.internal.InterfaceC20017ea
    /* renamed from: a */
    public final void mo56318a(float f14) {
        this.f66951k = f14;
    }

    public C19937be(C21063i c21063i, int[] iArr) {
        this.f66950j = 1.0f;
        if (c21063i != null) {
            this.f66947g = C20020ed.m57222b(c21063i.m61930o());
            this.f66948h = C20020ed.m57222b(c21063i.m61933r());
            this.f66945e = C20020ed.m57222b(c21063i.m61931p() - c21063i.m61930o());
            this.f66946f = C20020ed.m57222b(c21063i.m61924i() - c21063i.m61933r());
            this.f66943c = C19928ax.m56355a(c21063i);
            if (iArr != null) {
                this.f66947g -= iArr[0];
                this.f66948h -= iArr[1];
            }
        }
    }

    /* renamed from: a */
    public final void m56482a(int i14) {
        if (i14 > 0) {
            this.f66952l = i14;
        }
    }

    /* renamed from: a */
    public final void m56483a(C19928ax c19928ax) {
        ((C19949bq) c19928ax.f66776e).m56531a(0, c19928ax.f66817D);
        int i14 = 0;
        while (true) {
            C19949bq c19949bq = (C19949bq) c19928ax.f66776e;
            boolean z14 = (this.f66942b || this.m56480k()) ? false : true;
            this.f66944d = z14;
            if (z14) {
                if (!(c19928ax instanceof C19927aw)) {
                    c19928ax.f66790s = false;
                }
                i14++;
                this.f66953m = i14;
                c19949bq.m56531a(i14, c19928ax.f66817D);
                this.f66954n = c19949bq.f67041x.get().hashCode();
            }
            C19937be c19937be = this.f66941a;
            if (c19937be == null) {
                this.f66955o = true;
                return;
            }
            this = c19937be;
        }
    }

    /* renamed from: a */
    public static void m56479a(C20001dm c20001dm, C19937be c19937be) {
        do {
            if (c19937be.f66944d) {
                String strM56481l = c19937be.m56481l();
                c20001dm.m57008a((C20001dm) "<div style=\"");
                C19967cg.m56631a(c20001dm, c19937be);
                c20001dm.m57008a((C20001dm) "\" id=\"").m57008a((C20001dm) strM56481l);
                if (c19937be.f66955o) {
                    c20001dm.m57008a((C20001dm) "\" class=\"");
                    new C19996dh().m56902a(c20001dm, c19937be);
                }
                c20001dm.m57008a((C20001dm) "\">");
            }
            c19937be = c19937be.f66941a;
        } while (c19937be != null);
    }

    /* renamed from: a */
    public final void m56484a(HashMap<String, String> map) {
        do {
            if (this.f66944d) {
                C20001dm c20001dm = new C20001dm();
                C19967cg.m56631a(c20001dm, this);
                map.put(this.m56481l(), c20001dm.toString());
            }
            this = this.f66941a;
        } while (this != null);
    }
}
