package com.quantummetric.instrument.internal;

import android.annotation.SuppressLint;
import androidx.compose.foundation.text.C2383g0;
import androidx.compose.p019ui.node.LayoutNode;
import com.quantummetric.instrument.internal.C19945bm;
import com.quantummetric.instrument.internal.C19946bn;
import kotlin.AbstractC7402n;

@SuppressLint({"UnsafeOptInUsageError"})
/* renamed from: com.quantummetric.instrument.internal.ay */
/* loaded from: classes11.dex */
public final class C19929ay extends C19928ax implements C19945bm.a {

    /* renamed from: F */
    public C2383g0 f66822F;

    /* renamed from: G */
    public int f66823G;

    /* renamed from: H */
    public int f66824H;

    /* renamed from: I */
    public AbstractC7402n f66825I;

    /* renamed from: J */
    private String f66826J;

    /* renamed from: K */
    private float f66827K;

    /* renamed from: L */
    private String f66828L;

    /* renamed from: M */
    private int f66829M;

    /* renamed from: N */
    private Object f66830N;

    public C19929ay(LayoutNode layoutNode) {
        super(layoutNode);
    }

    @Override // com.quantummetric.instrument.internal.C19928ax, com.quantummetric.instrument.internal.AbstractC19923as
    /* renamed from: a */
    public final void mo56320a(C20001dm c20001dm) {
        super.mo56320a(c20001dm);
        C19945bm.m56504a((AbstractC19923as) this, c20001dm);
    }

    /* renamed from: b */
    public final void m56364b(float f14) {
        this.f66827K = f14;
        if (Float.isNaN(f14)) {
            this.f66827K = 14.0f;
        }
        this.f66827K = C20020ed.m57184a(this.f66827K);
    }

    @Override // com.quantummetric.instrument.internal.C19945bm.a
    /* renamed from: f */
    public final C20001dm mo56366f(C20001dm c20001dm) {
        return C19945bm.m56501a((C19945bm.a) this, c20001dm);
    }

    @Override // com.quantummetric.instrument.internal.C19945bm.a
    /* renamed from: g */
    public final void mo56367g(C20001dm c20001dm) {
        Object obj = this.f66776e;
        if (obj instanceof C19945bm.b) {
            C19945bm.m56503a(this.f66826J, (C19945bm.b) obj, c20001dm, (C19946bn.a) null);
        }
    }

    @Override // com.quantummetric.instrument.internal.AbstractC19923as
    /* renamed from: l */
    public final void mo56337l() {
        super.mo56337l();
        if (this.f66829M > 0) {
            C19984cx.m56770d().m56792a(this.f66829M, this.f66828L);
        } else {
            if (C20020ed.m57232b(this.f66828L)) {
                return;
            }
            C19984cx.m56770d().m56798b(this.f66828L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004a  */
    @Override // com.quantummetric.instrument.internal.AbstractC19923as
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo56338m() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.quantummetric.instrument.internal.C19929ay.mo56338m():void");
    }

    @Override // com.quantummetric.instrument.internal.C19945bm.a
    /* renamed from: u */
    public final int mo56368u() {
        return this.f66823G;
    }

    @Override // com.quantummetric.instrument.internal.C19945bm.a
    /* renamed from: v */
    public final float mo56369v() {
        return this.f66827K;
    }

    @Override // com.quantummetric.instrument.internal.C19945bm.a
    /* renamed from: w */
    public final String mo56370w() {
        return !C20020ed.m57232b(this.f66828L) ? this.f66828L.split("\\.")[0] : "";
    }

    @Override // com.quantummetric.instrument.internal.C19945bm.a
    /* renamed from: x */
    public final String mo56371x() {
        return this.f66826J;
    }

    /* renamed from: a */
    public final void m56363a(Object obj) {
        this.f66830N = obj;
    }

    /* renamed from: b */
    public final void m56365b(String str) {
        if (C20020ed.m57232b(str)) {
            return;
        }
        AbstractC19924at abstractC19924at = this.f66776e;
        if (abstractC19924at instanceof C19950br) {
            C19950br c19950br = (C19950br) abstractC19924at;
            if (str.equals("Left") || str.equals("Start")) {
                c19950br.f67048q[1] = 0;
            }
            if (str.equals("Center")) {
                c19950br.f67048q[1] = 1;
            } else if (str.equals("Right") || str.equals("End")) {
                c19950br.f67048q[1] = 2;
            }
        }
    }
}
