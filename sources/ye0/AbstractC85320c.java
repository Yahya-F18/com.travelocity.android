package ye0;

import androidx.annotation.NonNull;

/* compiled from: StateVerifier.java */
/* renamed from: ye0.c */
/* loaded from: classes17.dex */
public abstract class AbstractC85320c {

    /* compiled from: StateVerifier.java */
    /* renamed from: ye0.c$b */
    public static class b extends AbstractC85320c {

        /* renamed from: a */
        public volatile boolean f352099a;

        public b() {
            super();
        }

        @Override // ye0.AbstractC85320c
        /* renamed from: b */
        public void mo268119b(boolean z14) {
            this.f352099a = z14;
        }

        @Override // ye0.AbstractC85320c
        /* renamed from: c */
        public void mo268120c() {
            if (this.f352099a) {
                throw new IllegalStateException("Already released");
            }
        }
    }

    @NonNull
    /* renamed from: a */
    public static AbstractC85320c m268118a() {
        return new b();
    }

    /* renamed from: b */
    public abstract void mo268119b(boolean z14);

    /* renamed from: c */
    public abstract void mo268120c();

    public AbstractC85320c() {
    }
}
