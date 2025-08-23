package kj3;

import aj3.InterfaceC1129b0;
import aj3.InterfaceC1146k;
import aj3.InterfaceC1160r;
import ak3.C1263h;
import bj3.C6650a;
import bj3.InterfaceC6662m;
import ej3.C24970k;
import ij3.AbstractC34813b;
import ij3.AbstractC34814c;
import ij3.AbstractC34821j;
import ij3.C34835x;
import ij3.EnumC34827p;
import java.io.Serializable;
import java.text.DateFormat;
import java.util.Locale;
import java.util.TimeZone;
import kj3.AbstractC40607m;
import pj3.AbstractC60333a;
import pj3.AbstractC60335b;
import pj3.AbstractC60336b0;
import pj3.AbstractC60363u;
import pj3.C60339d;
import pj3.InterfaceC60352j0;
import sj3.AbstractC68907c;
import sj3.C68905a;
import sj3.InterfaceC68910f;
import sj3.InterfaceC68911g;
import tj3.C72731l;
import zj3.C87928o;

/* compiled from: MapperConfig.java */
/* renamed from: kj3.m */
/* loaded from: classes10.dex */
public abstract class AbstractC40607m<T extends AbstractC40607m<T>> implements AbstractC60363u.a, Serializable {

    /* renamed from: f */
    public static final InterfaceC1160r.b f158085f = InterfaceC1160r.b.m3698c();

    /* renamed from: g */
    public static final InterfaceC1146k.d f158086g = InterfaceC1146k.d.m3653b();
    private static final long serialVersionUID = 2;

    /* renamed from: d */
    public final long f158087d;

    /* renamed from: e */
    public final C40595a f158088e;

    public AbstractC40607m(C40595a c40595a, long j14) {
        this.f158088e = c40595a;
        this.f158087d = j14;
    }

    /* renamed from: c */
    public static <F extends Enum<F> & InterfaceC40600f> int m121983c(Class<F> cls) {
        int iMo104015a = 0;
        for (Object obj : (Enum[]) cls.getEnumConstants()) {
            InterfaceC40600f interfaceC40600f = (InterfaceC40600f) obj;
            if (interfaceC40600f.mo104016b()) {
                iMo104015a |= interfaceC40600f.mo104015a();
            }
        }
        return iMo104015a;
    }

    /* renamed from: A */
    public final C87928o m121984A() {
        return this.f158088e.m121932m();
    }

    /* renamed from: B */
    public boolean m121985B() {
        return this.f158088e.m121934o();
    }

    /* renamed from: C */
    public AbstractC34814c m121986C(AbstractC34821j abstractC34821j) {
        return m121999i().mo188549a(this, abstractC34821j, this);
    }

    /* renamed from: D */
    public AbstractC34814c m121987D(Class<?> cls) {
        return m121986C(m121995e(cls));
    }

    /* renamed from: E */
    public final boolean m121988E() {
        return m121989F(EnumC34827p.USE_ANNOTATIONS);
    }

    /* renamed from: F */
    public final boolean m121989F(EnumC34827p enumC34827p) {
        return enumC34827p.m104084l(this.f158087d);
    }

    /* renamed from: G */
    public final boolean m121990G() {
        return m121989F(EnumC34827p.SORT_PROPERTIES_ALPHABETICALLY);
    }

    /* renamed from: H */
    public InterfaceC68910f m121991H(AbstractC60335b abstractC60335b, Class<? extends InterfaceC68910f> cls) {
        m122011v();
        return (InterfaceC68910f) C1263h.m3902l(cls, m121993b());
    }

    /* renamed from: I */
    public InterfaceC68911g<?> m121992I(AbstractC60335b abstractC60335b, Class<? extends InterfaceC68911g<?>> cls) {
        m122011v();
        return (InterfaceC68911g) C1263h.m3902l(cls, m121993b());
    }

    /* renamed from: b */
    public final boolean m121993b() {
        return m121989F(EnumC34827p.CAN_OVERRIDE_ACCESS_MODIFIERS);
    }

    /* renamed from: d */
    public InterfaceC6662m m121994d(String str) {
        return new C24970k(str);
    }

    /* renamed from: e */
    public final AbstractC34821j m121995e(Class<?> cls) {
        return m121984A().m276593J(cls);
    }

    /* renamed from: f */
    public final AbstractC60333a.a m121996f() {
        return this.f158088e.m121922b();
    }

    /* renamed from: g */
    public AbstractC34813b m121997g() {
        return m121989F(EnumC34827p.USE_ANNOTATIONS) ? this.f158088e.m121923c() : AbstractC60336b0.f239902d;
    }

    /* renamed from: h */
    public C6650a m121998h() {
        return this.f158088e.m121924d();
    }

    /* renamed from: i */
    public AbstractC60363u m121999i() {
        return this.f158088e.m121925e();
    }

    /* renamed from: j */
    public abstract AbstractC40601g mo122000j(Class<?> cls);

    /* renamed from: l */
    public final DateFormat m122001l() {
        return this.f158088e.m121926f();
    }

    /* renamed from: m */
    public abstract InterfaceC1160r.b mo122002m(Class<?> cls, Class<?> cls2);

    /* renamed from: n */
    public InterfaceC1160r.b m122003n(Class<?> cls, Class<?> cls2, InterfaceC1160r.b bVar) {
        return InterfaceC1160r.b.m3701j(bVar, mo122000j(cls).m121946d(), mo122000j(cls2).m121947e());
    }

    /* renamed from: o */
    public abstract Boolean mo122004o();

    /* renamed from: p */
    public abstract InterfaceC1146k.d mo122005p(Class<?> cls);

    /* renamed from: q */
    public abstract InterfaceC1160r.b mo122006q(Class<?> cls);

    /* renamed from: r */
    public InterfaceC1160r.b m122007r(Class<?> cls, InterfaceC1160r.b bVar) {
        InterfaceC1160r.b bVarM121946d = mo122000j(cls).m121946d();
        return bVarM121946d != null ? bVarM121946d : bVar;
    }

    /* renamed from: s */
    public abstract InterfaceC1129b0.a mo122008s();

    /* renamed from: t */
    public final InterfaceC68911g<?> m122009t(AbstractC34821j abstractC34821j) {
        return this.f158088e.m121933n();
    }

    /* renamed from: u */
    public abstract InterfaceC60352j0<?> mo122010u(Class<?> cls, C60339d c60339d);

    /* renamed from: v */
    public final AbstractC40606l m122011v() {
        this.f158088e.m121927g();
        return null;
    }

    /* renamed from: w */
    public final Locale m122012w() {
        return this.f158088e.m121928h();
    }

    /* renamed from: x */
    public AbstractC68907c m122013x() {
        AbstractC68907c abstractC68907cM121929i = this.f158088e.m121929i();
        return (abstractC68907cM121929i == C72731l.f293630d && m121989F(EnumC34827p.BLOCK_UNSAFE_POLYMORPHIC_BASE_TYPES)) ? new C68905a() : abstractC68907cM121929i;
    }

    /* renamed from: y */
    public final C34835x m122014y() {
        return this.f158088e.m121930j();
    }

    /* renamed from: z */
    public final TimeZone m122015z() {
        return this.f158088e.m121931l();
    }

    public AbstractC40607m(AbstractC40607m<T> abstractC40607m, long j14) {
        this.f158088e = abstractC40607m.f158088e;
        this.f158087d = j14;
    }

    public AbstractC40607m(AbstractC40607m<T> abstractC40607m, C40595a c40595a) {
        this.f158088e = c40595a;
        this.f158087d = abstractC40607m.f158087d;
    }

    public AbstractC40607m(AbstractC40607m<T> abstractC40607m) {
        this.f158088e = abstractC40607m.f158088e;
        this.f158087d = abstractC40607m.f158087d;
    }
}
