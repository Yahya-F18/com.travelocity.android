package com.quantummetric.instrument.internal;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.quantummetric.instrument.internal.as */
/* loaded from: classes11.dex */
public abstract class AbstractC19923as implements InterfaceC20017ea {

    /* renamed from: A */
    private boolean f66771A;

    /* renamed from: a */
    protected boolean f66772a;

    /* renamed from: b */
    protected int f66773b;

    /* renamed from: c */
    protected List<AbstractC19923as> f66774c;

    /* renamed from: d */
    public String f66775d;

    /* renamed from: e */
    public AbstractC19924at f66776e;

    /* renamed from: f */
    public int f66777f;

    /* renamed from: g */
    public String f66778g;

    /* renamed from: h */
    public int f66779h;

    /* renamed from: i */
    public int f66780i;

    /* renamed from: j */
    public int f66781j;

    /* renamed from: k */
    public int f66782k;

    /* renamed from: l */
    int f66783l;

    /* renamed from: m */
    int f66784m;

    /* renamed from: n */
    public float f66785n;

    /* renamed from: o */
    float f66786o;

    /* renamed from: r */
    public boolean f66789r;

    /* renamed from: s */
    boolean f66790s;

    /* renamed from: t */
    float f66791t;

    /* renamed from: u */
    public boolean f66792u;

    /* renamed from: x */
    public boolean f66795x;

    /* renamed from: y */
    public boolean f66796y;

    /* renamed from: z */
    public boolean f66797z;

    /* renamed from: p */
    float f66787p = 1.0f;

    /* renamed from: q */
    float f66788q = 1.0f;

    /* renamed from: v */
    public C19996dh f66793v = new C19996dh();

    /* renamed from: w */
    C20001dm f66794w = new C20001dm();

    @Override // com.quantummetric.instrument.internal.InterfaceC20017ea
    /* renamed from: a */
    public final int mo56317a() {
        return this.f66781j;
    }

    /* renamed from: a */
    public abstract void mo56320a(C20001dm c20001dm);

    @Override // com.quantummetric.instrument.internal.InterfaceC20017ea
    /* renamed from: b */
    public final int mo56323b() {
        return this.f66782k;
    }

    @Override // com.quantummetric.instrument.internal.InterfaceC20017ea
    /* renamed from: c */
    public final int mo56325c() {
        return this.f66779h;
    }

    @Override // com.quantummetric.instrument.internal.InterfaceC20017ea
    /* renamed from: d */
    public final int mo56327d() {
        return this.f66780i;
    }

    @Override // com.quantummetric.instrument.internal.InterfaceC20017ea
    /* renamed from: e */
    public final int mo56329e() {
        return this.f66783l;
    }

    @Override // com.quantummetric.instrument.internal.InterfaceC20017ea
    /* renamed from: f */
    public final float mo56331f() {
        return this.f66785n;
    }

    @Override // com.quantummetric.instrument.internal.InterfaceC20017ea
    /* renamed from: g */
    public final float mo56332g() {
        return this.f66791t;
    }

    @Override // com.quantummetric.instrument.internal.InterfaceC20017ea
    /* renamed from: h */
    public final C20001dm mo56333h() {
        return this.f66794w;
    }

    @Override // com.quantummetric.instrument.internal.InterfaceC20017ea
    /* renamed from: i */
    public final boolean mo56334i() {
        return this.f66790s;
    }

    /* renamed from: j */
    public abstract void mo56335j();

    /* renamed from: k */
    public abstract void mo56336k();

    /* renamed from: n */
    public String mo56339n() {
        return "";
    }

    /* renamed from: o */
    public final String m56340o() {
        return new C20001dm().m57009a(C19994df.f67385Y, "100%").m57009a(C19994df.f67386Z, "100%").m57012a("visibility", C19994df.f67382V, C20020ed.m57232b(this.f66775d)).m57012a("object-fit", this.f66796y ? "scale-down" : this.f66797z ? "cover" : "", !C20020ed.m57232b(r0)).toString();
    }

    /* renamed from: p */
    public final boolean m56341p() {
        return this.f66772a;
    }

    /* renamed from: q */
    public final List<AbstractC19923as> m56342q() {
        return this.f66774c;
    }

    /* renamed from: r */
    public final boolean m56343r() {
        return this.f66771A;
    }

    /* renamed from: s */
    public final void m56344s() {
        C19996dh c19996dh = this.f66793v;
        if (c19996dh == null || this.f66776e == null) {
            return;
        }
        c19996dh.m56900a(this);
        this.f66776e.f66812o = this.f66793v;
    }

    /* renamed from: t */
    public final void m56345t() {
        C19996dh c19996dh = this.f66776e.f66812o;
        if (c19996dh == null) {
            m56344s();
        } else {
            this.f66793v = c19996dh;
            c19996dh.m56904b(this);
        }
    }

    @NonNull
    public String toString() {
        List<AbstractC19923as> list = this.f66774c;
        return getClass().getSimpleName() + " " + this.f66778g + " " + this.f66777f + " sidx:" + this.f66773b + " subs: " + (list != null ? list.toString() : "") + " f: " + this.f66779h + " " + this.f66780i + " " + this.f66781j + " " + this.f66782k;
    }

    @Override // com.quantummetric.instrument.internal.InterfaceC20017ea
    /* renamed from: a */
    public final void mo56318a(float f14) {
        this.f66791t = f14;
    }

    /* renamed from: b */
    public void mo56324b(C20001dm c20001dm) {
    }

    /* renamed from: c */
    public void mo56326c(C20001dm c20001dm) {
    }

    /* renamed from: d */
    public final void m56328d(C20001dm c20001dm) {
        AbstractC19924at abstractC19924at;
        if (!C20020ed.m57232b(this.f66775d) || (this instanceof C19928ax)) {
            if (this.f66771A && (abstractC19924at = this.f66776e) != null) {
                abstractC19924at.f66810m = (short) 1;
            }
            c20001dm.m57008a((C20001dm) "<img src=\"").m57008a((C20001dm) this.f66775d).m57008a((C20001dm) "\", style=\"").m57008a((C20001dm) m56340o()).m57008a((C20001dm) "\" class=\"bi\">");
        }
    }

    /* renamed from: e */
    public final void m56330e(C20001dm c20001dm) {
        if (this.f66789r) {
            c20001dm.m57008a((C20001dm) ("<div style=\"" + mo56339n() + "\" id=\"" + C19989da.m56871c(this.f66777f) + "\">"));
        }
    }

    /* renamed from: a */
    public final void m56319a(AbstractC19923as abstractC19923as) {
        if (this.f66774c == null) {
            this.f66774c = new ArrayList();
        }
        this.f66774c.add(abstractC19923as);
    }

    /* renamed from: a */
    public void mo56321a(String str) {
        this.f66775d = str;
        this.f66776e.f66811n = str;
    }

    /* renamed from: a */
    public final void m56322a(boolean z14) {
        this.f66771A = z14;
        if (z14) {
            this.f66790s = true;
        }
    }

    /* renamed from: l */
    public void mo56337l() {
    }

    /* renamed from: m */
    public void mo56338m() {
    }
}
