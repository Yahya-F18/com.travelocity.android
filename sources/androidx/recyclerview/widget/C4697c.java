package androidx.recyclerview.widget;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.C4702h;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* compiled from: AsyncDifferConfig.java */
/* renamed from: androidx.recyclerview.widget.c */
/* loaded from: classes12.dex */
public final class C4697c<T> {

    /* renamed from: a */
    public final Executor f25856a;

    /* renamed from: b */
    @NonNull
    public final Executor f25857b;

    /* renamed from: c */
    @NonNull
    public final C4702h.f<T> f25858c;

    /* compiled from: AsyncDifferConfig.java */
    /* renamed from: androidx.recyclerview.widget.c$a */
    public static final class a<T> {

        /* renamed from: d */
        public static final Object f25859d = new Object();

        /* renamed from: e */
        public static Executor f25860e;

        /* renamed from: a */
        public Executor f25861a;

        /* renamed from: b */
        public Executor f25862b;

        /* renamed from: c */
        public final C4702h.f<T> f25863c;

        public a(@NonNull C4702h.f<T> fVar) {
            this.f25863c = fVar;
        }

        @NonNull
        /* renamed from: a */
        public C4697c<T> m22464a() {
            if (this.f25862b == null) {
                synchronized (f25859d) {
                    try {
                        if (f25860e == null) {
                            f25860e = Executors.newFixedThreadPool(2);
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                this.f25862b = f25860e;
            }
            return new C4697c<>(this.f25861a, this.f25862b, this.f25863c);
        }

        @NonNull
        /* renamed from: b */
        public a<T> m22465b(Executor executor) {
            this.f25862b = executor;
            return this;
        }
    }

    public C4697c(Executor executor, @NonNull Executor executor2, @NonNull C4702h.f<T> fVar) {
        this.f25856a = executor;
        this.f25857b = executor2;
        this.f25858c = fVar;
    }

    @NonNull
    /* renamed from: a */
    public Executor m22461a() {
        return this.f25857b;
    }

    @NonNull
    /* renamed from: b */
    public C4702h.f<T> m22462b() {
        return this.f25858c;
    }

    /* renamed from: c */
    public Executor m22463c() {
        return this.f25856a;
    }
}
