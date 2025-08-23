package nj3;

import ak3.EnumC1254a;
import bj3.AbstractC6657h;
import bj3.EnumC6659j;
import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34818g;
import ij3.AbstractC34821j;
import ij3.AbstractC34822k;
import ij3.InterfaceC34815d;
import java.io.IOException;
import lj3.AbstractC44150w;
import lj3.InterfaceC44136i;
import sj3.AbstractC68909e;
import zj3.EnumC87919f;

/* compiled from: ReferenceTypeDeserializer.java */
/* renamed from: nj3.y */
/* loaded from: classes10.dex */
public abstract class AbstractC55350y<T> extends AbstractC55315b0<T> implements InterfaceC44136i {
    private static final long serialVersionUID = 2;

    /* renamed from: h */
    public final AbstractC34821j f219180h;

    /* renamed from: i */
    public final AbstractC44150w f219181i;

    /* renamed from: j */
    public final AbstractC68909e f219182j;

    /* renamed from: k */
    public final AbstractC34822k<Object> f219183k;

    public AbstractC55350y(AbstractC34821j abstractC34821j, AbstractC44150w abstractC44150w, AbstractC68909e abstractC68909e, AbstractC34822k<?> abstractC34822k) {
        super(abstractC34821j);
        this.f219181i = abstractC44150w;
        this.f219180h = abstractC34821j;
        this.f219183k = abstractC34822k;
        this.f219182j = abstractC68909e;
    }

    @Override // lj3.InterfaceC44136i
    /* renamed from: a */
    public AbstractC34822k<?> mo34140a(AbstractC34818g abstractC34818g, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        AbstractC34822k<?> abstractC34822k = this.f219183k;
        AbstractC34822k<?> abstractC34822kM103950I = abstractC34822k == null ? abstractC34818g.m103950I(this.f219180h.mo49468a(), interfaceC34815d) : abstractC34818g.m103987f0(abstractC34822k, interfaceC34815d, this.f219180h.mo49468a());
        AbstractC68909e abstractC68909eMo215298g = this.f219182j;
        if (abstractC68909eMo215298g != null) {
            abstractC68909eMo215298g = abstractC68909eMo215298g.mo215298g(interfaceC34815d);
        }
        return (abstractC34822kM103950I == this.f219183k && abstractC68909eMo215298g == this.f219182j) ? this : mo172197w0(abstractC68909eMo215298g, abstractC34822kM103950I);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ij3.AbstractC34822k
    public T deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        AbstractC44150w abstractC44150w = this.f219181i;
        if (abstractC44150w != null) {
            return (T) deserialize(abstractC6657h, abstractC34818g, abstractC44150w.mo138982y(abstractC34818g));
        }
        AbstractC68909e abstractC68909e = this.f219182j;
        return (T) mo172195u0(abstractC68909e == null ? this.f219183k.deserialize(abstractC6657h, abstractC34818g) : this.f219183k.deserializeWithType(abstractC6657h, abstractC34818g, abstractC68909e));
    }

    @Override // nj3.AbstractC55315b0, ij3.AbstractC34822k
    public Object deserializeWithType(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, AbstractC68909e abstractC68909e) throws IOException {
        if (abstractC6657h.mo28923b1(EnumC6659j.VALUE_NULL)) {
            return getNullValue(abstractC34818g);
        }
        AbstractC68909e abstractC68909e2 = this.f219182j;
        return abstractC68909e2 == null ? deserialize(abstractC6657h, abstractC34818g) : mo172195u0(abstractC68909e2.mo215294c(abstractC6657h, abstractC34818g));
    }

    @Override // ij3.AbstractC34822k
    public EnumC1254a getEmptyAccessPattern() {
        return EnumC1254a.DYNAMIC;
    }

    @Override // ij3.AbstractC34822k
    public EnumC1254a getNullAccessPattern() {
        return EnumC1254a.DYNAMIC;
    }

    @Override // ij3.AbstractC34822k, lj3.InterfaceC44145r
    public abstract T getNullValue(AbstractC34818g abstractC34818g) throws JsonMappingException;

    @Override // ij3.AbstractC34822k
    public EnumC87919f logicalType() {
        AbstractC34822k<Object> abstractC34822k = this.f219183k;
        return abstractC34822k != null ? abstractC34822k.logicalType() : super.logicalType();
    }

    @Override // nj3.AbstractC55315b0
    /* renamed from: m0 */
    public AbstractC44150w mo138790m0() {
        return this.f219181i;
    }

    @Override // nj3.AbstractC55315b0
    /* renamed from: n0 */
    public AbstractC34821j mo138791n0() {
        return this.f219180h;
    }

    /* renamed from: t0 */
    public abstract Object mo172194t0(T t14);

    /* renamed from: u0 */
    public abstract T mo172195u0(Object obj);

    /* renamed from: v0 */
    public abstract T mo172196v0(T t14, Object obj);

    /* renamed from: w0 */
    public abstract AbstractC55350y<T> mo172197w0(AbstractC68909e abstractC68909e, AbstractC34822k<?> abstractC34822k);

    @Override // ij3.AbstractC34822k
    public T deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, T t14) throws IOException {
        Object objDeserializeWithType;
        Object objDeserializeWithType2;
        if (!this.f219183k.supportsUpdate(abstractC34818g.mo103761l()).equals(Boolean.FALSE) && this.f219182j == null) {
            Object objMo172194t0 = mo172194t0(t14);
            if (objMo172194t0 == null) {
                AbstractC68909e abstractC68909e = this.f219182j;
                if (abstractC68909e == null) {
                    objDeserializeWithType2 = this.f219183k.deserialize(abstractC6657h, abstractC34818g);
                } else {
                    objDeserializeWithType2 = this.f219183k.deserializeWithType(abstractC6657h, abstractC34818g, abstractC68909e);
                }
                return mo172195u0(objDeserializeWithType2);
            }
            objDeserializeWithType = this.f219183k.deserialize(abstractC6657h, abstractC34818g, objMo172194t0);
        } else {
            AbstractC68909e abstractC68909e2 = this.f219182j;
            if (abstractC68909e2 == null) {
                objDeserializeWithType = this.f219183k.deserialize(abstractC6657h, abstractC34818g);
            } else {
                objDeserializeWithType = this.f219183k.deserializeWithType(abstractC6657h, abstractC34818g, abstractC68909e2);
            }
        }
        return mo172196v0(t14, objDeserializeWithType);
    }
}
