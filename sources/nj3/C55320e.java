package nj3;

import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34818g;
import ij3.AbstractC34821j;
import ij3.AbstractC34822k;
import ij3.C34817f;
import java.util.concurrent.atomic.AtomicReference;
import lj3.AbstractC44150w;
import sj3.AbstractC68909e;

/* compiled from: AtomicReferenceDeserializer.java */
/* renamed from: nj3.e */
/* loaded from: classes10.dex */
public class C55320e extends AbstractC55350y<AtomicReference<Object>> {
    private static final long serialVersionUID = 1;

    public C55320e(AbstractC34821j abstractC34821j, AbstractC44150w abstractC44150w, AbstractC68909e abstractC68909e, AbstractC34822k<?> abstractC34822k) {
        super(abstractC34821j, abstractC44150w, abstractC68909e, abstractC34822k);
    }

    @Override // nj3.AbstractC55350y
    /* renamed from: A0, reason: merged with bridge method [inline-methods] */
    public AtomicReference<Object> mo172196v0(AtomicReference<Object> atomicReference, Object obj) {
        atomicReference.set(obj);
        return atomicReference;
    }

    @Override // nj3.AbstractC55350y
    /* renamed from: B0, reason: merged with bridge method [inline-methods] */
    public C55320e mo172197w0(AbstractC68909e abstractC68909e, AbstractC34822k<?> abstractC34822k) {
        return new C55320e(this.f219180h, this.f219181i, abstractC68909e, abstractC34822k);
    }

    @Override // ij3.AbstractC34822k, lj3.InterfaceC44145r
    public Object getAbsentValue(AbstractC34818g abstractC34818g) throws JsonMappingException {
        return null;
    }

    @Override // ij3.AbstractC34822k
    public Object getEmptyValue(AbstractC34818g abstractC34818g) throws JsonMappingException {
        return getNullValue(abstractC34818g);
    }

    @Override // ij3.AbstractC34822k
    public Boolean supportsUpdate(C34817f c34817f) {
        return Boolean.TRUE;
    }

    @Override // nj3.AbstractC55350y, ij3.AbstractC34822k, lj3.InterfaceC44145r
    /* renamed from: x0, reason: merged with bridge method [inline-methods] */
    public AtomicReference<Object> getNullValue(AbstractC34818g abstractC34818g) throws JsonMappingException {
        return new AtomicReference<>(this.f219183k.getNullValue(abstractC34818g));
    }

    @Override // nj3.AbstractC55350y
    /* renamed from: y0, reason: merged with bridge method [inline-methods] */
    public Object mo172194t0(AtomicReference<Object> atomicReference) {
        return atomicReference.get();
    }

    @Override // nj3.AbstractC55350y
    /* renamed from: z0, reason: merged with bridge method [inline-methods] */
    public AtomicReference<Object> mo172195u0(Object obj) {
        return new AtomicReference<>(obj);
    }
}
