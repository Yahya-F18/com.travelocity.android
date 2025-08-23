package p732x9;

import java.util.ArrayList;
import java.util.List;
import p174da.C21407s;
import p205ea.AbstractC24350b;
import p769y9.AbstractC85093a;

/* compiled from: TrimPathContent.java */
/* renamed from: x9.u */
/* loaded from: classes12.dex */
public class C81848u implements InterfaceC81830c, AbstractC85093a.b {

    /* renamed from: a */
    public final String f338551a;

    /* renamed from: b */
    public final boolean f338552b;

    /* renamed from: c */
    public final List<AbstractC85093a.b> f338553c = new ArrayList();

    /* renamed from: d */
    public final C21407s.a f338554d;

    /* renamed from: e */
    public final AbstractC85093a<?, Float> f338555e;

    /* renamed from: f */
    public final AbstractC85093a<?, Float> f338556f;

    /* renamed from: g */
    public final AbstractC85093a<?, Float> f338557g;

    public C81848u(AbstractC24350b abstractC24350b, C21407s c21407s) {
        this.f338551a = c21407s.m62876c();
        this.f338552b = c21407s.m62880g();
        this.f338554d = c21407s.m62879f();
        AbstractC85093a<Float, Float> abstractC85093aMo32148i = c21407s.m62878e().mo32148i();
        this.f338555e = abstractC85093aMo32148i;
        AbstractC85093a<Float, Float> abstractC85093aMo32148i2 = c21407s.m62875b().mo32148i();
        this.f338556f = abstractC85093aMo32148i2;
        AbstractC85093a<Float, Float> abstractC85093aMo32148i3 = c21407s.m62877d().mo32148i();
        this.f338557g = abstractC85093aMo32148i3;
        abstractC24350b.m71973i(abstractC85093aMo32148i);
        abstractC24350b.m71973i(abstractC85093aMo32148i2);
        abstractC24350b.m71973i(abstractC85093aMo32148i3);
        abstractC85093aMo32148i.m267545a(this);
        abstractC85093aMo32148i2.m267545a(this);
        abstractC85093aMo32148i3.m267545a(this);
    }

    /* renamed from: a */
    public void m259244a(AbstractC85093a.b bVar) {
        this.f338553c.add(bVar);
    }

    /* renamed from: d */
    public AbstractC85093a<?, Float> m259245d() {
        return this.f338556f;
    }

    @Override // p769y9.AbstractC85093a.b
    /* renamed from: f */
    public void mo71954f() {
        for (int i14 = 0; i14 < this.f338553c.size(); i14++) {
            this.f338553c.get(i14).mo71954f();
        }
    }

    /* renamed from: h */
    public AbstractC85093a<?, Float> m259246h() {
        return this.f338557g;
    }

    /* renamed from: i */
    public AbstractC85093a<?, Float> m259247i() {
        return this.f338555e;
    }

    /* renamed from: j */
    public C21407s.a m259248j() {
        return this.f338554d;
    }

    /* renamed from: k */
    public boolean m259249k() {
        return this.f338552b;
    }

    @Override // p732x9.InterfaceC81830c
    /* renamed from: g */
    public void mo71972g(List<InterfaceC81830c> list, List<InterfaceC81830c> list2) {
    }
}
