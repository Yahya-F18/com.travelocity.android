package zj3;

import ij3.AbstractC34821j;

/* compiled from: ResolvedRecursiveType.java */
/* renamed from: zj3.k */
/* loaded from: classes10.dex */
public class C87924k extends AbstractC87926m {
    private static final long serialVersionUID = 1;

    /* renamed from: o */
    public AbstractC34821j f363895o;

    public C87924k(Class<?> cls, C87927n c87927n) {
        super(cls, c87927n, null, null, 0, null, null, false);
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: E */
    public boolean mo104022E() {
        return false;
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: Q */
    public AbstractC34821j mo104034Q(Class<?> cls, C87927n c87927n, AbstractC34821j abstractC34821j, AbstractC34821j[] abstractC34821jArr) {
        return null;
    }

    /* renamed from: c0 */
    public AbstractC34821j m276558c0() {
        return this.f363895o;
    }

    /* renamed from: d0 */
    public void m276559d0(AbstractC34821j abstractC34821j) {
        if (this.f363895o == null) {
            this.f363895o = abstractC34821j;
            return;
        }
        throw new IllegalStateException("Trying to re-set self reference; old value = " + this.f363895o + ", new = " + abstractC34821j);
    }

    @Override // ij3.AbstractC34821j
    public boolean equals(Object obj) {
        return obj == this;
    }

    @Override // zj3.AbstractC87926m, ij3.AbstractC34821j
    /* renamed from: h */
    public C87927n mo104047h() {
        AbstractC34821j abstractC34821j = this.f363895o;
        return abstractC34821j != null ? abstractC34821j.mo104047h() : super.mo104047h();
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: m */
    public StringBuilder mo104049m(StringBuilder sb4) {
        AbstractC34821j abstractC34821j = this.f363895o;
        return abstractC34821j != null ? abstractC34821j.mo104049m(sb4) : sb4;
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: o */
    public StringBuilder mo104051o(StringBuilder sb4) {
        AbstractC34821j abstractC34821j = this.f363895o;
        if (abstractC34821j != null) {
            return abstractC34821j.mo104049m(sb4);
        }
        sb4.append("?");
        return sb4;
    }

    @Override // zj3.AbstractC87926m, ij3.AbstractC34821j
    /* renamed from: t */
    public AbstractC34821j mo104056t() {
        AbstractC34821j abstractC34821j = this.f363895o;
        return abstractC34821j != null ? abstractC34821j.mo104056t() : super.mo104056t();
    }

    @Override // ij3.AbstractC34821j
    public String toString() {
        StringBuilder sb4 = new StringBuilder(40);
        sb4.append("[recursive type; ");
        AbstractC34821j abstractC34821j = this.f363895o;
        if (abstractC34821j == null) {
            sb4.append("UNRESOLVED");
        } else {
            sb4.append(abstractC34821j.m104054r().getName());
        }
        return sb4.toString();
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: W */
    public AbstractC34821j mo104040W() {
        return this;
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: S */
    public AbstractC34821j mo104036S(AbstractC34821j abstractC34821j) {
        return this;
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: T */
    public AbstractC34821j mo104037T(Object obj) {
        return this;
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: U */
    public AbstractC34821j mo104038U(Object obj) {
        return this;
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: X */
    public AbstractC34821j mo104041X(Object obj) {
        return this;
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: Y */
    public AbstractC34821j mo104042Y(Object obj) {
        return this;
    }
}
