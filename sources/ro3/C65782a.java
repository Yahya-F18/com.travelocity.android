package ro3;

import android.content.Context;
import bp3.C6843f;
import bp3.C6844g;
import bp3.C6851n;
import com.expedia.p125lx.common.MapConstants;
import com.google.firebase.perf.config.RemoteConfigManager;
import po3.C60762a;
import uo3.C76121a;

/* compiled from: ConfigResolver.java */
/* renamed from: ro3.a */
/* loaded from: classes10.dex */
public class C65782a {

    /* renamed from: d */
    public static final C76121a f264241d = C76121a.m238306e();

    /* renamed from: e */
    public static volatile C65782a f264242e;

    /* renamed from: a */
    public final RemoteConfigManager f264243a;

    /* renamed from: b */
    public C6843f f264244b;

    /* renamed from: c */
    public C65805x f264245c;

    public C65782a(RemoteConfigManager remoteConfigManager, C6843f c6843f, C65805x c65805x) {
        this.f264243a = remoteConfigManager == null ? RemoteConfigManager.getInstance() : remoteConfigManager;
        this.f264244b = c6843f == null ? new C6843f() : c6843f;
        this.f264245c = c65805x == null ? C65805x.m206557e() : c65805x;
    }

    /* renamed from: g */
    public static synchronized C65782a m206465g() {
        try {
            if (f264242e == null) {
                f264242e = new C65782a(null, null, null);
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return f264242e;
    }

    /* renamed from: A */
    public long m206466A() {
        C65796o c65796oM206539e = C65796o.m206539e();
        C6844g<Long> c6844gM206496p = m206496p(c65796oM206539e);
        if (c6844gM206496p.m29486d() && m206478M(c6844gM206496p.m29485c().longValue())) {
            return c6844gM206496p.m29485c().longValue();
        }
        C6844g<Long> c6844gM206503w = m206503w(c65796oM206539e);
        if (c6844gM206503w.m29486d() && m206478M(c6844gM206503w.m29485c().longValue())) {
            this.f264245c.m206565j(c65796oM206539e.mo206511a(), c6844gM206503w.m29485c().longValue());
            return c6844gM206503w.m29485c().longValue();
        }
        C6844g<Long> c6844gM206485d = m206485d(c65796oM206539e);
        return (c6844gM206485d.m29486d() && m206478M(c6844gM206485d.m29485c().longValue())) ? c6844gM206485d.m29485c().longValue() : c65796oM206539e.m206540d().longValue();
    }

    /* renamed from: B */
    public long m206467B() {
        C65797p c65797pM206541e = C65797p.m206541e();
        C6844g<Long> c6844gM206496p = m206496p(c65797pM206541e);
        if (c6844gM206496p.m29486d() && m206475J(c6844gM206496p.m29485c().longValue())) {
            return c6844gM206496p.m29485c().longValue();
        }
        C6844g<Long> c6844gM206503w = m206503w(c65797pM206541e);
        if (c6844gM206503w.m29486d() && m206475J(c6844gM206503w.m29485c().longValue())) {
            this.f264245c.m206565j(c65797pM206541e.mo206511a(), c6844gM206503w.m29485c().longValue());
            return c6844gM206503w.m29485c().longValue();
        }
        C6844g<Long> c6844gM206485d = m206485d(c65797pM206541e);
        return (c6844gM206485d.m29486d() && m206475J(c6844gM206485d.m29485c().longValue())) ? c6844gM206485d.m29485c().longValue() : c65797pM206541e.m206542d().longValue();
    }

    /* renamed from: C */
    public long m206468C() {
        C65798q c65798qM206543f = C65798q.m206543f();
        C6844g<Long> c6844gM206496p = m206496p(c65798qM206543f);
        if (c6844gM206496p.m29486d() && m206475J(c6844gM206496p.m29485c().longValue())) {
            return c6844gM206496p.m29485c().longValue();
        }
        C6844g<Long> c6844gM206503w = m206503w(c65798qM206543f);
        if (c6844gM206503w.m29486d() && m206475J(c6844gM206503w.m29485c().longValue())) {
            this.f264245c.m206565j(c65798qM206543f.mo206511a(), c6844gM206503w.m29485c().longValue());
            return c6844gM206503w.m29485c().longValue();
        }
        C6844g<Long> c6844gM206485d = m206485d(c65798qM206543f);
        return (c6844gM206485d.m29486d() && m206475J(c6844gM206485d.m29485c().longValue())) ? c6844gM206485d.m29485c().longValue() : this.f264243a.isLastFetchFailed() ? c65798qM206543f.m206545e().longValue() : c65798qM206543f.m206544d().longValue();
    }

    /* renamed from: D */
    public double m206469D() {
        C65799r c65799rM206546f = C65799r.m206546f();
        C6844g<Double> c6844gM206495o = m206495o(c65799rM206546f);
        if (c6844gM206495o.m29486d()) {
            double dDoubleValue = c6844gM206495o.m29485c().doubleValue() / 100.0d;
            if (m206477L(dDoubleValue)) {
                return dDoubleValue;
            }
        }
        C6844g<Double> c6844gM206502v = m206502v(c65799rM206546f);
        if (c6844gM206502v.m29486d() && m206477L(c6844gM206502v.m29485c().doubleValue())) {
            this.f264245c.m206564i(c65799rM206546f.mo206511a(), c6844gM206502v.m29485c().doubleValue());
            return c6844gM206502v.m29485c().doubleValue();
        }
        C6844g<Double> c6844gM206484c = m206484c(c65799rM206546f);
        return (c6844gM206484c.m29486d() && m206477L(c6844gM206484c.m29485c().doubleValue())) ? c6844gM206484c.m29485c().doubleValue() : this.f264243a.isLastFetchFailed() ? c65799rM206546f.m206548e().doubleValue() : c65799rM206546f.m206547d().doubleValue();
    }

    /* renamed from: E */
    public long m206470E() {
        C65800s c65800sM206549e = C65800s.m206549e();
        C6844g<Long> c6844gM206503w = m206503w(c65800sM206549e);
        if (c6844gM206503w.m29486d() && m206473H(c6844gM206503w.m29485c().longValue())) {
            this.f264245c.m206565j(c65800sM206549e.mo206511a(), c6844gM206503w.m29485c().longValue());
            return c6844gM206503w.m29485c().longValue();
        }
        C6844g<Long> c6844gM206485d = m206485d(c65800sM206549e);
        return (c6844gM206485d.m29486d() && m206473H(c6844gM206485d.m29485c().longValue())) ? c6844gM206485d.m29485c().longValue() : c65800sM206549e.m206550d().longValue();
    }

    /* renamed from: F */
    public long m206471F() {
        C65801t c65801tM206551e = C65801t.m206551e();
        C6844g<Long> c6844gM206503w = m206503w(c65801tM206551e);
        if (c6844gM206503w.m29486d() && m206473H(c6844gM206503w.m29485c().longValue())) {
            this.f264245c.m206565j(c65801tM206551e.mo206511a(), c6844gM206503w.m29485c().longValue());
            return c6844gM206503w.m29485c().longValue();
        }
        C6844g<Long> c6844gM206485d = m206485d(c65801tM206551e);
        return (c6844gM206485d.m29486d() && m206473H(c6844gM206485d.m29485c().longValue())) ? c6844gM206485d.m29485c().longValue() : c65801tM206551e.m206552d().longValue();
    }

    /* renamed from: G */
    public double m206472G() {
        C65802u c65802uM206553f = C65802u.m206553f();
        C6844g<Double> c6844gM206502v = m206502v(c65802uM206553f);
        if (c6844gM206502v.m29486d() && m206477L(c6844gM206502v.m29485c().doubleValue())) {
            this.f264245c.m206564i(c65802uM206553f.mo206511a(), c6844gM206502v.m29485c().doubleValue());
            return c6844gM206502v.m29485c().doubleValue();
        }
        C6844g<Double> c6844gM206484c = m206484c(c65802uM206553f);
        return (c6844gM206484c.m29486d() && m206477L(c6844gM206484c.m29485c().doubleValue())) ? c6844gM206484c.m29485c().doubleValue() : this.f264243a.isLastFetchFailed() ? c65802uM206553f.m206555e().doubleValue() : c65802uM206553f.m206554d().doubleValue();
    }

    /* renamed from: H */
    public final boolean m206473H(long j14) {
        return j14 >= 0;
    }

    /* renamed from: I */
    public final boolean m206474I(String str) {
        if (str.trim().isEmpty()) {
            return false;
        }
        for (String str2 : str.split(";")) {
            if (str2.trim().equals(C60762a.f241732b)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: J */
    public final boolean m206475J(long j14) {
        return j14 >= 0;
    }

    /* renamed from: K */
    public boolean m206476K() {
        Boolean boolM206490j = m206490j();
        return (boolM206490j == null || boolM206490j.booleanValue()) && m206493m();
    }

    /* renamed from: L */
    public final boolean m206477L(double d14) {
        return MapConstants.DEFAULT_COORDINATE <= d14 && d14 <= 1.0d;
    }

    /* renamed from: M */
    public final boolean m206478M(long j14) {
        return j14 > 0;
    }

    /* renamed from: N */
    public final boolean m206479N(long j14) {
        return j14 > 0;
    }

    /* renamed from: O */
    public void m206480O(Context context) {
        f264241d.m238314i(C6851n.m29495b(context));
        this.f264245c.m206563h(context);
    }

    /* renamed from: P */
    public void m206481P(C6843f c6843f) {
        this.f264244b = c6843f;
    }

    /* renamed from: a */
    public String m206482a() {
        String strM206518f;
        C65787f c65787fM206517e = C65787f.m206517e();
        if (C60762a.f241731a.booleanValue()) {
            return c65787fM206517e.m206520d();
        }
        String strMo206513c = c65787fM206517e.mo206513c();
        long jLongValue = strMo206513c != null ? ((Long) this.f264243a.getRemoteConfigValueOrDefault(strMo206513c, -1L)).longValue() : -1L;
        String strMo206511a = c65787fM206517e.mo206511a();
        if (!C65787f.m206519g(jLongValue) || (strM206518f = C65787f.m206518f(jLongValue)) == null) {
            C6844g<String> c6844gM206486e = m206486e(c65787fM206517e);
            return c6844gM206486e.m29486d() ? c6844gM206486e.m29485c() : c65787fM206517e.m206520d();
        }
        this.f264245c.m206566k(strMo206511a, strM206518f);
        return strM206518f;
    }

    /* renamed from: b */
    public final C6844g<Boolean> m206483b(AbstractC65803v<Boolean> abstractC65803v) {
        return this.f264245c.m206558b(abstractC65803v.mo206511a());
    }

    /* renamed from: c */
    public final C6844g<Double> m206484c(AbstractC65803v<Double> abstractC65803v) {
        return this.f264245c.m206559c(abstractC65803v.mo206511a());
    }

    /* renamed from: d */
    public final C6844g<Long> m206485d(AbstractC65803v<Long> abstractC65803v) {
        return this.f264245c.m206561f(abstractC65803v.mo206511a());
    }

    /* renamed from: e */
    public final C6844g<String> m206486e(AbstractC65803v<String> abstractC65803v) {
        return this.f264245c.m206562g(abstractC65803v.mo206511a());
    }

    /* renamed from: f */
    public double m206487f() {
        C65786e c65786eM206515e = C65786e.m206515e();
        C6844g<Double> c6844gM206495o = m206495o(c65786eM206515e);
        if (c6844gM206495o.m29486d()) {
            double dDoubleValue = c6844gM206495o.m29485c().doubleValue() / 100.0d;
            if (m206477L(dDoubleValue)) {
                return dDoubleValue;
            }
        }
        C6844g<Double> c6844gM206502v = m206502v(c65786eM206515e);
        if (c6844gM206502v.m29486d() && m206477L(c6844gM206502v.m29485c().doubleValue())) {
            this.f264245c.m206564i(c65786eM206515e.mo206511a(), c6844gM206502v.m29485c().doubleValue());
            return c6844gM206502v.m29485c().doubleValue();
        }
        C6844g<Double> c6844gM206484c = m206484c(c65786eM206515e);
        return (c6844gM206484c.m29486d() && m206477L(c6844gM206484c.m29485c().doubleValue())) ? c6844gM206484c.m29485c().doubleValue() : c65786eM206515e.m206516d().doubleValue();
    }

    /* renamed from: h */
    public boolean m206488h() {
        C65785d c65785dM206512e = C65785d.m206512e();
        C6844g<Boolean> c6844gM206494n = m206494n(c65785dM206512e);
        if (c6844gM206494n.m29486d()) {
            return c6844gM206494n.m29485c().booleanValue();
        }
        C6844g<Boolean> c6844gM206501u = m206501u(c65785dM206512e);
        if (c6844gM206501u.m29486d()) {
            this.f264245c.m206567l(c65785dM206512e.mo206511a(), c6844gM206501u.m29485c().booleanValue());
            return c6844gM206501u.m29485c().booleanValue();
        }
        C6844g<Boolean> c6844gM206483b = m206483b(c65785dM206512e);
        return c6844gM206483b.m29486d() ? c6844gM206483b.m29485c().booleanValue() : c65785dM206512e.m206514d().booleanValue();
    }

    /* renamed from: i */
    public Boolean m206489i() {
        C65783b c65783bM206507e = C65783b.m206507e();
        C6844g<Boolean> c6844gM206494n = m206494n(c65783bM206507e);
        return c6844gM206494n.m29486d() ? c6844gM206494n.m29485c() : c65783bM206507e.m206509d();
    }

    /* renamed from: j */
    public Boolean m206490j() {
        if (m206489i().booleanValue()) {
            return Boolean.FALSE;
        }
        C65784c c65784cM206510d = C65784c.m206510d();
        C6844g<Boolean> c6844gM206483b = m206483b(c65784cM206510d);
        if (c6844gM206483b.m29486d()) {
            return c6844gM206483b.m29485c();
        }
        C6844g<Boolean> c6844gM206494n = m206494n(c65784cM206510d);
        if (c6844gM206494n.m29486d()) {
            return c6844gM206494n.m29485c();
        }
        return null;
    }

    /* renamed from: k */
    public final boolean m206491k() {
        C65793l c65793lM206532e = C65793l.m206532e();
        C6844g<Boolean> c6844gM206483b = m206483b(c65793lM206532e);
        C6844g<Boolean> c6844gM206501u = m206501u(c65793lM206532e);
        if (!c6844gM206501u.m29486d()) {
            return c6844gM206483b.m29486d() ? c6844gM206483b.m29485c().booleanValue() : c65793lM206532e.m206533d().booleanValue();
        }
        if (this.f264243a.isLastFetchFailed()) {
            return false;
        }
        Boolean boolM29485c = c6844gM206501u.m29485c();
        if (c6844gM206483b == null || !c6844gM206483b.m29486d() || c6844gM206483b.m29485c() != boolM29485c) {
            this.f264245c.m206567l(c65793lM206532e.mo206511a(), boolM29485c.booleanValue());
        }
        return boolM29485c.booleanValue();
    }

    /* renamed from: l */
    public final boolean m206492l() {
        C65792k c65792kM206530e = C65792k.m206530e();
        C6844g<String> c6844gM206486e = m206486e(c65792kM206530e);
        C6844g<String> c6844gM206504x = m206504x(c65792kM206530e);
        if (!c6844gM206504x.m29486d()) {
            return c6844gM206486e.m29486d() ? m206474I(c6844gM206486e.m29485c()) : m206474I(c65792kM206530e.m206531d());
        }
        String strM29485c = c6844gM206504x.m29485c();
        if (c6844gM206486e == null || !c6844gM206486e.m29486d() || !c6844gM206486e.m29485c().equals(strM29485c)) {
            this.f264245c.m206566k(c65792kM206530e.mo206511a(), strM29485c);
        }
        return m206474I(strM29485c);
    }

    /* renamed from: m */
    public boolean m206493m() {
        return m206491k() && !m206492l();
    }

    /* renamed from: n */
    public final C6844g<Boolean> m206494n(AbstractC65803v<Boolean> abstractC65803v) {
        return this.f264244b.m29478b(abstractC65803v.mo206508b());
    }

    /* renamed from: o */
    public final C6844g<Double> m206495o(AbstractC65803v<Double> abstractC65803v) {
        return this.f264244b.m29479c(abstractC65803v.mo206508b());
    }

    /* renamed from: p */
    public final C6844g<Long> m206496p(AbstractC65803v<Long> abstractC65803v) {
        return this.f264244b.m29481e(abstractC65803v.mo206508b());
    }

    /* renamed from: q */
    public long m206497q() {
        C65788g c65788gM206521e = C65788g.m206521e();
        C6844g<Long> c6844gM206503w = m206503w(c65788gM206521e);
        if (c6844gM206503w.m29486d() && m206473H(c6844gM206503w.m29485c().longValue())) {
            this.f264245c.m206565j(c65788gM206521e.mo206511a(), c6844gM206503w.m29485c().longValue());
            return c6844gM206503w.m29485c().longValue();
        }
        C6844g<Long> c6844gM206485d = m206485d(c65788gM206521e);
        return (c6844gM206485d.m29486d() && m206473H(c6844gM206485d.m29485c().longValue())) ? c6844gM206485d.m29485c().longValue() : c65788gM206521e.m206522d().longValue();
    }

    /* renamed from: r */
    public long m206498r() {
        C65789h c65789hM206523e = C65789h.m206523e();
        C6844g<Long> c6844gM206503w = m206503w(c65789hM206523e);
        if (c6844gM206503w.m29486d() && m206473H(c6844gM206503w.m29485c().longValue())) {
            this.f264245c.m206565j(c65789hM206523e.mo206511a(), c6844gM206503w.m29485c().longValue());
            return c6844gM206503w.m29485c().longValue();
        }
        C6844g<Long> c6844gM206485d = m206485d(c65789hM206523e);
        return (c6844gM206485d.m29486d() && m206473H(c6844gM206485d.m29485c().longValue())) ? c6844gM206485d.m29485c().longValue() : c65789hM206523e.m206524d().longValue();
    }

    /* renamed from: s */
    public double m206499s() {
        C65790i c65790iM206525f = C65790i.m206525f();
        C6844g<Double> c6844gM206502v = m206502v(c65790iM206525f);
        if (c6844gM206502v.m29486d() && m206477L(c6844gM206502v.m29485c().doubleValue())) {
            this.f264245c.m206564i(c65790iM206525f.mo206511a(), c6844gM206502v.m29485c().doubleValue());
            return c6844gM206502v.m29485c().doubleValue();
        }
        C6844g<Double> c6844gM206484c = m206484c(c65790iM206525f);
        return (c6844gM206484c.m29486d() && m206477L(c6844gM206484c.m29485c().doubleValue())) ? c6844gM206484c.m29485c().doubleValue() : this.f264243a.isLastFetchFailed() ? c65790iM206525f.m206527e().doubleValue() : c65790iM206525f.m206526d().doubleValue();
    }

    /* renamed from: t */
    public long m206500t() {
        C65791j c65791jM206528e = C65791j.m206528e();
        C6844g<Long> c6844gM206503w = m206503w(c65791jM206528e);
        if (c6844gM206503w.m29486d() && m206479N(c6844gM206503w.m29485c().longValue())) {
            this.f264245c.m206565j(c65791jM206528e.mo206511a(), c6844gM206503w.m29485c().longValue());
            return c6844gM206503w.m29485c().longValue();
        }
        C6844g<Long> c6844gM206485d = m206485d(c65791jM206528e);
        return (c6844gM206485d.m29486d() && m206479N(c6844gM206485d.m29485c().longValue())) ? c6844gM206485d.m29485c().longValue() : c65791jM206528e.m206529d().longValue();
    }

    /* renamed from: u */
    public final C6844g<Boolean> m206501u(AbstractC65803v<Boolean> abstractC65803v) {
        return this.f264243a.getBoolean(abstractC65803v.mo206513c());
    }

    /* renamed from: v */
    public final C6844g<Double> m206502v(AbstractC65803v<Double> abstractC65803v) {
        return this.f264243a.getDouble(abstractC65803v.mo206513c());
    }

    /* renamed from: w */
    public final C6844g<Long> m206503w(AbstractC65803v<Long> abstractC65803v) {
        return this.f264243a.getLong(abstractC65803v.mo206513c());
    }

    /* renamed from: x */
    public final C6844g<String> m206504x(AbstractC65803v<String> abstractC65803v) {
        return this.f264243a.getString(abstractC65803v.mo206513c());
    }

    /* renamed from: y */
    public long m206505y() {
        C65794m c65794mM206534e = C65794m.m206534e();
        C6844g<Long> c6844gM206496p = m206496p(c65794mM206534e);
        if (c6844gM206496p.m29486d() && m206475J(c6844gM206496p.m29485c().longValue())) {
            return c6844gM206496p.m29485c().longValue();
        }
        C6844g<Long> c6844gM206503w = m206503w(c65794mM206534e);
        if (c6844gM206503w.m29486d() && m206475J(c6844gM206503w.m29485c().longValue())) {
            this.f264245c.m206565j(c65794mM206534e.mo206511a(), c6844gM206503w.m29485c().longValue());
            return c6844gM206503w.m29485c().longValue();
        }
        C6844g<Long> c6844gM206485d = m206485d(c65794mM206534e);
        return (c6844gM206485d.m29486d() && m206475J(c6844gM206485d.m29485c().longValue())) ? c6844gM206485d.m29485c().longValue() : c65794mM206534e.m206535d().longValue();
    }

    /* renamed from: z */
    public long m206506z() {
        C65795n c65795nM206536f = C65795n.m206536f();
        C6844g<Long> c6844gM206496p = m206496p(c65795nM206536f);
        if (c6844gM206496p.m29486d() && m206475J(c6844gM206496p.m29485c().longValue())) {
            return c6844gM206496p.m29485c().longValue();
        }
        C6844g<Long> c6844gM206503w = m206503w(c65795nM206536f);
        if (c6844gM206503w.m29486d() && m206475J(c6844gM206503w.m29485c().longValue())) {
            this.f264245c.m206565j(c65795nM206536f.mo206511a(), c6844gM206503w.m29485c().longValue());
            return c6844gM206503w.m29485c().longValue();
        }
        C6844g<Long> c6844gM206485d = m206485d(c65795nM206536f);
        return (c6844gM206485d.m29486d() && m206475J(c6844gM206485d.m29485c().longValue())) ? c6844gM206485d.m29485c().longValue() : this.f264243a.isLastFetchFailed() ? c65795nM206536f.m206538e().longValue() : c65795nM206536f.m206537d().longValue();
    }
}
