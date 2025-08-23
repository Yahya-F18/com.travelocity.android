package mk3;

/* compiled from: AutoValue_ProductData.java */
/* renamed from: mk3.b */
/* loaded from: classes10.dex */
public final class C52409b extends AbstractC52414g {

    /* renamed from: a */
    public final Integer f209859a;

    public C52409b(Integer num) {
        this.f209859a = num;
    }

    @Override // mk3.AbstractC52414g
    /* renamed from: a */
    public Integer mo164857a() {
        return this.f209859a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC52414g)) {
            return false;
        }
        AbstractC52414g abstractC52414g = (AbstractC52414g) obj;
        Integer num = this.f209859a;
        return num == null ? abstractC52414g.mo164857a() == null : num.equals(abstractC52414g.mo164857a());
    }

    public int hashCode() {
        Integer num = this.f209859a;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    public String toString() {
        return "ProductData{productId=" + this.f209859a + "}";
    }
}
