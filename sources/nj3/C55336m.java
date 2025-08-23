package nj3;

import aj3.InterfaceC1146k;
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
import java.util.EnumSet;
import java.util.Objects;
import lj3.InterfaceC44136i;
import lj3.InterfaceC44145r;
import mj3.C52365q;
import sj3.AbstractC68909e;
import zj3.EnumC87919f;

/* compiled from: EnumSetDeserializer.java */
/* renamed from: nj3.m */
/* loaded from: classes10.dex */
public class C55336m extends AbstractC55315b0<EnumSet<?>> implements InterfaceC44136i {
    private static final long serialVersionUID = 1;

    /* renamed from: h */
    public final AbstractC34821j f219096h;

    /* renamed from: i */
    public AbstractC34822k<Enum<?>> f219097i;

    /* renamed from: j */
    public final InterfaceC44145r f219098j;

    /* renamed from: k */
    public final boolean f219099k;

    /* renamed from: l */
    public final Boolean f219100l;

    /* JADX WARN: Multi-variable type inference failed */
    public C55336m(AbstractC34821j abstractC34821j, AbstractC34822k<?> abstractC34822k) {
        super((Class<?>) EnumSet.class);
        this.f219096h = abstractC34821j;
        if (abstractC34821j.m104024G()) {
            this.f219097i = abstractC34822k;
            this.f219100l = null;
            this.f219098j = null;
            this.f219099k = false;
            return;
        }
        throw new IllegalArgumentException("Type " + abstractC34821j + " not Java Enum type");
    }

    @Override // lj3.InterfaceC44136i
    /* renamed from: a */
    public AbstractC34822k<?> mo34140a(AbstractC34818g abstractC34818g, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        Boolean boolM172162j0 = m172162j0(abstractC34818g, interfaceC34815d, EnumSet.class, InterfaceC1146k.a.ACCEPT_SINGLE_VALUE_AS_ARRAY);
        AbstractC34822k<Enum<?>> abstractC34822k = this.f219097i;
        AbstractC34822k<?> abstractC34822kM103950I = abstractC34822k == null ? abstractC34818g.m103950I(this.f219096h, interfaceC34815d) : abstractC34818g.m103987f0(abstractC34822k, interfaceC34815d, this.f219096h);
        return m172285y0(abstractC34822kM103950I, m172154f0(abstractC34818g, interfaceC34815d, abstractC34822kM103950I), boolM172162j0);
    }

    @Override // nj3.AbstractC55315b0, ij3.AbstractC34822k
    public Object deserializeWithType(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, AbstractC68909e abstractC68909e) throws IOException {
        return abstractC68909e.mo215295d(abstractC6657h, abstractC34818g);
    }

    @Override // ij3.AbstractC34822k
    public EnumC1254a getEmptyAccessPattern() {
        return EnumC1254a.DYNAMIC;
    }

    @Override // ij3.AbstractC34822k
    public Object getEmptyValue(AbstractC34818g abstractC34818g) throws JsonMappingException {
        return m172281u0();
    }

    @Override // ij3.AbstractC34822k
    public boolean isCachable() {
        return this.f219096h.m104058v() == null;
    }

    @Override // ij3.AbstractC34822k
    public EnumC87919f logicalType() {
        return EnumC87919f.Collection;
    }

    @Override // ij3.AbstractC34822k
    public Boolean supportsUpdate(C34817f c34817f) {
        return Boolean.TRUE;
    }

    /* renamed from: t0 */
    public final EnumSet<?> m172280t0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, EnumSet enumSet) throws IOException {
        Enum<?> enumDeserialize;
        while (true) {
            try {
                EnumC6659j enumC6659jMo4128l1 = abstractC6657h.mo4128l1();
                if (enumC6659jMo4128l1 == EnumC6659j.END_ARRAY) {
                    return enumSet;
                }
                if (enumC6659jMo4128l1 != EnumC6659j.VALUE_NULL) {
                    enumDeserialize = this.f219097i.deserialize(abstractC6657h, abstractC34818g);
                } else if (!this.f219099k) {
                    enumDeserialize = (Enum) this.f219098j.getNullValue(abstractC34818g);
                }
                if (enumDeserialize != null) {
                    enumSet.add(enumDeserialize);
                }
            } catch (Exception e14) {
                throw JsonMappingException.m49480s(e14, enumSet, enumSet.size());
            }
        }
    }

    /* renamed from: u0 */
    public final EnumSet m172281u0() {
        return EnumSet.noneOf(this.f219096h.m104054r());
    }

    @Override // ij3.AbstractC34822k
    /* renamed from: v0, reason: merged with bridge method [inline-methods] */
    public EnumSet<?> deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        EnumSet enumSetM172281u0 = m172281u0();
        return !abstractC6657h.mo28928f1() ? m172284x0(abstractC6657h, abstractC34818g, enumSetM172281u0) : m172280t0(abstractC6657h, abstractC34818g, enumSetM172281u0);
    }

    @Override // ij3.AbstractC34822k
    /* renamed from: w0, reason: merged with bridge method [inline-methods] */
    public EnumSet<?> deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, EnumSet<?> enumSet) throws IOException {
        return !abstractC6657h.mo28928f1() ? m172284x0(abstractC6657h, abstractC34818g, enumSet) : m172280t0(abstractC6657h, abstractC34818g, enumSet);
    }

    /* renamed from: x0 */
    public EnumSet<?> m172284x0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, EnumSet enumSet) throws IOException {
        Boolean bool = this.f219100l;
        if (bool != Boolean.TRUE && (bool != null || !abstractC34818g.m104002t0(EnumC34819h.ACCEPT_SINGLE_VALUE_AS_ARRAY))) {
            return (EnumSet) abstractC34818g.m103990i0(EnumSet.class, abstractC6657h);
        }
        if (abstractC6657h.mo28923b1(EnumC6659j.VALUE_NULL)) {
            return (EnumSet) abstractC34818g.m103988g0(this.f219096h, abstractC6657h);
        }
        try {
            Enum<?> enumDeserialize = this.f219097i.deserialize(abstractC6657h, abstractC34818g);
            if (enumDeserialize == null) {
                return enumSet;
            }
            enumSet.add(enumDeserialize);
            return enumSet;
        } catch (Exception e14) {
            throw JsonMappingException.m49480s(e14, enumSet, enumSet.size());
        }
    }

    /* renamed from: y0 */
    public C55336m m172285y0(AbstractC34822k<?> abstractC34822k, InterfaceC44145r interfaceC44145r, Boolean bool) {
        return (Objects.equals(this.f219100l, bool) && this.f219097i == abstractC34822k && this.f219098j == abstractC34822k) ? this : new C55336m(this, abstractC34822k, interfaceC44145r, bool);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C55336m(C55336m c55336m, AbstractC34822k<?> abstractC34822k, InterfaceC44145r interfaceC44145r, Boolean bool) {
        super(c55336m);
        this.f219096h = c55336m.f219096h;
        this.f219097i = abstractC34822k;
        this.f219098j = interfaceC44145r;
        this.f219099k = C52365q.m164704b(interfaceC44145r);
        this.f219100l = bool;
    }
}
