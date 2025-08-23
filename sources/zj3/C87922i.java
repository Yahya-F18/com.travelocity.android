package zj3;

import ij3.AbstractC34821j;

/* compiled from: PlaceholderForType.java */
/* renamed from: zj3.i */
/* loaded from: classes10.dex */
public class C87922i extends AbstractC87926m {
    private static final long serialVersionUID = 1;

    /* renamed from: o */
    public final int f363891o;

    /* renamed from: p */
    public AbstractC34821j f363892p;

    public C87922i(int i14) {
        super(Object.class, C87927n.m276570i(), C87928o.m276583Q(), null, 1, null, null, false);
        this.f363891o = i14;
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: E */
    public boolean mo104022E() {
        return false;
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: Q */
    public AbstractC34821j mo104034Q(Class<?> cls, C87927n c87927n, AbstractC34821j abstractC34821j, AbstractC34821j[] abstractC34821jArr) {
        return (AbstractC34821j) m276545c0();
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: S */
    public AbstractC34821j mo104036S(AbstractC34821j abstractC34821j) {
        return (AbstractC34821j) m276545c0();
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: T */
    public AbstractC34821j mo104037T(Object obj) {
        return (AbstractC34821j) m276545c0();
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: U */
    public AbstractC34821j mo104038U(Object obj) {
        return (AbstractC34821j) m276545c0();
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: W */
    public AbstractC34821j mo104040W() {
        return (AbstractC34821j) m276545c0();
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: X */
    public AbstractC34821j mo104041X(Object obj) {
        return (AbstractC34821j) m276545c0();
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: Y */
    public AbstractC34821j mo104042Y(Object obj) {
        return (AbstractC34821j) m276545c0();
    }

    @Override // zj3.AbstractC87926m
    /* renamed from: b0 */
    public String mo276518b0() {
        return toString();
    }

    /* renamed from: c0 */
    public final <T> T m276545c0() {
        throw new UnsupportedOperationException("Operation should not be attempted on " + getClass().getName());
    }

    /* renamed from: d0 */
    public AbstractC34821j m276546d0() {
        return this.f363892p;
    }

    /* renamed from: e0 */
    public void m276547e0(AbstractC34821j abstractC34821j) {
        this.f363892p = abstractC34821j;
    }

    @Override // ij3.AbstractC34821j
    public boolean equals(Object obj) {
        return obj == this;
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: m */
    public StringBuilder mo104049m(StringBuilder sb4) {
        sb4.append('$');
        sb4.append(this.f363891o + 1);
        return sb4;
    }

    @Override // ij3.AbstractC34821j
    /* renamed from: o */
    public StringBuilder mo104051o(StringBuilder sb4) {
        return mo104049m(sb4);
    }

    @Override // ij3.AbstractC34821j
    public String toString() {
        return mo104049m(new StringBuilder()).toString();
    }
}
