package ak3;

/* compiled from: PrimitiveArrayBuilder.java */
/* renamed from: ak3.t */
/* loaded from: classes10.dex */
public abstract class AbstractC1275t<T> {

    /* renamed from: a */
    public T f6454a;

    /* renamed from: b */
    public a<T> f6455b;

    /* renamed from: c */
    public a<T> f6456c;

    /* renamed from: d */
    public int f6457d;

    /* compiled from: PrimitiveArrayBuilder.java */
    /* renamed from: ak3.t$a */
    public static final class a<T> {

        /* renamed from: a */
        public final T f6458a;

        /* renamed from: b */
        public final int f6459b;

        /* renamed from: c */
        public a<T> f6460c;

        public a(T t14, int i14) {
            this.f6458a = t14;
            this.f6459b = i14;
        }

        /* renamed from: a */
        public int m3988a(T t14, int i14) {
            System.arraycopy(this.f6458a, 0, t14, i14, this.f6459b);
            return i14 + this.f6459b;
        }

        /* renamed from: b */
        public T m3989b() {
            return this.f6458a;
        }

        /* renamed from: c */
        public void m3990c(a<T> aVar) {
            if (this.f6460c != null) {
                throw new IllegalStateException();
            }
            this.f6460c = aVar;
        }

        /* renamed from: d */
        public a<T> m3991d() {
            return this.f6460c;
        }
    }

    /* renamed from: a */
    public abstract T mo3842a(int i14);

    /* renamed from: b */
    public void m3983b() {
        a<T> aVar = this.f6456c;
        if (aVar != null) {
            this.f6454a = aVar.m3989b();
        }
        this.f6456c = null;
        this.f6455b = null;
        this.f6457d = 0;
    }

    /* renamed from: c */
    public final T m3984c(T t14, int i14) {
        a<T> aVar = new a<>(t14, i14);
        if (this.f6455b == null) {
            this.f6456c = aVar;
            this.f6455b = aVar;
        } else {
            this.f6456c.m3990c(aVar);
            this.f6456c = aVar;
        }
        this.f6457d += i14;
        return mo3842a(i14 < 16384 ? i14 + i14 : i14 + (i14 >> 2));
    }

    /* renamed from: d */
    public int m3985d() {
        return this.f6457d;
    }

    /* renamed from: e */
    public T m3986e(T t14, int i14) {
        int i15 = this.f6457d + i14;
        T tMo3842a = mo3842a(i15);
        int iM3988a = 0;
        for (a<T> aVarM3991d = this.f6455b; aVarM3991d != null; aVarM3991d = aVarM3991d.m3991d()) {
            iM3988a = aVarM3991d.m3988a(tMo3842a, iM3988a);
        }
        System.arraycopy(t14, 0, tMo3842a, iM3988a, i14);
        int i16 = iM3988a + i14;
        if (i16 == i15) {
            return tMo3842a;
        }
        throw new IllegalStateException("Should have gotten " + i15 + " entries, got " + i16);
    }

    /* renamed from: f */
    public T m3987f() {
        m3983b();
        T t14 = this.f6454a;
        return t14 == null ? mo3842a(12) : t14;
    }
}
