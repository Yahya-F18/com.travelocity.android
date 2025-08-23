package nj3;

import ak3.C1263h;
import ak3.EnumC1254a;
import bj3.AbstractC6657h;
import bj3.EnumC6659j;
import com.expedia.p125lx.common.MapConstants;
import com.fasterxml.jackson.databind.JsonMappingException;
import ej3.C24967h;
import ij3.AbstractC34818g;
import ij3.AbstractC34822k;
import ij3.EnumC34819h;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.HashSet;
import jj3.InterfaceC37005a;
import kj3.EnumC40596b;
import kj3.EnumC40599e;
import sj3.AbstractC68909e;
import zj3.EnumC87919f;

/* compiled from: NumberDeserializers.java */
/* renamed from: nj3.v */
/* loaded from: classes10.dex */
public class C55347v {

    /* renamed from: a */
    public static final HashSet<String> f219145a = new HashSet<>();

    /* compiled from: NumberDeserializers.java */
    /* renamed from: nj3.v$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f219146a;

        static {
            int[] iArr = new int[EnumC40596b.values().length];
            f219146a = iArr;
            try {
                iArr[EnumC40596b.Fail.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f219146a[EnumC40596b.AsNull.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f219146a[EnumC40596b.AsEmpty.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: NumberDeserializers.java */
    @InterfaceC37005a
    /* renamed from: nj3.v$b */
    public static class b extends AbstractC55323f0<BigDecimal> {

        /* renamed from: h */
        public static final b f219147h = new b();

        public b() {
            super((Class<?>) BigDecimal.class);
        }

        @Override // ij3.AbstractC34822k
        public Object getEmptyValue(AbstractC34818g abstractC34818g) {
            return BigDecimal.ZERO;
        }

        @Override // nj3.AbstractC55323f0, ij3.AbstractC34822k
        public final EnumC87919f logicalType() {
            return EnumC87919f.Float;
        }

        @Override // ij3.AbstractC34822k
        /* renamed from: t0, reason: merged with bridge method [inline-methods] */
        public BigDecimal deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
            String strM103942E;
            int iMo28931h = abstractC6657h.mo28931h();
            if (iMo28931h == 1) {
                strM103942E = abstractC34818g.m103942E(abstractC6657h, this, this.f219015d);
            } else {
                if (iMo28931h == 3) {
                    return mo138753o(abstractC6657h, abstractC34818g);
                }
                if (iMo28931h != 6) {
                    return (iMo28931h == 7 || iMo28931h == 8) ? abstractC6657h.mo4105I() : (BigDecimal) abstractC34818g.m103988g0(m172168o0(abstractC34818g), abstractC6657h);
                }
                strM103942E = abstractC6657h.mo4132q0();
            }
            EnumC40596b enumC40596bM172157h = m172157h(abstractC34818g, strM103942E);
            if (enumC40596bM172157h == EnumC40596b.AsNull) {
                return getNullValue(abstractC34818g);
            }
            if (enumC40596bM172157h == EnumC40596b.AsEmpty) {
                return (BigDecimal) getEmptyValue(abstractC34818g);
            }
            String strTrim = strM103942E.trim();
            if (m172179w(strTrim)) {
                return getNullValue(abstractC34818g);
            }
            try {
                return new BigDecimal(strTrim);
            } catch (IllegalArgumentException unused) {
                return (BigDecimal) abstractC34818g.m103997p0(this.f219015d, strTrim, "not a valid representation", new Object[0]);
            }
        }
    }

    /* compiled from: NumberDeserializers.java */
    @InterfaceC37005a
    /* renamed from: nj3.v$c */
    public static class c extends AbstractC55323f0<BigInteger> {

        /* renamed from: h */
        public static final c f219148h = new c();

        public c() {
            super((Class<?>) BigInteger.class);
        }

        @Override // ij3.AbstractC34822k
        public Object getEmptyValue(AbstractC34818g abstractC34818g) {
            return BigInteger.ZERO;
        }

        @Override // nj3.AbstractC55323f0, ij3.AbstractC34822k
        public final EnumC87919f logicalType() {
            return EnumC87919f.Integer;
        }

        @Override // ij3.AbstractC34822k
        /* renamed from: t0, reason: merged with bridge method [inline-methods] */
        public BigInteger deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
            String strM103942E;
            if (abstractC6657h.mo28927e1()) {
                return abstractC6657h.mo4126l();
            }
            int iMo28931h = abstractC6657h.mo28931h();
            if (iMo28931h == 1) {
                strM103942E = abstractC34818g.m103942E(abstractC6657h, this, this.f219015d);
            } else {
                if (iMo28931h == 3) {
                    return mo138753o(abstractC6657h, abstractC34818g);
                }
                if (iMo28931h != 6) {
                    if (iMo28931h != 8) {
                        return (BigInteger) abstractC34818g.m103988g0(m172168o0(abstractC34818g), abstractC6657h);
                    }
                    EnumC40596b enumC40596bM172155g = m172155g(abstractC6657h, abstractC34818g, this.f219015d);
                    return enumC40596bM172155g == EnumC40596b.AsNull ? getNullValue(abstractC34818g) : enumC40596bM172155g == EnumC40596b.AsEmpty ? (BigInteger) getEmptyValue(abstractC34818g) : abstractC6657h.mo4105I().toBigInteger();
                }
                strM103942E = abstractC6657h.mo4132q0();
            }
            EnumC40596b enumC40596bM172157h = m172157h(abstractC34818g, strM103942E);
            if (enumC40596bM172157h == EnumC40596b.AsNull) {
                return getNullValue(abstractC34818g);
            }
            if (enumC40596bM172157h == EnumC40596b.AsEmpty) {
                return (BigInteger) getEmptyValue(abstractC34818g);
            }
            String strTrim = strM103942E.trim();
            if (m172179w(strTrim)) {
                return getNullValue(abstractC34818g);
            }
            try {
                return new BigInteger(strTrim);
            } catch (IllegalArgumentException unused) {
                return (BigInteger) abstractC34818g.m103997p0(this.f219015d, strTrim, "not a valid representation", new Object[0]);
            }
        }
    }

    /* compiled from: NumberDeserializers.java */
    @InterfaceC37005a
    /* renamed from: nj3.v$d */
    public static final class d extends l<Boolean> {

        /* renamed from: l */
        public static final d f219149l = new d(Boolean.TYPE, Boolean.FALSE);

        /* renamed from: m */
        public static final d f219150m = new d(Boolean.class, null);
        private static final long serialVersionUID = 1;

        public d(Class<Boolean> cls, Boolean bool) {
            super(cls, EnumC87919f.Boolean, bool, Boolean.FALSE);
        }

        @Override // nj3.C55347v.l, ij3.AbstractC34822k
        public /* bridge */ /* synthetic */ Object getEmptyValue(AbstractC34818g abstractC34818g) throws JsonMappingException {
            return super.getEmptyValue(abstractC34818g);
        }

        @Override // nj3.C55347v.l, nj3.AbstractC55323f0, ij3.AbstractC34822k
        public /* bridge */ /* synthetic */ EnumC1254a getNullAccessPattern() {
            return super.getNullAccessPattern();
        }

        @Override // ij3.AbstractC34822k
        /* renamed from: t0, reason: merged with bridge method [inline-methods] */
        public Boolean deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
            EnumC6659j enumC6659jMo28929g = abstractC6657h.mo28929g();
            return enumC6659jMo28929g == EnumC6659j.VALUE_TRUE ? Boolean.TRUE : enumC6659jMo28929g == EnumC6659j.VALUE_FALSE ? Boolean.FALSE : this.f219167k ? Boolean.valueOf(m172128I(abstractC6657h, abstractC34818g)) : m172127H(abstractC6657h, abstractC34818g, this.f219015d);
        }

        @Override // nj3.AbstractC55323f0, nj3.AbstractC55315b0, ij3.AbstractC34822k
        /* renamed from: u0, reason: merged with bridge method [inline-methods] */
        public Boolean deserializeWithType(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, AbstractC68909e abstractC68909e) throws IOException {
            EnumC6659j enumC6659jMo28929g = abstractC6657h.mo28929g();
            return enumC6659jMo28929g == EnumC6659j.VALUE_TRUE ? Boolean.TRUE : enumC6659jMo28929g == EnumC6659j.VALUE_FALSE ? Boolean.FALSE : this.f219167k ? Boolean.valueOf(m172128I(abstractC6657h, abstractC34818g)) : m172127H(abstractC6657h, abstractC34818g, this.f219015d);
        }
    }

    /* compiled from: NumberDeserializers.java */
    @InterfaceC37005a
    /* renamed from: nj3.v$e */
    public static class e extends l<Byte> {

        /* renamed from: l */
        public static final e f219151l = new e(Byte.TYPE, (byte) 0);

        /* renamed from: m */
        public static final e f219152m = new e(Byte.class, null);
        private static final long serialVersionUID = 1;

        public e(Class<Byte> cls, Byte b14) {
            super(cls, EnumC87919f.Integer, b14, (byte) 0);
        }

        @Override // nj3.C55347v.l, ij3.AbstractC34822k
        public /* bridge */ /* synthetic */ Object getEmptyValue(AbstractC34818g abstractC34818g) throws JsonMappingException {
            return super.getEmptyValue(abstractC34818g);
        }

        @Override // nj3.C55347v.l, nj3.AbstractC55323f0, ij3.AbstractC34822k
        public /* bridge */ /* synthetic */ EnumC1254a getNullAccessPattern() {
            return super.getNullAccessPattern();
        }

        /* renamed from: t0 */
        public Byte m172363t0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
            String strM103942E;
            int iMo28931h = abstractC6657h.mo28931h();
            if (iMo28931h == 1) {
                strM103942E = abstractC34818g.m103942E(abstractC6657h, this, this.f219015d);
            } else {
                if (iMo28931h == 3) {
                    return mo138753o(abstractC6657h, abstractC34818g);
                }
                if (iMo28931h == 11) {
                    return getNullValue(abstractC34818g);
                }
                if (iMo28931h != 6) {
                    if (iMo28931h == 7) {
                        return Byte.valueOf(abstractC6657h.mo28942s());
                    }
                    if (iMo28931h != 8) {
                        return (Byte) abstractC34818g.m103988g0(m172168o0(abstractC34818g), abstractC6657h);
                    }
                    EnumC40596b enumC40596bM172155g = m172155g(abstractC6657h, abstractC34818g, this.f219015d);
                    return enumC40596bM172155g == EnumC40596b.AsNull ? getNullValue(abstractC34818g) : enumC40596bM172155g == EnumC40596b.AsEmpty ? (Byte) getEmptyValue(abstractC34818g) : Byte.valueOf(abstractC6657h.mo28942s());
                }
                strM103942E = abstractC6657h.mo4132q0();
            }
            EnumC40596b enumC40596bM172157h = m172157h(abstractC34818g, strM103942E);
            if (enumC40596bM172157h == EnumC40596b.AsNull) {
                return getNullValue(abstractC34818g);
            }
            if (enumC40596bM172157h == EnumC40596b.AsEmpty) {
                return (Byte) getEmptyValue(abstractC34818g);
            }
            String strTrim = strM103942E.trim();
            if (m172161j(abstractC34818g, strTrim)) {
                return getNullValue(abstractC34818g);
            }
            try {
                int iM74204i = C24967h.m74204i(strTrim);
                return m172147c(iM74204i) ? (Byte) abstractC34818g.m103997p0(this.f219015d, strTrim, "overflow, value cannot be represented as 8-bit value", new Object[0]) : Byte.valueOf((byte) iM74204i);
            } catch (IllegalArgumentException unused) {
                return (Byte) abstractC34818g.m103997p0(this.f219015d, strTrim, "not a valid Byte value", new Object[0]);
            }
        }

        @Override // ij3.AbstractC34822k
        /* renamed from: u0, reason: merged with bridge method [inline-methods] */
        public Byte deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
            return abstractC6657h.mo28927e1() ? Byte.valueOf(abstractC6657h.mo28942s()) : this.f219167k ? Byte.valueOf(m172129J(abstractC6657h, abstractC34818g)) : m172363t0(abstractC6657h, abstractC34818g);
        }
    }

    /* compiled from: NumberDeserializers.java */
    @InterfaceC37005a
    /* renamed from: nj3.v$f */
    public static class f extends l<Character> {

        /* renamed from: l */
        public static final f f219153l = new f(Character.TYPE, 0);

        /* renamed from: m */
        public static final f f219154m = new f(Character.class, null);
        private static final long serialVersionUID = 1;

        public f(Class<Character> cls, Character ch4) {
            super(cls, EnumC87919f.Integer, ch4, (char) 0);
        }

        @Override // nj3.C55347v.l, ij3.AbstractC34822k
        public /* bridge */ /* synthetic */ Object getEmptyValue(AbstractC34818g abstractC34818g) throws JsonMappingException {
            return super.getEmptyValue(abstractC34818g);
        }

        @Override // nj3.C55347v.l, nj3.AbstractC55323f0, ij3.AbstractC34822k
        public /* bridge */ /* synthetic */ EnumC1254a getNullAccessPattern() {
            return super.getNullAccessPattern();
        }

        @Override // ij3.AbstractC34822k
        /* renamed from: t0, reason: merged with bridge method [inline-methods] */
        public Character deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
            f fVar;
            AbstractC34818g abstractC34818g2;
            String strM103942E;
            f fVar2;
            AbstractC34818g abstractC34818g3;
            int iMo28931h = abstractC6657h.mo28931h();
            if (iMo28931h == 1) {
                fVar = this;
                abstractC34818g2 = abstractC34818g;
                strM103942E = abstractC34818g2.m103942E(abstractC6657h, fVar, fVar.f219015d);
            } else {
                if (iMo28931h == 3) {
                    return mo138753o(abstractC6657h, abstractC34818g);
                }
                if (iMo28931h == 11) {
                    if (this.f219167k) {
                        m172150d0(abstractC34818g);
                    }
                    return getNullValue(abstractC34818g);
                }
                if (iMo28931h != 6) {
                    if (iMo28931h != 7) {
                        return (Character) abstractC34818g.m103988g0(m172168o0(abstractC34818g), abstractC6657h);
                    }
                    EnumC40596b enumC40596bM103946G = abstractC34818g.m103946G(logicalType(), this.f219015d, EnumC40599e.Integer);
                    int i14 = a.f219146a[enumC40596bM103946G.ordinal()];
                    if (i14 == 1) {
                        fVar2 = this;
                        abstractC34818g3 = abstractC34818g;
                        fVar2.m172149d(abstractC34818g3, enumC40596bM103946G, this.f219015d, abstractC6657h.mo4124i0(), "Integer value (" + abstractC6657h.mo4132q0() + ")");
                    } else {
                        if (i14 != 2) {
                            if (i14 == 3) {
                                return (Character) getEmptyValue(abstractC34818g);
                            }
                            int iMo4111Y = abstractC6657h.mo4111Y();
                            return (iMo4111Y < 0 || iMo4111Y > 65535) ? (Character) abstractC34818g.m103996o0(handledType(), Integer.valueOf(iMo4111Y), "value outside valid Character range (0x0000 - 0xFFFF)", new Object[0]) : Character.valueOf((char) iMo4111Y);
                        }
                        fVar2 = this;
                        abstractC34818g3 = abstractC34818g;
                    }
                    return fVar2.getNullValue(abstractC34818g3);
                }
                fVar = this;
                abstractC34818g2 = abstractC34818g;
                strM103942E = abstractC6657h.mo4132q0();
            }
            if (strM103942E.length() == 1) {
                return Character.valueOf(strM103942E.charAt(0));
            }
            EnumC40596b enumC40596bM172157h = fVar.m172157h(abstractC34818g2, strM103942E);
            if (enumC40596bM172157h == EnumC40596b.AsNull) {
                return fVar.getNullValue(abstractC34818g2);
            }
            if (enumC40596bM172157h == EnumC40596b.AsEmpty) {
                return (Character) fVar.getEmptyValue(abstractC34818g2);
            }
            String strTrim = strM103942E.trim();
            return fVar.m172161j(abstractC34818g2, strTrim) ? fVar.getNullValue(abstractC34818g2) : (Character) abstractC34818g2.m103997p0(fVar.handledType(), strTrim, "Expected either Integer value code or 1-character String", new Object[0]);
        }
    }

    /* compiled from: NumberDeserializers.java */
    @InterfaceC37005a
    /* renamed from: nj3.v$g */
    public static class g extends l<Double> {

        /* renamed from: l */
        public static final g f219155l = new g(Double.TYPE, Double.valueOf(MapConstants.DEFAULT_COORDINATE));

        /* renamed from: m */
        public static final g f219156m = new g(Double.class, null);
        private static final long serialVersionUID = 1;

        public g(Class<Double> cls, Double d14) {
            super(cls, EnumC87919f.Float, d14, Double.valueOf(MapConstants.DEFAULT_COORDINATE));
        }

        @Override // nj3.C55347v.l, ij3.AbstractC34822k
        public /* bridge */ /* synthetic */ Object getEmptyValue(AbstractC34818g abstractC34818g) throws JsonMappingException {
            return super.getEmptyValue(abstractC34818g);
        }

        @Override // nj3.C55347v.l, nj3.AbstractC55323f0, ij3.AbstractC34822k
        public /* bridge */ /* synthetic */ EnumC1254a getNullAccessPattern() {
            return super.getNullAccessPattern();
        }

        /* renamed from: t0 */
        public final Double m172366t0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
            String strM103942E;
            int iMo28931h = abstractC6657h.mo28931h();
            if (iMo28931h == 1) {
                strM103942E = abstractC34818g.m103942E(abstractC6657h, this, this.f219015d);
            } else {
                if (iMo28931h == 3) {
                    return mo138753o(abstractC6657h, abstractC34818g);
                }
                if (iMo28931h == 11) {
                    return getNullValue(abstractC34818g);
                }
                if (iMo28931h != 6) {
                    return (iMo28931h == 7 || iMo28931h == 8) ? Double.valueOf(abstractC6657h.mo4106J()) : (Double) abstractC34818g.m103988g0(m172168o0(abstractC34818g), abstractC6657h);
                }
                strM103942E = abstractC6657h.mo4132q0();
            }
            Double dM172151e = m172151e(strM103942E);
            if (dM172151e != null) {
                return dM172151e;
            }
            EnumC40596b enumC40596bM172157h = m172157h(abstractC34818g, strM103942E);
            if (enumC40596bM172157h == EnumC40596b.AsNull) {
                return getNullValue(abstractC34818g);
            }
            if (enumC40596bM172157h == EnumC40596b.AsEmpty) {
                return (Double) getEmptyValue(abstractC34818g);
            }
            String strTrim = strM103942E.trim();
            if (m172161j(abstractC34818g, strTrim)) {
                return getNullValue(abstractC34818g);
            }
            try {
                return Double.valueOf(AbstractC55315b0.m172119N(strTrim));
            } catch (IllegalArgumentException unused) {
                return (Double) abstractC34818g.m103997p0(this.f219015d, strTrim, "not a valid `Double` value", new Object[0]);
            }
        }

        @Override // ij3.AbstractC34822k
        /* renamed from: u0, reason: merged with bridge method [inline-methods] */
        public Double deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
            return abstractC6657h.mo28923b1(EnumC6659j.VALUE_NUMBER_FLOAT) ? Double.valueOf(abstractC6657h.mo4106J()) : this.f219167k ? Double.valueOf(m172133O(abstractC6657h, abstractC34818g)) : m172366t0(abstractC6657h, abstractC34818g);
        }

        @Override // nj3.AbstractC55323f0, nj3.AbstractC55315b0, ij3.AbstractC34822k
        /* renamed from: v0, reason: merged with bridge method [inline-methods] */
        public Double deserializeWithType(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, AbstractC68909e abstractC68909e) throws IOException {
            return abstractC6657h.mo28923b1(EnumC6659j.VALUE_NUMBER_FLOAT) ? Double.valueOf(abstractC6657h.mo4106J()) : this.f219167k ? Double.valueOf(m172133O(abstractC6657h, abstractC34818g)) : m172366t0(abstractC6657h, abstractC34818g);
        }
    }

    /* compiled from: NumberDeserializers.java */
    @InterfaceC37005a
    /* renamed from: nj3.v$h */
    public static class h extends l<Float> {

        /* renamed from: l */
        public static final h f219157l = new h(Float.TYPE, Float.valueOf(0.0f));

        /* renamed from: m */
        public static final h f219158m = new h(Float.class, null);
        private static final long serialVersionUID = 1;

        public h(Class<Float> cls, Float f14) {
            super(cls, EnumC87919f.Float, f14, Float.valueOf(0.0f));
        }

        @Override // nj3.C55347v.l, ij3.AbstractC34822k
        public /* bridge */ /* synthetic */ Object getEmptyValue(AbstractC34818g abstractC34818g) throws JsonMappingException {
            return super.getEmptyValue(abstractC34818g);
        }

        @Override // nj3.C55347v.l, nj3.AbstractC55323f0, ij3.AbstractC34822k
        public /* bridge */ /* synthetic */ EnumC1254a getNullAccessPattern() {
            return super.getNullAccessPattern();
        }

        /* renamed from: t0 */
        public final Float m172369t0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
            String strM103942E;
            int iMo28931h = abstractC6657h.mo28931h();
            if (iMo28931h == 1) {
                strM103942E = abstractC34818g.m103942E(abstractC6657h, this, this.f219015d);
            } else {
                if (iMo28931h == 3) {
                    return mo138753o(abstractC6657h, abstractC34818g);
                }
                if (iMo28931h == 11) {
                    return getNullValue(abstractC34818g);
                }
                if (iMo28931h != 6) {
                    return (iMo28931h == 7 || iMo28931h == 8) ? Float.valueOf(abstractC6657h.mo4108Q()) : (Float) abstractC34818g.m103988g0(m172168o0(abstractC34818g), abstractC6657h);
                }
                strM103942E = abstractC6657h.mo4132q0();
            }
            Float fM172153f = m172153f(strM103942E);
            if (fM172153f != null) {
                return fM172153f;
            }
            EnumC40596b enumC40596bM172157h = m172157h(abstractC34818g, strM103942E);
            if (enumC40596bM172157h == EnumC40596b.AsNull) {
                return getNullValue(abstractC34818g);
            }
            if (enumC40596bM172157h == EnumC40596b.AsEmpty) {
                return (Float) getEmptyValue(abstractC34818g);
            }
            String strTrim = strM103942E.trim();
            if (m172161j(abstractC34818g, strTrim)) {
                return getNullValue(abstractC34818g);
            }
            try {
                return Float.valueOf(Float.parseFloat(strTrim));
            } catch (IllegalArgumentException unused) {
                return (Float) abstractC34818g.m103997p0(this.f219015d, strTrim, "not a valid `Float` value", new Object[0]);
            }
        }

        @Override // ij3.AbstractC34822k
        /* renamed from: u0, reason: merged with bridge method [inline-methods] */
        public Float deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
            return abstractC6657h.mo28923b1(EnumC6659j.VALUE_NUMBER_FLOAT) ? Float.valueOf(abstractC6657h.mo4108Q()) : this.f219167k ? Float.valueOf(m172135Q(abstractC6657h, abstractC34818g)) : m172369t0(abstractC6657h, abstractC34818g);
        }
    }

    /* compiled from: NumberDeserializers.java */
    @InterfaceC37005a
    /* renamed from: nj3.v$i */
    public static final class i extends l<Integer> {

        /* renamed from: l */
        public static final i f219159l = new i(Integer.TYPE, 0);

        /* renamed from: m */
        public static final i f219160m = new i(Integer.class, null);
        private static final long serialVersionUID = 1;

        public i(Class<Integer> cls, Integer num) {
            super(cls, EnumC87919f.Integer, num, 0);
        }

        @Override // nj3.C55347v.l, ij3.AbstractC34822k
        public /* bridge */ /* synthetic */ Object getEmptyValue(AbstractC34818g abstractC34818g) throws JsonMappingException {
            return super.getEmptyValue(abstractC34818g);
        }

        @Override // nj3.C55347v.l, nj3.AbstractC55323f0, ij3.AbstractC34822k
        public /* bridge */ /* synthetic */ EnumC1254a getNullAccessPattern() {
            return super.getNullAccessPattern();
        }

        @Override // ij3.AbstractC34822k
        public boolean isCachable() {
            return true;
        }

        @Override // ij3.AbstractC34822k
        /* renamed from: t0, reason: merged with bridge method [inline-methods] */
        public Integer deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
            return abstractC6657h.mo28927e1() ? Integer.valueOf(abstractC6657h.mo4111Y()) : this.f219167k ? Integer.valueOf(m172137S(abstractC6657h, abstractC34818g)) : m172139U(abstractC6657h, abstractC34818g, Integer.class);
        }

        @Override // nj3.AbstractC55323f0, nj3.AbstractC55315b0, ij3.AbstractC34822k
        /* renamed from: u0, reason: merged with bridge method [inline-methods] */
        public Integer deserializeWithType(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, AbstractC68909e abstractC68909e) throws IOException {
            return abstractC6657h.mo28927e1() ? Integer.valueOf(abstractC6657h.mo4111Y()) : this.f219167k ? Integer.valueOf(m172137S(abstractC6657h, abstractC34818g)) : m172139U(abstractC6657h, abstractC34818g, Integer.class);
        }
    }

    /* compiled from: NumberDeserializers.java */
    @InterfaceC37005a
    /* renamed from: nj3.v$j */
    public static final class j extends l<Long> {

        /* renamed from: l */
        public static final j f219161l = new j(Long.TYPE, 0L);

        /* renamed from: m */
        public static final j f219162m = new j(Long.class, null);
        private static final long serialVersionUID = 1;

        public j(Class<Long> cls, Long l14) {
            super(cls, EnumC87919f.Integer, l14, 0L);
        }

        @Override // nj3.C55347v.l, ij3.AbstractC34822k
        public /* bridge */ /* synthetic */ Object getEmptyValue(AbstractC34818g abstractC34818g) throws JsonMappingException {
            return super.getEmptyValue(abstractC34818g);
        }

        @Override // nj3.C55347v.l, nj3.AbstractC55323f0, ij3.AbstractC34822k
        public /* bridge */ /* synthetic */ EnumC1254a getNullAccessPattern() {
            return super.getNullAccessPattern();
        }

        @Override // ij3.AbstractC34822k
        public boolean isCachable() {
            return true;
        }

        @Override // ij3.AbstractC34822k
        /* renamed from: t0, reason: merged with bridge method [inline-methods] */
        public Long deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
            return abstractC6657h.mo28927e1() ? Long.valueOf(abstractC6657h.mo4113Z()) : this.f219167k ? Long.valueOf(m172141W(abstractC6657h, abstractC34818g)) : m172140V(abstractC6657h, abstractC34818g, Long.class);
        }
    }

    /* compiled from: NumberDeserializers.java */
    @InterfaceC37005a
    /* renamed from: nj3.v$k */
    public static class k extends AbstractC55323f0<Object> {

        /* renamed from: h */
        public static final k f219163h = new k();

        public k() {
            super((Class<?>) Number.class);
        }

        @Override // ij3.AbstractC34822k
        public Object deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException, NumberFormatException {
            String strM103942E;
            int iMo28931h = abstractC6657h.mo28931h();
            if (iMo28931h == 1) {
                strM103942E = abstractC34818g.m103942E(abstractC6657h, this, this.f219015d);
            } else {
                if (iMo28931h == 3) {
                    return mo138753o(abstractC6657h, abstractC34818g);
                }
                if (iMo28931h != 6) {
                    return iMo28931h != 7 ? iMo28931h != 8 ? abstractC34818g.m103988g0(m172168o0(abstractC34818g), abstractC6657h) : (!abstractC34818g.m104002t0(EnumC34819h.USE_BIG_DECIMAL_FOR_FLOATS) || abstractC6657h.mo4123h1()) ? abstractC6657h.mo4124i0() : abstractC6657h.mo4105I() : abstractC34818g.m103998q0(AbstractC55315b0.f219013f) ? m172166m(abstractC6657h, abstractC34818g) : abstractC6657h.mo4124i0();
                }
                strM103942E = abstractC6657h.mo4132q0();
            }
            EnumC40596b enumC40596bM172157h = m172157h(abstractC34818g, strM103942E);
            if (enumC40596bM172157h == EnumC40596b.AsNull) {
                return getNullValue(abstractC34818g);
            }
            if (enumC40596bM172157h == EnumC40596b.AsEmpty) {
                return getEmptyValue(abstractC34818g);
            }
            String strTrim = strM103942E.trim();
            if (m172179w(strTrim)) {
                return getNullValue(abstractC34818g);
            }
            if (m172124D(strTrim)) {
                return Double.valueOf(Double.POSITIVE_INFINITY);
            }
            if (m172123C(strTrim)) {
                return Double.valueOf(Double.NEGATIVE_INFINITY);
            }
            if (m172122B(strTrim)) {
                return Double.valueOf(Double.NaN);
            }
            try {
                if (!m172121A(strTrim)) {
                    return abstractC34818g.m104002t0(EnumC34819h.USE_BIG_DECIMAL_FOR_FLOATS) ? new BigDecimal(strTrim) : Double.valueOf(strTrim);
                }
                if (abstractC34818g.m104002t0(EnumC34819h.USE_BIG_INTEGER_FOR_INTS)) {
                    return new BigInteger(strTrim);
                }
                long j14 = Long.parseLong(strTrim);
                return (abstractC34818g.m104002t0(EnumC34819h.USE_LONG_FOR_INTS) || j14 > 2147483647L || j14 < -2147483648L) ? Long.valueOf(j14) : Integer.valueOf((int) j14);
            } catch (IllegalArgumentException unused) {
                return abstractC34818g.m103997p0(this.f219015d, strTrim, "not a valid number", new Object[0]);
            }
        }

        @Override // nj3.AbstractC55323f0, nj3.AbstractC55315b0, ij3.AbstractC34822k
        public Object deserializeWithType(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, AbstractC68909e abstractC68909e) throws IOException {
            int iMo28931h = abstractC6657h.mo28931h();
            return (iMo28931h == 6 || iMo28931h == 7 || iMo28931h == 8) ? deserialize(abstractC6657h, abstractC34818g) : abstractC68909e.mo215297f(abstractC6657h, abstractC34818g);
        }

        @Override // nj3.AbstractC55323f0, ij3.AbstractC34822k
        public final EnumC87919f logicalType() {
            return EnumC87919f.Integer;
        }
    }

    /* compiled from: NumberDeserializers.java */
    /* renamed from: nj3.v$l */
    public static abstract class l<T> extends AbstractC55323f0<T> {
        private static final long serialVersionUID = 1;

        /* renamed from: h */
        public final EnumC87919f f219164h;

        /* renamed from: i */
        public final T f219165i;

        /* renamed from: j */
        public final T f219166j;

        /* renamed from: k */
        public final boolean f219167k;

        public l(Class<T> cls, EnumC87919f enumC87919f, T t14, T t15) {
            super((Class<?>) cls);
            this.f219164h = enumC87919f;
            this.f219165i = t14;
            this.f219166j = t15;
            this.f219167k = cls.isPrimitive();
        }

        @Override // ij3.AbstractC34822k
        public Object getEmptyValue(AbstractC34818g abstractC34818g) throws JsonMappingException {
            return this.f219166j;
        }

        @Override // nj3.AbstractC55323f0, ij3.AbstractC34822k
        public EnumC1254a getNullAccessPattern() {
            return this.f219167k ? EnumC1254a.DYNAMIC : this.f219165i == null ? EnumC1254a.ALWAYS_NULL : EnumC1254a.CONSTANT;
        }

        @Override // ij3.AbstractC34822k, lj3.InterfaceC44145r
        public final T getNullValue(AbstractC34818g abstractC34818g) throws JsonMappingException {
            if (this.f219167k && abstractC34818g.m104002t0(EnumC34819h.FAIL_ON_NULL_FOR_PRIMITIVES)) {
                abstractC34818g.m103947G0(this, "Cannot map `null` into type %s (set DeserializationConfig.DeserializationFeature.FAIL_ON_NULL_FOR_PRIMITIVES to 'false' to allow)", C1263h.m3894h(handledType()));
            }
            return this.f219165i;
        }

        @Override // nj3.AbstractC55323f0, ij3.AbstractC34822k
        public final EnumC87919f logicalType() {
            return this.f219164h;
        }
    }

    /* compiled from: NumberDeserializers.java */
    @InterfaceC37005a
    /* renamed from: nj3.v$m */
    public static class m extends l<Short> {

        /* renamed from: l */
        public static final m f219168l = new m(Short.TYPE, 0);

        /* renamed from: m */
        public static final m f219169m = new m(Short.class, null);
        private static final long serialVersionUID = 1;

        public m(Class<Short> cls, Short sh4) {
            super(cls, EnumC87919f.Integer, sh4, (short) 0);
        }

        @Override // nj3.C55347v.l, ij3.AbstractC34822k
        public /* bridge */ /* synthetic */ Object getEmptyValue(AbstractC34818g abstractC34818g) throws JsonMappingException {
            return super.getEmptyValue(abstractC34818g);
        }

        @Override // nj3.C55347v.l, nj3.AbstractC55323f0, ij3.AbstractC34822k
        public /* bridge */ /* synthetic */ EnumC1254a getNullAccessPattern() {
            return super.getNullAccessPattern();
        }

        /* renamed from: t0 */
        public Short m172374t0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
            String strM103942E;
            int iMo28931h = abstractC6657h.mo28931h();
            if (iMo28931h == 1) {
                strM103942E = abstractC34818g.m103942E(abstractC6657h, this, this.f219015d);
            } else {
                if (iMo28931h == 3) {
                    return mo138753o(abstractC6657h, abstractC34818g);
                }
                if (iMo28931h == 11) {
                    return getNullValue(abstractC34818g);
                }
                if (iMo28931h != 6) {
                    if (iMo28931h == 7) {
                        return Short.valueOf(abstractC6657h.mo28938o0());
                    }
                    if (iMo28931h != 8) {
                        return (Short) abstractC34818g.m103988g0(m172168o0(abstractC34818g), abstractC6657h);
                    }
                    EnumC40596b enumC40596bM172155g = m172155g(abstractC6657h, abstractC34818g, this.f219015d);
                    return enumC40596bM172155g == EnumC40596b.AsNull ? getNullValue(abstractC34818g) : enumC40596bM172155g == EnumC40596b.AsEmpty ? (Short) getEmptyValue(abstractC34818g) : Short.valueOf(abstractC6657h.mo28938o0());
                }
                strM103942E = abstractC6657h.mo4132q0();
            }
            EnumC40596b enumC40596bM172157h = m172157h(abstractC34818g, strM103942E);
            if (enumC40596bM172157h == EnumC40596b.AsNull) {
                return getNullValue(abstractC34818g);
            }
            if (enumC40596bM172157h == EnumC40596b.AsEmpty) {
                return (Short) getEmptyValue(abstractC34818g);
            }
            String strTrim = strM103942E.trim();
            if (m172161j(abstractC34818g, strTrim)) {
                return getNullValue(abstractC34818g);
            }
            try {
                int iM74204i = C24967h.m74204i(strTrim);
                return m172146b0(iM74204i) ? (Short) abstractC34818g.m103997p0(this.f219015d, strTrim, "overflow, value cannot be represented as 16-bit value", new Object[0]) : Short.valueOf((short) iM74204i);
            } catch (IllegalArgumentException unused) {
                return (Short) abstractC34818g.m103997p0(this.f219015d, strTrim, "not a valid Short value", new Object[0]);
            }
        }

        @Override // ij3.AbstractC34822k
        /* renamed from: u0, reason: merged with bridge method [inline-methods] */
        public Short deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
            return abstractC6657h.mo28927e1() ? Short.valueOf(abstractC6657h.mo28938o0()) : this.f219167k ? Short.valueOf(m172143Y(abstractC6657h, abstractC34818g)) : m172374t0(abstractC6657h, abstractC34818g);
        }
    }

    static {
        Class[] clsArr = {Boolean.class, Byte.class, Short.class, Character.class, Integer.class, Long.class, Float.class, Double.class, Number.class, BigDecimal.class, BigInteger.class};
        for (int i14 = 0; i14 < 11; i14++) {
            f219145a.add(clsArr[i14].getName());
        }
    }

    /* renamed from: a */
    public static AbstractC34822k<?> m172358a(Class<?> cls, String str) {
        if (cls.isPrimitive()) {
            if (cls == Integer.TYPE) {
                return i.f219159l;
            }
            if (cls == Boolean.TYPE) {
                return d.f219149l;
            }
            if (cls == Long.TYPE) {
                return j.f219161l;
            }
            if (cls == Double.TYPE) {
                return g.f219155l;
            }
            if (cls == Character.TYPE) {
                return f.f219153l;
            }
            if (cls == Byte.TYPE) {
                return e.f219151l;
            }
            if (cls == Short.TYPE) {
                return m.f219168l;
            }
            if (cls == Float.TYPE) {
                return h.f219157l;
            }
            if (cls == Void.TYPE) {
                return C55346u.f219144h;
            }
        } else {
            if (!f219145a.contains(str)) {
                return null;
            }
            if (cls == Integer.class) {
                return i.f219160m;
            }
            if (cls == Boolean.class) {
                return d.f219150m;
            }
            if (cls == Long.class) {
                return j.f219162m;
            }
            if (cls == Double.class) {
                return g.f219156m;
            }
            if (cls == Character.class) {
                return f.f219154m;
            }
            if (cls == Byte.class) {
                return e.f219152m;
            }
            if (cls == Short.class) {
                return m.f219169m;
            }
            if (cls == Float.class) {
                return h.f219158m;
            }
            if (cls == Number.class) {
                return k.f219163h;
            }
            if (cls == BigDecimal.class) {
                return b.f219147h;
            }
            if (cls == BigInteger.class) {
                return c.f219148h;
            }
        }
        throw new IllegalArgumentException("Internal error: can't find deserializer for " + cls.getName());
    }
}
