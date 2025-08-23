package zj3;

import ij3.AbstractC34821j;

/* compiled from: SimpleType.java */
/* renamed from: zj3.l */
/* loaded from: classes10.dex */
public class C87925l extends AbstractC87926m {
    private static final long serialVersionUID = 1;

    public C87925l(Class<?> cls) {
        this(cls, C87927n.m276570i(), null, null);
    }

    /* renamed from: c0 */
    public static C87925l m276560c0(Class<?> cls) {
        return new C87925l(cls, null, null, null, null, null, false);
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

    @Override // ij3.AbstractC34821j
    /* renamed from: S */
    public AbstractC34821j mo104036S(AbstractC34821j abstractC34821j) {
        throw new IllegalArgumentException("Simple types have no content types; cannot call withContentType()");
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: T */
    public AbstractC34821j mo104037T(Object obj) {
        throw new IllegalArgumentException("Simple types have no content types; cannot call withContenTypeHandler()");
    }

    @Override // zj3.AbstractC87926m
    /* renamed from: b0 */
    public String mo276518b0() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.f132415d.getName());
        int iM276577p = this.f363900k.m276577p();
        if (iM276577p > 0 && m276562a0(iM276577p)) {
            sb4.append('<');
            for (int i14 = 0; i14 < iM276577p; i14++) {
                AbstractC34821j abstractC34821jMo104043d = mo104043d(i14);
                if (i14 > 0) {
                    sb4.append(',');
                }
                sb4.append(abstractC34821jMo104043d.mo49470c());
            }
            sb4.append('>');
        }
        return sb4.toString();
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: d0, reason: merged with bridge method [inline-methods] */
    public C87925l mo104038U(Object obj) {
        throw new IllegalArgumentException("Simple types have no content types; cannot call withContenValueHandler()");
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: e0, reason: merged with bridge method [inline-methods] */
    public C87925l mo104040W() {
        return this.f132419h ? this : new C87925l(this.f132415d, this.f363900k, this.f363898i, this.f363899j, this.f132417f, this.f132418g, true);
    }

    @Override // ij3.AbstractC34821j
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        C87925l c87925l = (C87925l) obj;
        if (c87925l.f132415d != this.f132415d) {
            return false;
        }
        return this.f363900k.equals(c87925l.f363900k);
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: f0, reason: merged with bridge method [inline-methods] */
    public C87925l mo104041X(Object obj) {
        return this.f132418g == obj ? this : new C87925l(this.f132415d, this.f363900k, this.f363898i, this.f363899j, this.f132417f, obj, this.f132419h);
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: g0, reason: merged with bridge method [inline-methods] */
    public C87925l mo104042Y(Object obj) {
        return obj == this.f132417f ? this : new C87925l(this.f132415d, this.f363900k, this.f363898i, this.f363899j, obj, this.f132418g, this.f132419h);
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
        int iM276577p = this.f363900k.m276577p();
        if (iM276577p > 0) {
            sb4.append('<');
            for (int i14 = 0; i14 < iM276577p; i14++) {
                sb4 = mo104043d(i14).mo104051o(sb4);
            }
            sb4.append('>');
        }
        sb4.append(';');
        return sb4;
    }

    @Override // ij3.AbstractC34821j
    public String toString() {
        StringBuilder sb4 = new StringBuilder(40);
        sb4.append("[simple type, class ");
        sb4.append(mo276518b0());
        sb4.append(']');
        return sb4.toString();
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: w */
    public boolean mo104059w() {
        return false;
    }

    public C87925l(Class<?> cls, C87927n c87927n, AbstractC34821j abstractC34821j, AbstractC34821j[] abstractC34821jArr) {
        this(cls, c87927n, abstractC34821j, abstractC34821jArr, null, null, false);
    }

    public C87925l(Class<?> cls, C87927n c87927n, AbstractC34821j abstractC34821j, AbstractC34821j[] abstractC34821jArr, Object obj, Object obj2, boolean z14) {
        super(cls, c87927n, abstractC34821j, abstractC34821jArr, 0, obj, obj2, z14);
    }

    public C87925l(Class<?> cls, C87927n c87927n, AbstractC34821j abstractC34821j, AbstractC34821j[] abstractC34821jArr, int i14, Object obj, Object obj2, boolean z14) {
        super(cls, c87927n, abstractC34821j, abstractC34821jArr, i14, obj, obj2, z14);
    }
}
