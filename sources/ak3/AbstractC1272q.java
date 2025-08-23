package ak3;

import java.io.Serializable;

/* compiled from: NameTransformer.java */
/* renamed from: ak3.q */
/* loaded from: classes10.dex */
public abstract class AbstractC1272q {

    /* renamed from: d */
    public static final AbstractC1272q f6443d = new e();

    /* compiled from: NameTransformer.java */
    /* renamed from: ak3.q$a */
    public static class a extends AbstractC1272q {

        /* renamed from: e */
        public final /* synthetic */ String f6444e;

        /* renamed from: f */
        public final /* synthetic */ String f6445f;

        public a(String str, String str2) {
            this.f6444e = str;
            this.f6445f = str2;
        }

        @Override // ak3.AbstractC1272q
        /* renamed from: c */
        public String mo3972c(String str) {
            return this.f6444e + str + this.f6445f;
        }

        public String toString() {
            return "[PreAndSuffixTransformer('" + this.f6444e + "','" + this.f6445f + "')]";
        }
    }

    /* compiled from: NameTransformer.java */
    /* renamed from: ak3.q$b */
    public static class b extends AbstractC1272q {

        /* renamed from: e */
        public final /* synthetic */ String f6446e;

        public b(String str) {
            this.f6446e = str;
        }

        @Override // ak3.AbstractC1272q
        /* renamed from: c */
        public String mo3972c(String str) {
            return this.f6446e + str;
        }

        public String toString() {
            return "[PrefixTransformer('" + this.f6446e + "')]";
        }
    }

    /* compiled from: NameTransformer.java */
    /* renamed from: ak3.q$c */
    public static class c extends AbstractC1272q {

        /* renamed from: e */
        public final /* synthetic */ String f6447e;

        public c(String str) {
            this.f6447e = str;
        }

        @Override // ak3.AbstractC1272q
        /* renamed from: c */
        public String mo3972c(String str) {
            return str + this.f6447e;
        }

        public String toString() {
            return "[SuffixTransformer('" + this.f6447e + "')]";
        }
    }

    /* compiled from: NameTransformer.java */
    /* renamed from: ak3.q$d */
    public static class d extends AbstractC1272q implements Serializable {
        private static final long serialVersionUID = 1;

        /* renamed from: e */
        public final AbstractC1272q f6448e;

        /* renamed from: f */
        public final AbstractC1272q f6449f;

        public d(AbstractC1272q abstractC1272q, AbstractC1272q abstractC1272q2) {
            this.f6448e = abstractC1272q;
            this.f6449f = abstractC1272q2;
        }

        @Override // ak3.AbstractC1272q
        /* renamed from: c */
        public String mo3972c(String str) {
            return this.f6448e.mo3972c(this.f6449f.mo3972c(str));
        }

        public String toString() {
            return "[ChainedTransformer(" + this.f6448e + ", " + this.f6449f + ")]";
        }
    }

    /* renamed from: a */
    public static AbstractC1272q m3970a(AbstractC1272q abstractC1272q, AbstractC1272q abstractC1272q2) {
        return new d(abstractC1272q, abstractC1272q2);
    }

    /* renamed from: b */
    public static AbstractC1272q m3971b(String str, String str2) {
        boolean z14 = false;
        boolean z15 = (str == null || str.isEmpty()) ? false : true;
        if (str2 != null && !str2.isEmpty()) {
            z14 = true;
        }
        return z15 ? z14 ? new a(str, str2) : new b(str) : z14 ? new c(str2) : f6443d;
    }

    /* renamed from: c */
    public abstract String mo3972c(String str);

    /* compiled from: NameTransformer.java */
    /* renamed from: ak3.q$e */
    public static final class e extends AbstractC1272q implements Serializable {
        private static final long serialVersionUID = 1;

        @Override // ak3.AbstractC1272q
        /* renamed from: c */
        public String mo3972c(String str) {
            return str;
        }
    }
}
