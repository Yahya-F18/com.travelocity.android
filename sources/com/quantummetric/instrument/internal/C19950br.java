package com.quantummetric.instrument.internal;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.node.LayoutNode;
import androidx.compose.p019ui.semantics.SemanticsModifier;
import com.quantummetric.instrument.internal.C19945bm;

/* renamed from: com.quantummetric.instrument.internal.br */
/* loaded from: classes11.dex */
public final class C19950br extends C19949bq implements C19945bm.b {

    /* renamed from: p */
    public int f67047p;

    /* renamed from: q */
    short[] f67048q;

    /* renamed from: r */
    public boolean f67049r;

    /* renamed from: s */
    private boolean f67050s;

    /* renamed from: t */
    private boolean f67051t;

    /* renamed from: u */
    private boolean f67052u;

    /* renamed from: v */
    private boolean f67053v;

    /* renamed from: w */
    private boolean f67054w;

    public C19950br(LayoutNode layoutNode) {
        super(layoutNode);
        this.f67047p = 0;
        this.f67048q = new short[2];
    }

    @Override // com.quantummetric.instrument.internal.C19945bm.b
    /* renamed from: a */
    public final void mo56508a(C20001dm c20001dm) {
    }

    @Override // com.quantummetric.instrument.internal.C19945bm.b
    /* renamed from: b */
    public final void mo56511b(boolean z14) {
        this.f67053v = z14;
    }

    @Override // com.quantummetric.instrument.internal.C19945bm.b
    /* renamed from: c */
    public final boolean mo56513c() {
        return this.f67050s;
    }

    @Override // com.quantummetric.instrument.internal.C19945bm.b
    /* renamed from: d */
    public final void mo56514d() {
        this.f67050s = true;
    }

    @Override // com.quantummetric.instrument.internal.C19945bm.b
    /* renamed from: e */
    public final boolean mo56515e() {
        return this.f67051t;
    }

    @Override // com.quantummetric.instrument.internal.C19945bm.b
    /* renamed from: f */
    public final void mo56516f() {
        this.f67051t = true;
    }

    @Override // com.quantummetric.instrument.internal.C19945bm.b
    /* renamed from: g */
    public final boolean mo56517g() {
        return false;
    }

    @Override // com.quantummetric.instrument.internal.C19945bm.b
    /* renamed from: h */
    public final Object mo56518h() {
        return this.f67041x.get();
    }

    @Override // com.quantummetric.instrument.internal.C19945bm.b
    /* renamed from: i */
    public final short[] mo56519i() {
        return this.f67048q;
    }

    @Override // com.quantummetric.instrument.internal.C19945bm.b
    /* renamed from: j */
    public final boolean mo56520j() {
        return this.f67049r;
    }

    @Override // com.quantummetric.instrument.internal.C19949bq, com.quantummetric.instrument.internal.AbstractC19924at
    /* renamed from: a */
    public final void mo56349a(Object obj) {
        super.mo56349a(obj);
        if (this.f67054w || !(obj instanceof LayoutNode)) {
            return;
        }
        LayoutNode layoutNode = (LayoutNode) obj;
        boolean zContains = layoutNode.getMeasurePolicy().toString().contains("CoreTextField");
        this.f67049r = zContains;
        if (zContains) {
            this.f67054w = C19985cy.m56806a().m56839y().m56561b(layoutNode.hashCode());
        }
        if (this.f67054w) {
            C19945bm.m56505a((C19945bm.b) this, true, false, false);
        }
    }

    @Override // com.quantummetric.instrument.internal.C19945bm.b
    /* renamed from: b */
    public final boolean mo56512b() {
        return this.f67053v;
    }

    @Override // com.quantummetric.instrument.internal.C19945bm.b
    /* renamed from: a */
    public final void mo56509a(boolean z14) {
        this.f67052u = z14;
    }

    @Override // com.quantummetric.instrument.internal.C19949bq
    /* renamed from: b */
    public final boolean mo56534b(Modifier modifier) {
        boolean zMo56534b = super.mo56534b(modifier);
        return !zMo56534b ? (modifier instanceof SemanticsModifier) || m56539a(modifier.getClass().getSimpleName()) : zMo56534b;
    }

    @Override // com.quantummetric.instrument.internal.C19945bm.b
    /* renamed from: a */
    public final boolean mo56510a() {
        return this.f67052u;
    }

    @Override // com.quantummetric.instrument.internal.C19949bq
    /* renamed from: b */
    public final boolean mo56535b(LayoutNode layoutNode) {
        return this.f67049r || super.mo56535b(layoutNode);
    }

    /* renamed from: a */
    public static boolean m56539a(String str) {
        return C20020ed.m57234b(str, "TextController", "TextAnnotatedStringElement", "TextStringSimpleElement") || str.contains("CoreTextField");
    }
}
