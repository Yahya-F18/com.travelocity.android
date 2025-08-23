package zj3;

import ij3.AbstractC34821j;

/* compiled from: MapLikeType.java */
/* renamed from: zj3.g */
/* loaded from: classes10.dex */
public class C87920g extends AbstractC87926m {
    private static final long serialVersionUID = 1;

    /* renamed from: o */
    public final AbstractC34821j f363889o;

    /* renamed from: p */
    public final AbstractC34821j f363890p;

    public C87920g(Class<?> cls, C87927n c87927n, AbstractC34821j abstractC34821j, AbstractC34821j[] abstractC34821jArr, AbstractC34821j abstractC34821j2, AbstractC34821j abstractC34821j3, Object obj, Object obj2, boolean z14) {
        super(cls, c87927n, abstractC34821j, abstractC34821jArr, abstractC34821j2.hashCode() ^ abstractC34821j3.hashCode(), obj, obj2, z14);
        this.f363889o = abstractC34821j2;
        this.f363890p = abstractC34821j3;
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: E */
    public boolean mo104022E() {
        return true;
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: K */
    public boolean mo104028K() {
        return true;
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: Q */
    public AbstractC34821j mo104034Q(Class<?> cls, C87927n c87927n, AbstractC34821j abstractC34821j, AbstractC34821j[] abstractC34821jArr) {
        return new C87920g(cls, c87927n, abstractC34821j, abstractC34821jArr, this.f363889o, this.f363890p, this.f132417f, this.f132418g, this.f132419h);
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: S */
    public AbstractC34821j mo104036S(AbstractC34821j abstractC34821j) {
        return this.f363890p == abstractC34821j ? this : new C87920g(this.f132415d, this.f363900k, this.f363898i, this.f363899j, this.f363889o, abstractC34821j, this.f132417f, this.f132418g, this.f132419h);
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: V */
    public AbstractC34821j mo104039V(AbstractC34821j abstractC34821j) {
        AbstractC34821j abstractC34821jMo104039V;
        AbstractC34821j abstractC34821jMo104039V2;
        AbstractC34821j abstractC34821jMo104039V3 = super.mo104039V(abstractC34821j);
        AbstractC34821j abstractC34821jMo104053q = abstractC34821j.mo104053q();
        if ((abstractC34821jMo104039V3 instanceof C87920g) && abstractC34821jMo104053q != null && (abstractC34821jMo104039V2 = this.f363889o.mo104039V(abstractC34821jMo104053q)) != this.f363889o) {
            abstractC34821jMo104039V3 = ((C87920g) abstractC34821jMo104039V3).mo276532e0(abstractC34821jMo104039V2);
        }
        AbstractC34821j abstractC34821jMo104048i = abstractC34821j.mo104048i();
        return (abstractC34821jMo104048i == null || (abstractC34821jMo104039V = this.f363890p.mo104039V(abstractC34821jMo104048i)) == this.f363890p) ? abstractC34821jMo104039V3 : abstractC34821jMo104039V3.mo104036S(abstractC34821jMo104039V);
    }

    @Override // zj3.AbstractC87926m
    /* renamed from: b0 */
    public String mo276518b0() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.f132415d.getName());
        if (this.f363889o != null && m276562a0(2)) {
            sb4.append('<');
            sb4.append(this.f363889o.mo49470c());
            sb4.append(',');
            sb4.append(this.f363890p.mo49470c());
            sb4.append('>');
        }
        return sb4.toString();
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: c0, reason: merged with bridge method [inline-methods] */
    public C87920g mo104037T(Object obj) {
        return new C87920g(this.f132415d, this.f363900k, this.f363898i, this.f363899j, this.f363889o, this.f363890p.mo104041X(obj), this.f132417f, this.f132418g, this.f132419h);
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: d0, reason: merged with bridge method [inline-methods] */
    public C87920g mo104038U(Object obj) {
        return new C87920g(this.f132415d, this.f363900k, this.f363898i, this.f363899j, this.f363889o, this.f363890p.mo104042Y(obj), this.f132417f, this.f132418g, this.f132419h);
    }

    /* renamed from: e0 */
    public C87920g mo276532e0(AbstractC34821j abstractC34821j) {
        return abstractC34821j == this.f363889o ? this : new C87920g(this.f132415d, this.f363900k, this.f363898i, this.f363899j, abstractC34821j, this.f363890p, this.f132417f, this.f132418g, this.f132419h);
    }

    @Override // ij3.AbstractC34821j
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        C87920g c87920g = (C87920g) obj;
        return this.f132415d == c87920g.f132415d && this.f363889o.equals(c87920g.f363889o) && this.f363890p.equals(c87920g.f363890p);
    }

    /* renamed from: f0 */
    public C87920g mo276533f0(Object obj) {
        return new C87920g(this.f132415d, this.f363900k, this.f363898i, this.f363899j, this.f363889o.mo104042Y(obj), this.f363890p, this.f132417f, this.f132418g, this.f132419h);
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: g0, reason: merged with bridge method [inline-methods] */
    public C87920g mo104040W() {
        return this.f132419h ? this : new C87920g(this.f132415d, this.f363900k, this.f363898i, this.f363899j, this.f363889o, this.f363890p.mo104040W(), this.f132417f, this.f132418g, true);
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: h0, reason: merged with bridge method [inline-methods] */
    public C87920g mo104041X(Object obj) {
        return new C87920g(this.f132415d, this.f363900k, this.f363898i, this.f363899j, this.f363889o, this.f363890p, this.f132417f, obj, this.f132419h);
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: i */
    public AbstractC34821j mo104048i() {
        return this.f363890p;
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: i0, reason: merged with bridge method [inline-methods] */
    public C87920g mo104042Y(Object obj) {
        return new C87920g(this.f132415d, this.f363900k, this.f363898i, this.f363899j, this.f363889o, this.f363890p, obj, this.f132418g, this.f132419h);
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: m */
    public StringBuilder mo104049m(StringBuilder sb4) {
        return AbstractC87926m.m276561Z(this.f132415d, sb4, true);
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: o */
    public StringBuilder mo104051o(StringBuilder sb4) {
        AbstractC87926m.m276561Z(this.f132415d, sb4, false);
        sb4.append('<');
        this.f363889o.mo104051o(sb4);
        this.f363890p.mo104051o(sb4);
        sb4.append(">;");
        return sb4;
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: q */
    public AbstractC34821j mo104053q() {
        return this.f363889o;
    }

    @Override // ij3.AbstractC34821j
    public String toString() {
        return String.format("[map-like type; class %s, %s -> %s]", this.f132415d.getName(), this.f363889o, this.f363890p);
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: y */
    public boolean mo104061y() {
        return super.mo104061y() || this.f363890p.mo104061y() || this.f363889o.mo104061y();
    }
}
