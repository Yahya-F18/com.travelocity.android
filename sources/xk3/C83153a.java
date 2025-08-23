package xk3;

import xk3.AbstractC83161e;

/* compiled from: AutoValue_EventStoreConfig.java */
/* renamed from: xk3.a */
/* loaded from: classes10.dex */
public final class C83153a extends AbstractC83161e {

    /* renamed from: b */
    public final long f343275b;

    /* renamed from: c */
    public final int f343276c;

    /* renamed from: d */
    public final int f343277d;

    /* renamed from: e */
    public final long f343278e;

    /* renamed from: f */
    public final int f343279f;

    /* compiled from: AutoValue_EventStoreConfig.java */
    /* renamed from: xk3.a$b */
    public static final class b extends AbstractC83161e.a {

        /* renamed from: a */
        public Long f343280a;

        /* renamed from: b */
        public Integer f343281b;

        /* renamed from: c */
        public Integer f343282c;

        /* renamed from: d */
        public Long f343283d;

        /* renamed from: e */
        public Integer f343284e;

        @Override // xk3.AbstractC83161e.a
        /* renamed from: a */
        public AbstractC83161e mo262430a() {
            String str = "";
            if (this.f343280a == null) {
                str = " maxStorageSizeInBytes";
            }
            if (this.f343281b == null) {
                str = str + " loadBatchSize";
            }
            if (this.f343282c == null) {
                str = str + " criticalSectionEnterTimeoutMs";
            }
            if (this.f343283d == null) {
                str = str + " eventCleanUpAge";
            }
            if (this.f343284e == null) {
                str = str + " maxBlobByteSizePerRow";
            }
            if (str.isEmpty()) {
                return new C83153a(this.f343280a.longValue(), this.f343281b.intValue(), this.f343282c.intValue(), this.f343283d.longValue(), this.f343284e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // xk3.AbstractC83161e.a
        /* renamed from: b */
        public AbstractC83161e.a mo262431b(int i14) {
            this.f343282c = Integer.valueOf(i14);
            return this;
        }

        @Override // xk3.AbstractC83161e.a
        /* renamed from: c */
        public AbstractC83161e.a mo262432c(long j14) {
            this.f343283d = Long.valueOf(j14);
            return this;
        }

        @Override // xk3.AbstractC83161e.a
        /* renamed from: d */
        public AbstractC83161e.a mo262433d(int i14) {
            this.f343281b = Integer.valueOf(i14);
            return this;
        }

        @Override // xk3.AbstractC83161e.a
        /* renamed from: e */
        public AbstractC83161e.a mo262434e(int i14) {
            this.f343284e = Integer.valueOf(i14);
            return this;
        }

        @Override // xk3.AbstractC83161e.a
        /* renamed from: f */
        public AbstractC83161e.a mo262435f(long j14) {
            this.f343280a = Long.valueOf(j14);
            return this;
        }
    }

    @Override // xk3.AbstractC83161e
    /* renamed from: b */
    public int mo262425b() {
        return this.f343277d;
    }

    @Override // xk3.AbstractC83161e
    /* renamed from: c */
    public long mo262426c() {
        return this.f343278e;
    }

    @Override // xk3.AbstractC83161e
    /* renamed from: d */
    public int mo262427d() {
        return this.f343276c;
    }

    @Override // xk3.AbstractC83161e
    /* renamed from: e */
    public int mo262428e() {
        return this.f343279f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC83161e) {
            AbstractC83161e abstractC83161e = (AbstractC83161e) obj;
            if (this.f343275b == abstractC83161e.mo262429f() && this.f343276c == abstractC83161e.mo262427d() && this.f343277d == abstractC83161e.mo262425b() && this.f343278e == abstractC83161e.mo262426c() && this.f343279f == abstractC83161e.mo262428e()) {
                return true;
            }
        }
        return false;
    }

    @Override // xk3.AbstractC83161e
    /* renamed from: f */
    public long mo262429f() {
        return this.f343275b;
    }

    public int hashCode() {
        long j14 = this.f343275b;
        int i14 = (((((((int) (j14 ^ (j14 >>> 32))) ^ 1000003) * 1000003) ^ this.f343276c) * 1000003) ^ this.f343277d) * 1000003;
        long j15 = this.f343278e;
        return this.f343279f ^ ((i14 ^ ((int) ((j15 >>> 32) ^ j15))) * 1000003);
    }

    public String toString() {
        return "EventStoreConfig{maxStorageSizeInBytes=" + this.f343275b + ", loadBatchSize=" + this.f343276c + ", criticalSectionEnterTimeoutMs=" + this.f343277d + ", eventCleanUpAge=" + this.f343278e + ", maxBlobByteSizePerRow=" + this.f343279f + "}";
    }

    public C83153a(long j14, int i14, int i15, long j15, int i16) {
        this.f343275b = j14;
        this.f343276c = i14;
        this.f343277d = i15;
        this.f343278e = j15;
        this.f343279f = i16;
    }
}
