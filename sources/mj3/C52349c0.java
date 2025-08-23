package mj3;

import bj3.AbstractC6657h;
import bj3.EnumC6659j;
import ij3.AbstractC34818g;
import ij3.AbstractC34821j;
import java.io.IOException;
import nj3.AbstractC55315b0;

/* compiled from: UnsupportedTypeDeserializer.java */
/* renamed from: mj3.c0 */
/* loaded from: classes10.dex */
public class C52349c0 extends AbstractC55315b0<Object> {
    private static final long serialVersionUID = 1;

    /* renamed from: h */
    public final AbstractC34821j f209654h;

    /* renamed from: i */
    public final String f209655i;

    public C52349c0(AbstractC34821j abstractC34821j, String str) {
        super(abstractC34821j);
        this.f209654h = abstractC34821j;
        this.f209655i = str;
    }

    @Override // ij3.AbstractC34822k
    public Object deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        Object objMo4107O;
        if (abstractC6657h.mo28929g() == EnumC6659j.VALUE_EMBEDDED_OBJECT && ((objMo4107O = abstractC6657h.mo4107O()) == null || this.f209654h.m104054r().isAssignableFrom(objMo4107O.getClass()))) {
            return objMo4107O;
        }
        abstractC34818g.mo103769q(this.f209654h, this.f209655i);
        return null;
    }
}
