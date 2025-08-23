package androidx.work;

import android.content.Context;
import androidx.annotation.NonNull;

/* compiled from: WorkerFactory.java */
/* renamed from: androidx.work.j0 */
/* loaded from: classes12.dex */
public abstract class AbstractC4942j0 {
    private static final String TAG = AbstractC4957v.m23600i("WorkerFactory");

    /* compiled from: WorkerFactory.java */
    /* renamed from: androidx.work.j0$a */
    public class a extends AbstractC4942j0 {
        @Override // androidx.work.AbstractC4942j0
        public AbstractC4956u createWorker(@NonNull Context context, @NonNull String str, @NonNull WorkerParameters workerParameters) {
            return null;
        }
    }

    @NonNull
    public static AbstractC4942j0 getDefaultWorkerFactory() {
        return new a();
    }

    public abstract AbstractC4956u createWorker(@NonNull Context context, @NonNull String str, @NonNull WorkerParameters workerParameters);

    public final AbstractC4956u createWorkerWithDefaultFallback(@NonNull Context context, @NonNull String str, @NonNull WorkerParameters workerParameters) {
        Class clsAsSubclass;
        AbstractC4956u abstractC4956uCreateWorker = createWorker(context, str, workerParameters);
        if (abstractC4956uCreateWorker == null) {
            try {
                clsAsSubclass = Class.forName(str).asSubclass(AbstractC4956u.class);
            } catch (Throwable th4) {
                AbstractC4957v.m23598e().mo23604d(TAG, "Invalid class: " + str, th4);
                clsAsSubclass = null;
            }
            if (clsAsSubclass != null) {
                try {
                    abstractC4956uCreateWorker = (AbstractC4956u) clsAsSubclass.getDeclaredConstructor(Context.class, WorkerParameters.class).newInstance(context, workerParameters);
                } catch (Throwable th5) {
                    AbstractC4957v.m23598e().mo23604d(TAG, "Could not instantiate " + str, th5);
                }
            }
        }
        if (abstractC4956uCreateWorker == null || !abstractC4956uCreateWorker.isUsed()) {
            return abstractC4956uCreateWorker;
        }
        throw new IllegalStateException("WorkerFactory (" + getClass().getName() + ") returned an instance of a ListenableWorker (" + str + ") which has already been invoked. createWorker() must always return a new instance of a ListenableWorker.");
    }
}
