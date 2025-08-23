package lj3;

import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34814c;
import ij3.AbstractC34818g;
import ij3.AbstractC34821j;
import ij3.C34817f;
import java.io.IOException;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import mj3.C52373y;
import pj3.AbstractC60357o;

/* compiled from: ValueInstantiator.java */
/* renamed from: lj3.w */
/* loaded from: classes10.dex */
public abstract class AbstractC44150w {
    /* renamed from: A */
    public AbstractC60357o mo138952A() {
        return null;
    }

    /* renamed from: B */
    public AbstractC34821j mo138953B(C34817f c34817f) {
        return null;
    }

    /* renamed from: C */
    public AbstractC60357o mo138954C() {
        return null;
    }

    /* renamed from: D */
    public AbstractC60357o mo138955D() {
        return null;
    }

    /* renamed from: E */
    public AbstractC34821j mo138956E(C34817f c34817f) {
        return null;
    }

    /* renamed from: F */
    public AbstractC44148u[] mo138957F(C34817f c34817f) {
        return null;
    }

    /* renamed from: G */
    public Class<?> mo138958G() {
        return Object.class;
    }

    /* renamed from: a */
    public boolean mo138959a() {
        return false;
    }

    /* renamed from: b */
    public boolean mo138960b() {
        return false;
    }

    /* renamed from: c */
    public boolean mo138961c() {
        return false;
    }

    /* renamed from: d */
    public boolean mo138962d() {
        return false;
    }

    /* renamed from: e */
    public boolean mo138963e() {
        return false;
    }

    /* renamed from: f */
    public boolean mo138964f() {
        return false;
    }

    /* renamed from: g */
    public boolean mo138965g() {
        return false;
    }

    /* renamed from: h */
    public boolean mo138966h() {
        return false;
    }

    /* renamed from: i */
    public boolean mo138967i() {
        return false;
    }

    /* renamed from: j */
    public boolean mo138968j() {
        return mo138954C() != null;
    }

    /* renamed from: l */
    public boolean mo138969l() {
        return false;
    }

    /* renamed from: m */
    public boolean mo138970m() {
        return mo138968j() || mo138969l() || mo138967i() || mo138965g() || mo138966h() || mo138963e() || mo138964f() || mo138962d() || mo138961c();
    }

    /* renamed from: o */
    public Object mo138972o(AbstractC34818g abstractC34818g, BigDecimal bigDecimal) throws IOException {
        return abstractC34818g.m103984c0(mo138958G(), this, null, "no BigDecimal/double/Double-argument constructor/factory method to deserialize from Number value (%s)", bigDecimal);
    }

    /* renamed from: p */
    public Object mo138973p(AbstractC34818g abstractC34818g, BigInteger bigInteger) throws IOException {
        return abstractC34818g.m103984c0(mo138958G(), this, null, "no BigInteger-argument constructor/factory method to deserialize from Number value (%s)", bigInteger);
    }

    /* renamed from: q */
    public Object mo138974q(AbstractC34818g abstractC34818g, boolean z14) throws IOException {
        return abstractC34818g.m103984c0(mo138958G(), this, null, "no boolean/Boolean-argument constructor/factory method to deserialize from boolean value (%s)", Boolean.valueOf(z14));
    }

    /* renamed from: r */
    public Object mo138975r(AbstractC34818g abstractC34818g, double d14) throws IOException {
        return abstractC34818g.m103984c0(mo138958G(), this, null, "no double/Double-argument constructor/factory method to deserialize from Number value (%s)", Double.valueOf(d14));
    }

    /* renamed from: s */
    public Object mo138976s(AbstractC34818g abstractC34818g, int i14) throws IOException {
        return abstractC34818g.m103984c0(mo138958G(), this, null, "no int/Int-argument constructor/factory method to deserialize from Number value (%s)", Integer.valueOf(i14));
    }

    /* renamed from: t */
    public Object mo138977t(AbstractC34818g abstractC34818g, long j14) throws IOException {
        return abstractC34818g.m103984c0(mo138958G(), this, null, "no long/Long-argument constructor/factory method to deserialize from Number value (%s)", Long.valueOf(j14));
    }

    /* renamed from: u */
    public Object mo138978u(AbstractC34818g abstractC34818g, Object[] objArr) throws IOException {
        return abstractC34818g.m103984c0(mo138958G(), this, null, "no creator with arguments specified", new Object[0]);
    }

    /* renamed from: v */
    public Object m138979v(AbstractC34818g abstractC34818g, AbstractC44148u[] abstractC44148uArr, C52373y c52373y) throws IOException {
        return mo138978u(abstractC34818g, c52373y.m164731g(abstractC44148uArr));
    }

    /* renamed from: w */
    public Object mo138980w(AbstractC34818g abstractC34818g, String str) throws IOException {
        return abstractC34818g.m103984c0(mo138958G(), this, abstractC34818g.m103980Y(), "no String-argument constructor/factory method to deserialize from String value ('%s')", str);
    }

    /* renamed from: x */
    public Object mo138981x(AbstractC34818g abstractC34818g, Object obj) throws IOException {
        return abstractC34818g.m103984c0(mo138958G(), this, null, "no array delegate creator specified", new Object[0]);
    }

    /* renamed from: y */
    public Object mo138982y(AbstractC34818g abstractC34818g) throws IOException {
        return abstractC34818g.m103984c0(mo138958G(), this, null, "no default no-arguments constructor found", new Object[0]);
    }

    /* renamed from: z */
    public Object mo138983z(AbstractC34818g abstractC34818g, Object obj) throws IOException {
        return abstractC34818g.m103984c0(mo138958G(), this, null, "no delegate creator specified", new Object[0]);
    }

    /* compiled from: ValueInstantiator.java */
    /* renamed from: lj3.w$a */
    public static class a extends AbstractC44150w implements Serializable {
        private static final long serialVersionUID = 1;

        /* renamed from: d */
        public final Class<?> f177035d;

        public a(Class<?> cls) {
            this.f177035d = cls;
        }

        @Override // lj3.AbstractC44150w
        /* renamed from: G */
        public Class<?> mo138958G() {
            return this.f177035d;
        }

        public a(AbstractC34821j abstractC34821j) {
            this.f177035d = abstractC34821j.m104054r();
        }
    }

    /* renamed from: n */
    public AbstractC44150w m138971n(AbstractC34818g abstractC34818g, AbstractC34814c abstractC34814c) throws JsonMappingException {
        return this;
    }
}
