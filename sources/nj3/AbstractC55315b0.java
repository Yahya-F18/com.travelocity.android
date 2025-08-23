package nj3;

import aj3.EnumC1145j0;
import aj3.InterfaceC1146k;
import ak3.C1263h;
import ak3.EnumC1254a;
import ak3.InterfaceC1265j;
import bj3.AbstractC6657h;
import bj3.EnumC6659j;
import bj3.EnumC6663n;
import com.expedia.p125lx.common.MapConstants;
import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import ej3.C24967h;
import ij3.AbstractC34813b;
import ij3.AbstractC34818g;
import ij3.AbstractC34821j;
import ij3.AbstractC34822k;
import ij3.AbstractC34826o;
import ij3.C34833v;
import ij3.EnumC34819h;
import ij3.EnumC34827p;
import ij3.InterfaceC34815d;
import java.io.IOException;
import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import java.util.Map;
import kj3.EnumC40596b;
import kj3.EnumC40599e;
import lj3.AbstractC44131d;
import lj3.AbstractC44148u;
import lj3.AbstractC44150w;
import lj3.InterfaceC44145r;
import mj3.C52364p;
import mj3.C52365q;
import mj3.C52366r;
import pj3.AbstractC60351j;
import sj3.AbstractC68909e;
import zj3.EnumC87919f;

/* compiled from: StdDeserializer.java */
/* renamed from: nj3.b0 */
/* loaded from: classes10.dex */
public abstract class AbstractC55315b0<T> extends AbstractC34822k<T> implements Serializable {

    /* renamed from: f */
    public static final int f219013f = EnumC34819h.USE_BIG_INTEGER_FOR_INTS.mo104015a() | EnumC34819h.USE_LONG_FOR_INTS.mo104015a();

    /* renamed from: g */
    @Deprecated
    public static final int f219014g = EnumC34819h.UNWRAP_SINGLE_VALUE_ARRAYS.mo104015a() | EnumC34819h.ACCEPT_EMPTY_ARRAY_AS_NULL_OBJECT.mo104015a();
    private static final long serialVersionUID = 1;

    /* renamed from: d */
    public final Class<?> f219015d;

    /* renamed from: e */
    public final AbstractC34821j f219016e;

    /* compiled from: StdDeserializer.java */
    /* renamed from: nj3.b0$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f219017a;

        static {
            int[] iArr = new int[EnumC40596b.values().length];
            f219017a = iArr;
            try {
                iArr[EnumC40596b.AsEmpty.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f219017a[EnumC40596b.AsNull.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f219017a[EnumC40596b.TryConvert.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f219017a[EnumC40596b.Fail.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public AbstractC55315b0(Class<?> cls) {
        this.f219015d = cls;
        this.f219016e = null;
    }

    /* renamed from: F */
    public static final boolean m172118F(Object obj, Object obj2) {
        return (obj == null || obj2 == null) ? false : true;
    }

    /* renamed from: N */
    public static final double m172119N(String str) throws NumberFormatException {
        if ("2.2250738585072012e-308".equals(str)) {
            return Double.MIN_NORMAL;
        }
        return Double.parseDouble(str);
    }

    /* renamed from: y */
    public static final boolean m172120y(String str) {
        int length = str.length();
        for (int i14 = 0; i14 < length; i14++) {
            if (str.charAt(i14) > ' ') {
                return false;
            }
        }
        return true;
    }

    /* renamed from: A */
    public final boolean m172121A(String str) {
        int i14;
        int length = str.length();
        if (length <= 0) {
            return false;
        }
        char cCharAt = str.charAt(0);
        if (cCharAt != '-' && cCharAt != '+') {
            i14 = 0;
        } else {
            if (length == 1) {
                return false;
            }
            i14 = 1;
        }
        while (i14 < length) {
            char cCharAt2 = str.charAt(i14);
            if (cCharAt2 > '9' || cCharAt2 < '0') {
                return false;
            }
            i14++;
        }
        return true;
    }

    /* renamed from: B */
    public final boolean m172122B(String str) {
        return "NaN".equals(str);
    }

    /* renamed from: C */
    public final boolean m172123C(String str) {
        return "-Infinity".equals(str) || "-INF".equals(str);
    }

    /* renamed from: D */
    public final boolean m172124D(String str) {
        return "Infinity".equals(str) || "INF".equals(str);
    }

    /* renamed from: E */
    public boolean m172125E(String str) {
        char cCharAt = str.charAt(0);
        if (cCharAt == 't') {
            return InterfaceC20301b.a.f69438p.equals(str);
        }
        if (cCharAt == 'T') {
            return "TRUE".equals(str) || "True".equals(str);
        }
        return false;
    }

    /* renamed from: G */
    public Number m172126G(Number number) {
        if (number == null) {
            return 0;
        }
        return number;
    }

    /* renamed from: H */
    public final Boolean m172127H(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Class<?> cls) throws IOException {
        String strM103942E;
        int iMo28931h = abstractC6657h.mo28931h();
        if (iMo28931h == 1) {
            strM103942E = abstractC34818g.m103942E(abstractC6657h, this, cls);
        } else {
            if (iMo28931h == 3) {
                return (Boolean) mo138753o(abstractC6657h, abstractC34818g);
            }
            if (iMo28931h != 6) {
                if (iMo28931h == 7) {
                    return m172164l(abstractC6657h, abstractC34818g, cls);
                }
                switch (iMo28931h) {
                    case 9:
                        return Boolean.TRUE;
                    case 10:
                        return Boolean.FALSE;
                    case 11:
                        return null;
                    default:
                        return (Boolean) abstractC34818g.m103990i0(cls, abstractC6657h);
                }
            }
            strM103942E = abstractC6657h.mo4132q0();
        }
        EnumC40596b enumC40596bM172159i = m172159i(abstractC34818g, strM103942E, EnumC87919f.Boolean, cls);
        if (enumC40596bM172159i == EnumC40596b.AsNull) {
            return null;
        }
        if (enumC40596bM172159i == EnumC40596b.AsEmpty) {
            return Boolean.FALSE;
        }
        String strTrim = strM103942E.trim();
        int length = strTrim.length();
        if (length == 4) {
            if (m172125E(strTrim)) {
                return Boolean.TRUE;
            }
        } else if (length == 5 && m172181z(strTrim)) {
            return Boolean.FALSE;
        }
        if (m172161j(abstractC34818g, strTrim)) {
            return null;
        }
        return (Boolean) abstractC34818g.m103997p0(cls, strTrim, "only \"true\" or \"false\" recognized", new Object[0]);
    }

    /* renamed from: I */
    public final boolean m172128I(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        String strM103942E;
        int iMo28931h = abstractC6657h.mo28931h();
        Class<?> cls = Boolean.TYPE;
        if (iMo28931h != 1) {
            if (iMo28931h != 3) {
                if (iMo28931h == 6) {
                    strM103942E = abstractC6657h.mo4132q0();
                } else {
                    if (iMo28931h == 7) {
                        return Boolean.TRUE.equals(m172164l(abstractC6657h, abstractC34818g, cls));
                    }
                    switch (iMo28931h) {
                        case 9:
                            return true;
                        case 11:
                            m172150d0(abstractC34818g);
                        case 10:
                            return false;
                    }
                }
            } else if (abstractC34818g.m104002t0(EnumC34819h.UNWRAP_SINGLE_VALUE_ARRAYS)) {
                abstractC6657h.mo4128l1();
                boolean zM172128I = m172128I(abstractC6657h, abstractC34818g);
                m172148c0(abstractC6657h, abstractC34818g);
                return zM172128I;
            }
            return ((Boolean) abstractC34818g.m103990i0(cls, abstractC6657h)).booleanValue();
        }
        strM103942E = abstractC34818g.m103942E(abstractC6657h, this, cls);
        EnumC40596b enumC40596bM172159i = m172159i(abstractC34818g, strM103942E, EnumC87919f.Boolean, cls);
        if (enumC40596bM172159i == EnumC40596b.AsNull) {
            m172150d0(abstractC34818g);
            return false;
        }
        if (enumC40596bM172159i == EnumC40596b.AsEmpty) {
            return false;
        }
        String strTrim = strM103942E.trim();
        int length = strTrim.length();
        if (length == 4) {
            if (m172125E(strTrim)) {
                return true;
            }
        } else if (length == 5 && m172181z(strTrim)) {
            return false;
        }
        if (m172179w(strTrim)) {
            m172152e0(abstractC34818g, strTrim);
            return false;
        }
        return Boolean.TRUE.equals((Boolean) abstractC34818g.m103997p0(cls, strTrim, "only \"true\"/\"True\"/\"TRUE\" or \"false\"/\"False\"/\"FALSE\" recognized", new Object[0]));
    }

    /* renamed from: J */
    public final byte m172129J(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        String strM103942E;
        int iMo28931h = abstractC6657h.mo28931h();
        Class<?> cls = Byte.TYPE;
        if (iMo28931h != 1) {
            if (iMo28931h != 3) {
                if (iMo28931h == 11) {
                    m172150d0(abstractC34818g);
                    return (byte) 0;
                }
                if (iMo28931h == 6) {
                    strM103942E = abstractC6657h.mo4132q0();
                } else {
                    if (iMo28931h == 7) {
                        return abstractC6657h.mo28942s();
                    }
                    if (iMo28931h == 8) {
                        EnumC40596b enumC40596bM172155g = m172155g(abstractC6657h, abstractC34818g, cls);
                        if (enumC40596bM172155g == EnumC40596b.AsNull || enumC40596bM172155g == EnumC40596b.AsEmpty) {
                            return (byte) 0;
                        }
                        return abstractC6657h.mo28942s();
                    }
                }
            } else if (abstractC34818g.m104002t0(EnumC34819h.UNWRAP_SINGLE_VALUE_ARRAYS)) {
                abstractC6657h.mo4128l1();
                byte bM172129J = m172129J(abstractC6657h, abstractC34818g);
                m172148c0(abstractC6657h, abstractC34818g);
                return bM172129J;
            }
            return ((Byte) abstractC34818g.m103988g0(abstractC34818g.m103938C(cls), abstractC6657h)).byteValue();
        }
        strM103942E = abstractC34818g.m103942E(abstractC6657h, this, cls);
        EnumC40596b enumC40596bM172159i = m172159i(abstractC34818g, strM103942E, EnumC87919f.Integer, cls);
        if (enumC40596bM172159i == EnumC40596b.AsNull) {
            m172150d0(abstractC34818g);
            return (byte) 0;
        }
        if (enumC40596bM172159i == EnumC40596b.AsEmpty) {
            return (byte) 0;
        }
        String strTrim = strM103942E.trim();
        if (m172179w(strTrim)) {
            m172152e0(abstractC34818g, strTrim);
            return (byte) 0;
        }
        try {
            int iM74204i = C24967h.m74204i(strTrim);
            return m172147c(iM74204i) ? ((Byte) abstractC34818g.m103997p0(this.f219015d, strTrim, "overflow, value cannot be represented as 8-bit value", new Object[0])).byteValue() : (byte) iM74204i;
        } catch (IllegalArgumentException unused) {
            return ((Byte) abstractC34818g.m103997p0(this.f219015d, strTrim, "not a valid `byte` value", new Object[0])).byteValue();
        }
    }

    /* renamed from: K */
    public Date mo172130K(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        String strM103942E;
        long jLongValue;
        int iMo28931h = abstractC6657h.mo28931h();
        if (iMo28931h == 1) {
            strM103942E = abstractC34818g.m103942E(abstractC6657h, this, this.f219015d);
        } else {
            if (iMo28931h == 3) {
                return m172132M(abstractC6657h, abstractC34818g);
            }
            if (iMo28931h == 11) {
                return (Date) getNullValue(abstractC34818g);
            }
            if (iMo28931h != 6) {
                if (iMo28931h != 7) {
                    return (Date) abstractC34818g.m103990i0(this.f219015d, abstractC6657h);
                }
                try {
                    jLongValue = abstractC6657h.mo4113Z();
                } catch (StreamReadException unused) {
                    jLongValue = ((Number) abstractC34818g.m103996o0(this.f219015d, abstractC6657h.mo4124i0(), "not a valid 64-bit `long` for creating `java.util.Date`", new Object[0])).longValue();
                }
                return new Date(jLongValue);
            }
            strM103942E = abstractC6657h.mo4132q0();
        }
        return m172131L(strM103942E.trim(), abstractC34818g);
    }

    /* renamed from: L */
    public Date m172131L(String str, AbstractC34818g abstractC34818g) throws IOException {
        try {
            if (!str.isEmpty()) {
                if (m172179w(str)) {
                    return null;
                }
                return abstractC34818g.m104012y0(str);
            }
            if (a.f219017a[m172157h(abstractC34818g, str).ordinal()] != 1) {
                return null;
            }
            return new Date(0L);
        } catch (IllegalArgumentException e14) {
            return (Date) abstractC34818g.m103997p0(this.f219015d, str, "not a valid representation (error: %s)", C1263h.m3908o(e14));
        }
    }

    /* renamed from: M */
    public Date m172132M(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        EnumC40596b enumC40596bM172176t = m172176t(abstractC34818g);
        boolean zM104002t0 = abstractC34818g.m104002t0(EnumC34819h.UNWRAP_SINGLE_VALUE_ARRAYS);
        if (zM104002t0 || enumC40596bM172176t != EnumC40596b.Fail) {
            if (abstractC6657h.mo4128l1() == EnumC6659j.END_ARRAY) {
                int i14 = a.f219017a[enumC40596bM172176t.ordinal()];
                if (i14 == 1) {
                    return (Date) getEmptyValue(abstractC34818g);
                }
                if (i14 == 2 || i14 == 3) {
                    return (Date) getNullValue(abstractC34818g);
                }
            } else if (zM104002t0) {
                Date dateMo172130K = mo172130K(abstractC6657h, abstractC34818g);
                m172148c0(abstractC6657h, abstractC34818g);
                return dateMo172130K;
            }
        }
        return (Date) abstractC34818g.m103991j0(this.f219015d, EnumC6659j.START_ARRAY, abstractC6657h, null, new Object[0]);
    }

    /* renamed from: O */
    public final double m172133O(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        String strM103942E;
        int iMo28931h = abstractC6657h.mo28931h();
        Class<?> cls = Double.TYPE;
        if (iMo28931h != 1) {
            if (iMo28931h != 3) {
                if (iMo28931h == 11) {
                    m172150d0(abstractC34818g);
                    return MapConstants.DEFAULT_COORDINATE;
                }
                if (iMo28931h == 6) {
                    strM103942E = abstractC6657h.mo4132q0();
                } else if (iMo28931h == 7 || iMo28931h == 8) {
                    return abstractC6657h.mo4106J();
                }
            } else if (abstractC34818g.m104002t0(EnumC34819h.UNWRAP_SINGLE_VALUE_ARRAYS)) {
                abstractC6657h.mo4128l1();
                double dM172133O = m172133O(abstractC6657h, abstractC34818g);
                m172148c0(abstractC6657h, abstractC34818g);
                return dM172133O;
            }
            return ((Number) abstractC34818g.m103990i0(cls, abstractC6657h)).doubleValue();
        }
        strM103942E = abstractC34818g.m103942E(abstractC6657h, this, cls);
        Double dM172151e = m172151e(strM103942E);
        if (dM172151e != null) {
            return dM172151e.doubleValue();
        }
        EnumC40596b enumC40596bM172159i = m172159i(abstractC34818g, strM103942E, EnumC87919f.Integer, cls);
        if (enumC40596bM172159i == EnumC40596b.AsNull) {
            m172150d0(abstractC34818g);
            return MapConstants.DEFAULT_COORDINATE;
        }
        if (enumC40596bM172159i == EnumC40596b.AsEmpty) {
            return MapConstants.DEFAULT_COORDINATE;
        }
        String strTrim = strM103942E.trim();
        if (!m172179w(strTrim)) {
            return m172134P(abstractC34818g, strTrim);
        }
        m172152e0(abstractC34818g, strTrim);
        return MapConstants.DEFAULT_COORDINATE;
    }

    /* renamed from: P */
    public final double m172134P(AbstractC34818g abstractC34818g, String str) throws IOException {
        try {
            return m172119N(str);
        } catch (IllegalArgumentException unused) {
            return this.m172126G((Number) abstractC34818g.m103997p0(Double.TYPE, str, "not a valid `double` value (as String to convert)", new Object[0])).doubleValue();
        }
    }

    /* renamed from: Q */
    public final float m172135Q(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        String strM103942E;
        int iMo28931h = abstractC6657h.mo28931h();
        Class<?> cls = Float.TYPE;
        if (iMo28931h != 1) {
            if (iMo28931h != 3) {
                if (iMo28931h == 11) {
                    m172150d0(abstractC34818g);
                    return 0.0f;
                }
                if (iMo28931h == 6) {
                    strM103942E = abstractC6657h.mo4132q0();
                } else if (iMo28931h == 7 || iMo28931h == 8) {
                    return abstractC6657h.mo4108Q();
                }
            } else if (abstractC34818g.m104002t0(EnumC34819h.UNWRAP_SINGLE_VALUE_ARRAYS)) {
                abstractC6657h.mo4128l1();
                float fM172135Q = m172135Q(abstractC6657h, abstractC34818g);
                m172148c0(abstractC6657h, abstractC34818g);
                return fM172135Q;
            }
            return ((Number) abstractC34818g.m103990i0(cls, abstractC6657h)).floatValue();
        }
        strM103942E = abstractC34818g.m103942E(abstractC6657h, this, cls);
        Float fM172153f = m172153f(strM103942E);
        if (fM172153f != null) {
            return fM172153f.floatValue();
        }
        EnumC40596b enumC40596bM172159i = m172159i(abstractC34818g, strM103942E, EnumC87919f.Integer, cls);
        if (enumC40596bM172159i == EnumC40596b.AsNull) {
            m172150d0(abstractC34818g);
            return 0.0f;
        }
        if (enumC40596bM172159i == EnumC40596b.AsEmpty) {
            return 0.0f;
        }
        String strTrim = strM103942E.trim();
        if (!m172179w(strTrim)) {
            return m172136R(abstractC34818g, strTrim);
        }
        m172152e0(abstractC34818g, strTrim);
        return 0.0f;
    }

    /* renamed from: R */
    public final float m172136R(AbstractC34818g abstractC34818g, String str) throws IOException {
        try {
            return Float.parseFloat(str);
        } catch (IllegalArgumentException unused) {
            return this.m172126G((Number) abstractC34818g.m103997p0(Float.TYPE, str, "not a valid `float` value", new Object[0])).floatValue();
        }
    }

    /* renamed from: S */
    public final int m172137S(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        String strM103942E;
        int iMo28931h = abstractC6657h.mo28931h();
        Class<?> cls = Integer.TYPE;
        if (iMo28931h != 1) {
            if (iMo28931h != 3) {
                if (iMo28931h == 11) {
                    m172150d0(abstractC34818g);
                    return 0;
                }
                if (iMo28931h == 6) {
                    strM103942E = abstractC6657h.mo4132q0();
                } else {
                    if (iMo28931h == 7) {
                        return abstractC6657h.mo4111Y();
                    }
                    if (iMo28931h == 8) {
                        EnumC40596b enumC40596bM172155g = m172155g(abstractC6657h, abstractC34818g, cls);
                        if (enumC40596bM172155g == EnumC40596b.AsNull || enumC40596bM172155g == EnumC40596b.AsEmpty) {
                            return 0;
                        }
                        return abstractC6657h.mo28914E0();
                    }
                }
            } else if (abstractC34818g.m104002t0(EnumC34819h.UNWRAP_SINGLE_VALUE_ARRAYS)) {
                abstractC6657h.mo4128l1();
                int iM172137S = m172137S(abstractC6657h, abstractC34818g);
                m172148c0(abstractC6657h, abstractC34818g);
                return iM172137S;
            }
            return ((Number) abstractC34818g.m103990i0(cls, abstractC6657h)).intValue();
        }
        strM103942E = abstractC34818g.m103942E(abstractC6657h, this, cls);
        EnumC40596b enumC40596bM172159i = m172159i(abstractC34818g, strM103942E, EnumC87919f.Integer, cls);
        if (enumC40596bM172159i == EnumC40596b.AsNull) {
            m172150d0(abstractC34818g);
            return 0;
        }
        if (enumC40596bM172159i == EnumC40596b.AsEmpty) {
            return 0;
        }
        String strTrim = strM103942E.trim();
        if (!m172179w(strTrim)) {
            return m172138T(abstractC34818g, strTrim);
        }
        m172152e0(abstractC34818g, strTrim);
        return 0;
    }

    /* renamed from: T */
    public final int m172138T(AbstractC34818g abstractC34818g, String str) throws NumberFormatException, IOException {
        Class<?> cls = Integer.TYPE;
        try {
            if (str.length() <= 9) {
                return C24967h.m74204i(str);
            }
            long j14 = Long.parseLong(str);
            return m172180x(j14) ? m172126G((Number) abstractC34818g.m103997p0(cls, str, "Overflow: numeric value (%s) out of range of int (%d -%d)", str, Integer.MIN_VALUE, Integer.MAX_VALUE)).intValue() : (int) j14;
        } catch (IllegalArgumentException unused) {
            return m172126G((Number) abstractC34818g.m103997p0(cls, str, "not a valid `int` value", new Object[0])).intValue();
        }
    }

    /* renamed from: U */
    public final Integer m172139U(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Class<?> cls) throws IOException {
        String strM103942E;
        int iMo28931h = abstractC6657h.mo28931h();
        if (iMo28931h == 1) {
            strM103942E = abstractC34818g.m103942E(abstractC6657h, this, cls);
        } else {
            if (iMo28931h == 3) {
                return (Integer) mo138753o(abstractC6657h, abstractC34818g);
            }
            if (iMo28931h == 11) {
                return (Integer) getNullValue(abstractC34818g);
            }
            if (iMo28931h != 6) {
                if (iMo28931h == 7) {
                    return Integer.valueOf(abstractC6657h.mo4111Y());
                }
                if (iMo28931h != 8) {
                    return (Integer) abstractC34818g.m103988g0(m172168o0(abstractC34818g), abstractC6657h);
                }
                EnumC40596b enumC40596bM172155g = m172155g(abstractC6657h, abstractC34818g, cls);
                return enumC40596bM172155g == EnumC40596b.AsNull ? (Integer) getNullValue(abstractC34818g) : enumC40596bM172155g == EnumC40596b.AsEmpty ? (Integer) getEmptyValue(abstractC34818g) : Integer.valueOf(abstractC6657h.mo28914E0());
            }
            strM103942E = abstractC6657h.mo4132q0();
        }
        EnumC40596b enumC40596bM172157h = m172157h(abstractC34818g, strM103942E);
        if (enumC40596bM172157h == EnumC40596b.AsNull) {
            return (Integer) getNullValue(abstractC34818g);
        }
        if (enumC40596bM172157h == EnumC40596b.AsEmpty) {
            return (Integer) getEmptyValue(abstractC34818g);
        }
        String strTrim = strM103942E.trim();
        return m172161j(abstractC34818g, strTrim) ? (Integer) getNullValue(abstractC34818g) : Integer.valueOf(m172138T(abstractC34818g, strTrim));
    }

    /* renamed from: V */
    public final Long m172140V(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Class<?> cls) throws IOException {
        String strM103942E;
        int iMo28931h = abstractC6657h.mo28931h();
        if (iMo28931h == 1) {
            strM103942E = abstractC34818g.m103942E(abstractC6657h, this, cls);
        } else {
            if (iMo28931h == 3) {
                return (Long) mo138753o(abstractC6657h, abstractC34818g);
            }
            if (iMo28931h == 11) {
                return (Long) getNullValue(abstractC34818g);
            }
            if (iMo28931h != 6) {
                if (iMo28931h == 7) {
                    return Long.valueOf(abstractC6657h.mo4113Z());
                }
                if (iMo28931h != 8) {
                    return (Long) abstractC34818g.m103988g0(m172168o0(abstractC34818g), abstractC6657h);
                }
                EnumC40596b enumC40596bM172155g = m172155g(abstractC6657h, abstractC34818g, cls);
                return enumC40596bM172155g == EnumC40596b.AsNull ? (Long) getNullValue(abstractC34818g) : enumC40596bM172155g == EnumC40596b.AsEmpty ? (Long) getEmptyValue(abstractC34818g) : Long.valueOf(abstractC6657h.mo28916K0());
            }
            strM103942E = abstractC6657h.mo4132q0();
        }
        EnumC40596b enumC40596bM172157h = m172157h(abstractC34818g, strM103942E);
        if (enumC40596bM172157h == EnumC40596b.AsNull) {
            return (Long) getNullValue(abstractC34818g);
        }
        if (enumC40596bM172157h == EnumC40596b.AsEmpty) {
            return (Long) getEmptyValue(abstractC34818g);
        }
        String strTrim = strM103942E.trim();
        return m172161j(abstractC34818g, strTrim) ? (Long) getNullValue(abstractC34818g) : Long.valueOf(m172142X(abstractC34818g, strTrim));
    }

    /* renamed from: W */
    public final long m172141W(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        String strM103942E;
        int iMo28931h = abstractC6657h.mo28931h();
        Class<?> cls = Long.TYPE;
        if (iMo28931h != 1) {
            if (iMo28931h != 3) {
                if (iMo28931h == 11) {
                    m172150d0(abstractC34818g);
                    return 0L;
                }
                if (iMo28931h == 6) {
                    strM103942E = abstractC6657h.mo4132q0();
                } else {
                    if (iMo28931h == 7) {
                        return abstractC6657h.mo4113Z();
                    }
                    if (iMo28931h == 8) {
                        EnumC40596b enumC40596bM172155g = m172155g(abstractC6657h, abstractC34818g, cls);
                        if (enumC40596bM172155g == EnumC40596b.AsNull || enumC40596bM172155g == EnumC40596b.AsEmpty) {
                            return 0L;
                        }
                        return abstractC6657h.mo28916K0();
                    }
                }
            } else if (abstractC34818g.m104002t0(EnumC34819h.UNWRAP_SINGLE_VALUE_ARRAYS)) {
                abstractC6657h.mo4128l1();
                long jM172141W = m172141W(abstractC6657h, abstractC34818g);
                m172148c0(abstractC6657h, abstractC34818g);
                return jM172141W;
            }
            return ((Number) abstractC34818g.m103990i0(cls, abstractC6657h)).longValue();
        }
        strM103942E = abstractC34818g.m103942E(abstractC6657h, this, cls);
        EnumC40596b enumC40596bM172159i = m172159i(abstractC34818g, strM103942E, EnumC87919f.Integer, cls);
        if (enumC40596bM172159i == EnumC40596b.AsNull) {
            m172150d0(abstractC34818g);
            return 0L;
        }
        if (enumC40596bM172159i == EnumC40596b.AsEmpty) {
            return 0L;
        }
        String strTrim = strM103942E.trim();
        if (!m172179w(strTrim)) {
            return m172142X(abstractC34818g, strTrim);
        }
        m172152e0(abstractC34818g, strTrim);
        return 0L;
    }

    /* renamed from: X */
    public final long m172142X(AbstractC34818g abstractC34818g, String str) throws IOException {
        try {
            return C24967h.m74206k(str);
        } catch (IllegalArgumentException unused) {
            return this.m172126G((Number) abstractC34818g.m103997p0(Long.TYPE, str, "not a valid `long` value", new Object[0])).longValue();
        }
    }

    /* renamed from: Y */
    public final short m172143Y(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        String strM103942E;
        int iMo28931h = abstractC6657h.mo28931h();
        Class<?> cls = Short.TYPE;
        if (iMo28931h != 1) {
            if (iMo28931h != 3) {
                if (iMo28931h == 11) {
                    m172150d0(abstractC34818g);
                    return (short) 0;
                }
                if (iMo28931h == 6) {
                    strM103942E = abstractC6657h.mo4132q0();
                } else {
                    if (iMo28931h == 7) {
                        return abstractC6657h.mo28938o0();
                    }
                    if (iMo28931h == 8) {
                        EnumC40596b enumC40596bM172155g = m172155g(abstractC6657h, abstractC34818g, cls);
                        if (enumC40596bM172155g == EnumC40596b.AsNull || enumC40596bM172155g == EnumC40596b.AsEmpty) {
                            return (short) 0;
                        }
                        return abstractC6657h.mo28938o0();
                    }
                }
            } else if (abstractC34818g.m104002t0(EnumC34819h.UNWRAP_SINGLE_VALUE_ARRAYS)) {
                abstractC6657h.mo4128l1();
                short sM172143Y = m172143Y(abstractC6657h, abstractC34818g);
                m172148c0(abstractC6657h, abstractC34818g);
                return sM172143Y;
            }
            return ((Short) abstractC34818g.m103988g0(abstractC34818g.m103938C(cls), abstractC6657h)).shortValue();
        }
        strM103942E = abstractC34818g.m103942E(abstractC6657h, this, cls);
        EnumC40596b enumC40596bM172159i = m172159i(abstractC34818g, strM103942E, EnumC87919f.Integer, cls);
        if (enumC40596bM172159i == EnumC40596b.AsNull) {
            m172150d0(abstractC34818g);
            return (short) 0;
        }
        if (enumC40596bM172159i == EnumC40596b.AsEmpty) {
            return (short) 0;
        }
        String strTrim = strM103942E.trim();
        if (m172179w(strTrim)) {
            m172152e0(abstractC34818g, strTrim);
            return (short) 0;
        }
        try {
            int iM74204i = C24967h.m74204i(strTrim);
            return m172146b0(iM74204i) ? ((Short) abstractC34818g.m103997p0(cls, strTrim, "overflow, value cannot be represented as 16-bit value", new Object[0])).shortValue() : (short) iM74204i;
        } catch (IllegalArgumentException unused) {
            return ((Short) abstractC34818g.m103997p0(cls, strTrim, "not a valid `short` value", new Object[0])).shortValue();
        }
    }

    /* renamed from: Z */
    public final String m172144Z(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        if (abstractC6657h.mo28923b1(EnumC6659j.VALUE_STRING)) {
            return abstractC6657h.mo4132q0();
        }
        if (!abstractC6657h.mo28923b1(EnumC6659j.VALUE_EMBEDDED_OBJECT)) {
            if (abstractC6657h.mo28923b1(EnumC6659j.START_OBJECT)) {
                return abstractC34818g.m103942E(abstractC6657h, this, this.f219015d);
            }
            String strMo28918N0 = abstractC6657h.mo28918N0();
            return strMo28918N0 != null ? strMo28918N0 : (String) abstractC34818g.m103990i0(String.class, abstractC6657h);
        }
        Object objMo4107O = abstractC6657h.mo4107O();
        if (objMo4107O instanceof byte[]) {
            return abstractC34818g.m103970S().m28831j((byte[]) objMo4107O, false);
        }
        if (objMo4107O == null) {
            return null;
        }
        return objMo4107O.toString();
    }

    /* renamed from: a0 */
    public void m172145a0(AbstractC34818g abstractC34818g, boolean z14, Enum<?> r54, String str) throws JsonMappingException {
        abstractC34818g.m103947G0(this, "Cannot coerce %s to Null value as %s (%s `%s.%s` to allow)", str, m172167n(), z14 ? "enable" : "disable", r54.getDeclaringClass().getSimpleName(), r54.name());
    }

    /* renamed from: b0 */
    public final boolean m172146b0(int i14) {
        return i14 < -32768 || i14 > 32767;
    }

    /* renamed from: c */
    public final boolean m172147c(int i14) {
        return i14 < -128 || i14 > 255;
    }

    /* renamed from: c0 */
    public void m172148c0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        if (abstractC6657h.mo4128l1() != EnumC6659j.END_ARRAY) {
            m172170p0(abstractC6657h, abstractC34818g);
        }
    }

    /* renamed from: d */
    public EnumC40596b m172149d(AbstractC34818g abstractC34818g, EnumC40596b enumC40596b, Class<?> cls, Object obj, String str) throws IOException {
        if (enumC40596b == EnumC40596b.Fail) {
            abstractC34818g.m103937B0(this, cls, obj, "Cannot coerce %s to %s (but could if coercion was enabled using `CoercionConfig`)", str, m172167n());
        }
        return enumC40596b;
    }

    /* renamed from: d0 */
    public final void m172150d0(AbstractC34818g abstractC34818g) throws JsonMappingException {
        if (abstractC34818g.m104002t0(EnumC34819h.FAIL_ON_NULL_FOR_PRIMITIVES)) {
            abstractC34818g.m103947G0(this, "Cannot coerce `null` to %s (disable `DeserializationFeature.FAIL_ON_NULL_FOR_PRIMITIVES` to allow)", m172167n());
        }
    }

    @Override // ij3.AbstractC34822k
    public Object deserializeWithType(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, AbstractC68909e abstractC68909e) throws IOException {
        return abstractC68909e.mo215294c(abstractC6657h, abstractC34818g);
    }

    /* renamed from: e */
    public Double m172151e(String str) {
        if (str.isEmpty()) {
            return null;
        }
        char cCharAt = str.charAt(0);
        if (cCharAt == '-') {
            if (m172123C(str)) {
                return Double.valueOf(Double.NEGATIVE_INFINITY);
            }
            return null;
        }
        if (cCharAt == 'I') {
            if (m172124D(str)) {
                return Double.valueOf(Double.POSITIVE_INFINITY);
            }
            return null;
        }
        if (cCharAt == 'N' && m172122B(str)) {
            return Double.valueOf(Double.NaN);
        }
        return null;
    }

    /* renamed from: e0 */
    public final void m172152e0(AbstractC34818g abstractC34818g, String str) throws JsonMappingException {
        boolean z14;
        EnumC34827p enumC34827p;
        EnumC34827p enumC34827p2 = EnumC34827p.ALLOW_COERCION_OF_SCALARS;
        if (abstractC34818g.m104004u0(enumC34827p2)) {
            EnumC34819h enumC34819h = EnumC34819h.FAIL_ON_NULL_FOR_PRIMITIVES;
            if (!abstractC34818g.m104002t0(enumC34819h)) {
                return;
            }
            z14 = false;
            enumC34827p = enumC34819h;
        } else {
            z14 = true;
            enumC34827p = enumC34827p2;
        }
        m172145a0(abstractC34818g, z14, enumC34827p, str.isEmpty() ? "empty String (\"\")" : String.format("String \"%s\"", str));
    }

    /* renamed from: f */
    public Float m172153f(String str) {
        if (str.isEmpty()) {
            return null;
        }
        char cCharAt = str.charAt(0);
        if (cCharAt == '-') {
            if (m172123C(str)) {
                return Float.valueOf(Float.NEGATIVE_INFINITY);
            }
            return null;
        }
        if (cCharAt == 'I') {
            if (m172124D(str)) {
                return Float.valueOf(Float.POSITIVE_INFINITY);
            }
            return null;
        }
        if (cCharAt == 'N' && m172122B(str)) {
            return Float.valueOf(Float.NaN);
        }
        return null;
    }

    /* renamed from: f0 */
    public InterfaceC44145r m172154f0(AbstractC34818g abstractC34818g, InterfaceC34815d interfaceC34815d, AbstractC34822k<?> abstractC34822k) throws JsonMappingException {
        EnumC1145j0 enumC1145j0M172156g0 = m172156g0(abstractC34818g, interfaceC34815d);
        if (enumC1145j0M172156g0 == EnumC1145j0.SKIP) {
            return C52365q.m164706d();
        }
        if (enumC1145j0M172156g0 != EnumC1145j0.FAIL) {
            InterfaceC44145r interfaceC44145rM172178v = m172178v(abstractC34818g, interfaceC34815d, enumC1145j0M172156g0, abstractC34822k);
            return interfaceC44145rM172178v != null ? interfaceC44145rM172178v : abstractC34822k;
        }
        if (interfaceC34815d != null) {
            return C52366r.m164708b(interfaceC34815d, interfaceC34815d.getType().mo104048i());
        }
        AbstractC34821j abstractC34821jM103938C = abstractC34818g.m103938C(abstractC34822k.handledType());
        if (abstractC34821jM103938C.mo104022E()) {
            abstractC34821jM103938C = abstractC34821jM103938C.mo104048i();
        }
        return C52366r.m164709c(abstractC34821jM103938C);
    }

    /* renamed from: g */
    public EnumC40596b m172155g(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Class<?> cls) throws IOException {
        EnumC40596b enumC40596bM103946G = abstractC34818g.m103946G(EnumC87919f.Integer, cls, EnumC40599e.Float);
        if (enumC40596bM103946G != EnumC40596b.Fail) {
            return enumC40596bM103946G;
        }
        return m172149d(abstractC34818g, enumC40596bM103946G, cls, abstractC6657h.mo4124i0(), "Floating-point value (" + abstractC6657h.mo4132q0() + ")");
    }

    /* renamed from: g0 */
    public EnumC1145j0 m172156g0(AbstractC34818g abstractC34818g, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        return interfaceC34815d != null ? interfaceC34815d.getMetadata().m104174b() : abstractC34818g.mo103761l().mo122008s().m3634e();
    }

    /* renamed from: h */
    public EnumC40596b m172157h(AbstractC34818g abstractC34818g, String str) throws IOException {
        return m172159i(abstractC34818g, str, logicalType(), handledType());
    }

    /* renamed from: h0 */
    public AbstractC34822k<?> m172158h0(AbstractC34818g abstractC34818g, InterfaceC34815d interfaceC34815d, AbstractC34822k<?> abstractC34822k) throws JsonMappingException {
        AbstractC60351j abstractC60351jMo103893a;
        Object objMo103832l;
        AbstractC34813b abstractC34813bM103964P = abstractC34818g.m103964P();
        if (!m172118F(abstractC34813bM103964P, interfaceC34815d) || (abstractC60351jMo103893a = interfaceC34815d.mo103893a()) == null || (objMo103832l = abstractC34813bM103964P.mo103832l(abstractC60351jMo103893a)) == null) {
            return abstractC34822k;
        }
        InterfaceC1265j<Object, Object> interfaceC1265jM103907j = abstractC34818g.m103907j(interfaceC34815d.mo103893a(), objMo103832l);
        AbstractC34821j abstractC34821jMo3937b = interfaceC1265jM103907j.mo3937b(abstractC34818g.mo103763m());
        if (abstractC34822k == null) {
            abstractC34822k = abstractC34818g.m103950I(abstractC34821jMo3937b, interfaceC34815d);
        }
        return new C55313a0(interfaceC1265jM103907j, abstractC34821jMo3937b, abstractC34822k);
    }

    @Override // ij3.AbstractC34822k
    public Class<?> handledType() {
        return this.f219015d;
    }

    /* renamed from: i */
    public EnumC40596b m172159i(AbstractC34818g abstractC34818g, String str, EnumC87919f enumC87919f, Class<?> cls) throws IOException {
        if (str.isEmpty()) {
            return m172149d(abstractC34818g, abstractC34818g.m103946G(enumC87919f, cls, EnumC40599e.EmptyString), cls, str, "empty String (\"\")");
        }
        if (m172120y(str)) {
            return m172149d(abstractC34818g, abstractC34818g.m103948H(enumC87919f, cls, EnumC40596b.Fail), cls, str, "blank String (all whitespace)");
        }
        if (abstractC34818g.m104000s0(EnumC6663n.UNTYPED_SCALARS)) {
            return EnumC40596b.TryConvert;
        }
        EnumC40596b enumC40596bM103946G = abstractC34818g.m103946G(enumC87919f, cls, EnumC40599e.String);
        if (enumC40596bM103946G == EnumC40596b.Fail) {
            abstractC34818g.m103947G0(this, "Cannot coerce String value (\"%s\") to %s (but might if coercion using `CoercionConfig` was enabled)", str, m172167n());
        }
        return enumC40596bM103946G;
    }

    /* renamed from: i0 */
    public AbstractC34822k<Object> m172160i0(AbstractC34818g abstractC34818g, AbstractC34821j abstractC34821j, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        return abstractC34818g.m103950I(abstractC34821j, interfaceC34815d);
    }

    /* renamed from: j */
    public boolean m172161j(AbstractC34818g abstractC34818g, String str) throws JsonMappingException {
        if (!m172179w(str)) {
            return false;
        }
        EnumC34827p enumC34827p = EnumC34827p.ALLOW_COERCION_OF_SCALARS;
        if (!abstractC34818g.m104004u0(enumC34827p)) {
            m172145a0(abstractC34818g, true, enumC34827p, "String \"null\"");
        }
        return true;
    }

    /* renamed from: j0 */
    public Boolean m172162j0(AbstractC34818g abstractC34818g, InterfaceC34815d interfaceC34815d, Class<?> cls, InterfaceC1146k.a aVar) {
        InterfaceC1146k.d dVarM172163k0 = m172163k0(abstractC34818g, interfaceC34815d, cls);
        if (dVarM172163k0 != null) {
            return dVarM172163k0.m3657e(aVar);
        }
        return null;
    }

    /* renamed from: k0 */
    public InterfaceC1146k.d m172163k0(AbstractC34818g abstractC34818g, InterfaceC34815d interfaceC34815d, Class<?> cls) {
        return interfaceC34815d != null ? interfaceC34815d.mo103895i(abstractC34818g.mo103761l(), cls) : abstractC34818g.m103974U(cls);
    }

    /* renamed from: l */
    public Boolean m172164l(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Class<?> cls) throws IOException {
        EnumC40596b enumC40596bM103946G = abstractC34818g.m103946G(EnumC87919f.Boolean, cls, EnumC40599e.Integer);
        int i14 = a.f219017a[enumC40596bM103946G.ordinal()];
        if (i14 == 1) {
            return Boolean.FALSE;
        }
        if (i14 == 2) {
            return null;
        }
        if (i14 != 4) {
            if (abstractC6657h.mo4119c0() == AbstractC6657h.b.INT) {
                return Boolean.valueOf(abstractC6657h.mo4111Y() != 0);
            }
            return Boolean.valueOf(!"0".equals(abstractC6657h.mo4132q0()));
        }
        m172149d(abstractC34818g, enumC40596bM103946G, cls, abstractC6657h.mo4124i0(), "Integer value (" + abstractC6657h.mo4132q0() + ")");
        return Boolean.FALSE;
    }

    /* renamed from: l0 */
    public final InterfaceC44145r m172165l0(AbstractC34818g abstractC34818g, AbstractC44148u abstractC44148u, C34833v c34833v) throws JsonMappingException {
        if (abstractC44148u != null) {
            return m172178v(abstractC34818g, abstractC44148u, c34833v.m104177e(), abstractC44148u.mo138946w());
        }
        return null;
    }

    /* renamed from: m */
    public Object m172166m(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        return abstractC34818g.m104002t0(EnumC34819h.USE_BIG_INTEGER_FOR_INTS) ? abstractC6657h.mo4126l() : abstractC34818g.m104002t0(EnumC34819h.USE_LONG_FOR_INTS) ? Long.valueOf(abstractC6657h.mo4113Z()) : abstractC6657h.mo4124i0();
    }

    /* renamed from: m0 */
    public AbstractC44150w mo138790m0() {
        return null;
    }

    /* renamed from: n */
    public String m172167n() {
        String strM3919y;
        AbstractC34821j abstractC34821jMo138791n0 = mo138791n0();
        boolean z14 = true;
        if (abstractC34821jMo138791n0 == null || abstractC34821jMo138791n0.m104029L()) {
            Class<?> clsHandledType = handledType();
            if (!clsHandledType.isArray() && !Collection.class.isAssignableFrom(clsHandledType) && !Map.class.isAssignableFrom(clsHandledType)) {
                z14 = false;
            }
            strM3919y = C1263h.m3919y(clsHandledType);
        } else {
            if (!abstractC34821jMo138791n0.mo104022E() && !abstractC34821jMo138791n0.mo49469b()) {
                z14 = false;
            }
            strM3919y = C1263h.m3860G(abstractC34821jMo138791n0);
        }
        if (z14) {
            return "element of " + strM3919y;
        }
        return strM3919y + " value";
    }

    /* renamed from: n0 */
    public AbstractC34821j mo138791n0() {
        return this.f219016e;
    }

    /* renamed from: o */
    public T mo138753o(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        EnumC40596b enumC40596bM172176t = m172176t(abstractC34818g);
        boolean zM104002t0 = abstractC34818g.m104002t0(EnumC34819h.UNWRAP_SINGLE_VALUE_ARRAYS);
        if (zM104002t0 || enumC40596bM172176t != EnumC40596b.Fail) {
            EnumC6659j enumC6659jMo4128l1 = abstractC6657h.mo4128l1();
            EnumC6659j enumC6659j = EnumC6659j.END_ARRAY;
            if (enumC6659jMo4128l1 == enumC6659j) {
                int i14 = a.f219017a[enumC40596bM172176t.ordinal()];
                if (i14 == 1) {
                    return (T) getEmptyValue(abstractC34818g);
                }
                if (i14 == 2 || i14 == 3) {
                    return getNullValue(abstractC34818g);
                }
            } else if (zM104002t0) {
                T tM172172r = m172172r(abstractC6657h, abstractC34818g);
                if (abstractC6657h.mo4128l1() != enumC6659j) {
                    m172170p0(abstractC6657h, abstractC34818g);
                }
                return tM172172r;
            }
        }
        return (T) abstractC34818g.m103989h0(m172168o0(abstractC34818g), EnumC6659j.START_ARRAY, abstractC6657h, null, new Object[0]);
    }

    /* renamed from: o0 */
    public AbstractC34821j m172168o0(AbstractC34818g abstractC34818g) {
        AbstractC34821j abstractC34821j = this.f219016e;
        return abstractC34821j != null ? abstractC34821j : abstractC34818g.m103938C(this.f219015d);
    }

    /* renamed from: p */
    public Object m172169p(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, EnumC40596b enumC40596b, Class<?> cls, String str) throws IOException {
        int i14 = a.f219017a[enumC40596b.ordinal()];
        if (i14 == 1) {
            return getEmptyValue(abstractC34818g);
        }
        if (i14 != 4) {
            return null;
        }
        m172149d(abstractC34818g, enumC40596b, cls, "", "empty String (\"\")");
        return null;
    }

    /* renamed from: p0 */
    public void m172170p0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        abstractC34818g.m103961N0(this, EnumC6659j.END_ARRAY, "Attempted to unwrap '%s' value from an array (with `DeserializationFeature.UNWRAP_SINGLE_VALUE_ARRAYS`) but it contains more than one value", handledType().getName());
    }

    /* renamed from: q */
    public T m172171q(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        AbstractC44150w abstractC44150wMo138790m0 = mo138790m0();
        Class<?> clsHandledType = handledType();
        String strMo28918N0 = abstractC6657h.mo28918N0();
        if (abstractC44150wMo138790m0 != null && abstractC44150wMo138790m0.mo138966h()) {
            return (T) abstractC44150wMo138790m0.mo138980w(abstractC34818g, strMo28918N0);
        }
        if (strMo28918N0.isEmpty()) {
            return (T) m172169p(abstractC6657h, abstractC34818g, abstractC34818g.m103946G(logicalType(), clsHandledType, EnumC40599e.EmptyString), clsHandledType, "empty String (\"\")");
        }
        if (m172120y(strMo28918N0)) {
            return (T) m172169p(abstractC6657h, abstractC34818g, abstractC34818g.m103948H(logicalType(), clsHandledType, EnumC40596b.Fail), clsHandledType, "blank String (all whitespace)");
        }
        if (abstractC44150wMo138790m0 != null) {
            strMo28918N0 = strMo28918N0.trim();
            if (abstractC44150wMo138790m0.mo138963e() && abstractC34818g.m103946G(EnumC87919f.Integer, Integer.class, EnumC40599e.String) == EnumC40596b.TryConvert) {
                return (T) abstractC44150wMo138790m0.mo138976s(abstractC34818g, m172138T(abstractC34818g, strMo28918N0));
            }
            if (abstractC44150wMo138790m0.mo138964f() && abstractC34818g.m103946G(EnumC87919f.Integer, Long.class, EnumC40599e.String) == EnumC40596b.TryConvert) {
                return (T) abstractC44150wMo138790m0.mo138977t(abstractC34818g, m172142X(abstractC34818g, strMo28918N0));
            }
            if (abstractC44150wMo138790m0.mo138961c() && abstractC34818g.m103946G(EnumC87919f.Boolean, Boolean.class, EnumC40599e.String) == EnumC40596b.TryConvert) {
                String strTrim = strMo28918N0.trim();
                if (InterfaceC20301b.a.f69438p.equals(strTrim)) {
                    return (T) abstractC44150wMo138790m0.mo138974q(abstractC34818g, true);
                }
                if ("false".equals(strTrim)) {
                    return (T) abstractC44150wMo138790m0.mo138974q(abstractC34818g, false);
                }
            }
        }
        return (T) abstractC34818g.m103984c0(clsHandledType, abstractC44150wMo138790m0, abstractC34818g.m103980Y(), "no String-argument constructor/factory method to deserialize from String value ('%s')", strMo28918N0);
    }

    /* renamed from: q0 */
    public void mo138792q0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Object obj, String str) throws IOException {
        if (obj == null) {
            obj = handledType();
        }
        if (abstractC34818g.m103992k0(abstractC6657h, this, obj, str)) {
            return;
        }
        abstractC6657h.mo28945u1();
    }

    /* renamed from: r */
    public T m172172r(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        EnumC6659j enumC6659j = EnumC6659j.START_ARRAY;
        if (!abstractC6657h.mo28923b1(enumC6659j)) {
            return deserialize(abstractC6657h, abstractC34818g);
        }
        return (T) abstractC34818g.m103989h0(m172168o0(abstractC34818g), abstractC6657h.mo28929g(), abstractC6657h, String.format("Cannot deserialize instance of %s out of %s token: nested Arrays not allowed with %s", C1263h.m3877X(this.f219015d), enumC6659j, "DeserializationFeature.UNWRAP_SINGLE_VALUE_ARRAYS"), new Object[0]);
    }

    /* renamed from: r0 */
    public boolean m172173r0(AbstractC34822k<?> abstractC34822k) {
        return C1263h.m3868O(abstractC34822k);
    }

    /* renamed from: s */
    public EnumC40596b m172174s(AbstractC34818g abstractC34818g) {
        return abstractC34818g.m103948H(logicalType(), handledType(), EnumC40596b.Fail);
    }

    /* renamed from: s0 */
    public boolean m172175s0(AbstractC34826o abstractC34826o) {
        return C1263h.m3868O(abstractC34826o);
    }

    /* renamed from: t */
    public EnumC40596b m172176t(AbstractC34818g abstractC34818g) {
        return abstractC34818g.m103946G(logicalType(), handledType(), EnumC40599e.EmptyArray);
    }

    /* renamed from: u */
    public EnumC40596b m172177u(AbstractC34818g abstractC34818g) {
        return abstractC34818g.m103946G(logicalType(), handledType(), EnumC40599e.EmptyString);
    }

    /* renamed from: v */
    public final InterfaceC44145r m172178v(AbstractC34818g abstractC34818g, InterfaceC34815d interfaceC34815d, EnumC1145j0 enumC1145j0, AbstractC34822k<?> abstractC34822k) throws JsonMappingException {
        if (enumC1145j0 == EnumC1145j0.FAIL) {
            if (interfaceC34815d == null) {
                return C52366r.m164709c(abstractC34818g.m103938C(abstractC34822k == null ? Object.class : abstractC34822k.handledType()));
            }
            return C52366r.m164707a(interfaceC34815d);
        }
        if (enumC1145j0 != EnumC1145j0.AS_EMPTY) {
            if (enumC1145j0 == EnumC1145j0.SKIP) {
                return C52365q.m164706d();
            }
            return null;
        }
        if (abstractC34822k == null) {
            return null;
        }
        if (abstractC34822k instanceof AbstractC44131d) {
            AbstractC44131d abstractC44131d = (AbstractC44131d) abstractC34822k;
            if (!abstractC44131d.mo138790m0().mo138968j()) {
                AbstractC34821j abstractC34821jMo138791n0 = interfaceC34815d == null ? abstractC44131d.mo138791n0() : interfaceC34815d.getType();
                return (InterfaceC44145r) abstractC34818g.mo103769q(abstractC34821jMo138791n0, String.format("Cannot create empty instance of %s, no default Creator", abstractC34821jMo138791n0));
            }
        }
        EnumC1254a emptyAccessPattern = abstractC34822k.getEmptyAccessPattern();
        return emptyAccessPattern == EnumC1254a.ALWAYS_NULL ? C52365q.m164705c() : emptyAccessPattern == EnumC1254a.CONSTANT ? C52365q.m164703a(abstractC34822k.getEmptyValue(abstractC34818g)) : new C52364p(abstractC34822k);
    }

    /* renamed from: w */
    public boolean m172179w(String str) {
        return "null".equals(str);
    }

    /* renamed from: x */
    public final boolean m172180x(long j14) {
        return j14 < -2147483648L || j14 > 2147483647L;
    }

    /* renamed from: z */
    public boolean m172181z(String str) {
        char cCharAt = str.charAt(0);
        if (cCharAt == 'f') {
            return "false".equals(str);
        }
        if (cCharAt == 'F') {
            return "FALSE".equals(str) || "False".equals(str);
        }
        return false;
    }

    public AbstractC55315b0(AbstractC34821j abstractC34821j) {
        this.f219015d = abstractC34821j == null ? Object.class : abstractC34821j.m104054r();
        this.f219016e = abstractC34821j;
    }

    public AbstractC55315b0(AbstractC55315b0<?> abstractC55315b0) {
        this.f219015d = abstractC55315b0.f219015d;
        this.f219016e = abstractC55315b0.f219016e;
    }
}
