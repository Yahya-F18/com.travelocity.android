package p690w2;

import p690w2.C78686f;

/* compiled from: DimensionDependency.java */
/* renamed from: w2.g */
/* loaded from: classes.dex */
public class C78687g extends C78686f {

    /* renamed from: m */
    public int f322654m;

    public C78687g(AbstractC78696p abstractC78696p) {
        super(abstractC78696p);
        if (abstractC78696p instanceof C78692l) {
            this.f322637e = C78686f.a.HORIZONTAL_DIMENSION;
        } else {
            this.f322637e = C78686f.a.VERTICAL_DIMENSION;
        }
    }

    @Override // p690w2.C78686f
    /* renamed from: d */
    public void mo247066d(int i14) {
        if (this.f322642j) {
            return;
        }
        this.f322642j = true;
        this.f322639g = i14;
        for (InterfaceC78684d interfaceC78684d : this.f322643k) {
            interfaceC78684d.mo247041a(interfaceC78684d);
        }
    }
}
