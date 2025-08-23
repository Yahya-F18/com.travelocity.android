package mk3;

/* compiled from: AutoValue_Event.java */
/* renamed from: mk3.a */
/* loaded from: classes10.dex */
public final class C52408a<T> extends AbstractC52411d<T> {

    /* renamed from: a */
    public final Integer f209855a;

    /* renamed from: b */
    public final T f209856b;

    /* renamed from: c */
    public final EnumC52413f f209857c;

    /* renamed from: d */
    public final AbstractC52414g f209858d;

    public C52408a(Integer num, T t14, EnumC52413f enumC52413f, AbstractC52414g abstractC52414g, AbstractC52412e abstractC52412e) {
        this.f209855a = num;
        if (t14 == null) {
            throw new NullPointerException("Null payload");
        }
        this.f209856b = t14;
        if (enumC52413f == null) {
            throw new NullPointerException("Null priority");
        }
        this.f209857c = enumC52413f;
        this.f209858d = abstractC52414g;
    }

    @Override // mk3.AbstractC52411d
    /* renamed from: a */
    public Integer mo164852a() {
        return this.f209855a;
    }

    @Override // mk3.AbstractC52411d
    /* renamed from: b */
    public AbstractC52412e mo164853b() {
        return null;
    }

    @Override // mk3.AbstractC52411d
    /* renamed from: c */
    public T mo164854c() {
        return this.f209856b;
    }

    @Override // mk3.AbstractC52411d
    /* renamed from: d */
    public EnumC52413f mo164855d() {
        return this.f209857c;
    }

    @Override // mk3.AbstractC52411d
    /* renamed from: e */
    public AbstractC52414g mo164856e() {
        return this.f209858d;
    }

    public boolean equals(Object obj) {
        AbstractC52414g abstractC52414g;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC52411d) {
            AbstractC52411d abstractC52411d = (AbstractC52411d) obj;
            Integer num = this.f209855a;
            if (num != null ? num.equals(abstractC52411d.mo164852a()) : abstractC52411d.mo164852a() == null) {
                if (this.f209856b.equals(abstractC52411d.mo164854c()) && this.f209857c.equals(abstractC52411d.mo164855d()) && ((abstractC52414g = this.f209858d) != null ? abstractC52414g.equals(abstractC52411d.mo164856e()) : abstractC52411d.mo164856e() == null)) {
                    abstractC52411d.mo164853b();
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.f209855a;
        int iHashCode = ((((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.f209856b.hashCode()) * 1000003) ^ this.f209857c.hashCode()) * 1000003;
        AbstractC52414g abstractC52414g = this.f209858d;
        return (iHashCode ^ (abstractC52414g != null ? abstractC52414g.hashCode() : 0)) * 1000003;
    }

    public String toString() {
        return "Event{code=" + this.f209855a + ", payload=" + this.f209856b + ", priority=" + this.f209857c + ", productData=" + this.f209858d + ", eventContext=" + ((Object) null) + "}";
    }
}
