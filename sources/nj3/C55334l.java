package nj3;

import ak3.C1263h;
import bj3.AbstractC6657h;
import bj3.EnumC6659j;
import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34818g;
import ij3.AbstractC34821j;
import ij3.AbstractC34822k;
import ij3.AbstractC34826o;
import ij3.EnumC34819h;
import ij3.EnumC34827p;
import ij3.InterfaceC34815d;
import java.io.IOException;
import java.util.EnumMap;
import lj3.AbstractC44148u;
import lj3.AbstractC44150w;
import lj3.InterfaceC44136i;
import lj3.InterfaceC44145r;
import lj3.InterfaceC44146s;
import mj3.C52370v;
import mj3.C52373y;
import sj3.AbstractC68909e;
import zj3.EnumC87919f;

/* compiled from: EnumMapDeserializer.java */
/* renamed from: nj3.l */
/* loaded from: classes10.dex */
public class C55334l extends AbstractC55328i<EnumMap<?, ?>> implements InterfaceC44136i, InterfaceC44146s {
    private static final long serialVersionUID = 1;

    /* renamed from: l */
    public final Class<?> f219089l;

    /* renamed from: m */
    public AbstractC34826o f219090m;

    /* renamed from: n */
    public AbstractC34822k<Object> f219091n;

    /* renamed from: o */
    public final AbstractC68909e f219092o;

    /* renamed from: p */
    public final AbstractC44150w f219093p;

    /* renamed from: q */
    public AbstractC34822k<Object> f219094q;

    /* renamed from: r */
    public C52370v f219095r;

    public C55334l(AbstractC34821j abstractC34821j, AbstractC44150w abstractC44150w, AbstractC34826o abstractC34826o, AbstractC34822k<?> abstractC34822k, AbstractC68909e abstractC68909e, InterfaceC44145r interfaceC44145r) {
        super(abstractC34821j, interfaceC44145r, (Boolean) null);
        this.f219089l = abstractC34821j.mo104053q().m104054r();
        this.f219090m = abstractC34826o;
        this.f219091n = abstractC34822k;
        this.f219092o = abstractC68909e;
        this.f219093p = abstractC44150w;
    }

    @Override // lj3.InterfaceC44136i
    /* renamed from: a */
    public AbstractC34822k<?> mo34140a(AbstractC34818g abstractC34818g, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        AbstractC34826o abstractC34826oM103954K = this.f219090m;
        if (abstractC34826oM103954K == null) {
            abstractC34826oM103954K = abstractC34818g.m103954K(this.f219068h.mo104053q(), interfaceC34815d);
        }
        AbstractC34822k<?> abstractC34822k = this.f219091n;
        AbstractC34821j abstractC34821jMo104048i = this.f219068h.mo104048i();
        AbstractC34822k<?> abstractC34822kM103950I = abstractC34822k == null ? abstractC34818g.m103950I(abstractC34821jMo104048i, interfaceC34815d) : abstractC34818g.m103987f0(abstractC34822k, interfaceC34815d, abstractC34821jMo104048i);
        AbstractC68909e abstractC68909eMo215298g = this.f219092o;
        if (abstractC68909eMo215298g != null) {
            abstractC68909eMo215298g = abstractC68909eMo215298g.mo215298g(interfaceC34815d);
        }
        return m172278z0(abstractC34826oM103954K, abstractC34822kM103950I, abstractC68909eMo215298g, m172154f0(abstractC34818g, interfaceC34815d, abstractC34822kM103950I));
    }

    @Override // lj3.InterfaceC44146s
    /* renamed from: b */
    public void mo138787b(AbstractC34818g abstractC34818g) throws JsonMappingException {
        AbstractC44150w abstractC44150w = this.f219093p;
        if (abstractC44150w != null) {
            if (abstractC44150w.mo138969l()) {
                AbstractC34821j abstractC34821jMo138956E = this.f219093p.mo138956E(abstractC34818g.mo103761l());
                if (abstractC34821jMo138956E == null) {
                    AbstractC34821j abstractC34821j = this.f219068h;
                    abstractC34818g.mo103769q(abstractC34821j, String.format("Invalid delegate-creator definition for %s: value instantiator (%s) returned true for 'canCreateUsingDelegate()', but null for 'getDelegateType()'", abstractC34821j, this.f219093p.getClass().getName()));
                }
                this.f219094q = m172160i0(abstractC34818g, abstractC34821jMo138956E, null);
                return;
            }
            if (!this.f219093p.mo138967i()) {
                if (this.f219093p.mo138965g()) {
                    this.f219095r = C52370v.m164717c(abstractC34818g, this.f219093p, this.f219093p.mo138957F(abstractC34818g.mo103761l()), abstractC34818g.m104004u0(EnumC34827p.ACCEPT_CASE_INSENSITIVE_PROPERTIES));
                    return;
                }
                return;
            }
            AbstractC34821j abstractC34821jMo138953B = this.f219093p.mo138953B(abstractC34818g.mo103761l());
            if (abstractC34821jMo138953B == null) {
                AbstractC34821j abstractC34821j2 = this.f219068h;
                abstractC34818g.mo103769q(abstractC34821j2, String.format("Invalid delegate-creator definition for %s: value instantiator (%s) returned true for 'canCreateUsingArrayDelegate()', but null for 'getArrayDelegateType()'", abstractC34821j2, this.f219093p.getClass().getName()));
            }
            this.f219094q = m172160i0(abstractC34818g, abstractC34821jMo138953B, null);
        }
    }

    @Override // nj3.AbstractC55315b0, ij3.AbstractC34822k
    public Object deserializeWithType(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, AbstractC68909e abstractC68909e) throws IOException {
        return abstractC68909e.mo215296e(abstractC6657h, abstractC34818g);
    }

    @Override // nj3.AbstractC55328i, ij3.AbstractC34822k
    public Object getEmptyValue(AbstractC34818g abstractC34818g) throws JsonMappingException {
        return m172275w0(abstractC34818g);
    }

    @Override // ij3.AbstractC34822k
    public boolean isCachable() {
        return this.f219091n == null && this.f219090m == null && this.f219092o == null;
    }

    @Override // ij3.AbstractC34822k
    public EnumC87919f logicalType() {
        return EnumC87919f.Map;
    }

    @Override // nj3.AbstractC55315b0
    /* renamed from: m0 */
    public AbstractC44150w mo138790m0() {
        return this.f219093p;
    }

    @Override // nj3.AbstractC55328i
    /* renamed from: t0 */
    public AbstractC34822k<Object> mo172240t0() {
        return this.f219091n;
    }

    /* renamed from: v0 */
    public EnumMap<?, ?> m172274v0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        Object objDeserialize;
        C52370v c52370v = this.f219095r;
        C52373y c52373yM164720e = c52370v.m164720e(abstractC6657h, abstractC34818g, null);
        String strMo4125i1 = abstractC6657h.mo28930g1() ? abstractC6657h.mo4125i1() : abstractC6657h.mo28923b1(EnumC6659j.FIELD_NAME) ? abstractC6657h.mo4122f() : null;
        while (strMo4125i1 != null) {
            EnumC6659j enumC6659jMo4128l1 = abstractC6657h.mo4128l1();
            AbstractC44148u abstractC44148uM164719d = c52370v.m164719d(strMo4125i1);
            if (abstractC44148uM164719d == null) {
                Enum r54 = (Enum) this.f219090m.mo65110a(strMo4125i1, abstractC34818g);
                if (r54 != null) {
                    try {
                        if (enumC6659jMo4128l1 != EnumC6659j.VALUE_NULL) {
                            AbstractC68909e abstractC68909e = this.f219092o;
                            objDeserialize = abstractC68909e == null ? this.f219091n.deserialize(abstractC6657h, abstractC34818g) : this.f219091n.deserializeWithType(abstractC6657h, abstractC34818g, abstractC68909e);
                        } else if (!this.f219070j) {
                            objDeserialize = this.f219069i.getNullValue(abstractC34818g);
                        }
                        c52373yM164720e.m164728d(r54, objDeserialize);
                    } catch (Exception e14) {
                        m172251u0(abstractC34818g, e14, this.f219068h.m104054r(), strMo4125i1);
                        return null;
                    }
                } else {
                    if (!abstractC34818g.m104002t0(EnumC34819h.READ_UNKNOWN_ENUM_VALUES_AS_NULL)) {
                        return (EnumMap) abstractC34818g.m103997p0(this.f219089l, strMo4125i1, "value not one of declared Enum instance names for %s", this.f219068h.mo104053q());
                    }
                    abstractC6657h.mo4128l1();
                    abstractC6657h.mo28945u1();
                }
            } else if (c52373yM164720e.m164726b(abstractC44148uM164719d, abstractC44148uM164719d.m138940j(abstractC6657h, abstractC34818g))) {
                abstractC6657h.mo4128l1();
                try {
                    return deserialize(abstractC6657h, abstractC34818g, (EnumMap) c52370v.m164718a(abstractC34818g, c52373yM164720e));
                } catch (Exception e15) {
                    return (EnumMap) m172251u0(abstractC34818g, e15, this.f219068h.m104054r(), strMo4125i1);
                }
            }
            strMo4125i1 = abstractC6657h.mo4125i1();
        }
        try {
            return (EnumMap) c52370v.m164718a(abstractC34818g, c52373yM164720e);
        } catch (Exception e16) {
            m172251u0(abstractC34818g, e16, this.f219068h.m104054r(), strMo4125i1);
            return null;
        }
    }

    /* renamed from: w0 */
    public EnumMap<?, ?> m172275w0(AbstractC34818g abstractC34818g) throws JsonMappingException {
        AbstractC44150w abstractC44150w = this.f219093p;
        if (abstractC44150w == null) {
            return new EnumMap<>(this.f219089l);
        }
        try {
            try {
                return !abstractC44150w.mo138968j() ? (EnumMap) abstractC34818g.m103984c0(handledType(), mo138790m0(), null, "no default constructor found", new Object[0]) : (EnumMap) this.f219093p.mo138982y(abstractC34818g);
            } catch (IOException e14) {
                e = e14;
                return (EnumMap) C1263h.m3893g0(abstractC34818g, e);
            }
        } catch (IOException e15) {
            e = e15;
        }
    }

    @Override // ij3.AbstractC34822k
    /* renamed from: x0, reason: merged with bridge method [inline-methods] */
    public EnumMap<?, ?> deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        if (this.f219095r != null) {
            return m172274v0(abstractC6657h, abstractC34818g);
        }
        AbstractC34822k<Object> abstractC34822k = this.f219094q;
        if (abstractC34822k != null) {
            return (EnumMap) this.f219093p.mo138983z(abstractC34818g, abstractC34822k.deserialize(abstractC6657h, abstractC34818g));
        }
        int iMo28931h = abstractC6657h.mo28931h();
        if (iMo28931h != 1 && iMo28931h != 2) {
            if (iMo28931h == 3) {
                return mo138753o(abstractC6657h, abstractC34818g);
            }
            if (iMo28931h != 5) {
                return iMo28931h != 6 ? (EnumMap) abstractC34818g.m103988g0(m172168o0(abstractC34818g), abstractC6657h) : m172171q(abstractC6657h, abstractC34818g);
            }
        }
        return deserialize(abstractC6657h, abstractC34818g, m172275w0(abstractC34818g));
    }

    @Override // ij3.AbstractC34822k
    /* renamed from: y0, reason: merged with bridge method [inline-methods] */
    public EnumMap<?, ?> deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, EnumMap enumMap) throws IOException {
        String strMo4122f;
        Object objDeserialize;
        abstractC6657h.mo28941r1(enumMap);
        AbstractC34822k<Object> abstractC34822k = this.f219091n;
        AbstractC68909e abstractC68909e = this.f219092o;
        if (abstractC6657h.mo28930g1()) {
            strMo4122f = abstractC6657h.mo4125i1();
        } else {
            EnumC6659j enumC6659jMo28929g = abstractC6657h.mo28929g();
            EnumC6659j enumC6659j = EnumC6659j.FIELD_NAME;
            if (enumC6659jMo28929g != enumC6659j) {
                if (enumC6659jMo28929g != EnumC6659j.END_OBJECT) {
                    abstractC34818g.m103961N0(this, enumC6659j, null, new Object[0]);
                }
                return enumMap;
            }
            strMo4122f = abstractC6657h.mo4122f();
        }
        while (strMo4122f != null) {
            Enum r34 = (Enum) this.f219090m.mo65110a(strMo4122f, abstractC34818g);
            EnumC6659j enumC6659jMo4128l1 = abstractC6657h.mo4128l1();
            if (r34 != null) {
                try {
                    if (enumC6659jMo4128l1 != EnumC6659j.VALUE_NULL) {
                        objDeserialize = abstractC68909e == null ? abstractC34822k.deserialize(abstractC6657h, abstractC34818g) : abstractC34822k.deserializeWithType(abstractC6657h, abstractC34818g, abstractC68909e);
                    } else if (!this.f219070j) {
                        objDeserialize = this.f219069i.getNullValue(abstractC34818g);
                    }
                    enumMap.put((EnumMap) r34, (Enum) objDeserialize);
                } catch (Exception e14) {
                    return (EnumMap) m172251u0(abstractC34818g, e14, enumMap, strMo4122f);
                }
            } else {
                if (!abstractC34818g.m104002t0(EnumC34819h.READ_UNKNOWN_ENUM_VALUES_AS_NULL)) {
                    return (EnumMap) abstractC34818g.m103997p0(this.f219089l, strMo4122f, "value not one of declared Enum instance names for %s", this.f219068h.mo104053q());
                }
                abstractC6657h.mo28945u1();
            }
            strMo4122f = abstractC6657h.mo4125i1();
        }
        return enumMap;
    }

    /* renamed from: z0 */
    public C55334l m172278z0(AbstractC34826o abstractC34826o, AbstractC34822k<?> abstractC34822k, AbstractC68909e abstractC68909e, InterfaceC44145r interfaceC44145r) {
        return (abstractC34826o == this.f219090m && interfaceC44145r == this.f219069i && abstractC34822k == this.f219091n && abstractC68909e == this.f219092o) ? this : new C55334l(this, abstractC34826o, abstractC34822k, abstractC68909e, interfaceC44145r);
    }

    public C55334l(C55334l c55334l, AbstractC34826o abstractC34826o, AbstractC34822k<?> abstractC34822k, AbstractC68909e abstractC68909e, InterfaceC44145r interfaceC44145r) {
        super(c55334l, interfaceC44145r, c55334l.f219071k);
        this.f219089l = c55334l.f219089l;
        this.f219090m = abstractC34826o;
        this.f219091n = abstractC34822k;
        this.f219092o = abstractC68909e;
        this.f219093p = c55334l.f219093p;
        this.f219094q = c55334l.f219094q;
        this.f219095r = c55334l.f219095r;
    }
}
