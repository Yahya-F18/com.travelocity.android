package wo3;

import cp3.C20434g;

/* compiled from: FirebasePerfGaugeMetricValidator.java */
/* renamed from: wo3.b */
/* loaded from: classes10.dex */
public final class C80122b extends AbstractC80125e {

    /* renamed from: a */
    public final C20434g f330981a;

    public C80122b(C20434g c20434g) {
        this.f330981a = c20434g;
    }

    @Override // wo3.AbstractC80125e
    /* renamed from: c */
    public boolean mo253110c() {
        if (!this.f330981a.m59484u()) {
            return false;
        }
        if (this.f330981a.m59481q() > 0 || this.f330981a.m59480p() > 0) {
            return true;
        }
        return this.f330981a.m59483t() && this.f330981a.m59482s().m59462l();
    }
}
