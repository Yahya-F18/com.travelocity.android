package com.quantummetric.instrument.internal;

import java.util.HashSet;
import java.util.Set;

/* renamed from: com.quantummetric.instrument.internal.w */
/* loaded from: classes11.dex */
public final class C20047w {

    /* renamed from: a */
    private boolean f68107a = false;

    /* renamed from: b */
    private boolean f68108b = false;

    /* renamed from: c */
    private final Set<String> f68109c = new HashSet();

    /* renamed from: a */
    public final void m57493a() {
        if (this.f68107a) {
            C20044t.f68040b = this.f68108b;
            C20044t.m57433a(this.f68109c);
        }
    }

    /* renamed from: a */
    public final void m57494a(Set<String> set) {
        this.f68109c.clear();
        this.f68109c.addAll(set);
        this.f68107a = true;
        C20044t.f68040b = this.f68108b;
        C20044t.m57433a(this.f68109c);
    }

    /* renamed from: a */
    public final void m57495a(boolean z14) {
        this.f68108b = z14;
        this.f68107a = true;
        C20044t.f68040b = z14;
        C20044t.m57433a(this.f68109c);
    }
}
