package gm3;

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: com.google.android.play:review@@2.0.1 */
/* renamed from: gm3.j */
/* loaded from: classes10.dex */
public abstract class AbstractRunnableC30377j implements Runnable {

    /* renamed from: d */
    public final TaskCompletionSource f113646d;

    public AbstractRunnableC30377j() {
        this.f113646d = null;
    }

    /* renamed from: a */
    public abstract void mo52214a();

    /* renamed from: b */
    public final TaskCompletionSource m90742b() {
        return this.f113646d;
    }

    /* renamed from: c */
    public final void m90743c(Exception exc) {
        TaskCompletionSource taskCompletionSource = this.f113646d;
        if (taskCompletionSource != null) {
            taskCompletionSource.trySetException(exc);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            mo52214a();
        } catch (Exception e14) {
            m90743c(e14);
        }
    }

    public AbstractRunnableC30377j(TaskCompletionSource taskCompletionSource) {
        this.f113646d = taskCompletionSource;
    }
}
