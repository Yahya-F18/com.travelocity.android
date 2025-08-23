package wk3;

import java.util.Set;
import wk3.AbstractC80002f;

/* compiled from: AutoValue_SchedulerConfig_ConfigValue.java */
/* renamed from: wk3.c */
/* loaded from: classes10.dex */
public final class C79999c extends AbstractC80002f.b {

    /* renamed from: a */
    public final long f330111a;

    /* renamed from: b */
    public final long f330112b;

    /* renamed from: c */
    public final Set<AbstractC80002f.c> f330113c;

    /* compiled from: AutoValue_SchedulerConfig_ConfigValue.java */
    /* renamed from: wk3.c$b */
    public static final class b extends AbstractC80002f.b.a {

        /* renamed from: a */
        public Long f330114a;

        /* renamed from: b */
        public Long f330115b;

        /* renamed from: c */
        public Set<AbstractC80002f.c> f330116c;

        @Override // wk3.AbstractC80002f.b.a
        /* renamed from: a */
        public AbstractC80002f.b mo252346a() {
            String str = "";
            if (this.f330114a == null) {
                str = " delta";
            }
            if (this.f330115b == null) {
                str = str + " maxAllowedDelay";
            }
            if (this.f330116c == null) {
                str = str + " flags";
            }
            if (str.isEmpty()) {
                return new C79999c(this.f330114a.longValue(), this.f330115b.longValue(), this.f330116c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // wk3.AbstractC80002f.b.a
        /* renamed from: b */
        public AbstractC80002f.b.a mo252347b(long j14) {
            this.f330114a = Long.valueOf(j14);
            return this;
        }

        @Override // wk3.AbstractC80002f.b.a
        /* renamed from: c */
        public AbstractC80002f.b.a mo252348c(Set<AbstractC80002f.c> set) {
            if (set == null) {
                throw new NullPointerException("Null flags");
            }
            this.f330116c = set;
            return this;
        }

        @Override // wk3.AbstractC80002f.b.a
        /* renamed from: d */
        public AbstractC80002f.b.a mo252349d(long j14) {
            this.f330115b = Long.valueOf(j14);
            return this;
        }
    }

    @Override // wk3.AbstractC80002f.b
    /* renamed from: b */
    public long mo252343b() {
        return this.f330111a;
    }

    @Override // wk3.AbstractC80002f.b
    /* renamed from: c */
    public Set<AbstractC80002f.c> mo252344c() {
        return this.f330113c;
    }

    @Override // wk3.AbstractC80002f.b
    /* renamed from: d */
    public long mo252345d() {
        return this.f330112b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC80002f.b) {
            AbstractC80002f.b bVar = (AbstractC80002f.b) obj;
            if (this.f330111a == bVar.mo252343b() && this.f330112b == bVar.mo252345d() && this.f330113c.equals(bVar.mo252344c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j14 = this.f330111a;
        int i14 = (((int) (j14 ^ (j14 >>> 32))) ^ 1000003) * 1000003;
        long j15 = this.f330112b;
        return this.f330113c.hashCode() ^ ((i14 ^ ((int) ((j15 >>> 32) ^ j15))) * 1000003);
    }

    public String toString() {
        return "ConfigValue{delta=" + this.f330111a + ", maxAllowedDelay=" + this.f330112b + ", flags=" + this.f330113c + "}";
    }

    public C79999c(long j14, long j15, Set<AbstractC80002f.c> set) {
        this.f330111a = j14;
        this.f330112b = j15;
        this.f330113c = set;
    }
}
