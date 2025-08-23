package nj3;

import bj3.AbstractC6657h;
import bj3.EnumC6659j;
import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34818g;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import zj3.EnumC87919f;

/* compiled from: AtomicBooleanDeserializer.java */
/* renamed from: nj3.b */
/* loaded from: classes10.dex */
public class C55314b extends AbstractC55323f0<AtomicBoolean> {
    private static final long serialVersionUID = 1;

    public C55314b() {
        super((Class<?>) AtomicBoolean.class);
    }

    @Override // ij3.AbstractC34822k
    public Object getEmptyValue(AbstractC34818g abstractC34818g) throws JsonMappingException {
        return new AtomicBoolean(false);
    }

    @Override // nj3.AbstractC55323f0, ij3.AbstractC34822k
    public EnumC87919f logicalType() {
        return EnumC87919f.Boolean;
    }

    @Override // ij3.AbstractC34822k
    /* renamed from: t0, reason: merged with bridge method [inline-methods] */
    public AtomicBoolean deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        EnumC6659j enumC6659jMo28929g = abstractC6657h.mo28929g();
        if (enumC6659jMo28929g == EnumC6659j.VALUE_TRUE) {
            return new AtomicBoolean(true);
        }
        if (enumC6659jMo28929g == EnumC6659j.VALUE_FALSE) {
            return new AtomicBoolean(false);
        }
        Boolean boolM172127H = m172127H(abstractC6657h, abstractC34818g, AtomicBoolean.class);
        if (boolM172127H == null) {
            return null;
        }
        return new AtomicBoolean(boolM172127H.booleanValue());
    }
}
