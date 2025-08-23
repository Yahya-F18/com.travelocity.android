package ij3;

import ak3.C1270o;
import ak3.C1277v;
import bj3.AbstractC6657h;
import bj3.InterfaceC6652c;
import com.fasterxml.jackson.databind.JsonMappingException;
import java.io.Serializable;
import java.util.Collection;
import kj3.AbstractC40604j;
import kj3.AbstractC40607m;
import kj3.AbstractC40608n;
import kj3.C40595a;
import kj3.C40598d;
import kj3.C40602h;
import kj3.C40603i;
import kj3.EnumC40596b;
import kj3.EnumC40599e;
import lj3.AbstractC44140m;
import pj3.C60339d;
import pj3.C60346g0;
import sj3.AbstractC68908d;
import sj3.AbstractC68909e;
import sj3.C68906b;
import sj3.InterfaceC68911g;
import vj3.C77874l;
import zj3.EnumC87919f;

/* compiled from: DeserializationConfig.java */
/* renamed from: ij3.f */
/* loaded from: classes10.dex */
public final class C34817f extends AbstractC40608n<EnumC34819h, C34817f> implements Serializable {

    /* renamed from: A */
    public static final int f132361A = AbstractC40607m.m121983c(EnumC34819h.class);
    private static final long serialVersionUID = 2;

    /* renamed from: r */
    public final C1270o<AbstractC44140m> f132362r;

    /* renamed from: s */
    public final C77874l f132363s;

    /* renamed from: t */
    public final C40598d f132364t;

    /* renamed from: u */
    public final C40603i f132365u;

    /* renamed from: v */
    public final int f132366v;

    /* renamed from: w */
    public final int f132367w;

    /* renamed from: x */
    public final int f132368x;

    /* renamed from: y */
    public final int f132369y;

    /* renamed from: z */
    public final int f132370z;

    public C34817f(C40595a c40595a, AbstractC68908d abstractC68908d, C60346g0 c60346g0, C1277v c1277v, C40602h c40602h, C40598d c40598d) {
        super(c40595a, abstractC68908d, c60346g0, c1277v, c40602h);
        this.f132366v = f132361A;
        this.f132362r = null;
        this.f132363s = C77874l.f319007g;
        this.f132365u = null;
        this.f132364t = c40598d;
        this.f132367w = 0;
        this.f132368x = 0;
        this.f132369y = 0;
        this.f132370z = 0;
    }

    @Override // kj3.AbstractC40608n
    /* renamed from: d0, reason: merged with bridge method [inline-methods] */
    public final C34817f mo103912J(C40595a c40595a) {
        return this.f158088e == c40595a ? this : new C34817f(this, c40595a);
    }

    @Override // kj3.AbstractC40608n
    /* renamed from: e0, reason: merged with bridge method [inline-methods] */
    public final C34817f mo103913K(long j14) {
        return new C34817f(this, j14, this.f132366v, this.f132367w, this.f132368x, this.f132369y, this.f132370z);
    }

    /* renamed from: f0 */
    public EnumC40596b m103917f0(EnumC87919f enumC87919f, Class<?> cls, EnumC40599e enumC40599e) {
        return this.f132364t.m121941b(this, enumC87919f, cls, enumC40599e);
    }

    /* renamed from: g0 */
    public EnumC40596b m103918g0(EnumC87919f enumC87919f, Class<?> cls, EnumC40596b enumC40596b) {
        return this.f132364t.m121942c(this, enumC87919f, cls, enumC40596b);
    }

    /* renamed from: h0 */
    public AbstractC68909e m103919h0(AbstractC34821j abstractC34821j) throws JsonMappingException {
        Collection<C68906b> collectionMo215289c;
        C60339d c60339dMo103885s = m121987D(abstractC34821j.m104054r()).mo103885s();
        InterfaceC68911g<?> interfaceC68911gMo103818d0 = m121997g().mo103818d0(this, c60339dMo103885s, abstractC34821j);
        if (interfaceC68911gMo103818d0 == null) {
            interfaceC68911gMo103818d0 = m122009t(abstractC34821j);
            collectionMo215289c = null;
            if (interfaceC68911gMo103818d0 == null) {
                return null;
            }
        } else {
            collectionMo215289c = m122027W().mo215289c(this, c60339dMo103885s);
        }
        return interfaceC68911gMo103818d0.mo215317h(this, abstractC34821j, collectionMo215289c);
    }

    /* renamed from: i0 */
    public C40603i m103920i0() {
        C40603i c40603i = this.f132365u;
        return c40603i == null ? C40603i.f158059g : c40603i;
    }

    /* renamed from: j0 */
    public final int m103921j0() {
        return this.f132366v;
    }

    /* renamed from: k0 */
    public final C77874l m103922k0() {
        return this.f132363s;
    }

    /* renamed from: l0 */
    public C1270o<AbstractC44140m> m103923l0() {
        return this.f132362r;
    }

    /* renamed from: m0 */
    public AbstractC6657h m103924m0(AbstractC6657h abstractC6657h) {
        int i14 = this.f132368x;
        if (i14 != 0) {
            abstractC6657h.mo28939o1(this.f132367w, i14);
        }
        int i15 = this.f132370z;
        if (i15 != 0) {
            abstractC6657h.mo28937n1(this.f132369y, i15);
        }
        return abstractC6657h;
    }

    /* renamed from: n0 */
    public AbstractC6657h m103925n0(AbstractC6657h abstractC6657h, InterfaceC6652c interfaceC6652c) {
        int i14 = this.f132368x;
        if (i14 != 0) {
            abstractC6657h.mo28939o1(this.f132367w, i14);
        }
        int i15 = this.f132370z;
        if (i15 != 0) {
            abstractC6657h.mo28937n1(this.f132369y, i15);
        }
        if (interfaceC6652c != null) {
            abstractC6657h.mo28944t1(interfaceC6652c);
        }
        return abstractC6657h;
    }

    /* renamed from: o0 */
    public AbstractC34814c m103926o0(AbstractC34821j abstractC34821j) {
        return m121999i().mo188551c(this, abstractC34821j, this);
    }

    /* renamed from: p0 */
    public AbstractC34814c m103927p0(AbstractC34821j abstractC34821j, AbstractC34814c abstractC34814c) {
        return m121999i().mo188552d(this, abstractC34821j, this, abstractC34814c);
    }

    /* renamed from: q0 */
    public AbstractC34814c m103928q0(AbstractC34821j abstractC34821j) {
        return m121999i().mo188550b(this, abstractC34821j, this);
    }

    /* renamed from: r0 */
    public final boolean m103929r0(EnumC34819h enumC34819h) {
        return (this.f132366v & enumC34819h.mo104015a()) != 0;
    }

    /* renamed from: s0 */
    public boolean m103930s0() {
        return this.f158094j != null ? !r0.m104193h() : m103929r0(EnumC34819h.UNWRAP_ROOT_VALUE);
    }

    /* renamed from: t0 */
    public C34817f m103931t0(EnumC34819h enumC34819h) {
        int iMo104015a = this.f132366v | enumC34819h.mo104015a();
        return iMo104015a == this.f132366v ? this : new C34817f(this, this.f158087d, iMo104015a, this.f132367w, this.f132368x, this.f132369y, this.f132370z);
    }

    @Override // kj3.AbstractC40608n
    /* renamed from: u0, reason: merged with bridge method [inline-methods] */
    public C34817f mo103914Z(AbstractC40604j abstractC40604j) {
        return abstractC40604j == this.f158096l ? this : new C34817f(this, abstractC40604j);
    }

    /* renamed from: v0 */
    public C34817f m103933v0(EnumC34819h enumC34819h) {
        int i14 = this.f132366v & (~enumC34819h.mo104015a());
        return i14 == this.f132366v ? this : new C34817f(this, this.f158087d, i14, this.f132367w, this.f132368x, this.f132369y, this.f132370z);
    }

    public C34817f(C34817f c34817f, long j14, int i14, int i15, int i16, int i17, int i18) {
        super(c34817f, j14);
        this.f132366v = i14;
        this.f132362r = c34817f.f132362r;
        this.f132363s = c34817f.f132363s;
        this.f132364t = c34817f.f132364t;
        this.f132365u = c34817f.f132365u;
        this.f132367w = i15;
        this.f132368x = i16;
        this.f132369y = i17;
        this.f132370z = i18;
    }

    public C34817f(C34817f c34817f, C40595a c40595a) {
        super(c34817f, c40595a);
        this.f132366v = c34817f.f132366v;
        this.f132362r = c34817f.f132362r;
        this.f132363s = c34817f.f132363s;
        this.f132364t = c34817f.f132364t;
        this.f132365u = c34817f.f132365u;
        this.f132367w = c34817f.f132367w;
        this.f132368x = c34817f.f132368x;
        this.f132369y = c34817f.f132369y;
        this.f132370z = c34817f.f132370z;
    }

    public C34817f(C34817f c34817f, AbstractC40604j abstractC40604j) {
        super(c34817f, abstractC40604j);
        this.f132366v = c34817f.f132366v;
        this.f132362r = c34817f.f132362r;
        this.f132363s = c34817f.f132363s;
        this.f132364t = c34817f.f132364t;
        this.f132365u = c34817f.f132365u;
        this.f132367w = c34817f.f132367w;
        this.f132368x = c34817f.f132368x;
        this.f132369y = c34817f.f132369y;
        this.f132370z = c34817f.f132370z;
    }
}
