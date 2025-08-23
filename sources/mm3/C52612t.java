package mm3;

/* compiled from: Present.java */
/* renamed from: mm3.t */
/* loaded from: classes10.dex */
public final class C52612t<T> extends AbstractC52606n<T> {
    private static final long serialVersionUID = 0;

    /* renamed from: d */
    public final T f210610d;

    public C52612t(T t14) {
        this.f210610d = t14;
    }

    @Override // mm3.AbstractC52606n
    /* renamed from: b */
    public T mo165203b() {
        return this.f210610d;
    }

    @Override // mm3.AbstractC52606n
    /* renamed from: c */
    public boolean mo165204c() {
        return true;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C52612t) {
            return this.f210610d.equals(((C52612t) obj).f210610d);
        }
        return false;
    }

    public int hashCode() {
        return this.f210610d.hashCode() + 1502476572;
    }

    public String toString() {
        return "Optional.of(" + this.f210610d + ")";
    }
}
