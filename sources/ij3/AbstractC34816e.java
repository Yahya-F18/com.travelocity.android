package ij3;

import aj3.AbstractC1147k0;
import aj3.InterfaceC1155o0;
import ak3.C1263h;
import ak3.InterfaceC1265j;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import com.fasterxml.jackson.databind.JsonMappingException;
import java.lang.reflect.Type;
import kj3.AbstractC40607m;
import pj3.AbstractC60335b;
import pj3.C60338c0;
import sj3.AbstractC68907c;
import zj3.C87928o;

/* compiled from: DatabindContext.java */
/* renamed from: ij3.e */
/* loaded from: classes10.dex */
public abstract class AbstractC34816e {
    /* renamed from: a */
    public String m103898a(String str, String str2) {
        if (str2 == null) {
            return str;
        }
        return str + ": " + str2;
    }

    /* renamed from: b */
    public final String m103899b(String str, Object... objArr) {
        return objArr.length > 0 ? String.format(str, objArr) : str;
    }

    /* renamed from: c */
    public String m103900c(String str) {
        return str == null ? "[N/A]" : String.format("\"%s\"", m103905h(str));
    }

    /* renamed from: d */
    public final AbstractC34821j m103901d(AbstractC34821j abstractC34821j, String str, AbstractC68907c abstractC68907c, int i14) throws JsonMappingException, IllegalArgumentException {
        AbstractC40607m<?> abstractC40607mMo103761l = mo103761l();
        AbstractC68907c.b bVarMo215278b = abstractC68907c.mo215278b(abstractC40607mMo103761l, abstractC34821j, str.substring(0, i14));
        if (bVarMo215278b == AbstractC68907c.b.DENIED) {
            return (AbstractC34821j) m103904g(abstractC34821j, str, abstractC68907c);
        }
        AbstractC34821j abstractC34821jM276585B = mo103763m().m276585B(str);
        if (!abstractC34821jM276585B.m104032O(abstractC34821j.m104054r())) {
            return (AbstractC34821j) m103902e(abstractC34821j, str);
        }
        AbstractC68907c.b bVar = AbstractC68907c.b.ALLOWED;
        return (bVarMo215278b == bVar || abstractC68907c.mo215279c(abstractC40607mMo103761l, abstractC34821j, abstractC34821jM276585B) == bVar) ? abstractC34821jM276585B : (AbstractC34821j) m103903f(abstractC34821j, str, abstractC68907c);
    }

    /* renamed from: e */
    public <T> T m103902e(AbstractC34821j abstractC34821j, String str) throws JsonMappingException {
        throw mo103765n(abstractC34821j, str, "Not a subtype");
    }

    /* renamed from: f */
    public <T> T m103903f(AbstractC34821j abstractC34821j, String str, AbstractC68907c abstractC68907c) throws JsonMappingException {
        throw mo103765n(abstractC34821j, str, "Configured `PolymorphicTypeValidator` (of type " + C1263h.m3894h(abstractC68907c) + ") denied resolution");
    }

    /* renamed from: g */
    public <T> T m103904g(AbstractC34821j abstractC34821j, String str, AbstractC68907c abstractC68907c) throws JsonMappingException {
        throw mo103765n(abstractC34821j, str, "Configured `PolymorphicTypeValidator` (of type " + C1263h.m3894h(abstractC68907c) + ") denied resolution");
    }

    /* renamed from: h */
    public final String m103905h(String str) {
        if (str == null) {
            return "";
        }
        if (str.length() <= 500) {
            return str;
        }
        return str.substring(0, TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY) + "]...[" + str.substring(str.length() - TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY);
    }

    /* renamed from: i */
    public AbstractC34821j m103906i(Type type) {
        if (type == null) {
            return null;
        }
        return mo103763m().m276593J(type);
    }

    /* renamed from: j */
    public InterfaceC1265j<Object, Object> m103907j(AbstractC60335b abstractC60335b, Object obj) throws JsonMappingException {
        if (obj == null) {
            return null;
        }
        if (obj instanceof InterfaceC1265j) {
            return (InterfaceC1265j) obj;
        }
        if (!(obj instanceof Class)) {
            throw new IllegalStateException("AnnotationIntrospector returned Converter definition of type " + obj.getClass().getName() + "; expected type Converter or Class<Converter> instead");
        }
        Class cls = (Class) obj;
        if (cls == InterfaceC1265j.a.class || C1263h.m3863J(cls)) {
            return null;
        }
        if (InterfaceC1265j.class.isAssignableFrom(cls)) {
            AbstractC40607m<?> abstractC40607mMo103761l = mo103761l();
            abstractC40607mMo103761l.m122011v();
            return (InterfaceC1265j) C1263h.m3902l(cls, abstractC40607mMo103761l.m121993b());
        }
        throw new IllegalStateException("AnnotationIntrospector returned Class " + cls.getName() + "; expected Class<Converter>");
    }

    /* renamed from: l */
    public abstract AbstractC40607m<?> mo103761l();

    /* renamed from: m */
    public abstract C87928o mo103763m();

    /* renamed from: n */
    public abstract JsonMappingException mo103765n(AbstractC34821j abstractC34821j, String str, String str2);

    /* renamed from: o */
    public AbstractC1147k0<?> m103908o(AbstractC60335b abstractC60335b, C60338c0 c60338c0) throws JsonMappingException {
        Class<? extends AbstractC1147k0<?>> clsM188303c = c60338c0.m188303c();
        AbstractC40607m<?> abstractC40607mMo103761l = mo103761l();
        abstractC40607mMo103761l.m122011v();
        return ((AbstractC1147k0) C1263h.m3902l(clsM188303c, abstractC40607mMo103761l.m121993b())).mo3671b(c60338c0.m188306f());
    }

    /* renamed from: p */
    public InterfaceC1155o0 m103909p(AbstractC60335b abstractC60335b, C60338c0 c60338c0) {
        Class<? extends InterfaceC1155o0> clsM188305e = c60338c0.m188305e();
        AbstractC40607m<?> abstractC40607mMo103761l = mo103761l();
        abstractC40607mMo103761l.m122011v();
        return (InterfaceC1155o0) C1263h.m3902l(clsM188305e, abstractC40607mMo103761l.m121993b());
    }

    /* renamed from: q */
    public abstract <T> T mo103769q(AbstractC34821j abstractC34821j, String str) throws JsonMappingException;

    /* renamed from: r */
    public <T> T m103910r(Class<?> cls, String str) throws JsonMappingException {
        return (T) mo103769q(m103906i(cls), str);
    }

    /* renamed from: s */
    public AbstractC34821j m103911s(AbstractC34821j abstractC34821j, String str, AbstractC68907c abstractC68907c) throws JsonMappingException, IllegalArgumentException {
        int iIndexOf = str.indexOf(60);
        if (iIndexOf > 0) {
            return m103901d(abstractC34821j, str, abstractC68907c, iIndexOf);
        }
        AbstractC40607m<?> abstractC40607mMo103761l = mo103761l();
        AbstractC68907c.b bVarMo215278b = abstractC68907c.mo215278b(abstractC40607mMo103761l, abstractC34821j, str);
        if (bVarMo215278b == AbstractC68907c.b.DENIED) {
            return (AbstractC34821j) m103904g(abstractC34821j, str, abstractC68907c);
        }
        try {
            Class<?> clsM276594L = mo103763m().m276594L(str);
            if (!abstractC34821j.m104033P(clsM276594L)) {
                return (AbstractC34821j) m103902e(abstractC34821j, str);
            }
            AbstractC34821j abstractC34821jM276590G = abstractC40607mMo103761l.m121984A().m276590G(abstractC34821j, clsM276594L);
            return (bVarMo215278b != AbstractC68907c.b.INDETERMINATE || abstractC68907c.mo215279c(abstractC40607mMo103761l, abstractC34821j, abstractC34821jM276590G) == AbstractC68907c.b.ALLOWED) ? abstractC34821jM276590G : (AbstractC34821j) m103903f(abstractC34821j, str, abstractC68907c);
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (Exception e14) {
            throw mo103765n(abstractC34821j, str, String.format("problem: (%s) %s", e14.getClass().getName(), C1263h.m3908o(e14)));
        }
    }
}
