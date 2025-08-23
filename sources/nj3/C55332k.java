package nj3;

import aj3.InterfaceC1146k;
import ak3.C1263h;
import ak3.C1264i;
import ak3.C1266k;
import bj3.AbstractC6657h;
import bj3.EnumC6659j;
import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34818g;
import ij3.AbstractC34822k;
import ij3.C34817f;
import ij3.EnumC34819h;
import ij3.EnumC34827p;
import ij3.InterfaceC34815d;
import java.io.IOException;
import java.util.Objects;
import jj3.InterfaceC37005a;
import kj3.EnumC40596b;
import kj3.EnumC40599e;
import lj3.AbstractC44148u;
import lj3.AbstractC44150w;
import lj3.InterfaceC44136i;
import pj3.C60353k;
import zj3.EnumC87919f;

/* compiled from: EnumDeserializer.java */
@InterfaceC37005a
/* renamed from: nj3.k */
/* loaded from: classes10.dex */
public class C55332k extends AbstractC55323f0<Object> implements InterfaceC44136i {
    private static final long serialVersionUID = 1;

    /* renamed from: h */
    public Object[] f219082h;

    /* renamed from: i */
    public final Enum<?> f219083i;

    /* renamed from: j */
    public final C1264i f219084j;

    /* renamed from: k */
    public C1264i f219085k;

    /* renamed from: l */
    public final Boolean f219086l;

    /* renamed from: m */
    public final boolean f219087m;

    /* compiled from: EnumDeserializer.java */
    /* renamed from: nj3.k$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f219088a;

        static {
            int[] iArr = new int[EnumC40596b.values().length];
            f219088a = iArr;
            try {
                iArr[EnumC40596b.AsNull.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f219088a[EnumC40596b.AsEmpty.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f219088a[EnumC40596b.TryConvert.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C55332k(C1266k c1266k, Boolean bool) {
        super(c1266k.m3952p());
        this.f219084j = c1266k.m3949j();
        this.f219082h = c1266k.m3954r();
        this.f219083i = c1266k.m3951o();
        this.f219086l = bool;
        this.f219087m = c1266k.m3955s();
    }

    /* renamed from: A0 */
    public static AbstractC34822k<?> m172265A0(C34817f c34817f, Class<?> cls, C60353k c60353k) throws SecurityException {
        if (c34817f.m121993b()) {
            C1263h.m3892g(c60353k.mo188378n(), c34817f.m121989F(EnumC34827p.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
        }
        return new C55338n(cls, c60353k);
    }

    /* renamed from: z0 */
    public static AbstractC34822k<?> m172266z0(C34817f c34817f, Class<?> cls, C60353k c60353k, AbstractC44150w abstractC44150w, AbstractC44148u[] abstractC44148uArr) throws SecurityException {
        if (c34817f.m121993b()) {
            C1263h.m3892g(c60353k.mo188378n(), c34817f.m121989F(EnumC34827p.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
        }
        return new C55338n(cls, c60353k, c60353k.mo188386x(0), abstractC44150w, abstractC44148uArr);
    }

    /* renamed from: B0 */
    public C55332k m172267B0(Boolean bool) {
        return Objects.equals(this.f219086l, bool) ? this : new C55332k(this, bool);
    }

    @Override // lj3.InterfaceC44136i
    /* renamed from: a */
    public AbstractC34822k<?> mo34140a(AbstractC34818g abstractC34818g, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        Boolean boolM172162j0 = m172162j0(abstractC34818g, interfaceC34815d, handledType(), InterfaceC1146k.a.ACCEPT_CASE_INSENSITIVE_PROPERTIES);
        if (boolM172162j0 == null) {
            boolM172162j0 = this.f219086l;
        }
        return m172267B0(boolM172162j0);
    }

    @Override // ij3.AbstractC34822k
    public Object deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        return abstractC6657h.mo28923b1(EnumC6659j.VALUE_STRING) ? m172272x0(abstractC6657h, abstractC34818g, abstractC6657h.mo4132q0()) : abstractC6657h.mo28923b1(EnumC6659j.VALUE_NUMBER_INT) ? this.f219087m ? m172272x0(abstractC6657h, abstractC34818g, abstractC6657h.mo4132q0()) : m172271w0(abstractC6657h, abstractC34818g, abstractC6657h.mo4111Y()) : abstractC6657h.mo28930g1() ? m172272x0(abstractC6657h, abstractC34818g, abstractC34818g.m103942E(abstractC6657h, this, this.f219015d)) : m172269u0(abstractC6657h, abstractC34818g);
    }

    @Override // ij3.AbstractC34822k
    public Object getEmptyValue(AbstractC34818g abstractC34818g) throws JsonMappingException {
        return this.f219083i;
    }

    @Override // ij3.AbstractC34822k
    public boolean isCachable() {
        return true;
    }

    @Override // nj3.AbstractC55323f0, ij3.AbstractC34822k
    public EnumC87919f logicalType() {
        return EnumC87919f.Enum;
    }

    /* renamed from: t0 */
    public final Object m172268t0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, C1264i c1264i, String str) throws IOException, NumberFormatException {
        char cCharAt;
        C55332k c55332k;
        AbstractC34818g abstractC34818g2;
        EnumC40596b enumC40596bM172149d;
        String strTrim = str.trim();
        if (strTrim.isEmpty()) {
            if (this.f219083i != null && abstractC34818g.m104002t0(EnumC34819h.READ_UNKNOWN_ENUM_VALUES_USING_DEFAULT_VALUE)) {
                return this.f219083i;
            }
            if (abstractC34818g.m104002t0(EnumC34819h.READ_UNKNOWN_ENUM_VALUES_AS_NULL)) {
                return null;
            }
            if (str.isEmpty()) {
                c55332k = this;
                abstractC34818g2 = abstractC34818g;
                enumC40596bM172149d = c55332k.m172149d(abstractC34818g2, m172177u(abstractC34818g), handledType(), str, "empty String (\"\")");
            } else {
                c55332k = this;
                abstractC34818g2 = abstractC34818g;
                enumC40596bM172149d = c55332k.m172149d(abstractC34818g2, c55332k.m172174s(abstractC34818g2), c55332k.handledType(), str, "blank String (all whitespace)");
            }
            int i14 = a.f219088a[enumC40596bM172149d.ordinal()];
            if (i14 == 2 || i14 == 3) {
                return c55332k.getEmptyValue(abstractC34818g2);
            }
            return null;
        }
        if (Boolean.TRUE.equals(this.f219086l)) {
            Object objM3934d = c1264i.m3934d(strTrim);
            if (objM3934d != null) {
                return objM3934d;
            }
        } else if (!abstractC34818g.m104002t0(EnumC34819h.FAIL_ON_NUMBERS_FOR_ENUMS) && !this.f219087m && (cCharAt = strTrim.charAt(0)) >= '0' && cCharAt <= '9') {
            try {
                int i15 = Integer.parseInt(strTrim);
                if (!abstractC34818g.m104004u0(EnumC34827p.ALLOW_COERCION_OF_SCALARS)) {
                    return abstractC34818g.m103997p0(m172270v0(), strTrim, "value looks like quoted Enum index, but `MapperFeature.ALLOW_COERCION_OF_SCALARS` prevents use", new Object[0]);
                }
                if (i15 >= 0) {
                    Object[] objArr = this.f219082h;
                    if (i15 < objArr.length) {
                        return objArr[i15];
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        if (this.f219083i != null && abstractC34818g.m104002t0(EnumC34819h.READ_UNKNOWN_ENUM_VALUES_USING_DEFAULT_VALUE)) {
            return this.f219083i;
        }
        if (abstractC34818g.m104002t0(EnumC34819h.READ_UNKNOWN_ENUM_VALUES_AS_NULL)) {
            return null;
        }
        return abstractC34818g.m103997p0(m172270v0(), strTrim, "not one of the values accepted for Enum class: %s", c1264i.m3935f());
    }

    /* renamed from: u0 */
    public Object m172269u0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        return abstractC6657h.mo28923b1(EnumC6659j.START_ARRAY) ? mo138753o(abstractC6657h, abstractC34818g) : abstractC34818g.m103990i0(m172270v0(), abstractC6657h);
    }

    /* renamed from: v0 */
    public Class<?> m172270v0() {
        return handledType();
    }

    /* renamed from: w0 */
    public Object m172271w0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, int i14) throws IOException {
        C55332k c55332k;
        AbstractC34818g abstractC34818g2;
        EnumC40596b enumC40596bM103946G = abstractC34818g.m103946G(logicalType(), handledType(), EnumC40599e.Integer);
        if (enumC40596bM103946G != EnumC40596b.Fail) {
            c55332k = this;
            abstractC34818g2 = abstractC34818g;
        } else {
            if (abstractC34818g.m104002t0(EnumC34819h.FAIL_ON_NUMBERS_FOR_ENUMS)) {
                return abstractC34818g.m103996o0(m172270v0(), Integer.valueOf(i14), "not allowed to deserialize Enum value out of number: disable DeserializationConfig.DeserializationFeature.FAIL_ON_NUMBERS_FOR_ENUMS to allow", new Object[0]);
            }
            c55332k = this;
            abstractC34818g2 = abstractC34818g;
            c55332k.m172149d(abstractC34818g2, enumC40596bM103946G, handledType(), Integer.valueOf(i14), "Integer value (" + i14 + ")");
        }
        int i15 = a.f219088a[enumC40596bM103946G.ordinal()];
        if (i15 == 1) {
            return null;
        }
        if (i15 == 2) {
            return c55332k.getEmptyValue(abstractC34818g2);
        }
        if (i14 >= 0) {
            Object[] objArr = c55332k.f219082h;
            if (i14 < objArr.length) {
                return objArr[i14];
            }
        }
        if (c55332k.f219083i != null && abstractC34818g2.m104002t0(EnumC34819h.READ_UNKNOWN_ENUM_VALUES_USING_DEFAULT_VALUE)) {
            return c55332k.f219083i;
        }
        if (abstractC34818g2.m104002t0(EnumC34819h.READ_UNKNOWN_ENUM_VALUES_AS_NULL)) {
            return null;
        }
        return abstractC34818g2.m103996o0(c55332k.m172270v0(), Integer.valueOf(i14), "index value outside legal index range [0..%s]", Integer.valueOf(c55332k.f219082h.length - 1));
    }

    /* renamed from: x0 */
    public Object m172272x0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, String str) throws IOException {
        Object objM3933c;
        C1264i c1264iM172273y0 = abstractC34818g.m104002t0(EnumC34819h.READ_ENUMS_USING_TO_STRING) ? m172273y0(abstractC34818g) : this.f219084j;
        Object objM3933c2 = c1264iM172273y0.m3933c(str);
        if (objM3933c2 != null) {
            return objM3933c2;
        }
        String strTrim = str.trim();
        return (strTrim == str || (objM3933c = c1264iM172273y0.m3933c(strTrim)) == null) ? m172268t0(abstractC6657h, abstractC34818g, c1264iM172273y0, strTrim) : objM3933c;
    }

    /* renamed from: y0 */
    public C1264i m172273y0(AbstractC34818g abstractC34818g) {
        C1264i c1264iM3949j;
        C1264i c1264i = this.f219085k;
        if (c1264i != null) {
            return c1264i;
        }
        synchronized (this) {
            c1264iM3949j = C1266k.m3947m(abstractC34818g.mo103761l(), m172270v0()).m3949j();
        }
        this.f219085k = c1264iM3949j;
        return c1264iM3949j;
    }

    public C55332k(C55332k c55332k, Boolean bool) {
        super(c55332k);
        this.f219084j = c55332k.f219084j;
        this.f219082h = c55332k.f219082h;
        this.f219083i = c55332k.f219083i;
        this.f219086l = bool;
        this.f219087m = c55332k.f219087m;
    }
}
