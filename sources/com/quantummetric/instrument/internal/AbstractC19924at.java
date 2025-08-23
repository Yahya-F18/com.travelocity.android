package com.quantummetric.instrument.internal;

import com.quantummetric.instrument.internal.C19945bm;
import com.quantummetric.instrument.internal.C20005dq;
import java.lang.ref.Reference;

/* renamed from: com.quantummetric.instrument.internal.at */
/* loaded from: classes11.dex */
public abstract class AbstractC19924at {

    /* renamed from: a */
    public boolean f66798a;

    /* renamed from: b */
    public boolean f66799b;

    /* renamed from: c */
    public boolean f66800c;

    /* renamed from: d */
    public boolean f66801d;

    /* renamed from: e */
    public boolean f66802e;

    /* renamed from: f */
    public boolean f66803f;

    /* renamed from: g */
    public boolean f66804g;

    /* renamed from: h */
    float f66805h;

    /* renamed from: i */
    float f66806i;

    /* renamed from: j */
    float f66807j;

    /* renamed from: k */
    float f66808k;

    /* renamed from: l */
    float f66809l;

    /* renamed from: m */
    public short f66810m = 0;

    /* renamed from: n */
    public String f66811n;

    /* renamed from: o */
    C19996dh f66812o;

    /* renamed from: a */
    public final void m56347a(AbstractC19924at abstractC19924at) {
        if (abstractC19924at != null) {
            m56346a(abstractC19924at.f66799b, abstractC19924at.f66800c, abstractC19924at.f66801d, abstractC19924at.f66802e);
        }
    }

    /* renamed from: a */
    public abstract void mo56349a(Object obj);

    /* renamed from: a_ */
    public abstract String mo56350a_();

    /* renamed from: b_ */
    public final Object m56351b_() {
        Reference reference;
        if (this instanceof C19963cc) {
            reference = ((C19963cc) this).f67122E;
        } else {
            if (!(this instanceof C19949bq)) {
                return null;
            }
            reference = ((C19949bq) this).f67041x;
        }
        return reference.get();
    }

    /* renamed from: a */
    public final void m56348a(C20005dq.b bVar) {
        if (bVar != null) {
            m56346a(bVar.f67656i, false, bVar.f67654g, bVar.f67655h);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private void m56346a(boolean z14, boolean z15, boolean z16, boolean z17) {
        if (z14) {
            this.f66799b = true;
        } else if (!this.f66799b) {
            if (z16) {
                this.f66801d = true;
            } else if (z17) {
                this.f66802e = true;
            }
        }
        this.f66800c |= z15;
        if (this instanceof C19945bm.b) {
            C19945bm.m56505a((C19945bm.b) this, this.f66799b, this.f66801d, this.f66802e);
        }
    }
}
