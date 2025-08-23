package mj3;

import bj3.AbstractC6657h;
import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34818g;
import ij3.AbstractC34822k;
import ij3.C34817f;
import java.io.IOException;
import java.io.Serializable;
import java.util.Collection;
import sj3.AbstractC68909e;
import zj3.EnumC87919f;

/* compiled from: TypeWrappedDeserializer.java */
/* renamed from: mj3.b0 */
/* loaded from: classes10.dex */
public final class C52347b0 extends AbstractC34822k<Object> implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: d */
    public final AbstractC68909e f209643d;

    /* renamed from: e */
    public final AbstractC34822k<Object> f209644e;

    public C52347b0(AbstractC68909e abstractC68909e, AbstractC34822k<?> abstractC34822k) {
        this.f209643d = abstractC68909e;
        this.f209644e = abstractC34822k;
    }

    @Override // ij3.AbstractC34822k
    public Object deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        return this.f209644e.deserializeWithType(abstractC6657h, abstractC34818g, this.f209643d);
    }

    @Override // ij3.AbstractC34822k
    public Object deserializeWithType(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, AbstractC68909e abstractC68909e) throws IOException {
        throw new IllegalStateException("Type-wrapped deserializer's deserializeWithType should never get called");
    }

    @Override // ij3.AbstractC34822k
    public AbstractC34822k<?> getDelegatee() {
        return this.f209644e.getDelegatee();
    }

    @Override // ij3.AbstractC34822k
    public Object getEmptyValue(AbstractC34818g abstractC34818g) throws JsonMappingException {
        return this.f209644e.getEmptyValue(abstractC34818g);
    }

    @Override // ij3.AbstractC34822k
    public Collection<Object> getKnownPropertyNames() {
        return this.f209644e.getKnownPropertyNames();
    }

    @Override // ij3.AbstractC34822k, lj3.InterfaceC44145r
    public Object getNullValue(AbstractC34818g abstractC34818g) throws JsonMappingException {
        return this.f209644e.getNullValue(abstractC34818g);
    }

    @Override // ij3.AbstractC34822k
    public Class<?> handledType() {
        return this.f209644e.handledType();
    }

    @Override // ij3.AbstractC34822k
    public EnumC87919f logicalType() {
        return this.f209644e.logicalType();
    }

    @Override // ij3.AbstractC34822k
    public Boolean supportsUpdate(C34817f c34817f) {
        return this.f209644e.supportsUpdate(c34817f);
    }

    @Override // ij3.AbstractC34822k
    public Object deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Object obj) throws IOException {
        return this.f209644e.deserialize(abstractC6657h, abstractC34818g, obj);
    }
}
