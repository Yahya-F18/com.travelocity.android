package com.quantummetric.instrument.internal;

import android.view.View;
import androidx.compose.p019ui.node.LayoutNode;
import java.lang.ref.WeakReference;

/* renamed from: com.quantummetric.instrument.internal.bs */
/* loaded from: classes11.dex */
final class C19951bs extends C19949bq {

    /* renamed from: p */
    private WeakReference<View> f67055p;

    public C19951bs(LayoutNode layoutNode) {
        super(layoutNode);
    }

    @Override // com.quantummetric.instrument.internal.C19949bq, com.quantummetric.instrument.internal.AbstractC19924at
    /* renamed from: a */
    public final void mo56349a(Object obj) {
        super.mo56349a(obj);
        if (C20029j.m57339c(obj)) {
            Object objM56169b = C19905aa.m56169b(((LayoutNode) obj).getMeasurePolicy(), "$this_run", "typedView");
            if (objM56169b instanceof View) {
                this.f67055p = new WeakReference<>((View) objM56169b);
            }
        }
    }

    /* renamed from: c */
    public final View m56540c() {
        WeakReference<View> weakReference = this.f67055p;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        return this.f67055p.get();
    }
}
