package mm3;

/* compiled from: Absent.java */
/* renamed from: mm3.a */
/* loaded from: classes10.dex */
public final class C52590a<T> extends AbstractC52606n<T> {

    /* renamed from: d */
    public static final C52590a<Object> f210571d = new C52590a<>();
    private static final long serialVersionUID = 0;

    /* renamed from: e */
    public static <T> AbstractC52606n<T> m165202e() {
        return f210571d;
    }

    private Object readResolve() {
        return f210571d;
    }

    @Override // mm3.AbstractC52606n
    /* renamed from: b */
    public T mo165203b() {
        throw new IllegalStateException("Optional.get() cannot be called on an absent value");
    }

    @Override // mm3.AbstractC52606n
    /* renamed from: c */
    public boolean mo165204c() {
        return false;
    }

    public boolean equals(Object obj) {
        return obj == this;
    }

    public int hashCode() {
        return 2040732332;
    }

    public String toString() {
        return "Optional.absent()";
    }
}
