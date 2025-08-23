package pk3;

import mk3.AbstractC52411d;
import mk3.C52410c;
import mk3.InterfaceC52415h;
import mk3.InterfaceC52416i;
import mk3.InterfaceC52418k;

/* compiled from: TransportImpl.java */
/* renamed from: pk3.s */
/* loaded from: classes10.dex */
public final class C60515s<T> implements InterfaceC52416i<T> {

    /* renamed from: a */
    public final AbstractC60512p f240620a;

    /* renamed from: b */
    public final String f240621b;

    /* renamed from: c */
    public final C52410c f240622c;

    /* renamed from: d */
    public final InterfaceC52415h<T, byte[]> f240623d;

    /* renamed from: e */
    public final InterfaceC60516t f240624e;

    public C60515s(AbstractC60512p abstractC60512p, String str, C52410c c52410c, InterfaceC52415h<T, byte[]> interfaceC52415h, InterfaceC60516t interfaceC60516t) {
        this.f240620a = abstractC60512p;
        this.f240621b = str;
        this.f240622c = c52410c;
        this.f240623d = interfaceC52415h;
        this.f240624e = interfaceC60516t;
    }

    @Override // mk3.InterfaceC52416i
    /* renamed from: a */
    public void mo164864a(AbstractC52411d<T> abstractC52411d) {
        mo164865b(abstractC52411d, new InterfaceC52418k() { // from class: pk3.r
            @Override // mk3.InterfaceC52418k
            /* renamed from: a */
            public final void mo164868a(Exception exc) {
                C60515s.m189057c(exc);
            }
        });
    }

    @Override // mk3.InterfaceC52416i
    /* renamed from: b */
    public void mo164865b(AbstractC52411d<T> abstractC52411d, InterfaceC52418k interfaceC52418k) {
        this.f240624e.mo189059a(AbstractC60511o.m189052a().mo189018e(this.f240620a).mo189016c(abstractC52411d).mo189019f(this.f240621b).mo189017d(this.f240623d).mo189015b(this.f240622c).mo189014a(), interfaceC52418k);
    }

    /* renamed from: d */
    public AbstractC60512p m189058d() {
        return this.f240620a;
    }

    /* renamed from: c */
    public static /* synthetic */ void m189057c(Exception exc) {
    }
}
