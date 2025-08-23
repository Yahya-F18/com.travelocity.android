package zj3;

import ij3.AbstractC34821j;

/* compiled from: MapType.java */
/* renamed from: zj3.h */
/* loaded from: classes10.dex */
public final class C87921h extends C87920g {
    private static final long serialVersionUID = 1;

    public C87921h(Class<?> cls, C87927n c87927n, AbstractC34821j abstractC34821j, AbstractC34821j[] abstractC34821jArr, AbstractC34821j abstractC34821j2, AbstractC34821j abstractC34821j3, Object obj, Object obj2, boolean z14) {
        super(cls, c87927n, abstractC34821j, abstractC34821jArr, abstractC34821j2, abstractC34821j3, obj, obj2, z14);
    }

    /* renamed from: j0 */
    public static C87921h m276537j0(Class<?> cls, C87927n c87927n, AbstractC34821j abstractC34821j, AbstractC34821j[] abstractC34821jArr, AbstractC34821j abstractC34821j2, AbstractC34821j abstractC34821j3) {
        return new C87921h(cls, c87927n, abstractC34821j, abstractC34821jArr, abstractC34821j2, abstractC34821j3, null, null, false);
    }

    @Override // zj3.C87920g, ij3.AbstractC34821j
    /* renamed from: Q */
    public AbstractC34821j mo104034Q(Class<?> cls, C87927n c87927n, AbstractC34821j abstractC34821j, AbstractC34821j[] abstractC34821jArr) {
        return new C87921h(cls, c87927n, abstractC34821j, abstractC34821jArr, this.f363889o, this.f363890p, this.f132417f, this.f132418g, this.f132419h);
    }

    @Override // zj3.C87920g, ij3.AbstractC34821j
    /* renamed from: S */
    public AbstractC34821j mo104036S(AbstractC34821j abstractC34821j) {
        return this.f363890p == abstractC34821j ? this : new C87921h(this.f132415d, this.f363900k, this.f363898i, this.f363899j, this.f363889o, abstractC34821j, this.f132417f, this.f132418g, this.f132419h);
    }

    @Override // zj3.C87920g
    /* renamed from: k0, reason: merged with bridge method [inline-methods] */
    public C87921h mo104037T(Object obj) {
        return new C87921h(this.f132415d, this.f363900k, this.f363898i, this.f363899j, this.f363889o, this.f363890p.mo104041X(obj), this.f132417f, this.f132418g, this.f132419h);
    }

    @Override // zj3.C87920g
    /* renamed from: l0, reason: merged with bridge method [inline-methods] */
    public C87921h mo104038U(Object obj) {
        return new C87921h(this.f132415d, this.f363900k, this.f363898i, this.f363899j, this.f363889o, this.f363890p.mo104042Y(obj), this.f132417f, this.f132418g, this.f132419h);
    }

    @Override // zj3.C87920g
    /* renamed from: m0, reason: merged with bridge method [inline-methods] */
    public C87921h mo276532e0(AbstractC34821j abstractC34821j) {
        return abstractC34821j == this.f363889o ? this : new C87921h(this.f132415d, this.f363900k, this.f363898i, this.f363899j, abstractC34821j, this.f363890p, this.f132417f, this.f132418g, this.f132419h);
    }

    @Override // zj3.C87920g
    /* renamed from: n0, reason: merged with bridge method [inline-methods] */
    public C87921h mo276533f0(Object obj) {
        return new C87921h(this.f132415d, this.f363900k, this.f363898i, this.f363899j, this.f363889o.mo104042Y(obj), this.f363890p, this.f132417f, this.f132418g, this.f132419h);
    }

    @Override // zj3.C87920g
    /* renamed from: o0, reason: merged with bridge method [inline-methods] */
    public C87921h mo104040W() {
        return this.f132419h ? this : new C87921h(this.f132415d, this.f363900k, this.f363898i, this.f363899j, this.f363889o.mo104040W(), this.f363890p.mo104040W(), this.f132417f, this.f132418g, true);
    }

    @Override // zj3.C87920g
    /* renamed from: p0, reason: merged with bridge method [inline-methods] */
    public C87921h mo104041X(Object obj) {
        return new C87921h(this.f132415d, this.f363900k, this.f363898i, this.f363899j, this.f363889o, this.f363890p, this.f132417f, obj, this.f132419h);
    }

    @Override // zj3.C87920g
    /* renamed from: q0, reason: merged with bridge method [inline-methods] */
    public C87921h mo104042Y(Object obj) {
        return new C87921h(this.f132415d, this.f363900k, this.f363898i, this.f363899j, this.f363889o, this.f363890p, obj, this.f132418g, this.f132419h);
    }

    @Override // zj3.C87920g, ij3.AbstractC34821j
    public String toString() {
        return "[map type; class " + this.f132415d.getName() + ", " + this.f363889o + " -> " + this.f363890p + "]";
    }
}
