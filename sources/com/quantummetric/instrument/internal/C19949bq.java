package com.quantummetric.instrument.internal;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.ModifierInfo;
import androidx.compose.p019ui.node.LayoutNode;
import androidx.compose.p019ui.semantics.SemanticsModifier;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import p165d1.C21063i;
import p659v1.C77037v;

/* renamed from: com.quantummetric.instrument.internal.bq */
/* loaded from: classes11.dex */
public class C19949bq extends AbstractC19924at {

    /* renamed from: B */
    public boolean f67032B;

    /* renamed from: E */
    public boolean f67035E;

    /* renamed from: p */
    private float f67036p;

    /* renamed from: q */
    private float f67037q;

    /* renamed from: r */
    private int f67038r;

    /* renamed from: s */
    private int f67039s;

    /* renamed from: t */
    private int f67040t;

    /* renamed from: x */
    public WeakReference<LayoutNode> f67041x;

    /* renamed from: y */
    public String f67042y = "";

    /* renamed from: z */
    public String f67043z = "";

    /* renamed from: A */
    public String f67031A = "";

    /* renamed from: D */
    public a f67034D = a.AVAILABLE;

    /* renamed from: C */
    HashSet<Integer> f67033C = new HashSet<>();

    /* renamed from: com.quantummetric.instrument.internal.bq$a */
    public enum a {
        AVAILABLE,
        WAITING
    }

    public C19949bq(LayoutNode layoutNode) {
        this.f67041x = new WeakReference<>(layoutNode);
        mo56349a((Object) layoutNode);
    }

    /* renamed from: a */
    public static C19949bq m56530a(LayoutNode layoutNode) {
        C19949bq c19950br;
        String string = layoutNode.getMeasurePolicy().toString();
        if (C19950br.m56539a(string)) {
            c19950br = new C19950br(layoutNode);
        } else if (string.contains("AndroidViewHolder")) {
            c19950br = new C19951bs(layoutNode);
        } else if (C20020ed.m57234b(string, "AndroidDialog_androidKt")) {
            c19950br = new C19947bo(layoutNode);
        } else {
            Iterator<ModifierInfo> it = layoutNode.m14289k0().iterator();
            loop0: while (true) {
                if (!it.hasNext()) {
                    c19950br = null;
                    break;
                }
                ModifierInfo next = it.next();
                String simpleName = next.getModifier().getClass().getSimpleName();
                if (C19950br.m56539a(simpleName)) {
                    c19950br = new C19950br(layoutNode);
                    break;
                }
                Modifier modifierM14147b = next.getModifier();
                if ("ScrollableElement".equals(simpleName)) {
                    break;
                }
                if (modifierM14147b instanceof SemanticsModifier) {
                    Iterator<Map.Entry<? extends C77037v<?>, ? extends Object>> it4 = ((SemanticsModifier) modifierM14147b).getSemanticsConfiguration().iterator();
                    while (it4.hasNext()) {
                        if (it4.next().getKey().toString().contains("ScrollAxisRange")) {
                            break loop0;
                        }
                    }
                }
            }
            c19950br = new C19948bp(layoutNode);
        }
        return c19950br == null ? new C19949bq(layoutNode) : c19950br;
    }

    @Override // com.quantummetric.instrument.internal.AbstractC19924at
    /* renamed from: a_ */
    public final String mo56350a_() {
        return this.f67042y;
    }

    /* renamed from: b */
    public boolean mo56534b(Modifier modifier) {
        String simpleName = modifier.getClass().getSimpleName();
        return C20020ed.m57219a(simpleName, "Background", "BackgroundElement", "DrawContentCacheModifier", "BorderModifierNodeElement", "PainterModifier", "PainterElement") || (simpleName.equals("DrawBehindElement") && C20049y.m57505a(modifier));
    }

    /* renamed from: c */
    public final boolean m56536c(LayoutNode layoutNode) {
        C19985cy.m56806a().m56837w();
        C21063i c21063iM57274a = layoutNode.m14235M0() ? C20023g.m57274a(layoutNode.mo13975H(), false) : null;
        if (c21063iM57274a == null) {
            return false;
        }
        boolean z14 = (this.f67038r == ((int) (c21063iM57274a.m61931p() - c21063iM57274a.m61930o())) && this.f67039s == ((int) (c21063iM57274a.m61924i() - c21063iM57274a.m61933r()))) ? false : true;
        return !z14 ? (this.f67036p == c21063iM57274a.m61930o() && this.f67037q == c21063iM57274a.m61933r()) ? false : true : z14;
    }

    /* renamed from: k */
    public final int m56537k() {
        return this.f67040t;
    }

    /* renamed from: l */
    public final boolean m56538l() {
        return this.f67040t > 0;
    }

    /* renamed from: a */
    public final void m56531a(int i14, boolean z14) {
        if (z14) {
            return;
        }
        this.f67040t = i14;
    }

    /* renamed from: b */
    public boolean mo56535b(LayoutNode layoutNode) {
        if (layoutNode.m14235M0()) {
            if (!m56536c(layoutNode)) {
                Iterator<ModifierInfo> it = layoutNode.m14289k0().iterator();
                boolean z14 = false;
                while (it.hasNext()) {
                    Modifier modifierM14147b = it.next().getModifier();
                    if (mo56534b(modifierM14147b)) {
                        if (!this.f67033C.contains(Integer.valueOf(modifierM14147b.hashCode()))) {
                            z14 = true;
                        }
                    } else if (modifierM14147b instanceof SemanticsModifier) {
                        C20049y.m57503a((C19928ax) null, this, modifierM14147b);
                    }
                }
                if (z14) {
                }
            }
            return true;
        }
        return false;
    }

    /* renamed from: a */
    public final void m56532a(Modifier modifier) {
        if (mo56534b(modifier)) {
            this.f67033C.add(Integer.valueOf(modifier.hashCode()));
        }
    }

    /* renamed from: a */
    public final void m56533a(C21063i c21063i) {
        this.f67036p = c21063i.m61930o();
        this.f67037q = c21063i.m61933r();
        this.f67038r = (int) (c21063i.m61931p() - c21063i.m61930o());
        this.f67039s = (int) (c21063i.m61924i() - c21063i.m61933r());
    }

    @Override // com.quantummetric.instrument.internal.AbstractC19924at
    /* renamed from: a */
    public void mo56349a(Object obj) {
        this.f67035E = false;
    }
}
