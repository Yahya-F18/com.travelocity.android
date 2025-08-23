package mj3;

import bj3.AbstractC6657h;
import ij3.AbstractC34818g;
import java.io.IOException;
import lj3.AbstractC44148u;
import pj3.AbstractC60351j;

/* compiled from: MergingSettableBeanProperty.java */
/* renamed from: mj3.n */
/* loaded from: classes10.dex */
public class C52362n extends AbstractC44148u.a {
    private static final long serialVersionUID = 1;

    /* renamed from: s */
    public final AbstractC60351j f209703s;

    public C52362n(AbstractC44148u abstractC44148u, AbstractC60351j abstractC60351j) {
        super(abstractC44148u);
        this.f209703s = abstractC60351j;
    }

    /* renamed from: Q */
    public static C52362n m164702Q(AbstractC44148u abstractC44148u, AbstractC60351j abstractC60351j) {
        return new C52362n(abstractC44148u, abstractC60351j);
    }

    @Override // lj3.AbstractC44148u.a, lj3.AbstractC44148u
    /* renamed from: E */
    public void mo138862E(Object obj, Object obj2) throws IOException {
        if (obj2 != null) {
            this.f177031r.mo138862E(obj, obj2);
        }
    }

    @Override // lj3.AbstractC44148u.a, lj3.AbstractC44148u
    /* renamed from: F */
    public Object mo138863F(Object obj, Object obj2) throws IOException {
        return obj2 != null ? this.f177031r.mo138863F(obj, obj2) : obj;
    }

    @Override // lj3.AbstractC44148u.a
    /* renamed from: P */
    public AbstractC44148u mo138951P(AbstractC44148u abstractC44148u) {
        return new C52362n(abstractC44148u, this.f209703s);
    }

    @Override // lj3.AbstractC44148u
    /* renamed from: m */
    public void mo138870m(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Object obj) throws UnsupportedOperationException, IOException, IllegalArgumentException {
        Object objMo188379o = this.f209703s.mo188379o(obj);
        Object objM138940j = objMo188379o == null ? this.f177031r.m138940j(abstractC6657h, abstractC34818g) : this.f177031r.m138941o(abstractC6657h, abstractC34818g, objMo188379o);
        if (objM138940j != objMo188379o) {
            this.f177031r.mo138862E(obj, objM138940j);
        }
    }

    @Override // lj3.AbstractC44148u
    /* renamed from: n */
    public Object mo138871n(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Object obj) throws UnsupportedOperationException, IOException, IllegalArgumentException {
        Object objMo188379o = this.f209703s.mo188379o(obj);
        Object objM138940j = objMo188379o == null ? this.f177031r.m138940j(abstractC6657h, abstractC34818g) : this.f177031r.m138941o(abstractC6657h, abstractC34818g, objMo188379o);
        return (objM138940j == objMo188379o || objM138940j == null) ? obj : this.f177031r.mo138863F(obj, objM138940j);
    }
}
