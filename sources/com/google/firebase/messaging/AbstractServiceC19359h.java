package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.BinderC19352e1;
import java.util.concurrent.ExecutorService;
import p594s3.ExecutorC67140i;

/* compiled from: EnhancedIntentService.java */
@SuppressLint({"UnwrappedWakefulBroadcastReceiver"})
/* renamed from: com.google.firebase.messaging.h */
/* loaded from: classes10.dex */
public abstract class AbstractServiceC19359h extends Service {
    static final long MESSAGE_TIMEOUT_S = 20;
    private static final String TAG = "EnhancedIntentService";
    private Binder binder;
    private int lastStartId;
    final ExecutorService executor = C19372n.m53579d();
    private final Object lock = new Object();
    private int runningTasks = 0;

    /* compiled from: EnhancedIntentService.java */
    /* renamed from: com.google.firebase.messaging.h$a */
    public class a implements BinderC19352e1.a {
        public a() {
        }

        @Override // com.google.firebase.messaging.BinderC19352e1.a
        @KeepForSdk
        /* renamed from: a */
        public Task<Void> mo53482a(Intent intent) {
            return AbstractServiceC19359h.this.processIntent(intent);
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m53489a(AbstractServiceC19359h abstractServiceC19359h, Intent intent, TaskCompletionSource taskCompletionSource) {
        abstractServiceC19359h.getClass();
        try {
            abstractServiceC19359h.handleIntent(intent);
        } finally {
            taskCompletionSource.setResult(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void finishTask(Intent intent) {
        if (intent != null) {
            C19346c1.m53455c(intent);
        }
        synchronized (this.lock) {
            try {
                int i14 = this.runningTasks - 1;
                this.runningTasks = i14;
                if (i14 == 0) {
                    stopSelfResultHook(this.lastStartId);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Task<Void> processIntent(final Intent intent) {
        if (handleIntentOnMainThread(intent)) {
            return Tasks.forResult(null);
        }
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.executor.execute(new Runnable() { // from class: com.google.firebase.messaging.g
            @Override // java.lang.Runnable
            public final void run() {
                AbstractServiceC19359h.m53489a(this.f63972d, intent, taskCompletionSource);
            }
        });
        return taskCompletionSource.getTask();
    }

    public abstract void handleIntent(Intent intent);

    public boolean handleIntentOnMainThread(Intent intent) {
        return false;
    }

    @Override // android.app.Service
    public final synchronized IBinder onBind(Intent intent) {
        try {
            if (Log.isLoggable(TAG, 3)) {
                Log.d(TAG, "Service received bind request");
            }
            if (this.binder == null) {
                this.binder = new BinderC19352e1(new a());
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return this.binder;
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.executor.shutdown();
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(final Intent intent, int i14, int i15) {
        synchronized (this.lock) {
            this.lastStartId = i15;
            this.runningTasks++;
        }
        Intent startCommandIntent = getStartCommandIntent(intent);
        if (startCommandIntent == null) {
            finishTask(intent);
            return 2;
        }
        Task<Void> taskProcessIntent = processIntent(startCommandIntent);
        if (taskProcessIntent.isComplete()) {
            finishTask(intent);
            return 2;
        }
        taskProcessIntent.addOnCompleteListener(new ExecutorC67140i(), new OnCompleteListener() { // from class: com.google.firebase.messaging.f
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                this.f63967a.finishTask(intent);
            }
        });
        return 3;
    }

    public boolean stopSelfResultHook(int i14) {
        return stopSelfResult(i14);
    }

    public Intent getStartCommandIntent(Intent intent) {
        return intent;
    }
}
