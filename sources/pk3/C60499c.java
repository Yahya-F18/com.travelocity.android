package pk3;

import mk3.AbstractC52411d;
import mk3.C52410c;
import mk3.InterfaceC52415h;
import pk3.AbstractC60511o;

/* compiled from: AutoValue_SendRequest.java */
/* renamed from: pk3.c */
/* loaded from: classes10.dex */
public final class C60499c extends AbstractC60511o {

    /* renamed from: a */
    public final AbstractC60512p f240580a;

    /* renamed from: b */
    public final String f240581b;

    /* renamed from: c */
    public final AbstractC52411d<?> f240582c;

    /* renamed from: d */
    public final InterfaceC52415h<?, byte[]> f240583d;

    /* renamed from: e */
    public final C52410c f240584e;

    /* compiled from: AutoValue_SendRequest.java */
    /* renamed from: pk3.c$b */
    public static final class b extends AbstractC60511o.a {

        /* renamed from: a */
        public AbstractC60512p f240585a;

        /* renamed from: b */
        public String f240586b;

        /* renamed from: c */
        public AbstractC52411d<?> f240587c;

        /* renamed from: d */
        public InterfaceC52415h<?, byte[]> f240588d;

        /* renamed from: e */
        public C52410c f240589e;

        @Override // pk3.AbstractC60511o.a
        /* renamed from: a */
        public AbstractC60511o mo189014a() {
            String str = "";
            if (this.f240585a == null) {
                str = " transportContext";
            }
            if (this.f240586b == null) {
                str = str + " transportName";
            }
            if (this.f240587c == null) {
                str = str + " event";
            }
            if (this.f240588d == null) {
                str = str + " transformer";
            }
            if (this.f240589e == null) {
                str = str + " encoding";
            }
            if (str.isEmpty()) {
                return new C60499c(this.f240585a, this.f240586b, this.f240587c, this.f240588d, this.f240589e);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // pk3.AbstractC60511o.a
        /* renamed from: b */
        public AbstractC60511o.a mo189015b(C52410c c52410c) {
            if (c52410c == null) {
                throw new NullPointerException("Null encoding");
            }
            this.f240589e = c52410c;
            return this;
        }

        @Override // pk3.AbstractC60511o.a
        /* renamed from: c */
        public AbstractC60511o.a mo189016c(AbstractC52411d<?> abstractC52411d) {
            if (abstractC52411d == null) {
                throw new NullPointerException("Null event");
            }
            this.f240587c = abstractC52411d;
            return this;
        }

        @Override // pk3.AbstractC60511o.a
        /* renamed from: d */
        public AbstractC60511o.a mo189017d(InterfaceC52415h<?, byte[]> interfaceC52415h) {
            if (interfaceC52415h == null) {
                throw new NullPointerException("Null transformer");
            }
            this.f240588d = interfaceC52415h;
            return this;
        }

        @Override // pk3.AbstractC60511o.a
        /* renamed from: e */
        public AbstractC60511o.a mo189018e(AbstractC60512p abstractC60512p) {
            if (abstractC60512p == null) {
                throw new NullPointerException("Null transportContext");
            }
            this.f240585a = abstractC60512p;
            return this;
        }

        @Override // pk3.AbstractC60511o.a
        /* renamed from: f */
        public AbstractC60511o.a mo189019f(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.f240586b = str;
            return this;
        }
    }

    @Override // pk3.AbstractC60511o
    /* renamed from: b */
    public C52410c mo189009b() {
        return this.f240584e;
    }

    @Override // pk3.AbstractC60511o
    /* renamed from: c */
    public AbstractC52411d<?> mo189010c() {
        return this.f240582c;
    }

    @Override // pk3.AbstractC60511o
    /* renamed from: e */
    public InterfaceC52415h<?, byte[]> mo189011e() {
        return this.f240583d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC60511o) {
            AbstractC60511o abstractC60511o = (AbstractC60511o) obj;
            if (this.f240580a.equals(abstractC60511o.mo189012f()) && this.f240581b.equals(abstractC60511o.mo189013g()) && this.f240582c.equals(abstractC60511o.mo189010c()) && this.f240583d.equals(abstractC60511o.mo189011e()) && this.f240584e.equals(abstractC60511o.mo189009b())) {
                return true;
            }
        }
        return false;
    }

    @Override // pk3.AbstractC60511o
    /* renamed from: f */
    public AbstractC60512p mo189012f() {
        return this.f240580a;
    }

    @Override // pk3.AbstractC60511o
    /* renamed from: g */
    public String mo189013g() {
        return this.f240581b;
    }

    public int hashCode() {
        return this.f240584e.hashCode() ^ ((((((((this.f240580a.hashCode() ^ 1000003) * 1000003) ^ this.f240581b.hashCode()) * 1000003) ^ this.f240582c.hashCode()) * 1000003) ^ this.f240583d.hashCode()) * 1000003);
    }

    public String toString() {
        return "SendRequest{transportContext=" + this.f240580a + ", transportName=" + this.f240581b + ", event=" + this.f240582c + ", transformer=" + this.f240583d + ", encoding=" + this.f240584e + "}";
    }

    public C60499c(AbstractC60512p abstractC60512p, String str, AbstractC52411d<?> abstractC52411d, InterfaceC52415h<?, byte[]> interfaceC52415h, C52410c c52410c) {
        this.f240580a = abstractC60512p;
        this.f240581b = str;
        this.f240582c = abstractC52411d;
        this.f240583d = interfaceC52415h;
        this.f240584e = c52410c;
    }
}
