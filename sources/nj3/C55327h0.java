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
import ij3.C34817f;
import ij3.EnumC34819h;
import ij3.InterfaceC34815d;
import java.io.IOException;
import java.util.Objects;
import jj3.InterfaceC37005a;
import lj3.InterfaceC44136i;
import lj3.InterfaceC44145r;
import mj3.C52365q;
import sj3.AbstractC68909e;
import zj3.EnumC87919f;

/* compiled from: StringArrayDeserializer.java */
@InterfaceC37005a
/* renamed from: nj3.h0 */
/* loaded from: classes10.dex */
public final class C55327h0 extends AbstractC55315b0<String[]> implements InterfaceC44136i {

    /* renamed from: l */
    public static final String[] f219062l = new String[0];

    /* renamed from: m */
    public static final C55327h0 f219063m = new C55327h0();
    private static final long serialVersionUID = 2;

    /* renamed from: h */
    public AbstractC34822k<String> f219064h;

    /* renamed from: i */
    public final InterfaceC44145r f219065i;

    /* renamed from: j */
    public final Boolean f219066j;

    /* renamed from: k */
    public final boolean f219067k;

    public C55327h0() {
        this(null, null, null);
    }

    @Override // lj3.InterfaceC44136i
    /* renamed from: a */
    public AbstractC34822k<?> mo34140a(AbstractC34818g abstractC34818g, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        AbstractC34822k<?> abstractC34822kM172158h0 = m172158h0(abstractC34818g, interfaceC34815d, this.f219064h);
        AbstractC34821j abstractC34821jM103938C = abstractC34818g.m103938C(String.class);
        AbstractC34822k<?> abstractC34822kM103950I = abstractC34822kM172158h0 == null ? abstractC34818g.m103950I(abstractC34821jM103938C, interfaceC34815d) : abstractC34818g.m103987f0(abstractC34822kM172158h0, interfaceC34815d, abstractC34821jM103938C);
        Boolean boolM172162j0 = m172162j0(abstractC34818g, interfaceC34815d, String[].class, InterfaceC1146k.a.ACCEPT_SINGLE_VALUE_AS_ARRAY);
        InterfaceC44145r interfaceC44145rM172154f0 = m172154f0(abstractC34818g, interfaceC34815d, abstractC34822kM103950I);
        if (abstractC34822kM103950I != null && m172173r0(abstractC34822kM103950I)) {
            abstractC34822kM103950I = null;
        }
        return (this.f219064h == abstractC34822kM103950I && Objects.equals(this.f219066j, boolM172162j0) && this.f219065i == interfaceC44145rM172154f0) ? this : new C55327h0(abstractC34822kM103950I, interfaceC44145rM172154f0, boolM172162j0);
    }

    @Override // nj3.AbstractC55315b0, ij3.AbstractC34822k
    public Object deserializeWithType(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, AbstractC68909e abstractC68909e) throws IOException {
        return abstractC68909e.mo215295d(abstractC6657h, abstractC34818g);
    }

    @Override // ij3.AbstractC34822k
    public EnumC1254a getEmptyAccessPattern() {
        return EnumC1254a.CONSTANT;
    }

    @Override // ij3.AbstractC34822k
    public Object getEmptyValue(AbstractC34818g abstractC34818g) throws JsonMappingException {
        return f219062l;
    }

    @Override // ij3.AbstractC34822k
    public EnumC87919f logicalType() {
        return EnumC87919f.Array;
    }

    @Override // ij3.AbstractC34822k
    public Boolean supportsUpdate(C34817f c34817f) {
        return Boolean.TRUE;
    }

    /* renamed from: t0 */
    public final String[] m172247t0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, String[] strArr) throws IOException {
        int length;
        Object[] objArrM3982j;
        String strDeserialize;
        int i14;
        C1274s c1274sM104008w0 = abstractC34818g.m104008w0();
        if (strArr == null) {
            objArrM3982j = c1274sM104008w0.m3981i();
            length = 0;
        } else {
            length = strArr.length;
            objArrM3982j = c1274sM104008w0.m3982j(strArr, length);
        }
        AbstractC34822k<String> abstractC34822k = this.f219064h;
        while (true) {
            try {
            } catch (Exception e14) {
                e = e14;
            }
            try {
                if (abstractC6657h.mo28934k1() == null) {
                    EnumC6659j enumC6659jMo28929g = abstractC6657h.mo28929g();
                    if (enumC6659jMo28929g == EnumC6659j.END_ARRAY) {
                        String[] strArr2 = (String[]) c1274sM104008w0.m3979g(objArrM3982j, length, String.class);
                        abstractC34818g.m103965P0(c1274sM104008w0);
                        return strArr2;
                    }
                    if (enumC6659jMo28929g != EnumC6659j.VALUE_NULL) {
                        strDeserialize = abstractC34822k.deserialize(abstractC6657h, abstractC34818g);
                    } else if (!this.f219067k) {
                        strDeserialize = (String) this.f219065i.getNullValue(abstractC34818g);
                    }
                } else {
                    strDeserialize = abstractC34822k.deserialize(abstractC6657h, abstractC34818g);
                }
                objArrM3982j[length] = strDeserialize;
                length = i14;
            } catch (Exception e15) {
                e = e15;
                length = i14;
                throw JsonMappingException.m49480s(e, String.class, length);
            }
            if (length >= objArrM3982j.length) {
                objArrM3982j = c1274sM104008w0.m3975c(objArrM3982j);
                length = 0;
            }
            i14 = length + 1;
        }
    }

    @Override // ij3.AbstractC34822k
    /* renamed from: u0, reason: merged with bridge method [inline-methods] */
    public String[] deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        int i14;
        if (!abstractC6657h.mo28928f1()) {
            return m172250w0(abstractC6657h, abstractC34818g);
        }
        if (this.f219064h != null) {
            return m172247t0(abstractC6657h, abstractC34818g, null);
        }
        C1274s c1274sM104008w0 = abstractC34818g.m104008w0();
        Object[] objArrM3981i = c1274sM104008w0.m3981i();
        int i15 = 0;
        while (true) {
            try {
                String strMo28934k1 = abstractC6657h.mo28934k1();
                try {
                    if (strMo28934k1 == null) {
                        EnumC6659j enumC6659jMo28929g = abstractC6657h.mo28929g();
                        if (enumC6659jMo28929g == EnumC6659j.END_ARRAY) {
                            String[] strArr = (String[]) c1274sM104008w0.m3979g(objArrM3981i, i15, String.class);
                            abstractC34818g.m103965P0(c1274sM104008w0);
                            return strArr;
                        }
                        if (enumC6659jMo28929g != EnumC6659j.VALUE_NULL) {
                            strMo28934k1 = m172144Z(abstractC6657h, abstractC34818g);
                        } else if (!this.f219067k) {
                            strMo28934k1 = (String) this.f219065i.getNullValue(abstractC34818g);
                        }
                    }
                    objArrM3981i[i15] = strMo28934k1;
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
    }

    @Override // ij3.AbstractC34822k
    /* renamed from: v0, reason: merged with bridge method [inline-methods] */
    public String[] deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, String[] strArr) throws IOException {
        if (!abstractC6657h.mo28928f1()) {
            String[] strArrM172250w0 = m172250w0(abstractC6657h, abstractC34818g);
            if (strArrM172250w0 == null) {
                return strArr;
            }
            int length = strArr.length;
            String[] strArr2 = new String[strArrM172250w0.length + length];
            System.arraycopy(strArr, 0, strArr2, 0, length);
            System.arraycopy(strArrM172250w0, 0, strArr2, length, strArrM172250w0.length);
            return strArr2;
        }
        if (this.f219064h != null) {
            return m172247t0(abstractC6657h, abstractC34818g, strArr);
        }
        C1274s c1274sM104008w0 = abstractC34818g.m104008w0();
        int length2 = strArr.length;
        Object[] objArrM3982j = c1274sM104008w0.m3982j(strArr, length2);
        while (true) {
            try {
                String strMo28934k1 = abstractC6657h.mo28934k1();
                if (strMo28934k1 == null) {
                    EnumC6659j enumC6659jMo28929g = abstractC6657h.mo28929g();
                    if (enumC6659jMo28929g == EnumC6659j.END_ARRAY) {
                        String[] strArr3 = (String[]) c1274sM104008w0.m3979g(objArrM3982j, length2, String.class);
                        abstractC34818g.m103965P0(c1274sM104008w0);
                        return strArr3;
                    }
                    if (enumC6659jMo28929g != EnumC6659j.VALUE_NULL) {
                        strMo28934k1 = m172144Z(abstractC6657h, abstractC34818g);
                    } else {
                        if (this.f219067k) {
                            return f219062l;
                        }
                        strMo28934k1 = (String) this.f219065i.getNullValue(abstractC34818g);
                    }
                }
                if (length2 >= objArrM3982j.length) {
                    objArrM3982j = c1274sM104008w0.m3975c(objArrM3982j);
                    length2 = 0;
                }
                int i14 = length2 + 1;
                try {
                    objArrM3982j[length2] = strMo28934k1;
                    length2 = i14;
                } catch (Exception e14) {
                    e = e14;
                    length2 = i14;
                    throw JsonMappingException.m49480s(e, objArrM3982j, c1274sM104008w0.m3976d() + length2);
                }
            } catch (Exception e15) {
                e = e15;
            }
        }
    }

    /* renamed from: w0 */
    public final String[] m172250w0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        Boolean bool = this.f219066j;
        if (bool == Boolean.TRUE || (bool == null && abstractC34818g.m104002t0(EnumC34819h.ACCEPT_SINGLE_VALUE_AS_ARRAY))) {
            return new String[]{abstractC6657h.mo28923b1(EnumC6659j.VALUE_NULL) ? (String) this.f219065i.getNullValue(abstractC34818g) : m172144Z(abstractC6657h, abstractC34818g)};
        }
        return abstractC6657h.mo28923b1(EnumC6659j.VALUE_STRING) ? m172171q(abstractC6657h, abstractC34818g) : (String[]) abstractC34818g.m103990i0(this.f219015d, abstractC6657h);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C55327h0(AbstractC34822k<?> abstractC34822k, InterfaceC44145r interfaceC44145r, Boolean bool) {
        super((Class<?>) String[].class);
        this.f219064h = abstractC34822k;
        this.f219065i = interfaceC44145r;
        this.f219066j = bool;
        this.f219067k = C52365q.m164704b(interfaceC44145r);
    }
}
