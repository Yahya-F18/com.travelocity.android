package nj3;

import ak3.EnumC1254a;
import bj3.AbstractC6657h;
import ij3.AbstractC34818g;
import ij3.C34817f;
import java.io.IOException;
import sj3.AbstractC68909e;
import zj3.EnumC87919f;

/* compiled from: StdScalarDeserializer.java */
/* renamed from: nj3.f0 */
/* loaded from: classes10.dex */
public abstract class AbstractC55323f0<T> extends AbstractC55315b0<T> {
    private static final long serialVersionUID = 1;

    public AbstractC55323f0(Class<?> cls) {
        super(cls);
    }

    @Override // ij3.AbstractC34822k
    public T deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, T t14) throws IOException {
        abstractC34818g.m103982a0(this);
        return deserialize(abstractC6657h, abstractC34818g);
    }

    @Override // nj3.AbstractC55315b0, ij3.AbstractC34822k
    public Object deserializeWithType(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, AbstractC68909e abstractC68909e) throws IOException {
        return abstractC68909e.mo215297f(abstractC6657h, abstractC34818g);
    }

    @Override // ij3.AbstractC34822k
    public EnumC1254a getEmptyAccessPattern() {
        return EnumC1254a.CONSTANT;
    }

    @Override // ij3.AbstractC34822k
    public EnumC1254a getNullAccessPattern() {
        return EnumC1254a.ALWAYS_NULL;
    }

    @Override // ij3.AbstractC34822k
    public EnumC87919f logicalType() {
        return EnumC87919f.OtherScalar;
    }

    @Override // ij3.AbstractC34822k
    public Boolean supportsUpdate(C34817f c34817f) {
        return Boolean.FALSE;
    }

    public AbstractC55323f0(AbstractC55323f0<?> abstractC55323f0) {
        super(abstractC55323f0);
    }
}
