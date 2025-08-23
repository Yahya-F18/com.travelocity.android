package ij3;

import aj3.AbstractC1147k0;
import aj3.InterfaceC1146k;
import aj3.InterfaceC1155o0;
import ak3.C1258c;
import ak3.C1263h;
import ak3.C1270o;
import ak3.C1274s;
import ak3.C1280y;
import bj3.AbstractC6657h;
import bj3.C6650a;
import bj3.EnumC6659j;
import bj3.EnumC6663n;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.exc.InvalidDefinitionException;
import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import com.fasterxml.jackson.databind.exc.InvalidTypeIdException;
import com.fasterxml.jackson.databind.exc.MismatchedInputException;
import com.fasterxml.jackson.databind.exc.UnrecognizedPropertyException;
import com.fasterxml.jackson.databind.exc.ValueInstantiationException;
import hj3.C32265i;
import java.io.IOException;
import java.io.Serializable;
import java.text.DateFormat;
import java.text.ParseException;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kj3.AbstractC40604j;
import kj3.EnumC40596b;
import kj3.EnumC40599e;
import lj3.AbstractC44140m;
import lj3.AbstractC44142o;
import lj3.AbstractC44150w;
import lj3.C44141n;
import lj3.InterfaceC44136i;
import lj3.InterfaceC44137j;
import mj3.C52347b0;
import mj3.C52367s;
import mj3.C52374z;
import pj3.AbstractC60335b;
import pj3.AbstractC60351j;
import pj3.AbstractC60362t;
import sj3.AbstractC68909e;
import sj3.InterfaceC68910f;
import vj3.C77874l;
import zj3.C87928o;
import zj3.EnumC87919f;

/* compiled from: DeserializationContext.java */
/* renamed from: ij3.g */
/* loaded from: classes10.dex */
public abstract class AbstractC34818g extends AbstractC34816e implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: d */
    public final C44141n f132371d;

    /* renamed from: e */
    public final AbstractC44142o f132372e;

    /* renamed from: f */
    public final C34817f f132373f;

    /* renamed from: g */
    public final int f132374g;

    /* renamed from: h */
    public final C32265i<EnumC6663n> f132375h;

    /* renamed from: i */
    public final Class<?> f132376i;

    /* renamed from: j */
    public transient AbstractC6657h f132377j;

    /* renamed from: k */
    public transient C1258c f132378k;

    /* renamed from: l */
    public transient C1274s f132379l;

    /* renamed from: m */
    public transient DateFormat f132380m;

    /* renamed from: n */
    public transient AbstractC40604j f132381n;

    /* renamed from: o */
    public C1270o<AbstractC34821j> f132382o;

    /* compiled from: DeserializationContext.java */
    /* renamed from: ij3.g$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f132383a;

        static {
            int[] iArr = new int[EnumC6659j.values().length];
            f132383a = iArr;
            try {
                iArr[EnumC6659j.START_OBJECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f132383a[EnumC6659j.END_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f132383a[EnumC6659j.FIELD_NAME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f132383a[EnumC6659j.START_ARRAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f132383a[EnumC6659j.END_ARRAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f132383a[EnumC6659j.VALUE_FALSE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f132383a[EnumC6659j.VALUE_TRUE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f132383a[EnumC6659j.VALUE_EMBEDDED_OBJECT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f132383a[EnumC6659j.VALUE_NUMBER_FLOAT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f132383a[EnumC6659j.VALUE_NUMBER_INT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f132383a[EnumC6659j.VALUE_STRING.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f132383a[EnumC6659j.VALUE_NULL.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f132383a[EnumC6659j.NOT_AVAILABLE.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    public AbstractC34818g(AbstractC44142o abstractC44142o, C44141n c44141n) {
        if (abstractC44142o == null) {
            throw new NullPointerException("Cannot pass null DeserializerFactory");
        }
        this.f132372e = abstractC44142o;
        this.f132371d = c44141n == null ? new C44141n() : c44141n;
        this.f132374g = 0;
        this.f132375h = null;
        this.f132373f = null;
        this.f132376i = null;
        this.f132381n = null;
    }

    /* renamed from: A */
    public Calendar m103934A(Date date) {
        Calendar calendar = Calendar.getInstance(m103981Z());
        calendar.setTime(date);
        return calendar;
    }

    /* renamed from: A0 */
    public <T> T m103935A0(AbstractC6657h abstractC6657h, Class<T> cls) throws IOException {
        return (T) m104014z0(abstractC6657h, mo103763m().m276593J(cls));
    }

    /* renamed from: B */
    public AbstractC34821j m103936B(AbstractC34821j abstractC34821j, Class<?> cls) throws IllegalArgumentException {
        return abstractC34821j.m104062z(cls) ? abstractC34821j : mo103761l().m121984A().m276591H(abstractC34821j, cls, false);
    }

    /* renamed from: B0 */
    public <T> T m103937B0(AbstractC34822k<?> abstractC34822k, Class<?> cls, Object obj, String str, Object... objArr) throws JsonMappingException {
        throw InvalidFormatException.m49496x(m103980Y(), m103899b(str, objArr), obj, cls);
    }

    /* renamed from: C */
    public final AbstractC34821j m103938C(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        return this.f132373f.m121995e(cls);
    }

    /* renamed from: C0 */
    public <T> T m103939C0(AbstractC34814c abstractC34814c, AbstractC60362t abstractC60362t, String str, Object... objArr) throws JsonMappingException {
        throw InvalidDefinitionException.m49494w(this.f132377j, String.format("Invalid definition for property %s (of type %s): %s", C1263h.m3876W(abstractC60362t), C1263h.m3877X(abstractC34814c.m103883q()), m103899b(str, objArr)), abstractC34814c, abstractC60362t);
    }

    /* renamed from: D */
    public abstract AbstractC34822k<Object> mo103940D(AbstractC60335b abstractC60335b, Object obj) throws JsonMappingException;

    /* renamed from: D0 */
    public <T> T m103941D0(AbstractC34814c abstractC34814c, String str, Object... objArr) throws JsonMappingException {
        throw InvalidDefinitionException.m49494w(this.f132377j, String.format("Invalid type definition for type %s: %s", C1263h.m3877X(abstractC34814c.m103883q()), m103899b(str, objArr)), abstractC34814c, null);
    }

    /* renamed from: E */
    public String m103942E(AbstractC6657h abstractC6657h, AbstractC34822k<?> abstractC34822k, Class<?> cls) throws IOException {
        return (String) m103990i0(cls, abstractC6657h);
    }

    /* renamed from: E0 */
    public <T> T m103943E0(InterfaceC34815d interfaceC34815d, String str, Object... objArr) throws JsonMappingException {
        AbstractC60351j abstractC60351jMo103893a;
        MismatchedInputException mismatchedInputExceptionM49499u = MismatchedInputException.m49499u(m103980Y(), interfaceC34815d == null ? null : interfaceC34815d.getType(), m103899b(str, objArr));
        if (interfaceC34815d == null || (abstractC60351jMo103893a = interfaceC34815d.mo103893a()) == null) {
            throw mismatchedInputExceptionM49499u;
        }
        mismatchedInputExceptionM49499u.mo49472e(abstractC60351jMo103893a.mo188377l(), interfaceC34815d.getName());
        throw mismatchedInputExceptionM49499u;
    }

    /* renamed from: F */
    public Class<?> m103944F(String str) throws ClassNotFoundException {
        return mo103763m().m276594L(str);
    }

    /* renamed from: F0 */
    public <T> T m103945F0(AbstractC34821j abstractC34821j, String str, Object... objArr) throws JsonMappingException {
        throw MismatchedInputException.m49499u(m103980Y(), abstractC34821j, m103899b(str, objArr));
    }

    /* renamed from: G */
    public EnumC40596b m103946G(EnumC87919f enumC87919f, Class<?> cls, EnumC40599e enumC40599e) {
        return this.f132373f.m103917f0(enumC87919f, cls, enumC40599e);
    }

    /* renamed from: G0 */
    public <T> T m103947G0(AbstractC34822k<?> abstractC34822k, String str, Object... objArr) throws JsonMappingException {
        throw MismatchedInputException.m49500v(m103980Y(), abstractC34822k.handledType(), m103899b(str, objArr));
    }

    /* renamed from: H */
    public EnumC40596b m103948H(EnumC87919f enumC87919f, Class<?> cls, EnumC40596b enumC40596b) {
        return this.f132373f.m103918g0(enumC87919f, cls, enumC40596b);
    }

    /* renamed from: H0 */
    public <T> T m103949H0(Class<?> cls, String str, Object... objArr) throws JsonMappingException {
        throw MismatchedInputException.m49500v(m103980Y(), cls, m103899b(str, objArr));
    }

    /* renamed from: I */
    public final AbstractC34822k<Object> m103950I(AbstractC34821j abstractC34821j, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        AbstractC34822k<Object> abstractC34822kM138908o = this.f132371d.m138908o(this, this.f132372e, abstractC34821j);
        return abstractC34822kM138908o != null ? m103987f0(abstractC34822kM138908o, interfaceC34815d, abstractC34821j) : abstractC34822kM138908o;
    }

    /* renamed from: I0 */
    public <T> T m103951I0(AbstractC34821j abstractC34821j, String str, String str2, Object... objArr) throws JsonMappingException {
        return (T) m103953J0(abstractC34821j.m104054r(), str, str2, objArr);
    }

    /* renamed from: J */
    public final Object m103952J(Object obj, InterfaceC34815d interfaceC34815d, Object obj2) throws JsonMappingException {
        return m103910r(C1263h.m3896i(obj), String.format("No 'injectableValues' configured, cannot inject value with id [%s]", obj));
    }

    /* renamed from: J0 */
    public <T> T m103953J0(Class<?> cls, String str, String str2, Object... objArr) throws JsonMappingException {
        MismatchedInputException mismatchedInputExceptionM49500v = MismatchedInputException.m49500v(m103980Y(), cls, m103899b(str2, objArr));
        if (str == null) {
            throw mismatchedInputExceptionM49500v;
        }
        mismatchedInputExceptionM49500v.mo49472e(cls, str);
        throw mismatchedInputExceptionM49500v;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: K */
    public final AbstractC34826o m103954K(AbstractC34821j abstractC34821j, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        AbstractC34826o abstractC34826oM138907n;
        try {
            abstractC34826oM138907n = this.f132371d.m138907n(this, this.f132372e, abstractC34821j);
        } catch (IllegalArgumentException e14) {
            mo103769q(abstractC34821j, C1263h.m3908o(e14));
            abstractC34826oM138907n = 0;
        }
        return abstractC34826oM138907n instanceof InterfaceC44137j ? ((InterfaceC44137j) abstractC34826oM138907n).m138857a(this, interfaceC34815d) : abstractC34826oM138907n;
    }

    /* renamed from: K0 */
    public <T> T m103955K0(Class<?> cls, AbstractC6657h abstractC6657h, EnumC6659j enumC6659j) throws JsonMappingException {
        throw MismatchedInputException.m49500v(abstractC6657h, cls, String.format("Trailing token (of type %s) found after value (bound as %s): not allowed as per `DeserializationFeature.FAIL_ON_TRAILING_TOKENS`", enumC6659j, C1263h.m3877X(cls)));
    }

    /* renamed from: L */
    public final AbstractC34822k<Object> m103956L(AbstractC34821j abstractC34821j) throws JsonMappingException {
        return this.f132371d.m138908o(this, this.f132372e, abstractC34821j);
    }

    /* renamed from: L0 */
    public <T> T m103957L0(C52367s c52367s, Object obj) throws JsonMappingException {
        return (T) m103943E0(c52367s.f209719i, String.format("No Object Id found for an instance of %s, to assign to property '%s'", C1263h.m3894h(obj), c52367s.f209715e), new Object[0]);
    }

    /* renamed from: M */
    public abstract C52374z mo103958M(Object obj, AbstractC1147k0<?> abstractC1147k0, InterfaceC1155o0 interfaceC1155o0);

    /* renamed from: M0 */
    public void m103959M0(AbstractC34821j abstractC34821j, EnumC6659j enumC6659j, String str, Object... objArr) throws JsonMappingException {
        throw m103975U0(m103980Y(), abstractC34821j, enumC6659j, m103899b(str, objArr));
    }

    /* renamed from: N */
    public final AbstractC34822k<Object> m103960N(AbstractC34821j abstractC34821j) throws JsonMappingException {
        AbstractC34822k<Object> abstractC34822kM138908o = this.f132371d.m138908o(this, this.f132372e, abstractC34821j);
        if (abstractC34822kM138908o == null) {
            return null;
        }
        AbstractC34822k<?> abstractC34822kM103987f0 = m103987f0(abstractC34822kM138908o, null, abstractC34821j);
        AbstractC68909e abstractC68909eMo138711m = this.f132372e.mo138711m(this.f132373f, abstractC34821j);
        return abstractC68909eMo138711m != null ? new C52347b0(abstractC68909eMo138711m.mo215298g(null), abstractC34822kM103987f0) : abstractC34822kM103987f0;
    }

    /* renamed from: N0 */
    public void m103961N0(AbstractC34822k<?> abstractC34822k, EnumC6659j enumC6659j, String str, Object... objArr) throws JsonMappingException {
        throw m103977V0(m103980Y(), abstractC34822k.handledType(), enumC6659j, m103899b(str, objArr));
    }

    /* renamed from: O */
    public final Class<?> m103962O() {
        return this.f132376i;
    }

    /* renamed from: O0 */
    public void m103963O0(Class<?> cls, EnumC6659j enumC6659j, String str, Object... objArr) throws JsonMappingException {
        throw m103977V0(m103980Y(), cls, enumC6659j, m103899b(str, objArr));
    }

    /* renamed from: P */
    public final AbstractC34813b m103964P() {
        return this.f132373f.m121997g();
    }

    /* renamed from: P0 */
    public final void m103965P0(C1274s c1274s) {
        if (this.f132379l == null || c1274s.m3980h() >= this.f132379l.m3980h()) {
            this.f132379l = c1274s;
        }
    }

    /* renamed from: Q */
    public final C1258c m103966Q() {
        if (this.f132378k == null) {
            this.f132378k = new C1258c();
        }
        return this.f132378k;
    }

    /* renamed from: Q0 */
    public JsonMappingException m103967Q0(Class<?> cls, String str, String str2) {
        return InvalidFormatException.m49496x(this.f132377j, String.format("Cannot deserialize Map key of type %s from String %s: %s", C1263h.m3877X(cls), m103900c(str), str2), str, cls);
    }

    /* renamed from: R */
    public Object m103968R(Object obj) {
        return this.f132381n.mo121964a(obj);
    }

    /* renamed from: R0 */
    public JsonMappingException m103969R0(Object obj, Class<?> cls) {
        return InvalidFormatException.m49496x(this.f132377j, String.format("Cannot deserialize value of type %s from native value (`JsonToken.VALUE_EMBEDDED_OBJECT`) of type %s: incompatible types", C1263h.m3877X(cls), C1263h.m3894h(obj)), obj, cls);
    }

    /* renamed from: S */
    public final C6650a m103970S() {
        return this.f132373f.m121998h();
    }

    /* renamed from: S0 */
    public JsonMappingException m103971S0(Number number, Class<?> cls, String str) {
        return InvalidFormatException.m49496x(this.f132377j, String.format("Cannot deserialize value of type %s from number %s: %s", C1263h.m3877X(cls), String.valueOf(number), str), number, cls);
    }

    @Override // ij3.AbstractC34816e
    /* renamed from: T, reason: merged with bridge method [inline-methods] */
    public C34817f mo103761l() {
        return this.f132373f;
    }

    /* renamed from: T0 */
    public JsonMappingException m103973T0(String str, Class<?> cls, String str2) {
        return InvalidFormatException.m49496x(this.f132377j, String.format("Cannot deserialize value of type %s from String %s: %s", C1263h.m3877X(cls), m103900c(str), str2), str, cls);
    }

    /* renamed from: U */
    public final InterfaceC1146k.d m103974U(Class<?> cls) {
        return this.f132373f.mo122005p(cls);
    }

    /* renamed from: U0 */
    public JsonMappingException m103975U0(AbstractC6657h abstractC6657h, AbstractC34821j abstractC34821j, EnumC6659j enumC6659j, String str) {
        return MismatchedInputException.m49499u(abstractC6657h, abstractC34821j, m103898a(String.format("Unexpected token (%s), expected %s", abstractC6657h.mo28929g(), enumC6659j), str));
    }

    /* renamed from: V */
    public final int m103976V() {
        return this.f132374g;
    }

    /* renamed from: V0 */
    public JsonMappingException m103977V0(AbstractC6657h abstractC6657h, Class<?> cls, EnumC6659j enumC6659j, String str) {
        return MismatchedInputException.m49500v(abstractC6657h, cls, m103898a(String.format("Unexpected token (%s), expected %s", abstractC6657h.mo28929g(), enumC6659j), str));
    }

    /* renamed from: W */
    public Locale m103978W() {
        return this.f132373f.m122012w();
    }

    /* renamed from: X */
    public final C77874l m103979X() {
        return this.f132373f.m103922k0();
    }

    /* renamed from: Y */
    public final AbstractC6657h m103980Y() {
        return this.f132377j;
    }

    /* renamed from: Z */
    public TimeZone m103981Z() {
        return this.f132373f.m122015z();
    }

    /* renamed from: a0 */
    public void m103982a0(AbstractC34822k<?> abstractC34822k) throws JsonMappingException {
        if (m104004u0(EnumC34827p.IGNORE_MERGE_FOR_UNMERGEABLE)) {
            return;
        }
        AbstractC34821j abstractC34821jM103938C = m103938C(abstractC34822k.handledType());
        throw InvalidDefinitionException.m49495x(m103980Y(), String.format("Invalid configuration: values of type %s cannot be merged", C1263h.m3860G(abstractC34821jM103938C)), abstractC34821jM103938C);
    }

    /* renamed from: b0 */
    public Object m103983b0(Class<?> cls, Object obj, Throwable th4) throws IOException {
        for (C1270o<AbstractC44140m> c1270oM103923l0 = this.f132373f.m103923l0(); c1270oM103923l0 != null; c1270oM103923l0 = c1270oM103923l0.m3968b()) {
            Object objM138883a = c1270oM103923l0.m3969c().m138883a(this, cls, obj, th4);
            if (objM138883a != AbstractC44140m.f177005a) {
                if (m104003u(cls, objM138883a)) {
                    return objM138883a;
                }
                mo103769q(m103938C(cls), String.format("DeserializationProblemHandler.handleInstantiationProblem() for type %s returned value of type %s", C1263h.m3919y(cls), C1263h.m3894h(objM138883a)));
            }
        }
        C1263h.m3897i0(th4);
        if (!m104002t0(EnumC34819h.WRAP_EXCEPTIONS)) {
            C1263h.m3899j0(th4);
        }
        throw m103999r0(cls, th4);
    }

    /* renamed from: c0 */
    public Object m103984c0(Class<?> cls, AbstractC44150w abstractC44150w, AbstractC6657h abstractC6657h, String str, Object... objArr) throws IOException {
        if (abstractC6657h == null) {
            abstractC6657h = m103980Y();
        }
        AbstractC6657h abstractC6657h2 = abstractC6657h;
        String strM103899b = m103899b(str, objArr);
        C1270o<AbstractC44140m> c1270oM103923l0 = this.f132373f.m103923l0();
        while (c1270oM103923l0 != null) {
            AbstractC34818g abstractC34818g = this;
            Class<?> cls2 = cls;
            AbstractC44150w abstractC44150w2 = abstractC44150w;
            Object objM138885c = c1270oM103923l0.m3969c().m138885c(abstractC34818g, cls2, abstractC44150w2, abstractC6657h2, strM103899b);
            if (objM138885c != AbstractC44140m.f177005a) {
                if (abstractC34818g.m104003u(cls2, objM138885c)) {
                    return objM138885c;
                }
                abstractC34818g.mo103769q(abstractC34818g.m103938C(cls2), String.format("DeserializationProblemHandler.handleMissingInstantiator() for type %s returned value of type %s", C1263h.m3919y(cls2), C1263h.m3919y(objM138885c)));
            }
            c1270oM103923l0 = c1270oM103923l0.m3968b();
            this = abstractC34818g;
            cls = cls2;
            abstractC44150w = abstractC44150w2;
        }
        AbstractC34818g abstractC34818g2 = this;
        Class<?> cls3 = cls;
        AbstractC44150w abstractC44150w3 = abstractC44150w;
        return abstractC44150w3 == null ? abstractC34818g2.m103910r(cls3, String.format("Cannot construct instance of %s: %s", C1263h.m3877X(cls3), strM103899b)) : !abstractC44150w3.mo138970m() ? abstractC34818g2.m103910r(cls3, String.format("Cannot construct instance of %s (no Creators, like default constructor, exist): %s", C1263h.m3877X(cls3), strM103899b)) : abstractC34818g2.m103949H0(cls3, String.format("Cannot construct instance of %s (although at least one Creator exists): %s", C1263h.m3877X(cls3), strM103899b), new Object[0]);
    }

    /* renamed from: d0 */
    public AbstractC34821j m103985d0(AbstractC34821j abstractC34821j, InterfaceC68910f interfaceC68910f, String str) throws IOException {
        for (C1270o<AbstractC44140m> c1270oM103923l0 = this.f132373f.m103923l0(); c1270oM103923l0 != null; c1270oM103923l0 = c1270oM103923l0.m3968b()) {
            AbstractC34821j abstractC34821jM138886d = c1270oM103923l0.m3969c().m138886d(this, abstractC34821j, interfaceC68910f, str);
            if (abstractC34821jM138886d != null) {
                if (abstractC34821jM138886d.m104062z(Void.class)) {
                    return null;
                }
                if (abstractC34821jM138886d.m104032O(abstractC34821j.m104054r())) {
                    return abstractC34821jM138886d;
                }
                throw mo103765n(abstractC34821j, null, "problem handler tried to resolve into non-subtype: " + C1263h.m3860G(abstractC34821jM138886d));
            }
        }
        throw m104010x0(abstractC34821j, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e0 */
    public AbstractC34822k<?> m103986e0(AbstractC34822k<?> abstractC34822k, InterfaceC34815d interfaceC34815d, AbstractC34821j abstractC34821j) throws JsonMappingException {
        if (!(abstractC34822k instanceof InterfaceC44136i)) {
            return abstractC34822k;
        }
        this.f132382o = new C1270o<>(abstractC34821j, this.f132382o);
        try {
            return ((InterfaceC44136i) abstractC34822k).mo34140a(this, interfaceC34815d);
        } finally {
            this.f132382o = this.f132382o.m3968b();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: f0 */
    public AbstractC34822k<?> m103987f0(AbstractC34822k<?> abstractC34822k, InterfaceC34815d interfaceC34815d, AbstractC34821j abstractC34821j) throws JsonMappingException {
        if (!(abstractC34822k instanceof InterfaceC44136i)) {
            return abstractC34822k;
        }
        this.f132382o = new C1270o<>(abstractC34821j, this.f132382o);
        try {
            return ((InterfaceC44136i) abstractC34822k).mo34140a(this, interfaceC34815d);
        } finally {
            this.f132382o = this.f132382o.m3968b();
        }
    }

    /* renamed from: g0 */
    public Object m103988g0(AbstractC34821j abstractC34821j, AbstractC6657h abstractC6657h) throws IOException {
        return m103989h0(abstractC34821j, abstractC6657h.mo28929g(), abstractC6657h, null, new Object[0]);
    }

    /* renamed from: h0 */
    public Object m103989h0(AbstractC34821j abstractC34821j, EnumC6659j enumC6659j, AbstractC6657h abstractC6657h, String str, Object... objArr) throws IOException {
        String strM103899b = m103899b(str, objArr);
        C1270o<AbstractC44140m> c1270oM103923l0 = this.f132373f.m103923l0();
        while (c1270oM103923l0 != null) {
            AbstractC34821j abstractC34821j2 = abstractC34821j;
            AbstractC34818g abstractC34818g = this;
            AbstractC6657h abstractC6657h2 = abstractC6657h;
            EnumC6659j enumC6659j2 = enumC6659j;
            Object objM138887e = c1270oM103923l0.m3969c().m138887e(abstractC34818g, abstractC34821j2, enumC6659j2, abstractC6657h2, strM103899b);
            if (objM138887e != AbstractC44140m.f177005a) {
                if (abstractC34818g.m104003u(abstractC34821j2.m104054r(), objM138887e)) {
                    return objM138887e;
                }
                abstractC34818g.mo103769q(abstractC34821j2, String.format("DeserializationProblemHandler.handleUnexpectedToken() for type %s returned value of type %s", C1263h.m3860G(abstractC34821j2), C1263h.m3894h(objM138887e)));
            }
            c1270oM103923l0 = c1270oM103923l0.m3968b();
            this = abstractC34818g;
            abstractC34821j = abstractC34821j2;
            enumC6659j = enumC6659j2;
            abstractC6657h = abstractC6657h2;
        }
        AbstractC6657h abstractC6657h3 = abstractC6657h;
        EnumC6659j enumC6659j3 = enumC6659j;
        AbstractC34821j abstractC34821j3 = abstractC34821j;
        AbstractC34818g abstractC34818g2 = this;
        if (strM103899b == null) {
            String strM3860G = C1263h.m3860G(abstractC34821j3);
            strM103899b = enumC6659j3 == null ? String.format("Unexpected end-of-input when trying read value of type %s", strM3860G) : String.format("Cannot deserialize value of type %s from %s (token `JsonToken.%s`)", strM3860G, abstractC34818g2.m104005v(enumC6659j3), enumC6659j3);
        }
        if (enumC6659j3 != null && enumC6659j3.m28961m()) {
            abstractC6657h3.mo4132q0();
        }
        abstractC34818g2.m103945F0(abstractC34821j3, strM103899b, new Object[0]);
        return null;
    }

    /* renamed from: i0 */
    public Object m103990i0(Class<?> cls, AbstractC6657h abstractC6657h) throws IOException {
        return m103989h0(m103938C(cls), abstractC6657h.mo28929g(), abstractC6657h, null, new Object[0]);
    }

    /* renamed from: j0 */
    public Object m103991j0(Class<?> cls, EnumC6659j enumC6659j, AbstractC6657h abstractC6657h, String str, Object... objArr) throws IOException {
        return m103989h0(m103938C(cls), enumC6659j, abstractC6657h, str, objArr);
    }

    /* renamed from: k0 */
    public boolean m103992k0(AbstractC6657h abstractC6657h, AbstractC34822k<?> abstractC34822k, Object obj, String str) throws IOException {
        C1270o<AbstractC44140m> c1270oM103923l0 = this.f132373f.m103923l0();
        while (c1270oM103923l0 != null) {
            AbstractC34818g abstractC34818g = this;
            AbstractC6657h abstractC6657h2 = abstractC6657h;
            AbstractC34822k<?> abstractC34822k2 = abstractC34822k;
            Object obj2 = obj;
            String str2 = str;
            if (c1270oM103923l0.m3969c().m138889g(abstractC34818g, abstractC6657h2, abstractC34822k2, obj2, str2)) {
                return true;
            }
            c1270oM103923l0 = c1270oM103923l0.m3968b();
            this = abstractC34818g;
            abstractC6657h = abstractC6657h2;
            abstractC34822k = abstractC34822k2;
            obj = obj2;
            str = str2;
        }
        AbstractC34818g abstractC34818g2 = this;
        AbstractC6657h abstractC6657h3 = abstractC6657h;
        AbstractC34822k<?> abstractC34822k3 = abstractC34822k;
        Object obj3 = obj;
        String str3 = str;
        if (abstractC34818g2.m104002t0(EnumC34819h.FAIL_ON_UNKNOWN_PROPERTIES)) {
            throw UnrecognizedPropertyException.m49502x(abstractC34818g2.f132377j, obj3, str3, abstractC34822k3 == null ? null : abstractC34822k3.getKnownPropertyNames());
        }
        abstractC6657h3.mo28945u1();
        return true;
    }

    /* renamed from: l0 */
    public AbstractC34821j m103993l0(AbstractC34821j abstractC34821j, String str, InterfaceC68910f interfaceC68910f, String str2) throws IOException {
        C1270o<AbstractC44140m> c1270oM103923l0 = this.f132373f.m103923l0();
        while (c1270oM103923l0 != null) {
            AbstractC34818g abstractC34818g = this;
            AbstractC34821j abstractC34821j2 = abstractC34821j;
            String str3 = str;
            InterfaceC68910f interfaceC68910f2 = interfaceC68910f;
            String str4 = str2;
            AbstractC34821j abstractC34821jM138890h = c1270oM103923l0.m3969c().m138890h(abstractC34818g, abstractC34821j2, str3, interfaceC68910f2, str4);
            if (abstractC34821jM138890h != null) {
                if (abstractC34821jM138890h.m104062z(Void.class)) {
                    return null;
                }
                if (abstractC34821jM138890h.m104032O(abstractC34821j2.m104054r())) {
                    return abstractC34821jM138890h;
                }
                throw abstractC34818g.mo103765n(abstractC34821j2, str3, "problem handler tried to resolve into non-subtype: " + C1263h.m3860G(abstractC34821jM138890h));
            }
            c1270oM103923l0 = c1270oM103923l0.m3968b();
            this = abstractC34818g;
            abstractC34821j = abstractC34821j2;
            str = str3;
            interfaceC68910f = interfaceC68910f2;
            str2 = str4;
        }
        AbstractC34818g abstractC34818g2 = this;
        AbstractC34821j abstractC34821j3 = abstractC34821j;
        String str5 = str;
        String str6 = str2;
        if (abstractC34818g2.m104002t0(EnumC34819h.FAIL_ON_INVALID_SUBTYPE)) {
            throw abstractC34818g2.mo103765n(abstractC34821j3, str5, str6);
        }
        return null;
    }

    @Override // ij3.AbstractC34816e
    /* renamed from: m */
    public final C87928o mo103763m() {
        return this.f132373f.m121984A();
    }

    /* renamed from: m0 */
    public Object m103994m0(Class<?> cls, String str, String str2, Object... objArr) throws IOException {
        String strM103899b = m103899b(str2, objArr);
        for (C1270o<AbstractC44140m> c1270oM103923l0 = this.f132373f.m103923l0(); c1270oM103923l0 != null; c1270oM103923l0 = c1270oM103923l0.m3968b()) {
            Object objM138891i = c1270oM103923l0.m3969c().m138891i(this, cls, str, strM103899b);
            if (objM138891i != AbstractC44140m.f177005a) {
                if (objM138891i == null || cls.isInstance(objM138891i)) {
                    return objM138891i;
                }
                throw m103973T0(str, cls, String.format("DeserializationProblemHandler.handleWeirdStringValue() for type %s returned value of type %s", C1263h.m3919y(cls), C1263h.m3919y(objM138891i)));
            }
        }
        throw m103967Q0(cls, str, strM103899b);
    }

    @Override // ij3.AbstractC34816e
    /* renamed from: n */
    public JsonMappingException mo103765n(AbstractC34821j abstractC34821j, String str, String str2) {
        return InvalidTypeIdException.m49498x(this.f132377j, m103898a(String.format("Could not resolve type id '%s' as a subtype of %s", str, C1263h.m3860G(abstractC34821j)), str2), abstractC34821j, str);
    }

    /* renamed from: n0 */
    public Object m103995n0(AbstractC34821j abstractC34821j, Object obj, AbstractC6657h abstractC6657h) throws IOException {
        Class<?> clsM104054r = abstractC34821j.m104054r();
        for (C1270o<AbstractC44140m> c1270oM103923l0 = this.f132373f.m103923l0(); c1270oM103923l0 != null; c1270oM103923l0 = c1270oM103923l0.m3968b()) {
            Object objM138892j = c1270oM103923l0.m3969c().m138892j(this, abstractC34821j, obj, abstractC6657h);
            if (objM138892j != AbstractC44140m.f177005a) {
                if (objM138892j == null || clsM104054r.isInstance(objM138892j)) {
                    return objM138892j;
                }
                throw JsonMappingException.m49475j(abstractC6657h, m103899b("DeserializationProblemHandler.handleWeirdNativeValue() for type %s returned value of type %s", C1263h.m3919y(abstractC34821j), C1263h.m3919y(objM138892j)));
            }
        }
        throw m103969R0(obj, clsM104054r);
    }

    /* renamed from: o0 */
    public Object m103996o0(Class<?> cls, Number number, String str, Object... objArr) throws IOException {
        String strM103899b = m103899b(str, objArr);
        for (C1270o<AbstractC44140m> c1270oM103923l0 = this.f132373f.m103923l0(); c1270oM103923l0 != null; c1270oM103923l0 = c1270oM103923l0.m3968b()) {
            Object objM138893k = c1270oM103923l0.m3969c().m138893k(this, cls, number, strM103899b);
            if (objM138893k != AbstractC44140m.f177005a) {
                if (m104003u(cls, objM138893k)) {
                    return objM138893k;
                }
                throw m103971S0(number, cls, m103899b("DeserializationProblemHandler.handleWeirdNumberValue() for type %s returned value of type %s", C1263h.m3919y(cls), C1263h.m3919y(objM138893k)));
            }
        }
        throw m103971S0(number, cls, strM103899b);
    }

    /* renamed from: p0 */
    public Object m103997p0(Class<?> cls, String str, String str2, Object... objArr) throws IOException {
        String strM103899b = m103899b(str2, objArr);
        for (C1270o<AbstractC44140m> c1270oM103923l0 = this.f132373f.m103923l0(); c1270oM103923l0 != null; c1270oM103923l0 = c1270oM103923l0.m3968b()) {
            Object objM138894l = c1270oM103923l0.m3969c().m138894l(this, cls, str, strM103899b);
            if (objM138894l != AbstractC44140m.f177005a) {
                if (m104003u(cls, objM138894l)) {
                    return objM138894l;
                }
                throw m103973T0(str, cls, String.format("DeserializationProblemHandler.handleWeirdStringValue() for type %s returned value of type %s", C1263h.m3919y(cls), C1263h.m3919y(objM138894l)));
            }
        }
        throw m103973T0(str, cls, strM103899b);
    }

    @Override // ij3.AbstractC34816e
    /* renamed from: q */
    public <T> T mo103769q(AbstractC34821j abstractC34821j, String str) throws JsonMappingException {
        throw InvalidDefinitionException.m49495x(this.f132377j, str, abstractC34821j);
    }

    /* renamed from: q0 */
    public final boolean m103998q0(int i14) {
        return (this.f132374g & i14) != 0;
    }

    /* renamed from: r0 */
    public JsonMappingException m103999r0(Class<?> cls, Throwable th4) {
        String strM3908o;
        if (th4 == null) {
            strM3908o = "N/A";
        } else {
            strM3908o = C1263h.m3908o(th4);
            if (strM3908o == null) {
                strM3908o = C1263h.m3877X(th4.getClass());
            }
        }
        return ValueInstantiationException.m49503u(this.f132377j, String.format("Cannot construct instance of %s, problem: %s", C1263h.m3877X(cls), strM3908o), m103938C(cls), th4);
    }

    /* renamed from: s0 */
    public final boolean m104000s0(EnumC6663n enumC6663n) {
        return this.f132375h.m95557b(enumC6663n);
    }

    /* renamed from: t */
    public DateFormat m104001t() {
        DateFormat dateFormat = this.f132380m;
        if (dateFormat != null) {
            return dateFormat;
        }
        DateFormat dateFormat2 = (DateFormat) this.f132373f.m122001l().clone();
        this.f132380m = dateFormat2;
        return dateFormat2;
    }

    /* renamed from: t0 */
    public final boolean m104002t0(EnumC34819h enumC34819h) {
        return (this.f132374g & enumC34819h.mo104015a()) != 0;
    }

    /* renamed from: u */
    public boolean m104003u(Class<?> cls, Object obj) {
        if (obj == null || cls.isInstance(obj)) {
            return true;
        }
        return cls.isPrimitive() && C1263h.m3909o0(cls).isInstance(obj);
    }

    /* renamed from: u0 */
    public final boolean m104004u0(EnumC34827p enumC34827p) {
        return this.f132373f.m121989F(enumC34827p);
    }

    /* renamed from: v */
    public String m104005v(EnumC6659j enumC6659j) {
        if (enumC6659j == null) {
            return "<end of input>";
        }
        switch (a.f132383a[enumC6659j.ordinal()]) {
            case 1:
            case 2:
            case 3:
                return "Object value";
            case 4:
            case 5:
                return "Array value";
            case 6:
            case 7:
                return "Boolean value";
            case 8:
                return "Embedded Object";
            case 9:
                return "Floating-point value";
            case 10:
                return "Integer value";
            case 11:
                return "String value";
            case 12:
                return "Null value";
            default:
                return "[Unavailable value]";
        }
    }

    /* renamed from: v0 */
    public abstract AbstractC34826o mo104006v0(AbstractC60335b abstractC60335b, Object obj) throws JsonMappingException;

    /* renamed from: w */
    public C1280y m104007w(AbstractC6657h abstractC6657h) throws IOException {
        C1280y c1280yM104011y = m104011y(abstractC6657h);
        c1280yM104011y.m4061N1(abstractC6657h);
        return c1280yM104011y;
    }

    /* renamed from: w0 */
    public final C1274s m104008w0() {
        C1274s c1274s = this.f132379l;
        if (c1274s == null) {
            return new C1274s();
        }
        this.f132379l = null;
        return c1274s;
    }

    /* renamed from: x */
    public final C1280y m104009x() {
        return m104011y(m103980Y());
    }

    /* renamed from: x0 */
    public JsonMappingException m104010x0(AbstractC34821j abstractC34821j, String str) {
        return InvalidTypeIdException.m49498x(this.f132377j, m103898a(String.format("Could not resolve subtype of %s", abstractC34821j), str), abstractC34821j, null);
    }

    /* renamed from: y */
    public C1280y m104011y(AbstractC6657h abstractC6657h) {
        return new C1280y(abstractC6657h, this);
    }

    /* renamed from: y0 */
    public Date m104012y0(String str) throws IllegalArgumentException {
        try {
            return m104001t().parse(str);
        } catch (ParseException e14) {
            throw new IllegalArgumentException(String.format("Failed to parse Date value '%s': %s", str, C1263h.m3908o(e14)));
        }
    }

    /* renamed from: z */
    public final boolean m104013z() {
        return this.f132373f.m121993b();
    }

    /* renamed from: z0 */
    public <T> T m104014z0(AbstractC6657h abstractC6657h, AbstractC34821j abstractC34821j) throws IOException {
        AbstractC34822k<Object> abstractC34822kM103960N = m103960N(abstractC34821j);
        if (abstractC34822kM103960N != null) {
            return (T) abstractC34822kM103960N.deserialize(abstractC6657h, this);
        }
        return (T) mo103769q(abstractC34821j, "Could not find JsonDeserializer for type " + C1263h.m3860G(abstractC34821j));
    }

    public AbstractC34818g(AbstractC34818g abstractC34818g, AbstractC44142o abstractC44142o) {
        this.f132371d = abstractC34818g.f132371d;
        this.f132372e = abstractC44142o;
        this.f132373f = abstractC34818g.f132373f;
        this.f132374g = abstractC34818g.f132374g;
        this.f132375h = abstractC34818g.f132375h;
        this.f132376i = abstractC34818g.f132376i;
        this.f132377j = abstractC34818g.f132377j;
        this.f132381n = abstractC34818g.f132381n;
    }

    public AbstractC34818g(AbstractC34818g abstractC34818g, C34817f c34817f, AbstractC6657h abstractC6657h, AbstractC34820i abstractC34820i) {
        this.f132371d = abstractC34818g.f132371d;
        this.f132372e = abstractC34818g.f132372e;
        this.f132375h = abstractC6657h == null ? null : abstractC6657h.mo4130n0();
        this.f132373f = c34817f;
        this.f132374g = c34817f.m103921j0();
        this.f132376i = c34817f.m122018N();
        this.f132377j = abstractC6657h;
        this.f132381n = c34817f.m122019O();
    }

    public AbstractC34818g(AbstractC34818g abstractC34818g, C34817f c34817f) {
        this.f132371d = abstractC34818g.f132371d;
        this.f132372e = abstractC34818g.f132372e;
        this.f132375h = null;
        this.f132373f = c34817f;
        this.f132374g = c34817f.m103921j0();
        this.f132376i = null;
        this.f132377j = null;
        this.f132381n = null;
    }
}
