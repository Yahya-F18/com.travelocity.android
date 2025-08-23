package com.quantummetric.instrument.internal;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.layout.ModifierInfo;
import androidx.compose.p019ui.node.LayoutNode;
import java.lang.ref.WeakReference;
import java.util.List;
import p165d1.C21063i;

@SuppressLint({"UnsafeOptInUsageError"})
/* renamed from: com.quantummetric.instrument.internal.ax */
/* loaded from: classes11.dex */
public class C19928ax extends AbstractC19923as {

    /* renamed from: A */
    public WeakReference<LayoutNode> f66814A;

    /* renamed from: B */
    public WeakReference<Bitmap> f66815B;

    /* renamed from: C */
    boolean f66816C;

    /* renamed from: D */
    boolean f66817D;

    /* renamed from: E */
    public C19937be f66818E;

    /* renamed from: F */
    private final C20023g f66819F = C19985cy.m56806a().m56837w();

    /* renamed from: G */
    private List<ModifierInfo> f66820G;

    public C19928ax(LayoutNode layoutNode) {
        this.f66814A = new WeakReference<>(layoutNode);
        this.f66816C = m56360b(layoutNode);
        this.f66820G = layoutNode.m14289k0();
        this.f66777f = layoutNode.hashCode();
        this.f66778g = layoutNode.getMeasurePolicy().getClass().getName().split("\\.")[r0.length - 1].split("@|(\\$)")[0];
        m56322a(!C20023g.m57275a(layoutNode).isEmpty());
        this.f66785n = 1.0f;
    }

    /* renamed from: a */
    public static int m56355a(C21063i c21063i) {
        return (int) ((((((c21063i.m61930o() * 31.0f) + c21063i.m61933r()) * 31.0f) + c21063i.m61931p()) * 31.0f) + c21063i.m61924i());
    }

    /* renamed from: b */
    private static String m56359b(AbstractC19923as abstractC19923as) {
        if (!(abstractC19923as instanceof C19929ay)) {
            return null;
        }
        C19950br c19950br = (C19950br) abstractC19923as.f66776e;
        String strMo56371x = ((C19929ay) abstractC19923as).mo56371x();
        if (c19950br.mo56510a() || c19950br.mo56512b()) {
            return null;
        }
        return strMo56371x;
    }

    /* renamed from: u */
    private void m56361u() {
        try {
            C19949bq c19949bq = (C19949bq) this.f66776e;
            c19949bq.f67033C.clear();
            int[] iArr = {0, 0};
            C19937be c19937be = null;
            boolean z14 = false;
            for (ModifierInfo c3335p0 : this.f66820G) {
                Modifier modifierM14147b = c3335p0.getModifier();
                InterfaceC3348w interfaceC3348wM14146a = c3335p0.getCoordinates();
                C19985cy.m56806a().m56837w();
                int iM56355a = m56355a(C20023g.m57274a(interfaceC3348wM14146a, false));
                if (c19937be == null) {
                    c19937be = new C19937be(interfaceC3348wM14146a);
                    this.f66818E = c19937be;
                    iArr[0] = iArr[0] + c19937be.f66947g;
                    iArr[1] = iArr[1] + c19937be.f66948h;
                } else if (c19937be.f66943c != iM56355a) {
                    c19937be.f66941a = new C19937be(interfaceC3348wM14146a, iArr);
                }
                C19937be c19937be2 = c19937be.f66941a;
                if (c19937be2 != null) {
                    iArr[0] = iArr[0] + c19937be2.f66947g;
                    iArr[1] = iArr[1] + c19937be2.f66948h;
                    c19937be = c19937be2;
                }
                try {
                    C20049y.m57502a(this, c19937be, modifierM14147b);
                } catch (Throwable unused) {
                }
                this.f66792u = c19949bq.f67032B;
                c19949bq.m56532a(modifierM14147b);
                int i14 = c19937be.f66952l;
                if (i14 != 0) {
                    iArr[0] = iArr[0] + i14;
                    iArr[1] = iArr[1] + i14;
                }
                if (modifierM14147b.getClass().getSimpleName().equals("SlideModifier")) {
                    z14 = true;
                }
            }
            if (!z14) {
                InterfaceC3348w interfaceC3348wMo13975H = this.f66814A.get().mo13975H();
                if (c19937be != null) {
                    int i15 = c19937be.f66943c;
                    C19985cy.m56806a().m56837w();
                    if (i15 != m56355a(C20023g.m57274a(interfaceC3348wMo13975H, false))) {
                        c19937be.f66941a = new C19937be(interfaceC3348wMo13975H, iArr);
                    }
                }
            }
            C19937be c19937be3 = this.f66818E;
            if (c19937be3 != null) {
                c19937be3.m56483a(this);
            }
        } catch (Throwable unused2) {
        }
    }

    @Override // com.quantummetric.instrument.internal.AbstractC19923as
    /* renamed from: c */
    public final void mo56326c(C20001dm c20001dm) {
        C19937be c19937be = this.f66818E;
        if (c19937be != null) {
            if (c19937be.f66944d) {
                c20001dm.m57008a((C20001dm) "</div>");
            }
            C19937be c19937be2 = c19937be.f66941a;
            if (c19937be2 != null) {
                do {
                    if (c19937be2.f66944d) {
                        c20001dm.m57008a((C20001dm) "</div>");
                    }
                    c19937be2 = c19937be2.f66941a;
                } while (c19937be2 != null);
            }
        }
    }

    @Override // com.quantummetric.instrument.internal.AbstractC19923as
    /* renamed from: j */
    public final void mo56335j() {
        LayoutNode layoutNode = this.f66814A.get();
        C21063i c21063iM57274a = layoutNode.m14235M0() ? C20023g.m57274a(layoutNode.mo13975H(), false) : null;
        if (!layoutNode.m14235M0() || c21063iM57274a == null) {
            return;
        }
        ((C19949bq) this.f66776e).m56533a(c21063iM57274a);
        m56361u();
        mo56336k();
    }

    @Override // com.quantummetric.instrument.internal.AbstractC19923as
    /* renamed from: k */
    public final void mo56336k() {
        LayoutNode layoutNode = this.f66814A.get();
        if (this.f66818E == null) {
            this.f66818E = new C19937be(layoutNode.mo13975H());
        }
        C19937be c19937be = this.f66818E;
        this.f66780i = c19937be.f66947g;
        this.f66779h = c19937be.f66948h;
        if (!this.f66816C && !this.f66819F.m57307a(this, layoutNode)) {
            m56358a(layoutNode);
        }
        C19937be c19937be2 = this.f66818E;
        this.f66781j = c19937be2.f66945e;
        this.f66782k = c19937be2.f66946f;
    }

    /* renamed from: a */
    public static C19928ax m56356a(C19949bq c19949bq, boolean z14) {
        LayoutNode layoutNode;
        C19928ax c19933ba = null;
        if (c19949bq != null && (layoutNode = c19949bq.f67041x.get()) != null) {
            if (c19949bq instanceof C19950br) {
                c19933ba = new C19929ay(layoutNode);
            } else if (c19949bq instanceof C19948bp) {
                c19933ba = new C19927aw(layoutNode);
            } else if (c19949bq instanceof C19951bs) {
                c19933ba = new C19933ba(layoutNode);
            }
            if (c19933ba == null) {
                c19933ba = new C19928ax(layoutNode);
            }
            c19933ba.f66776e = c19949bq;
            c19933ba.f66817D = z14;
            c19933ba.mo56335j();
            c19933ba.mo56338m();
            c19933ba.f66775d = c19949bq.f66811n;
        }
        return c19933ba;
    }

    @Override // com.quantummetric.instrument.internal.AbstractC19923as
    /* renamed from: b */
    public final void mo56324b(C20001dm c20001dm) {
        C19937be c19937be = this.f66818E;
        if (c19937be != null) {
            C19937be.m56479a(c20001dm, c19937be);
        }
    }

    /* renamed from: a */
    private String m56357a(AbstractC19923as abstractC19923as, int i14) {
        List<AbstractC19923as> list;
        String strM56359b = i14 == 0 ? m56359b(abstractC19923as) : "";
        if (C20020ed.m57232b(strM56359b) && (list = abstractC19923as.f66774c) != null) {
            for (AbstractC19923as abstractC19923as2 : list) {
                String strM56359b2 = m56359b(abstractC19923as2);
                if (abstractC19923as2 instanceof C19929ay) {
                    strM56359b2 = ((C19929ay) abstractC19923as2).mo56371x();
                    if (!C20020ed.m57232b(strM56359b2)) {
                        return strM56359b2;
                    }
                }
                if (!C20020ed.m57232b(strM56359b2) || i14 >= 2) {
                    strM56359b = strM56359b2;
                } else {
                    strM56359b = m56357a(abstractC19923as2, i14);
                    i14++;
                }
            }
        }
        return strM56359b;
    }

    /* renamed from: b */
    private static boolean m56360b(LayoutNode layoutNode) {
        try {
            return ((Boolean) C19905aa.m56168b(layoutNode, LayoutNode.class, "isVirtual")).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: a */
    private void m56358a(LayoutNode layoutNode) {
        LayoutNode layoutNodeM14301q0 = layoutNode.m14301q0();
        if (layoutNodeM14301q0 == null || !layoutNodeM14301q0.getMeasurePolicy().getClass().getName().contains("ErrorMeasurePolicy")) {
            return;
        }
        Object objM56169b = C19905aa.m56169b(layoutNode, "placeOrder");
        if (objM56169b instanceof Integer) {
            Integer num = (Integer) objM56169b;
            if (num.intValue() != Integer.MAX_VALUE) {
                this.f66784m = num.intValue();
            }
        }
    }

    /* renamed from: a */
    public final void m56362a(C19981cu c19981cu) {
        WeakReference<Bitmap> weakReference = this.f66815B;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        Bitmap bitmap = this.f66815B.get();
        this.f66795x = true;
        c19981cu.m56725a(bitmap, (C19949bq) this.f66776e, new InterfaceC19990db<String>() { // from class: com.quantummetric.instrument.internal.ax.1
            @Override // com.quantummetric.instrument.internal.InterfaceC19990db
            /* renamed from: a */
            public final /* bridge */ /* synthetic */ void mo56149a(String str) {
                C19928ax.this.mo56321a(str);
            }
        });
    }

    @Override // com.quantummetric.instrument.internal.AbstractC19923as
    /* renamed from: a */
    public void mo56320a(C20001dm c20001dm) {
        boolean z14 = C19973cm.f67149e && !this.f66776e.f66802e;
        if (this.f66795x && !this.f66776e.f66799b && !z14) {
            m56328d(c20001dm);
        }
        AbstractC19924at abstractC19924at = this.f66776e;
        if (abstractC19924at instanceof C19949bq) {
            C19949bq c19949bq = (C19949bq) abstractC19924at;
            if (!c19949bq.f67032B || c19949bq.f66799b || c19949bq.f66801d || z14) {
                return;
            }
            String strM56357a = m56357a(this, 0);
            c19949bq.f67031A = strM56357a;
            C20020ed.m57232b(strM56357a);
        }
    }
}
