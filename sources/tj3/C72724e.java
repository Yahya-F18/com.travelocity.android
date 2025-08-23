package tj3;

import aj3.InterfaceC1135e0;
import ij3.AbstractC34821j;
import ij3.InterfaceC34815d;
import sj3.AbstractC68909e;
import sj3.InterfaceC68910f;

/* compiled from: AsExternalTypeDeserializer.java */
/* renamed from: tj3.e */
/* loaded from: classes10.dex */
public class C72724e extends C72720a {
    private static final long serialVersionUID = 1;

    public C72724e(AbstractC34821j abstractC34821j, InterfaceC68910f interfaceC68910f, String str, boolean z14, AbstractC34821j abstractC34821j2) {
        super(abstractC34821j, interfaceC68910f, str, z14, abstractC34821j2);
    }

    @Override // tj3.C72720a, sj3.AbstractC68909e
    /* renamed from: g */
    public AbstractC68909e mo215298g(InterfaceC34815d interfaceC34815d) {
        return interfaceC34815d == this.f293647f ? this : new C72724e(this, interfaceC34815d);
    }

    @Override // tj3.C72720a, sj3.AbstractC68909e
    /* renamed from: l */
    public InterfaceC1135e0.a mo215302l() {
        return InterfaceC1135e0.a.EXTERNAL_PROPERTY;
    }

    @Override // tj3.C72720a
    /* renamed from: w */
    public boolean mo229077w() {
        return true;
    }

    public C72724e(C72724e c72724e, InterfaceC34815d interfaceC34815d) {
        super(c72724e, interfaceC34815d);
    }
}
