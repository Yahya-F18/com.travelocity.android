package nj3;

import ak3.C1263h;
import ak3.InterfaceC1265j;
import bj3.AbstractC6657h;
import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34818g;
import ij3.AbstractC34821j;
import ij3.AbstractC34822k;
import ij3.C34817f;
import ij3.InterfaceC34815d;
import java.io.IOException;
import lj3.InterfaceC44136i;
import lj3.InterfaceC44146s;
import sj3.AbstractC68909e;
import zj3.EnumC87919f;

/* compiled from: StdDelegatingDeserializer.java */
/* renamed from: nj3.a0 */
/* loaded from: classes10.dex */
public class C55313a0<T> extends AbstractC55315b0<T> implements InterfaceC44136i, InterfaceC44146s {
    private static final long serialVersionUID = 1;

    /* renamed from: h */
    public final InterfaceC1265j<Object, T> f219010h;

    /* renamed from: i */
    public final AbstractC34821j f219011i;

    /* renamed from: j */
    public final AbstractC34822k<Object> f219012j;

    public C55313a0(InterfaceC1265j<?, T> interfaceC1265j) {
        super((Class<?>) Object.class);
        this.f219010h = interfaceC1265j;
        this.f219011i = null;
        this.f219012j = null;
    }

    @Override // lj3.InterfaceC44136i
    /* renamed from: a */
    public AbstractC34822k<?> mo34140a(AbstractC34818g abstractC34818g, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        AbstractC34822k<?> abstractC34822k = this.f219012j;
        if (abstractC34822k != null) {
            AbstractC34822k<?> abstractC34822kM103987f0 = abstractC34818g.m103987f0(abstractC34822k, interfaceC34815d, this.f219011i);
            return abstractC34822kM103987f0 != this.f219012j ? m172116v0(this.f219010h, this.f219011i, abstractC34822kM103987f0) : this;
        }
        AbstractC34821j abstractC34821jMo3937b = this.f219010h.mo3937b(abstractC34818g.mo103763m());
        return m172116v0(this.f219010h, abstractC34821jMo3937b, abstractC34818g.m103950I(abstractC34821jMo3937b, interfaceC34815d));
    }

    @Override // lj3.InterfaceC44146s
    /* renamed from: b */
    public void mo138787b(AbstractC34818g abstractC34818g) throws JsonMappingException {
        Object obj = this.f219012j;
        if (obj == null || !(obj instanceof InterfaceC44146s)) {
            return;
        }
        ((InterfaceC44146s) obj).mo138787b(abstractC34818g);
    }

    @Override // ij3.AbstractC34822k
    public T deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        Object objDeserialize = this.f219012j.deserialize(abstractC6657h, abstractC34818g);
        if (objDeserialize == null) {
            return null;
        }
        return m172115u0(objDeserialize);
    }

    @Override // nj3.AbstractC55315b0, ij3.AbstractC34822k
    public Object deserializeWithType(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, AbstractC68909e abstractC68909e) throws IOException {
        Object objDeserialize = this.f219012j.deserialize(abstractC6657h, abstractC34818g);
        if (objDeserialize == null) {
            return null;
        }
        return m172115u0(objDeserialize);
    }

    @Override // ij3.AbstractC34822k
    public AbstractC34822k<?> getDelegatee() {
        return this.f219012j;
    }

    @Override // nj3.AbstractC55315b0, ij3.AbstractC34822k
    public Class<?> handledType() {
        return this.f219012j.handledType();
    }

    @Override // ij3.AbstractC34822k
    public EnumC87919f logicalType() {
        return this.f219012j.logicalType();
    }

    @Override // ij3.AbstractC34822k
    public Boolean supportsUpdate(C34817f c34817f) {
        return this.f219012j.supportsUpdate(c34817f);
    }

    /* renamed from: t0 */
    public Object m172114t0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Object obj) throws IOException {
        throw new UnsupportedOperationException(String.format("Cannot update object of type %s (using deserializer for type %s)" + obj.getClass().getName(), this.f219011i));
    }

    /* renamed from: u0 */
    public T m172115u0(Object obj) {
        return this.f219010h.convert(obj);
    }

    /* renamed from: v0 */
    public C55313a0<T> m172116v0(InterfaceC1265j<Object, T> interfaceC1265j, AbstractC34821j abstractC34821j, AbstractC34822k<?> abstractC34822k) {
        C1263h.m3907n0(C55313a0.class, this, "withDelegate");
        return new C55313a0<>(interfaceC1265j, abstractC34821j, abstractC34822k);
    }

    @Override // ij3.AbstractC34822k
    public T deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Object obj) throws IOException {
        if (this.f219011i.m104054r().isAssignableFrom(obj.getClass())) {
            return (T) this.f219012j.deserialize(abstractC6657h, abstractC34818g, obj);
        }
        return (T) m172114t0(abstractC6657h, abstractC34818g, obj);
    }

    public C55313a0(InterfaceC1265j<Object, T> interfaceC1265j, AbstractC34821j abstractC34821j, AbstractC34822k<?> abstractC34822k) {
        super(abstractC34821j);
        this.f219010h = interfaceC1265j;
        this.f219011i = abstractC34821j;
        this.f219012j = abstractC34822k;
    }
}
