package zj3;

import ij3.AbstractC34821j;
import java.util.Objects;

/* compiled from: ReferenceType.java */
/* renamed from: zj3.j */
/* loaded from: classes10.dex */
public class C87923j extends C87925l {
    private static final long serialVersionUID = 1;

    /* renamed from: o */
    public final AbstractC34821j f363893o;

    /* renamed from: p */
    public final AbstractC34821j f363894p;

    public C87923j(Class<?> cls, C87927n c87927n, AbstractC34821j abstractC34821j, AbstractC34821j[] abstractC34821jArr, AbstractC34821j abstractC34821j2, AbstractC34821j abstractC34821j3, Object obj, Object obj2, boolean z14) {
        super(cls, c87927n, abstractC34821j, abstractC34821jArr, Objects.hashCode(abstractC34821j2), obj, obj2, z14);
        this.f363893o = abstractC34821j2;
        this.f363894p = abstractC34821j3 == null ? this : abstractC34821j3;
    }

    /* renamed from: h0 */
    public static C87923j m276548h0(Class<?> cls, C87927n c87927n, AbstractC34821j abstractC34821j, AbstractC34821j[] abstractC34821jArr, AbstractC34821j abstractC34821j2) {
        return new C87923j(cls, c87927n, abstractC34821j, abstractC34821jArr, abstractC34821j2, null, null, null, false);
    }

    @Override // zj3.C87925l, ij3.AbstractC34821j
    /* renamed from: Q */
    public AbstractC34821j mo104034Q(Class<?> cls, C87927n c87927n, AbstractC34821j abstractC34821j, AbstractC34821j[] abstractC34821jArr) {
        return new C87923j(cls, this.f363900k, abstractC34821j, abstractC34821jArr, this.f363893o, this.f363894p, this.f132417f, this.f132418g, this.f132419h);
    }

    @Override // zj3.C87925l, ij3.AbstractC34821j
    /* renamed from: S */
    public AbstractC34821j mo104036S(AbstractC34821j abstractC34821j) {
        return this.f363893o == abstractC34821j ? this : new C87923j(this.f132415d, this.f363900k, this.f363898i, this.f363899j, abstractC34821j, this.f363894p, this.f132417f, this.f132418g, this.f132419h);
    }

    @Override // com.fasterxml.jackson.core.type.AbstractC18754a
    /* renamed from: b */
    public boolean mo49469b() {
        return true;
    }

    @Override // zj3.C87925l, zj3.AbstractC87926m
    /* renamed from: b0 */
    public String mo276518b0() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.f132415d.getName());
        if (this.f363893o != null && m276562a0(1)) {
            sb4.append('<');
            sb4.append(this.f363893o.mo49470c());
            sb4.append('>');
        }
        return sb4.toString();
    }

    @Override // zj3.C87925l, ij3.AbstractC34821j
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        C87923j c87923j = (C87923j) obj;
        if (c87923j.f132415d != this.f132415d) {
            return false;
        }
        return this.f363893o.equals(c87923j.f363893o);
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: i */
    public AbstractC34821j mo104048i() {
        return this.f363893o;
    }

    @Override // zj3.C87925l, ij3.AbstractC34821j
    /* renamed from: i0, reason: merged with bridge method [inline-methods] */
    public C87923j mo104037T(Object obj) {
        return obj == this.f363893o.m104057u() ? this : new C87923j(this.f132415d, this.f363900k, this.f363898i, this.f363899j, this.f363893o.mo104041X(obj), this.f363894p, this.f132417f, this.f132418g, this.f132419h);
    }

    @Override // zj3.C87925l
    /* renamed from: j0, reason: merged with bridge method [inline-methods] */
    public C87923j mo104038U(Object obj) {
        if (obj == this.f363893o.m104058v()) {
            return this;
        }
        return new C87923j(this.f132415d, this.f363900k, this.f363898i, this.f363899j, this.f363893o.mo104042Y(obj), this.f363894p, this.f132417f, this.f132418g, this.f132419h);
    }

    @Override // zj3.C87925l
    /* renamed from: k0, reason: merged with bridge method [inline-methods] */
    public C87923j mo104040W() {
        return this.f132419h ? this : new C87923j(this.f132415d, this.f363900k, this.f363898i, this.f363899j, this.f363893o.mo104040W(), this.f363894p, this.f132417f, this.f132418g, true);
    }

    @Override // zj3.C87925l
    /* renamed from: l0, reason: merged with bridge method [inline-methods] */
    public C87923j mo104041X(Object obj) {
        return obj == this.f132418g ? this : new C87923j(this.f132415d, this.f363900k, this.f363898i, this.f363899j, this.f363893o, this.f363894p, this.f132417f, obj, this.f132419h);
    }

    @Override // zj3.C87925l, ij3.AbstractC34821j
    /* renamed from: m */
    public StringBuilder mo104049m(StringBuilder sb4) {
        return AbstractC87926m.m276561Z(this.f132415d, sb4, true);
    }

    @Override // zj3.C87925l
    /* renamed from: m0, reason: merged with bridge method [inline-methods] */
    public C87923j mo104042Y(Object obj) {
        return obj == this.f132417f ? this : new C87923j(this.f132415d, this.f363900k, this.f363898i, this.f363899j, this.f363893o, this.f363894p, obj, this.f132418g, this.f132419h);
    }

    @Override // zj3.C87925l, ij3.AbstractC34821j
    /* renamed from: o */
    public StringBuilder mo104051o(StringBuilder sb4) {
        AbstractC87926m.m276561Z(this.f132415d, sb4, false);
        sb4.append('<');
        StringBuilder sbMo104051o = this.f363893o.mo104051o(sb4);
        sbMo104051o.append(">;");
        return sbMo104051o;
    }

    @Override // ij3.AbstractC34821j, com.fasterxml.jackson.core.type.AbstractC18754a
    /* renamed from: s */
    public AbstractC34821j mo49468a() {
        return this.f363893o;
    }

    @Override // zj3.C87925l, ij3.AbstractC34821j
    public String toString() {
        StringBuilder sb4 = new StringBuilder(40);
        sb4.append("[reference type, class ");
        sb4.append(mo276518b0());
        sb4.append('<');
        sb4.append(this.f363893o);
        sb4.append('>');
        sb4.append(']');
        return sb4.toString();
    }

    @Override // zj3.C87925l, ij3.AbstractC34821j
    /* renamed from: w */
    public boolean mo104059w() {
        return true;
    }
}
