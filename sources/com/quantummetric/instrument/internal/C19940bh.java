package com.quantummetric.instrument.internal;

import android.view.View;
import com.facebook.react.views.view.ReactViewGroup;

/* renamed from: com.quantummetric.instrument.internal.bh */
/* loaded from: classes11.dex */
final class C19940bh extends C19965ce {
    public C19940bh(View view) {
        super(view);
    }

    @Override // com.quantummetric.instrument.internal.C19965ce, com.quantummetric.instrument.internal.AbstractC19923as
    /* renamed from: j */
    public final void mo56335j() {
        super.mo56335j();
        View view = this.f67128E.get();
        try {
            if (C20029j.m57356l(view)) {
                this.f66790s = this.f66790s && C19994df.f67382V.equals((String) ReactViewGroup.class.getDeclaredMethod("getOverflow", null).invoke(view, null));
            }
        } catch (Throwable unused) {
        }
        if (!C20029j.m57340c(this.f66778g) || view == null) {
            return;
        }
        try {
            AbstractC19924at abstractC19924at = this.f66776e;
            if (abstractC19924at != null && !abstractC19924at.f66799b) {
                if (((Boolean) view.getClass().getDeclaredMethod("mask", null).invoke(view, null)).booleanValue()) {
                    this.f66776e.f66799b = true;
                } else if (((Boolean) view.getClass().getDeclaredMethod("encrypt", null).invoke(view, null)).booleanValue()) {
                    this.f66776e.f66801d = true;
                } else if (((Boolean) view.getClass().getDeclaredMethod("unmask", null).invoke(view, null)).booleanValue()) {
                    this.f66776e.f66802e = true;
                }
            }
        } catch (Throwable unused2) {
        }
    }
}
