package nj3;

import bj3.AbstractC6657h;
import bj3.EnumC6659j;
import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34818g;
import java.io.IOException;
import jj3.InterfaceC37005a;
import sj3.AbstractC68909e;
import zj3.EnumC87919f;

/* compiled from: StringDeserializer.java */
@InterfaceC37005a
/* renamed from: nj3.j0 */
/* loaded from: classes10.dex */
public class C55331j0 extends AbstractC55323f0<String> {

    /* renamed from: h */
    public static final C55331j0 f219081h = new C55331j0();
    private static final long serialVersionUID = 1;

    public C55331j0() {
        super((Class<?>) String.class);
    }

    @Override // ij3.AbstractC34822k
    public Object getEmptyValue(AbstractC34818g abstractC34818g) throws JsonMappingException {
        return "";
    }

    @Override // ij3.AbstractC34822k
    public boolean isCachable() {
        return true;
    }

    @Override // nj3.AbstractC55323f0, ij3.AbstractC34822k
    public EnumC87919f logicalType() {
        return EnumC87919f.Textual;
    }

    @Override // ij3.AbstractC34822k
    /* renamed from: t0, reason: merged with bridge method [inline-methods] */
    public String deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        String strMo28918N0;
        if (abstractC6657h.mo28923b1(EnumC6659j.VALUE_STRING)) {
            return abstractC6657h.mo4132q0();
        }
        EnumC6659j enumC6659jMo28929g = abstractC6657h.mo28929g();
        if (enumC6659jMo28929g == EnumC6659j.START_ARRAY) {
            return mo138753o(abstractC6657h, abstractC34818g);
        }
        if (enumC6659jMo28929g != EnumC6659j.VALUE_EMBEDDED_OBJECT) {
            return enumC6659jMo28929g == EnumC6659j.START_OBJECT ? abstractC34818g.m103942E(abstractC6657h, this, this.f219015d) : (!enumC6659jMo28929g.m28961m() || (strMo28918N0 = abstractC6657h.mo28918N0()) == null) ? (String) abstractC34818g.m103990i0(this.f219015d, abstractC6657h) : strMo28918N0;
        }
        Object objMo4107O = abstractC6657h.mo4107O();
        if (objMo4107O == null) {
            return null;
        }
        return objMo4107O instanceof byte[] ? abstractC34818g.m103970S().m28831j((byte[]) objMo4107O, false) : objMo4107O.toString();
    }

    @Override // nj3.AbstractC55323f0, nj3.AbstractC55315b0, ij3.AbstractC34822k
    /* renamed from: u0, reason: merged with bridge method [inline-methods] */
    public String deserializeWithType(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, AbstractC68909e abstractC68909e) throws IOException {
        return deserialize(abstractC6657h, abstractC34818g);
    }
}
