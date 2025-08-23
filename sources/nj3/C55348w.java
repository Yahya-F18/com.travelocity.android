package nj3;

import aj3.InterfaceC1146k;
import ak3.C1274s;
import ak3.EnumC1254a;
import bj3.AbstractC6657h;
import bj3.EnumC6659j;
import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34818g;
import ij3.AbstractC34821j;
import ij3.AbstractC34822k;
import ij3.EnumC34819h;
import ij3.InterfaceC34815d;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.Objects;
import jj3.InterfaceC37005a;
import lj3.InterfaceC44136i;
import lj3.InterfaceC44145r;
import sj3.AbstractC68909e;
import zj3.C87914a;
import zj3.EnumC87919f;

/* compiled from: ObjectArrayDeserializer.java */
@InterfaceC37005a
/* renamed from: nj3.w */
/* loaded from: classes10.dex */
public class C55348w extends AbstractC55328i<Object[]> implements InterfaceC44136i {
    private static final long serialVersionUID = 1;

    /* renamed from: l */
    public final boolean f219170l;

    /* renamed from: m */
    public final Class<?> f219171m;

    /* renamed from: n */
    public AbstractC34822k<Object> f219172n;

    /* renamed from: o */
    public final AbstractC68909e f219173o;

    /* renamed from: p */
    public final Object[] f219174p;

    public C55348w(AbstractC34821j abstractC34821j, AbstractC34822k<Object> abstractC34822k, AbstractC68909e abstractC68909e) {
        super(abstractC34821j, (InterfaceC44145r) null, (Boolean) null);
        C87914a c87914a = (C87914a) abstractC34821j;
        Class<?> clsM104054r = c87914a.mo104048i().m104054r();
        this.f219171m = clsM104054r;
        this.f219170l = clsM104054r == Object.class;
        this.f219172n = abstractC34822k;
        this.f219173o = abstractC68909e;
        this.f219174p = c87914a.m276506e0();
    }

    /* renamed from: A0 */
    public C55348w m172376A0(AbstractC68909e abstractC68909e, AbstractC34822k<?> abstractC34822k, InterfaceC44145r interfaceC44145r, Boolean bool) {
        return (Objects.equals(bool, this.f219071k) && interfaceC44145r == this.f219069i && abstractC34822k == this.f219172n && abstractC68909e == this.f219173o) ? this : new C55348w(this, abstractC34822k, abstractC68909e, interfaceC44145r, bool);
    }

    @Override // lj3.InterfaceC44136i
    /* renamed from: a */
    public AbstractC34822k<?> mo34140a(AbstractC34818g abstractC34818g, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        AbstractC34822k<?> abstractC34822k = this.f219172n;
        Boolean boolM172162j0 = m172162j0(abstractC34818g, interfaceC34815d, this.f219068h.m104054r(), InterfaceC1146k.a.ACCEPT_SINGLE_VALUE_AS_ARRAY);
        AbstractC34822k<?> abstractC34822kM172158h0 = m172158h0(abstractC34818g, interfaceC34815d, abstractC34822k);
        AbstractC34821j abstractC34821jMo104048i = this.f219068h.mo104048i();
        AbstractC34822k<?> abstractC34822kM103950I = abstractC34822kM172158h0 == null ? abstractC34818g.m103950I(abstractC34821jMo104048i, interfaceC34815d) : abstractC34818g.m103987f0(abstractC34822kM172158h0, interfaceC34815d, abstractC34821jMo104048i);
        AbstractC68909e abstractC68909eMo215298g = this.f219173o;
        if (abstractC68909eMo215298g != null) {
            abstractC68909eMo215298g = abstractC68909eMo215298g.mo215298g(interfaceC34815d);
        }
        return m172376A0(abstractC68909eMo215298g, abstractC34822kM103950I, m172154f0(abstractC34818g, interfaceC34815d, abstractC34822kM103950I), boolM172162j0);
    }

    @Override // nj3.AbstractC55328i, ij3.AbstractC34822k
    public EnumC1254a getEmptyAccessPattern() {
        return EnumC1254a.CONSTANT;
    }

    @Override // nj3.AbstractC55328i, ij3.AbstractC34822k
    public Object getEmptyValue(AbstractC34818g abstractC34818g) throws JsonMappingException {
        return this.f219174p;
    }

    @Override // ij3.AbstractC34822k
    public boolean isCachable() {
        return this.f219172n == null && this.f219173o == null;
    }

    @Override // ij3.AbstractC34822k
    public EnumC87919f logicalType() {
        return EnumC87919f.Array;
    }

    @Override // nj3.AbstractC55328i
    /* renamed from: t0 */
    public AbstractC34822k<Object> mo172240t0() {
        return this.f219172n;
    }

    @Override // ij3.AbstractC34822k
    /* renamed from: v0, reason: merged with bridge method [inline-methods] */
    public Object[] deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        Object objDeserialize;
        int i14;
        if (!abstractC6657h.mo28928f1()) {
            return m172381z0(abstractC6657h, abstractC34818g);
        }
        C1274s c1274sM104008w0 = abstractC34818g.m104008w0();
        Object[] objArrM3981i = c1274sM104008w0.m3981i();
        AbstractC68909e abstractC68909e = this.f219173o;
        int i15 = 0;
        while (true) {
            try {
                EnumC6659j enumC6659jMo4128l1 = abstractC6657h.mo4128l1();
                if (enumC6659jMo4128l1 == EnumC6659j.END_ARRAY) {
                    break;
                }
                try {
                    if (enumC6659jMo4128l1 != EnumC6659j.VALUE_NULL) {
                        objDeserialize = abstractC68909e == null ? this.f219172n.deserialize(abstractC6657h, abstractC34818g) : this.f219172n.deserializeWithType(abstractC6657h, abstractC34818g, abstractC68909e);
                    } else if (!this.f219070j) {
                        objDeserialize = this.f219069i.getNullValue(abstractC34818g);
                    }
                    objArrM3981i[i15] = objDeserialize;
                    i15 = i14;
                } catch (Exception e14) {
                    e = e14;
                    i15 = i14;
                    throw JsonMappingException.m49480s(e, objArrM3981i, c1274sM104008w0.m3976d() + i15);
                }
                if (i15 >= objArrM3981i.length) {
                    objArrM3981i = c1274sM104008w0.m3975c(objArrM3981i);
                    i15 = 0;
                }
                i14 = i15 + 1;
            } catch (Exception e15) {
                e = e15;
            }
        }
        Object[] objArrM3978f = this.f219170l ? c1274sM104008w0.m3978f(objArrM3981i, i15) : c1274sM104008w0.m3979g(objArrM3981i, i15, this.f219171m);
        abstractC34818g.m103965P0(c1274sM104008w0);
        return objArrM3978f;
    }

    @Override // ij3.AbstractC34822k
    /* renamed from: w0, reason: merged with bridge method [inline-methods] */
    public Object[] deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Object[] objArr) throws IOException {
        Object objDeserialize;
        int i14;
        if (!abstractC6657h.mo28928f1()) {
            Object[] objArrM172381z0 = m172381z0(abstractC6657h, abstractC34818g);
            if (objArrM172381z0 == null) {
                return objArr;
            }
            int length = objArr.length;
            Object[] objArr2 = new Object[objArrM172381z0.length + length];
            System.arraycopy(objArr, 0, objArr2, 0, length);
            System.arraycopy(objArrM172381z0, 0, objArr2, length, objArrM172381z0.length);
            return objArr2;
        }
        C1274s c1274sM104008w0 = abstractC34818g.m104008w0();
        int length2 = objArr.length;
        Object[] objArrM3982j = c1274sM104008w0.m3982j(objArr, length2);
        AbstractC68909e abstractC68909e = this.f219173o;
        while (true) {
            try {
                EnumC6659j enumC6659jMo4128l1 = abstractC6657h.mo4128l1();
                if (enumC6659jMo4128l1 == EnumC6659j.END_ARRAY) {
                    break;
                }
                try {
                    if (enumC6659jMo4128l1 != EnumC6659j.VALUE_NULL) {
                        objDeserialize = abstractC68909e == null ? this.f219172n.deserialize(abstractC6657h, abstractC34818g) : this.f219172n.deserializeWithType(abstractC6657h, abstractC34818g, abstractC68909e);
                    } else if (!this.f219070j) {
                        objDeserialize = this.f219069i.getNullValue(abstractC34818g);
                    }
                    objArrM3982j[length2] = objDeserialize;
                    length2 = i14;
                } catch (Exception e14) {
                    e = e14;
                    length2 = i14;
                    throw JsonMappingException.m49480s(e, objArrM3982j, c1274sM104008w0.m3976d() + length2);
                }
                if (length2 >= objArrM3982j.length) {
                    objArrM3982j = c1274sM104008w0.m3975c(objArrM3982j);
                    length2 = 0;
                }
                i14 = length2 + 1;
            } catch (Exception e15) {
                e = e15;
            }
        }
        Object[] objArrM3978f = this.f219170l ? c1274sM104008w0.m3978f(objArrM3982j, length2) : c1274sM104008w0.m3979g(objArrM3982j, length2, this.f219171m);
        abstractC34818g.m103965P0(c1274sM104008w0);
        return objArrM3978f;
    }

    /* renamed from: x0 */
    public Byte[] m172379x0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        byte[] bArrMo4133r = abstractC6657h.mo4133r(abstractC34818g.m103970S());
        Byte[] bArr = new Byte[bArrMo4133r.length];
        int length = bArrMo4133r.length;
        for (int i14 = 0; i14 < length; i14++) {
            bArr[i14] = Byte.valueOf(bArrMo4133r[i14]);
        }
        return bArr;
    }

    @Override // nj3.AbstractC55315b0, ij3.AbstractC34822k
    /* renamed from: y0, reason: merged with bridge method [inline-methods] */
    public Object[] deserializeWithType(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, AbstractC68909e abstractC68909e) throws IOException {
        return (Object[]) abstractC68909e.mo215295d(abstractC6657h, abstractC34818g);
    }

    /* renamed from: z0 */
    public Object[] m172381z0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        Object objDeserialize;
        Boolean bool = this.f219071k;
        if (bool != Boolean.TRUE && (bool != null || !abstractC34818g.m104002t0(EnumC34819h.ACCEPT_SINGLE_VALUE_AS_ARRAY))) {
            return abstractC6657h.mo28923b1(EnumC6659j.VALUE_STRING) ? this.f219171m == Byte.class ? m172379x0(abstractC6657h, abstractC34818g) : m172171q(abstractC6657h, abstractC34818g) : (Object[]) abstractC34818g.m103988g0(this.f219068h, abstractC6657h);
        }
        if (!abstractC6657h.mo28923b1(EnumC6659j.VALUE_NULL)) {
            AbstractC68909e abstractC68909e = this.f219173o;
            objDeserialize = abstractC68909e == null ? this.f219172n.deserialize(abstractC6657h, abstractC34818g) : this.f219172n.deserializeWithType(abstractC6657h, abstractC34818g, abstractC68909e);
        } else {
            if (this.f219070j) {
                return this.f219174p;
            }
            objDeserialize = this.f219069i.getNullValue(abstractC34818g);
        }
        Object[] objArr = this.f219170l ? new Object[1] : (Object[]) Array.newInstance(this.f219171m, 1);
        objArr[0] = objDeserialize;
        return objArr;
    }

    public C55348w(C55348w c55348w, AbstractC34822k<Object> abstractC34822k, AbstractC68909e abstractC68909e, InterfaceC44145r interfaceC44145r, Boolean bool) {
        super(c55348w, interfaceC44145r, bool);
        this.f219171m = c55348w.f219171m;
        this.f219170l = c55348w.f219170l;
        this.f219174p = c55348w.f219174p;
        this.f219172n = abstractC34822k;
        this.f219173o = abstractC68909e;
    }
}
