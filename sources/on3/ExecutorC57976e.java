package on3;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.gms.tasks.zzw;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: CrashlyticsWorker.java */
/* renamed from: on3.e */
/* loaded from: classes10.dex */
public class ExecutorC57976e implements Executor {

    /* renamed from: d */
    public final ExecutorService f230557d;

    /* renamed from: e */
    public final Object f230558e = new Object();

    /* renamed from: f */
    public Task<?> f230559f = Tasks.forResult(null);

    public ExecutorC57976e(ExecutorService executorService) {
        this.f230557d = executorService;
    }

    /* renamed from: a */
    public static /* synthetic */ Task m181322a(Runnable runnable, Task task) {
        runnable.run();
        return Tasks.forResult(null);
    }

    /* renamed from: b */
    public static /* synthetic */ Task m181323b(Callable callable, Task task) {
        return (Task) callable.call();
    }

    /* renamed from: c */
    public ExecutorService m181324c() {
        return this.f230557d;
    }

    /* renamed from: d */
    public Task<Void> m181325d(final Runnable runnable) {
        Task taskContinueWithTask;
        synchronized (this.f230558e) {
            taskContinueWithTask = this.f230559f.continueWithTask(this.f230557d, new Continuation() { // from class: on3.d
                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    return ExecutorC57976e.m181322a(runnable, task);
                }
            });
            this.f230559f = taskContinueWithTask;
        }
        return taskContinueWithTask;
    }

    /* renamed from: e */
    public <T> Task<T> m181326e(final Callable<Task<T>> callable) {
        zzw zzwVar;
        synchronized (this.f230558e) {
            zzwVar = (Task<T>) this.f230559f.continueWithTask(this.f230557d, new Continuation() { // from class: on3.c
                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    return ExecutorC57976e.m181323b(callable, task);
                }
            });
            this.f230559f = zzwVar;
        }
        return zzwVar;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f230557d.execute(runnable);
    }
}
