package com.quantummetric.instrument.internal;

import androidx.compose.p019ui.node.LayoutNode;
import com.quantummetric.instrument.internal.C19945bm;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.quantummetric.instrument.internal.bo */
/* loaded from: classes11.dex */
public final class C19947bo extends C19949bq implements InterfaceC19942bj {

    /* renamed from: p */
    private final List<String> f67021p;

    public C19947bo(LayoutNode layoutNode) {
        super(layoutNode);
        C19985cy c19985cyM56806a = C19985cy.m56806a();
        this.f67021p = c19985cyM56806a.m56817c() ? c19985cyM56806a.m56820f().m56662h() : new ArrayList<>();
    }

    @Override // com.quantummetric.instrument.internal.InterfaceC19942bj
    /* renamed from: a */
    public final boolean mo56496a(AbstractC19923as abstractC19923as) {
        C19929ay c19929ay;
        String strMo56371x;
        if (!(abstractC19923as instanceof C19929ay) || (strMo56371x = (c19929ay = (C19929ay) abstractC19923as).mo56371x()) == null) {
            return false;
        }
        Object obj = c19929ay.f66776e;
        if (obj instanceof C19945bm.b) {
            C19945bm.b bVar = (C19945bm.b) obj;
            if (bVar.mo56510a() || bVar.mo56512b()) {
                return true;
            }
        }
        if (C20020ed.m57216a(strMo56371x, this.f67021p)) {
            return true;
        }
        C20012dx.m57161a(-23, strMo56371x, null, new C19991dc[0]);
        return true;
    }
}
