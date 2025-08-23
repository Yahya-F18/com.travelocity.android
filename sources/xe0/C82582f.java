package xe0;

/* compiled from: GlideSuppliers.java */
/* renamed from: xe0.f */
/* loaded from: classes17.dex */
public final class C82582f {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: GlideSuppliers.java */
    /* renamed from: xe0.f$a */
    public class a<T> implements b<T> {

        /* renamed from: a */
        public volatile T f340876a;

        /* renamed from: b */
        public final /* synthetic */ b f340877b;

        public a(b bVar) {
            this.f340877b = bVar;
        }

        @Override // xe0.C82582f.b
        public T get() {
            if (this.f340876a == null) {
                synchronized (this) {
                    try {
                        if (this.f340876a == null) {
                            this.f340876a = (T) C82587k.m260876d(this.f340877b.get());
                        }
                    } finally {
                    }
                }
            }
            return this.f340876a;
        }
    }

    /* compiled from: GlideSuppliers.java */
    /* renamed from: xe0.f$b */
    public interface b<T> {
        T get();
    }

    /* renamed from: a */
    public static <T> b<T> m260860a(b<T> bVar) {
        return new a(bVar);
    }
}
