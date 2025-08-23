package p393l;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* compiled from: ArchTaskExecutor.java */
/* renamed from: l.c */
/* loaded from: classes.dex */
public class C42536c extends AbstractC42538e {

    /* renamed from: c */
    public static volatile C42536c f169013c;

    /* renamed from: d */
    @NonNull
    public static final Executor f169014d = new Executor() { // from class: l.a
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            C42536c.m133906h().mo133909d(runnable);
        }
    };

    /* renamed from: e */
    @NonNull
    public static final Executor f169015e = new Executor() { // from class: l.b
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            C42536c.m133906h().mo133907a(runnable);
        }
    };

    /* renamed from: a */
    @NonNull
    public AbstractC42538e f169016a;

    /* renamed from: b */
    @NonNull
    public final AbstractC42538e f169017b;

    public C42536c() {
        C42537d c42537d = new C42537d();
        this.f169017b = c42537d;
        this.f169016a = c42537d;
    }

    @NonNull
    /* renamed from: g */
    public static Executor m133905g() {
        return f169015e;
    }

    @NonNull
    /* renamed from: h */
    public static C42536c m133906h() {
        if (f169013c != null) {
            return f169013c;
        }
        synchronized (C42536c.class) {
            try {
                if (f169013c == null) {
                    f169013c = new C42536c();
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return f169013c;
    }

    @Override // p393l.AbstractC42538e
    /* renamed from: a */
    public void mo133907a(@NonNull Runnable runnable) {
        this.f169016a.mo133907a(runnable);
    }

    @Override // p393l.AbstractC42538e
    /* renamed from: c */
    public boolean mo133908c() {
        return this.f169016a.mo133908c();
    }

    @Override // p393l.AbstractC42538e
    /* renamed from: d */
    public void mo133909d(@NonNull Runnable runnable) {
        this.f169016a.mo133909d(runnable);
    }
}
