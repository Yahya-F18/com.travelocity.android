package mj3;

import ak3.AbstractC1272q;
import ak3.C1280y;
import bj3.AbstractC6657h;
import ij3.AbstractC34818g;
import ij3.AbstractC34822k;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import lj3.AbstractC44148u;

/* compiled from: UnwrappedPropertyHandler.java */
/* renamed from: mj3.d0 */
/* loaded from: classes10.dex */
public class C52351d0 {

    /* renamed from: a */
    public final List<AbstractC44148u> f209663a;

    public C52351d0() {
        this.f209663a = new ArrayList();
    }

    /* renamed from: a */
    public void m164648a(AbstractC44148u abstractC44148u) {
        this.f209663a.add(abstractC44148u);
    }

    /* renamed from: b */
    public Object m164649b(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Object obj, C1280y c1280y) throws IOException {
        int size = this.f209663a.size();
        for (int i14 = 0; i14 < size; i14++) {
            AbstractC44148u abstractC44148u = this.f209663a.get(i14);
            AbstractC6657h abstractC6657hM4054J1 = c1280y.m4054J1();
            abstractC6657hM4054J1.mo4128l1();
            abstractC44148u.mo138870m(abstractC6657hM4054J1, abstractC34818g, obj);
        }
        return obj;
    }

    /* renamed from: c */
    public C52351d0 m164650c(AbstractC1272q abstractC1272q) {
        AbstractC34822k<Object> abstractC34822kUnwrappingDeserializer;
        ArrayList arrayList = new ArrayList(this.f209663a.size());
        for (AbstractC44148u abstractC44148u : this.f209663a) {
            AbstractC44148u abstractC44148uM138935M = abstractC44148u.m138935M(abstractC1272q.mo3972c(abstractC44148u.getName()));
            AbstractC34822k<Object> abstractC34822kMo138946w = abstractC44148uM138935M.mo138946w();
            if (abstractC34822kMo138946w != null && (abstractC34822kUnwrappingDeserializer = abstractC34822kMo138946w.unwrappingDeserializer(abstractC1272q)) != abstractC34822kMo138946w) {
                abstractC44148uM138935M = abstractC44148uM138935M.mo138866N(abstractC34822kUnwrappingDeserializer);
            }
            arrayList.add(abstractC44148uM138935M);
        }
        return new C52351d0(arrayList);
    }

    public C52351d0(List<AbstractC44148u> list) {
        this.f209663a = list;
    }
}
