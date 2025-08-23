package xe0;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* compiled from: Executors.java */
/* renamed from: xe0.e */
/* loaded from: classes17.dex */
public final class C82581e {

    /* renamed from: a */
    public static final Executor f340874a = new a();

    /* renamed from: b */
    public static final Executor f340875b = new b();

    /* compiled from: Executors.java */
    /* renamed from: xe0.e$a */
    public class a implements Executor {
        @Override // java.util.concurrent.Executor
        public void execute(@NonNull Runnable runnable) {
            C82588l.m260897t(runnable);
        }
    }

    /* compiled from: Executors.java */
    /* renamed from: xe0.e$b */
    public class b implements Executor {
        @Override // java.util.concurrent.Executor
        public void execute(@NonNull Runnable runnable) {
            runnable.run();
        }
    }

    /* renamed from: a */
    public static Executor m260858a() {
        return f340875b;
    }

    /* renamed from: b */
    public static Executor m260859b() {
        return f340874a;
    }
}
