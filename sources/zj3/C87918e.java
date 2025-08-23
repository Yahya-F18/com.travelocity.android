package zj3;

import ij3.AbstractC34821j;

/* compiled from: CollectionType.java */
/* renamed from: zj3.e */
/* loaded from: classes10.dex */
public final class C87918e extends C87917d {
    private static final long serialVersionUID = 1;

    public C87918e(Class<?> cls, C87927n c87927n, AbstractC34821j abstractC34821j, AbstractC34821j[] abstractC34821jArr, AbstractC34821j abstractC34821j2, Object obj, Object obj2, boolean z14) {
        super(cls, c87927n, abstractC34821j, abstractC34821jArr, abstractC34821j2, obj, obj2, z14);
    }

    /* renamed from: h0 */
    public static C87918e m276524h0(Class<?> cls, C87927n c87927n, AbstractC34821j abstractC34821j, AbstractC34821j[] abstractC34821jArr, AbstractC34821j abstractC34821j2) {
        return new C87918e(cls, c87927n, abstractC34821j, abstractC34821jArr, abstractC34821j2, null, null, false);
    }

    @Override // zj3.C87917d, ij3.AbstractC34821j
    /* renamed from: Q */
    public AbstractC34821j mo104034Q(Class<?> cls, C87927n c87927n, AbstractC34821j abstractC34821j, AbstractC34821j[] abstractC34821jArr) {
        return new C87918e(cls, c87927n, abstractC34821j, abstractC34821jArr, this.f363874o, this.f132417f, this.f132418g, this.f132419h);
    }

    @Override // zj3.C87917d, ij3.AbstractC34821j
    /* renamed from: S */
    public AbstractC34821j mo104036S(AbstractC34821j abstractC34821j) {
        return this.f363874o == abstractC34821j ? this : new C87918e(this.f132415d, this.f363900k, this.f363898i, this.f363899j, abstractC34821j, this.f132417f, this.f132418g, this.f132419h);
    }

    @Override // zj3.C87917d
    /* renamed from: i0, reason: merged with bridge method [inline-methods] */
    public C87918e mo104037T(Object obj) {
        return new C87918e(this.f132415d, this.f363900k, this.f363898i, this.f363899j, this.f363874o.mo104041X(obj), this.f132417f, this.f132418g, this.f132419h);
    }

    @Override // zj3.C87917d
    /* renamed from: j0, reason: merged with bridge method [inline-methods] */
    public C87918e mo104038U(Object obj) {
        return new C87918e(this.f132415d, this.f363900k, this.f363898i, this.f363899j, this.f363874o.mo104042Y(obj), this.f132417f, this.f132418g, this.f132419h);
    }

    @Override // zj3.C87917d
    /* renamed from: k0, reason: merged with bridge method [inline-methods] */
    public C87918e mo104040W() {
        return this.f132419h ? this : new C87918e(this.f132415d, this.f363900k, this.f363898i, this.f363899j, this.f363874o.mo104040W(), this.f132417f, this.f132418g, true);
    }

    @Override // zj3.C87917d
    /* renamed from: l0, reason: merged with bridge method [inline-methods] */
    public C87918e mo104041X(Object obj) {
        return new C87918e(this.f132415d, this.f363900k, this.f363898i, this.f363899j, this.f363874o, this.f132417f, obj, this.f132419h);
    }

    @Override // zj3.C87917d
    /* renamed from: m0, reason: merged with bridge method [inline-methods] */
    public C87918e mo104042Y(Object obj) {
        return new C87918e(this.f132415d, this.f363900k, this.f363898i, this.f363899j, this.f363874o, obj, this.f132418g, this.f132419h);
    }

    @Override // zj3.C87917d, ij3.AbstractC34821j
    public String toString() {
        return "[collection type; class " + this.f132415d.getName() + ", contains " + this.f363874o + "]";
    }
}
