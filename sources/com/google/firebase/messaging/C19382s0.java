package com.google.firebase.messaging;

import android.util.Log;
import androidx.collection.C1737a;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.util.Map;
import java.util.concurrent.Executor;

/* compiled from: RequestDeduplicator.java */
/* renamed from: com.google.firebase.messaging.s0 */
/* loaded from: classes10.dex */
public class C19382s0 {

    /* renamed from: a */
    public final Executor f64017a;

    /* renamed from: b */
    public final Map<String, Task<String>> f64018b = new C1737a();

    /* compiled from: RequestDeduplicator.java */
    /* renamed from: com.google.firebase.messaging.s0$a */
    public interface a {
        Task<String> start();
    }

    public C19382s0(Executor executor) {
        this.f64017a = executor;
    }

    /* renamed from: a */
    public static /* synthetic */ Task m53600a(C19382s0 c19382s0, String str, Task task) {
        synchronized (c19382s0) {
            c19382s0.f64018b.remove(str);
        }
        return task;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public synchronized Task<String> m53601b(final String str, a aVar) {
        Task<String> task = this.f64018b.get(str);
        if (task != null) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Joining ongoing request for: " + str);
            }
            return task;
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Making new request for: " + str);
        }
        Task taskContinueWithTask = aVar.start().continueWithTask(this.f64017a, new Continuation() { // from class: com.google.firebase.messaging.r0
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task2) {
                return C19382s0.m53600a(this.f64013a, str, task2);
            }
        });
        this.f64018b.put(str, taskContinueWithTask);
        return taskContinueWithTask;
    }
}
