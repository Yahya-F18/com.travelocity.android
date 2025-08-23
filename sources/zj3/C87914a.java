package zj3;

import ij3.AbstractC34821j;
import java.lang.reflect.Array;

/* compiled from: ArrayType.java */
/* renamed from: zj3.a */
/* loaded from: classes10.dex */
public final class C87914a extends AbstractC87926m {
    private static final long serialVersionUID = 1;

    /* renamed from: o */
    public final AbstractC34821j f363866o;

    /* renamed from: p */
    public final Object f363867p;

    public C87914a(AbstractC34821j abstractC34821j, C87927n c87927n, Object obj, Object obj2, Object obj3, boolean z14) {
        super(obj.getClass(), c87927n, null, null, abstractC34821j.hashCode(), obj2, obj3, z14);
        this.f363866o = abstractC34821j;
        this.f363867p = obj;
    }

    /* renamed from: c0 */
    public static C87914a m276504c0(AbstractC34821j abstractC34821j, C87927n c87927n) {
        return m276505d0(abstractC34821j, c87927n, null, null);
    }

    /* renamed from: d0 */
    public static C87914a m276505d0(AbstractC34821j abstractC34821j, C87927n c87927n, Object obj, Object obj2) {
        return new C87914a(abstractC34821j, c87927n, Array.newInstance(abstractC34821j.m104054r(), 0), obj, obj2, false);
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: A */
    public boolean mo104018A() {
        return false;
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: B */
    public boolean mo104019B() {
        return true;
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: D */
    public boolean mo104021D() {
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
        return null;
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: S */
    public AbstractC34821j mo104036S(AbstractC34821j abstractC34821j) throws NegativeArraySizeException {
        return new C87914a(abstractC34821j, this.f363900k, Array.newInstance(abstractC34821j.m104054r(), 0), this.f132417f, this.f132418g, this.f132419h);
    }

    /* renamed from: e0 */
    public Object[] m276506e0() {
        return (Object[]) this.f363867p;
    }

    @Override // ij3.AbstractC34821j
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass() == C87914a.class) {
            return this.f363866o.equals(((C87914a) obj).f363866o);
        }
        return false;
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: f0, reason: merged with bridge method [inline-methods] */
    public C87914a mo104037T(Object obj) {
        return obj == this.f363866o.m104057u() ? this : new C87914a(this.f363866o.mo104041X(obj), this.f363900k, this.f363867p, this.f132417f, this.f132418g, this.f132419h);
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: g0, reason: merged with bridge method [inline-methods] */
    public C87914a mo104038U(Object obj) {
        return obj == this.f363866o.m104058v() ? this : new C87914a(this.f363866o.mo104042Y(obj), this.f363900k, this.f363867p, this.f132417f, this.f132418g, this.f132419h);
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: h0, reason: merged with bridge method [inline-methods] */
    public C87914a mo104040W() {
        return this.f132419h ? this : new C87914a(this.f363866o.mo104040W(), this.f363900k, this.f363867p, this.f132417f, this.f132418g, true);
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: i */
    public AbstractC34821j mo104048i() {
        return this.f363866o;
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: i0, reason: merged with bridge method [inline-methods] */
    public C87914a mo104041X(Object obj) {
        return obj == this.f132418g ? this : new C87914a(this.f363866o, this.f363900k, this.f363867p, this.f132417f, obj, this.f132419h);
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: j0, reason: merged with bridge method [inline-methods] */
    public C87914a mo104042Y(Object obj) {
        return obj == this.f132417f ? this : new C87914a(this.f363866o, this.f363900k, this.f363867p, obj, this.f132418g, this.f132419h);
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: m */
    public StringBuilder mo104049m(StringBuilder sb4) {
        sb4.append('[');
        return this.f363866o.mo104049m(sb4);
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: o */
    public StringBuilder mo104051o(StringBuilder sb4) {
        sb4.append('[');
        return this.f363866o.mo104051o(sb4);
    }

    @Override // ij3.AbstractC34821j
    public String toString() {
        return "[array type, component type: " + this.f363866o + "]";
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: x */
    public boolean mo104060x() {
        return this.f363866o.mo104060x();
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: y */
    public boolean mo104061y() {
        return super.mo104061y() || this.f363866o.mo104061y();
    }
}
