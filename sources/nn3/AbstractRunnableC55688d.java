package nn3;

import android.os.Process;

/* compiled from: BackgroundPriorityRunnable.java */
/* renamed from: nn3.d */
/* loaded from: classes10.dex */
public abstract class AbstractRunnableC55688d implements Runnable {
    /* renamed from: a */
    public abstract void mo173689a();

    @Override // java.lang.Runnable
    public final void run() throws SecurityException, IllegalArgumentException {
        Process.setThreadPriority(10);
        mo173689a();
    }
}
