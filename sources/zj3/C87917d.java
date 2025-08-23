package zj3;

import ij3.AbstractC34821j;

/* compiled from: CollectionLikeType.java */
/* renamed from: zj3.d */
/* loaded from: classes10.dex */
public class C87917d extends AbstractC87926m {
    private static final long serialVersionUID = 1;

    /* renamed from: o */
    public final AbstractC34821j f363874o;

    public C87917d(Class<?> cls, C87927n c87927n, AbstractC34821j abstractC34821j, AbstractC34821j[] abstractC34821jArr, AbstractC34821j abstractC34821j2, Object obj, Object obj2, boolean z14) {
        super(cls, c87927n, abstractC34821j, abstractC34821jArr, abstractC34821j2.hashCode(), obj, obj2, z14);
        this.f363874o = abstractC34821j2;
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: C */
    public boolean mo104020C() {
        return true;
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: E */
    public boolean mo104022E() {
        return true;
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: Q */
    public AbstractC34821j mo104034Q(Class<?> cls, C87927n c87927n, AbstractC34821j abstractC34821j, AbstractC34821j[] abstractC34821jArr) {
        return new C87917d(cls, c87927n, abstractC34821j, abstractC34821jArr, this.f363874o, this.f132417f, this.f132418g, this.f132419h);
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: S */
    public AbstractC34821j mo104036S(AbstractC34821j abstractC34821j) {
        return this.f363874o == abstractC34821j ? this : new C87917d(this.f132415d, this.f363900k, this.f363898i, this.f363899j, abstractC34821j, this.f132417f, this.f132418g, this.f132419h);
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: V */
    public AbstractC34821j mo104039V(AbstractC34821j abstractC34821j) {
        AbstractC34821j abstractC34821jMo104039V;
        AbstractC34821j abstractC34821jMo104039V2 = super.mo104039V(abstractC34821j);
        AbstractC34821j abstractC34821jMo104048i = abstractC34821j.mo104048i();
        return (abstractC34821jMo104048i == null || (abstractC34821jMo104039V = this.f363874o.mo104039V(abstractC34821jMo104048i)) == this.f363874o) ? abstractC34821jMo104039V2 : abstractC34821jMo104039V2.mo104036S(abstractC34821jMo104039V);
    }

    @Override // zj3.AbstractC87926m
    /* renamed from: b0 */
    public String mo276518b0() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.f132415d.getName());
        if (this.f363874o != null && m276562a0(1)) {
            sb4.append('<');
            sb4.append(this.f363874o.mo49470c());
            sb4.append('>');
        }
        return sb4.toString();
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: c0, reason: merged with bridge method [inline-methods] */
    public C87917d mo104037T(Object obj) {
        return new C87917d(this.f132415d, this.f363900k, this.f363898i, this.f363899j, this.f363874o.mo104041X(obj), this.f132417f, this.f132418g, this.f132419h);
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: d0, reason: merged with bridge method [inline-methods] */
    public C87917d mo104038U(Object obj) {
        return new C87917d(this.f132415d, this.f363900k, this.f363898i, this.f363899j, this.f363874o.mo104042Y(obj), this.f132417f, this.f132418g, this.f132419h);
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: e0, reason: merged with bridge method [inline-methods] */
    public C87917d mo104040W() {
        return this.f132419h ? this : new C87917d(this.f132415d, this.f363900k, this.f363898i, this.f363899j, this.f363874o.mo104040W(), this.f132417f, this.f132418g, true);
    }

    @Override // ij3.AbstractC34821j
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        C87917d c87917d = (C87917d) obj;
        return this.f132415d == c87917d.f132415d && this.f363874o.equals(c87917d.f363874o);
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: f0, reason: merged with bridge method [inline-methods] */
    public C87917d mo104041X(Object obj) {
        return new C87917d(this.f132415d, this.f363900k, this.f363898i, this.f363899j, this.f363874o, this.f132417f, obj, this.f132419h);
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: g0, reason: merged with bridge method [inline-methods] */
    public C87917d mo104042Y(Object obj) {
        return new C87917d(this.f132415d, this.f363900k, this.f363898i, this.f363899j, this.f363874o, obj, this.f132418g, this.f132419h);
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: i */
    public AbstractC34821j mo104048i() {
        return this.f363874o;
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
        this.f363874o.mo104051o(sb4);
        sb4.append(">;");
        return sb4;
    }

    @Override // ij3.AbstractC34821j
    public String toString() {
        return "[collection-like type; class " + this.f132415d.getName() + ", contains " + this.f363874o + "]";
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: y */
    public boolean mo104061y() {
        return super.mo104061y() || this.f363874o.mo104061y();
    }
}
