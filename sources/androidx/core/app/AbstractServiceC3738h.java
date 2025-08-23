package androidx.core.app;

import android.app.Service;
import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobServiceEngine;
import android.app.job.JobWorkItem;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.IBinder;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: JobIntentService.java */
@Deprecated
/* renamed from: androidx.core.app.h */
/* loaded from: classes.dex */
public abstract class AbstractServiceC3738h extends Service {
    static final boolean DEBUG = false;
    static final String TAG = "JobIntentService";
    g mCompatWorkEnqueuer;
    a mCurProcessor;
    b mJobImpl;
    static final Object sLock = new Object();
    static final HashMap<ComponentName, g> sClassWorkEnqueuer = new HashMap<>();
    boolean mInterruptIfStopped = false;
    boolean mStopped = false;
    boolean mDestroyed = false;
    final ArrayList<c> mCompatQueue = null;

    /* compiled from: JobIntentService.java */
    /* renamed from: androidx.core.app.h$a */
    public final class a extends AsyncTask<Void, Void, Void> {
        public a() {
        }

        @Override // android.os.AsyncTask
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Void... voidArr) {
            while (true) {
                d dVarDequeueWork = AbstractServiceC3738h.this.dequeueWork();
                if (dVarDequeueWork == null) {
                    return null;
                }
                AbstractServiceC3738h.this.onHandleWork(dVarDequeueWork.getIntent());
                dVarDequeueWork.mo16261m();
            }
        }

        @Override // android.os.AsyncTask
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onCancelled(Void r14) {
            AbstractServiceC3738h.this.processorFinished();
        }

        @Override // android.os.AsyncTask
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Void r14) {
            AbstractServiceC3738h.this.processorFinished();
        }
    }

    /* compiled from: JobIntentService.java */
    /* renamed from: androidx.core.app.h$b */
    public interface b {
        /* renamed from: a */
        IBinder mo16259a();

        /* renamed from: b */
        d mo16260b();
    }

    /* compiled from: JobIntentService.java */
    /* renamed from: androidx.core.app.h$c */
    public final class c implements d {

        /* renamed from: a */
        public final Intent f21037a;

        /* renamed from: b */
        public final int f21038b;

        public c(Intent intent, int i14) {
            this.f21037a = intent;
            this.f21038b = i14;
        }

        @Override // androidx.core.app.AbstractServiceC3738h.d
        public Intent getIntent() {
            return this.f21037a;
        }

        @Override // androidx.core.app.AbstractServiceC3738h.d
        /* renamed from: m */
        public void mo16261m() {
            AbstractServiceC3738h.this.stopSelf(this.f21038b);
        }
    }

    /* compiled from: JobIntentService.java */
    /* renamed from: androidx.core.app.h$d */
    public interface d {
        Intent getIntent();

        /* renamed from: m */
        void mo16261m();
    }

    /* compiled from: JobIntentService.java */
    /* renamed from: androidx.core.app.h$e */
    public static final class e extends JobServiceEngine implements b {

        /* renamed from: a */
        public final AbstractServiceC3738h f21040a;

        /* renamed from: b */
        public final Object f21041b;

        /* renamed from: c */
        public JobParameters f21042c;

        /* compiled from: JobIntentService.java */
        /* renamed from: androidx.core.app.h$e$a */
        public final class a implements d {

            /* renamed from: a */
            public final JobWorkItem f21043a;

            public a(JobWorkItem jobWorkItem) {
                this.f21043a = jobWorkItem;
            }

            @Override // androidx.core.app.AbstractServiceC3738h.d
            public Intent getIntent() {
                return this.f21043a.getIntent();
            }

            @Override // androidx.core.app.AbstractServiceC3738h.d
            /* renamed from: m */
            public void mo16261m() {
                synchronized (e.this.f21041b) {
                    try {
                        JobParameters jobParameters = e.this.f21042c;
                        if (jobParameters != null) {
                            jobParameters.completeWork(this.f21043a);
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            }
        }

        public e(AbstractServiceC3738h abstractServiceC3738h) {
            super(abstractServiceC3738h);
            this.f21041b = new Object();
            this.f21040a = abstractServiceC3738h;
        }

        @Override // androidx.core.app.AbstractServiceC3738h.b
        /* renamed from: a */
        public IBinder mo16259a() {
            return getBinder();
        }

        @Override // androidx.core.app.AbstractServiceC3738h.b
        /* renamed from: b */
        public d mo16260b() {
            synchronized (this.f21041b) {
                try {
                    JobParameters jobParameters = this.f21042c;
                    if (jobParameters == null) {
                        return null;
                    }
                    JobWorkItem jobWorkItemDequeueWork = jobParameters.dequeueWork();
                    if (jobWorkItemDequeueWork == null) {
                        return null;
                    }
                    jobWorkItemDequeueWork.getIntent().setExtrasClassLoader(this.f21040a.getClassLoader());
                    return new a(jobWorkItemDequeueWork);
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }

        @Override // android.app.job.JobServiceEngine
        public boolean onStartJob(JobParameters jobParameters) {
            this.f21042c = jobParameters;
            this.f21040a.ensureProcessorRunningLocked(false);
            return true;
        }

        @Override // android.app.job.JobServiceEngine
        public boolean onStopJob(JobParameters jobParameters) {
            boolean zDoStopCurrentWork = this.f21040a.doStopCurrentWork();
            synchronized (this.f21041b) {
                this.f21042c = null;
            }
            return zDoStopCurrentWork;
        }
    }

    /* compiled from: JobIntentService.java */
    /* renamed from: androidx.core.app.h$f */
    public static final class f extends g {

        /* renamed from: d */
        public final JobInfo f21045d;

        /* renamed from: e */
        public final JobScheduler f21046e;

        public f(Context context, ComponentName componentName, int i14) {
            super(componentName);
            m16263b(i14);
            this.f21045d = new JobInfo.Builder(i14, this.f21047a).setOverrideDeadline(0L).build();
            this.f21046e = (JobScheduler) context.getApplicationContext().getSystemService("jobscheduler");
        }

        @Override // androidx.core.app.AbstractServiceC3738h.g
        /* renamed from: a */
        public void mo16262a(Intent intent) {
            this.f21046e.enqueue(this.f21045d, new JobWorkItem(intent));
        }
    }

    public static void enqueueWork(@NonNull Context context, @NonNull Class<?> cls, int i14, @NonNull Intent intent) {
        enqueueWork(context, new ComponentName(context, cls), i14, intent);
    }

    public static g getWorkEnqueuer(Context context, ComponentName componentName, boolean z14, int i14) {
        HashMap<ComponentName, g> map = sClassWorkEnqueuer;
        g gVar = map.get(componentName);
        if (gVar != null) {
            return gVar;
        }
        if (!z14) {
            throw new IllegalArgumentException("Can't be here without a job id");
        }
        f fVar = new f(context, componentName, i14);
        map.put(componentName, fVar);
        return fVar;
    }

    public d dequeueWork() {
        b bVar = this.mJobImpl;
        if (bVar != null) {
            return bVar.mo16260b();
        }
        synchronized (this.mCompatQueue) {
            try {
                if (this.mCompatQueue.size() <= 0) {
                    return null;
                }
                return this.mCompatQueue.remove(0);
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    public boolean doStopCurrentWork() {
        a aVar = this.mCurProcessor;
        if (aVar != null) {
            aVar.cancel(this.mInterruptIfStopped);
        }
        this.mStopped = true;
        return onStopCurrentWork();
    }

    public void ensureProcessorRunningLocked(boolean z14) {
        if (this.mCurProcessor == null) {
            this.mCurProcessor = new a();
            g gVar = this.mCompatWorkEnqueuer;
            if (gVar != null && z14) {
                gVar.m16265d();
            }
            this.mCurProcessor.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    public boolean isStopped() {
        return this.mStopped;
    }

    @Override // android.app.Service
    public IBinder onBind(@NonNull Intent intent) {
        b bVar = this.mJobImpl;
        if (bVar != null) {
            return bVar.mo16259a();
        }
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.mJobImpl = new e(this);
        this.mCompatWorkEnqueuer = null;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        ArrayList<c> arrayList = this.mCompatQueue;
        if (arrayList != null) {
            synchronized (arrayList) {
                this.mDestroyed = true;
                this.mCompatWorkEnqueuer.m16264c();
            }
        }
    }

    public abstract void onHandleWork(@NonNull Intent intent);

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i14, int i15) {
        if (this.mCompatQueue == null) {
            return 2;
        }
        this.mCompatWorkEnqueuer.m16266e();
        synchronized (this.mCompatQueue) {
            ArrayList<c> arrayList = this.mCompatQueue;
            if (intent == null) {
                intent = new Intent();
            }
            arrayList.add(new c(intent, i15));
            ensureProcessorRunningLocked(true);
        }
        return 3;
    }

    public boolean onStopCurrentWork() {
        return true;
    }

    public void processorFinished() {
        ArrayList<c> arrayList = this.mCompatQueue;
        if (arrayList != null) {
            synchronized (arrayList) {
                try {
                    this.mCurProcessor = null;
                    ArrayList<c> arrayList2 = this.mCompatQueue;
                    if (arrayList2 != null && arrayList2.size() > 0) {
                        ensureProcessorRunningLocked(false);
                    } else if (!this.mDestroyed) {
                        this.mCompatWorkEnqueuer.m16264c();
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    public void setInterruptIfStopped(boolean z14) {
        this.mInterruptIfStopped = z14;
    }

    public static void enqueueWork(@NonNull Context context, @NonNull ComponentName componentName, int i14, @NonNull Intent intent) {
        if (intent == null) {
            throw new IllegalArgumentException("work must not be null");
        }
        synchronized (sLock) {
            g workEnqueuer = getWorkEnqueuer(context, componentName, true, i14);
            workEnqueuer.m16263b(i14);
            workEnqueuer.mo16262a(intent);
        }
    }

    /* compiled from: JobIntentService.java */
    /* renamed from: androidx.core.app.h$g */
    public static abstract class g {

        /* renamed from: a */
        public final ComponentName f21047a;

        /* renamed from: b */
        public boolean f21048b;

        /* renamed from: c */
        public int f21049c;

        public g(ComponentName componentName) {
            this.f21047a = componentName;
        }

        /* renamed from: a */
        public abstract void mo16262a(Intent intent);

        /* renamed from: b */
        public void m16263b(int i14) {
            if (!this.f21048b) {
                this.f21048b = true;
                this.f21049c = i14;
            } else {
                if (this.f21049c == i14) {
                    return;
                }
                throw new IllegalArgumentException("Given job ID " + i14 + " is different than previous " + this.f21049c);
            }
        }

        /* renamed from: c */
        public void m16264c() {
        }

        /* renamed from: d */
        public void m16265d() {
        }

        /* renamed from: e */
        public void m16266e() {
        }
    }
}
