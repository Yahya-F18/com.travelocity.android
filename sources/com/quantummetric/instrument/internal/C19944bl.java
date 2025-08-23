package com.quantummetric.instrument.internal;

import android.view.View;

/* renamed from: com.quantummetric.instrument.internal.bl */
/* loaded from: classes11.dex */
public final class C19944bl extends C19965ce {
    public C19944bl(View view) {
        super(view);
    }

    @Override // com.quantummetric.instrument.internal.C19965ce, com.quantummetric.instrument.internal.AbstractC19923as
    /* renamed from: a */
    public final void mo56320a(C20001dm c20001dm) {
        AbstractC19924at abstractC19924at = this.f66776e;
        if (abstractC19924at != null) {
            C19961ca c19961ca = (C19961ca) abstractC19924at;
            String strM57257h = c19961ca.f67092p;
            if (!C20020ed.m57232b(strM57257h)) {
                if (C19973cm.f67149e && !this.f66776e.f66802e) {
                    strM57257h = C20020ed.m57257h(strM57257h);
                }
                c20001dm.m57008a((C20001dm) "<span style=\"").m57008a((C20001dm) c19961ca.m56585c()).m57008a((C20001dm) "\">").m57008a((C20001dm) strM57257h).m57008a((C20001dm) "</span>");
            }
            super.mo56320a(c20001dm);
        }
    }
}
