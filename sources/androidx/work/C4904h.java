package androidx.work;

import android.content.Context;
import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: DelegatingWorkerFactory.java */
/* renamed from: androidx.work.h */
/* loaded from: classes12.dex */
public class C4904h extends AbstractC4942j0 {
    private static final String TAG = AbstractC4957v.m23600i("DelegatingWkrFctry");
    private final List<AbstractC4942j0> mFactories = new CopyOnWriteArrayList();

    public final void addFactory(@NonNull AbstractC4942j0 abstractC4942j0) {
        this.mFactories.add(abstractC4942j0);
    }

    @Override // androidx.work.AbstractC4942j0
    public final AbstractC4956u createWorker(@NonNull Context context, @NonNull String str, @NonNull WorkerParameters workerParameters) {
        Iterator<AbstractC4942j0> it = this.mFactories.iterator();
        while (it.hasNext()) {
            try {
                AbstractC4956u abstractC4956uCreateWorker = it.next().createWorker(context, str, workerParameters);
                if (abstractC4956uCreateWorker != null) {
                    return abstractC4956uCreateWorker;
                }
            } catch (Throwable th4) {
                AbstractC4957v.m23598e().mo23604d(TAG, "Unable to instantiate a ListenableWorker (" + str + ")", th4);
                throw th4;
            }
        }
        return null;
    }

    @NonNull
    public List<AbstractC4942j0> getFactories() {
        return this.mFactories;
    }
}
