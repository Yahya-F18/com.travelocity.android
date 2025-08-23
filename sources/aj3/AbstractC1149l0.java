package aj3;

/* compiled from: ObjectIdGenerators.java */
/* renamed from: aj3.l0 */
/* loaded from: classes3.dex */
public abstract class AbstractC1149l0<T> extends AbstractC1147k0<T> {

    /* renamed from: d */
    public final Class<?> f5926d;

    public AbstractC1149l0(Class<?> cls) {
        this.f5926d = cls;
    }

    @Override // aj3.AbstractC1147k0
    /* renamed from: a */
    public boolean mo3670a(AbstractC1147k0<?> abstractC1147k0) {
        return abstractC1147k0.getClass() == getClass() && abstractC1147k0.mo3673d() == this.f5926d;
    }

    @Override // aj3.AbstractC1147k0
    /* renamed from: d */
    public Class<?> mo3673d() {
        return this.f5926d;
    }
}
