package com.quantummetric.instrument.internal;

import androidx.compose.p019ui.node.LayoutNode;
import p760y0.InterfaceC84466u;

/* renamed from: com.quantummetric.instrument.internal.bp */
/* loaded from: classes11.dex */
public final class C19948bp extends C19949bq {

    /* renamed from: F */
    private boolean f67022F;

    /* renamed from: p */
    public int f67023p;

    /* renamed from: q */
    public int f67024q;

    /* renamed from: r */
    public int f67025r;

    /* renamed from: s */
    public int f67026s;

    /* renamed from: t */
    public boolean f67027t;

    /* renamed from: u */
    public boolean f67028u;

    /* renamed from: v */
    public boolean f67029v;

    /* renamed from: w */
    public int f67030w;

    public C19948bp(LayoutNode layoutNode) {
        super(layoutNode);
        this.f67027t = true;
        this.f67028u = true;
        this.f67022F = true;
        this.f67032B = true;
    }

    /* renamed from: a */
    public final void m56527a(int i14) {
        int i15 = this.f67023p;
        int i16 = this.f67024q;
        int i17 = -i14;
        if (this.f67028u) {
            this.f67024q = i17;
        } else {
            this.f67023p = i17;
        }
        if (i15 == this.f67023p && i16 == this.f67024q) {
            return;
        }
        WindowCallbackC19917am.m56303a(Math.round(r4 - i15), Math.round(Math.round(this.f67024q - i16)));
    }

    /* renamed from: b */
    public final void m56528b(Object obj) {
        this.f67022F = false;
        if (obj != null) {
            Object value = obj instanceof InterfaceC84466u ? ((InterfaceC84466u) obj).getValue() : null;
            if (value instanceof Integer) {
                m56527a(((Integer) value).intValue());
            }
            this.f67025r = this.f67023p;
            this.f67026s = this.f67024q;
            this.f67027t = true;
        }
    }

    /* renamed from: c */
    public final boolean m56529c() {
        return this.f67022F;
    }
}
