package nj3;

import bj3.AbstractC6657h;
import bj3.EnumC6659j;
import ij3.AbstractC34818g;
import ij3.C34817f;
import java.io.IOException;
import sj3.AbstractC68909e;

/* compiled from: NullifyingDeserializer.java */
/* renamed from: nj3.u */
/* loaded from: classes10.dex */
public class C55346u extends AbstractC55315b0<Object> {

    /* renamed from: h */
    public static final C55346u f219144h = new C55346u();
    private static final long serialVersionUID = 1;

    public C55346u() {
        super((Class<?>) Object.class);
    }

    @Override // ij3.AbstractC34822k
    public Object deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        if (!abstractC6657h.mo28923b1(EnumC6659j.FIELD_NAME)) {
            abstractC6657h.mo28945u1();
            return null;
        }
        while (true) {
            EnumC6659j enumC6659jMo4128l1 = abstractC6657h.mo4128l1();
            if (enumC6659jMo4128l1 == null || enumC6659jMo4128l1 == EnumC6659j.END_OBJECT) {
                return null;
            }
            abstractC6657h.mo28945u1();
        }
    }

    @Override // nj3.AbstractC55315b0, ij3.AbstractC34822k
    public Object deserializeWithType(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, AbstractC68909e abstractC68909e) throws IOException {
        int iMo28931h = abstractC6657h.mo28931h();
        if (iMo28931h == 1 || iMo28931h == 3 || iMo28931h == 5) {
            return abstractC68909e.mo215294c(abstractC6657h, abstractC34818g);
        }
        return null;
    }

    @Override // ij3.AbstractC34822k
    public Boolean supportsUpdate(C34817f c34817f) {
        return Boolean.FALSE;
    }
}
