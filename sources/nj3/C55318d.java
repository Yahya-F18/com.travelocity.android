package nj3;

import bj3.AbstractC6657h;
import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34818g;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicLong;
import zj3.EnumC87919f;

/* compiled from: AtomicLongDeserializer.java */
/* renamed from: nj3.d */
/* loaded from: classes10.dex */
public class C55318d extends AbstractC55323f0<AtomicLong> {
    private static final long serialVersionUID = 1;

    public C55318d() {
        super((Class<?>) AtomicLong.class);
    }

    @Override // ij3.AbstractC34822k
    public Object getEmptyValue(AbstractC34818g abstractC34818g) throws JsonMappingException {
        return new AtomicLong();
    }

    @Override // nj3.AbstractC55323f0, ij3.AbstractC34822k
    public EnumC87919f logicalType() {
        return EnumC87919f.Integer;
    }

    @Override // ij3.AbstractC34822k
    /* renamed from: t0, reason: merged with bridge method [inline-methods] */
    public AtomicLong deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        if (abstractC6657h.mo28927e1()) {
            return new AtomicLong(abstractC6657h.mo4113Z());
        }
        if (m172140V(abstractC6657h, abstractC34818g, AtomicLong.class) == null) {
            return null;
        }
        return new AtomicLong(r2.intValue());
    }
}
