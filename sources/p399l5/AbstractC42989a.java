package p399l5;

/* compiled from: Buffer.java */
/* renamed from: l5.a */
/* loaded from: classes.dex */
public abstract class AbstractC42989a {

    /* renamed from: d */
    public int f171365d;

    /* renamed from: l */
    public final void m135579l(int i14) {
        this.f171365d = i14 | this.f171365d;
    }

    /* renamed from: m */
    public void mo19539m() {
        this.f171365d = 0;
    }

    /* renamed from: p */
    public final void m135580p(int i14) {
        this.f171365d = (~i14) & this.f171365d;
    }

    /* renamed from: q */
    public final boolean m135581q(int i14) {
        return (this.f171365d & i14) == i14;
    }

    /* renamed from: r */
    public final boolean m135582r() {
        return m135581q(268435456);
    }

    @Deprecated
    /* renamed from: s */
    public final boolean m135583s() {
        return m135581q(Integer.MIN_VALUE);
    }

    /* renamed from: t */
    public final boolean m135584t() {
        return m135581q(4);
    }

    /* renamed from: u */
    public final boolean m135585u() {
        return m135581q(134217728);
    }

    /* renamed from: v */
    public final boolean m135586v() {
        return m135581q(1);
    }

    /* renamed from: w */
    public final boolean m135587w() {
        return m135581q(536870912);
    }

    /* renamed from: x */
    public final void m135588x(int i14) {
        this.f171365d = i14;
    }
}
