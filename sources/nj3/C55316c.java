package nj3;

import bj3.AbstractC6657h;
import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34818g;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;
import zj3.EnumC87919f;

/* compiled from: AtomicIntegerDeserializer.java */
/* renamed from: nj3.c */
/* loaded from: classes10.dex */
public class C55316c extends AbstractC55323f0<AtomicInteger> {
    private static final long serialVersionUID = 1;

    public C55316c() {
        super((Class<?>) AtomicInteger.class);
    }

    @Override // ij3.AbstractC34822k
    public Object getEmptyValue(AbstractC34818g abstractC34818g) throws JsonMappingException {
        return new AtomicInteger();
    }

    @Override // nj3.AbstractC55323f0, ij3.AbstractC34822k
    public EnumC87919f logicalType() {
        return EnumC87919f.Integer;
    }

    @Override // ij3.AbstractC34822k
    /* renamed from: t0, reason: merged with bridge method [inline-methods] */
    public AtomicInteger deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        if (abstractC6657h.mo28927e1()) {
            return new AtomicInteger(abstractC6657h.mo4111Y());
        }
        Integer numM172139U = m172139U(abstractC6657h, abstractC34818g, AtomicInteger.class);
        if (numM172139U == null) {
            return null;
        }
        return new AtomicInteger(numM172139U.intValue());
    }
}
