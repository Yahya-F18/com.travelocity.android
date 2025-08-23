package com.salesforce.marketingcloud;

import android.annotation.SuppressLint;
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
import android.os.PowerManager;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.HashMap;

/* renamed from: com.salesforce.marketingcloud.c */
/* loaded from: classes11.dex */
abstract class AbstractServiceC20115c extends Service {

    /* renamed from: h */
    static final String f68482h = C20144g.m57918a("JobIntentService");

    /* renamed from: i */
    static final Object f68483i = new Object();

    /* renamed from: j */
    static final HashMap<ComponentName, h> f68484j = new HashMap<>();

    /* renamed from: a */
    b f68485a;

    /* renamed from: b */
    h f68486b;

    /* renamed from: c */
    a f68487c;

    /* renamed from: d */
    boolean f68488d;

    /* renamed from: e */
    boolean f68489e;

    /* renamed from: f */
    boolean f68490f;

    /* renamed from: g */
    final ArrayList<d> f68491g = null;

    @SuppressLint({"StaticFieldLeak"})
    /* renamed from: com.salesforce.marketingcloud.c$a */
    public final class a extends AsyncTask<Void, Void, Void> {
        public a() {
        }

        @Override // android.os.AsyncTask
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Void... voidArr) {
            e eVarM57761a;
            try {
                C20144g.m57923a(AbstractServiceC20115c.f68482h, "Starting to dequeue work...", new Object[0]);
                while (!isCancelled() && (eVarM57761a = AbstractServiceC20115c.this.m57761a()) != null) {
                    String str = AbstractServiceC20115c.f68482h;
                    C20144g.m57923a(str, "Processing next work: %s", eVarM57761a);
                    AbstractServiceC20115c.this.mo57540a(eVarM57761a.mo57775b());
                    C20144g.m57923a(str, "Completing work: %s", eVarM57761a);
                    eVarM57761a.mo57774a();
                }
                C20144g.m57923a(AbstractServiceC20115c.f68482h, "Done processing work!", new Object[0]);
                return null;
            } catch (Exception e14) {
                C20144g.m57928b(AbstractServiceC20115c.f68482h, e14, "Exception thrown by JobIntentService", new Object[0]);
                return null;
            }
        }

        @Override // android.os.AsyncTask
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Void r14) {
            AbstractServiceC20115c.this.m57764e();
        }

        @Override // android.os.AsyncTask
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onCancelled(Void r14) {
            AbstractServiceC20115c.this.m57764e();
        }
    }

    /* renamed from: com.salesforce.marketingcloud.c$b */
    public interface b {
        /* renamed from: a */
        e mo57768a();

        /* renamed from: b */
        IBinder mo57769b();
    }

    /* renamed from: com.salesforce.marketingcloud.c$c */
    public static final class c extends h {

        /* renamed from: d */
        private final Context f68493d;

        /* renamed from: e */
        private final PowerManager.WakeLock f68494e;

        /* renamed from: f */
        private final PowerManager.WakeLock f68495f;

        /* renamed from: g */
        boolean f68496g;

        /* renamed from: h */
        boolean f68497h;

        public c(Context context, ComponentName componentName) {
            super(componentName);
            this.f68493d = context.getApplicationContext();
            PowerManager powerManager = (PowerManager) context.getSystemService("power");
            PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, componentName.getClassName() + ":launch");
            this.f68494e = wakeLockNewWakeLock;
            wakeLockNewWakeLock.setReferenceCounted(false);
            PowerManager.WakeLock wakeLockNewWakeLock2 = powerManager.newWakeLock(1, componentName.getClassName() + ":run");
            this.f68495f = wakeLockNewWakeLock2;
            wakeLockNewWakeLock2.setReferenceCounted(false);
        }

        @Override // com.salesforce.marketingcloud.AbstractServiceC20115c.h
        /* renamed from: a */
        public void mo57771a(Intent intent) {
            Intent intent2 = new Intent(intent);
            intent2.setComponent(this.f68509a);
            C20144g.m57923a(AbstractServiceC20115c.f68482h, "Starting service for work: %s", intent);
            if (this.f68493d.startService(intent2) != null) {
                synchronized (this) {
                    try {
                        if (!this.f68496g) {
                            this.f68496g = true;
                            if (!this.f68497h) {
                                this.f68494e.acquire(60000L);
                            }
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            }
        }

        @Override // com.salesforce.marketingcloud.AbstractServiceC20115c.h
        /* renamed from: b */
        public void mo57772b() {
            synchronized (this) {
                try {
                    if (!this.f68497h) {
                        this.f68497h = true;
                        this.f68495f.acquire(600000L);
                        this.f68494e.release();
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }

        @Override // com.salesforce.marketingcloud.AbstractServiceC20115c.h
        /* renamed from: c */
        public void mo57773c() {
            synchronized (this) {
                this.f68496g = false;
            }
        }

        @Override // com.salesforce.marketingcloud.AbstractServiceC20115c.h
        /* renamed from: a */
        public void mo57770a() {
            synchronized (this) {
                try {
                    if (this.f68497h) {
                        if (this.f68496g) {
                            this.f68494e.acquire(60000L);
                        }
                        this.f68497h = false;
                        this.f68495f.release();
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    /* renamed from: com.salesforce.marketingcloud.c$d */
    public final class d implements e {

        /* renamed from: a */
        final Intent f68498a;

        /* renamed from: b */
        final int f68499b;

        public d(Intent intent, int i14) {
            this.f68498a = intent;
            this.f68499b = i14;
        }

        @Override // com.salesforce.marketingcloud.AbstractServiceC20115c.e
        /* renamed from: a */
        public void mo57774a() {
            C20144g.m57923a(AbstractServiceC20115c.f68482h, "Stopping self: #%d", Integer.valueOf(this.f68499b));
            AbstractServiceC20115c.this.stopSelf(this.f68499b);
        }

        @Override // com.salesforce.marketingcloud.AbstractServiceC20115c.e
        /* renamed from: b */
        public Intent mo57775b() {
            return this.f68498a;
        }
    }

    /* renamed from: com.salesforce.marketingcloud.c$e */
    public interface e {
        /* renamed from: a */
        void mo57774a();

        /* renamed from: b */
        Intent mo57775b();
    }

    /* renamed from: com.salesforce.marketingcloud.c$f */
    public static final class f extends JobServiceEngine implements b {

        /* renamed from: d */
        static final String f68501d = C20144g.m57918a("JobServiceEngineImpl");

        /* renamed from: a */
        final AbstractServiceC20115c f68502a;

        /* renamed from: b */
        final Object f68503b;

        /* renamed from: c */
        JobParameters f68504c;

        /* renamed from: com.salesforce.marketingcloud.c$f$a */
        public final class a implements e {

            /* renamed from: a */
            final JobWorkItem f68505a;

            public a(JobWorkItem jobWorkItem) {
                this.f68505a = jobWorkItem;
            }

            @Override // com.salesforce.marketingcloud.AbstractServiceC20115c.e
            /* renamed from: a */
            public void mo57774a() {
                synchronized (f.this.f68503b) {
                    try {
                        JobParameters jobParameters = f.this.f68504c;
                        if (jobParameters != null) {
                            jobParameters.completeWork(this.f68505a);
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            }

            @Override // com.salesforce.marketingcloud.AbstractServiceC20115c.e
            /* renamed from: b */
            public Intent mo57775b() {
                return this.f68505a.getIntent();
            }
        }

        public f(AbstractServiceC20115c abstractServiceC20115c) {
            super(abstractServiceC20115c);
            this.f68503b = new Object();
            this.f68502a = abstractServiceC20115c;
        }

        @Override // com.salesforce.marketingcloud.AbstractServiceC20115c.b
        /* renamed from: a */
        public e mo57768a() {
            synchronized (this.f68503b) {
                try {
                    JobParameters jobParameters = this.f68504c;
                    if (jobParameters == null) {
                        return null;
                    }
                    JobWorkItem jobWorkItemDequeueWork = jobParameters.dequeueWork();
                    if (jobWorkItemDequeueWork == null) {
                        return null;
                    }
                    jobWorkItemDequeueWork.getIntent().setExtrasClassLoader(this.f68502a.getClassLoader());
                    return new a(jobWorkItemDequeueWork);
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }

        @Override // com.salesforce.marketingcloud.AbstractServiceC20115c.b
        /* renamed from: b */
        public IBinder mo57769b() {
            return getBinder();
        }

        @Override // android.app.job.JobServiceEngine
        public boolean onStartJob(JobParameters jobParameters) {
            C20144g.m57923a(f68501d, "onStartJob: %s", jobParameters);
            this.f68504c = jobParameters;
            this.f68502a.m57762a(false);
            return true;
        }

        @Override // android.app.job.JobServiceEngine
        public boolean onStopJob(JobParameters jobParameters) {
            C20144g.m57923a(f68501d, "onStartJob: %s", jobParameters);
            boolean zM57763b = this.f68502a.m57763b();
            synchronized (this.f68503b) {
                this.f68504c = null;
            }
            return zM57763b;
        }
    }

    /* renamed from: com.salesforce.marketingcloud.c$g */
    public static final class g extends h {

        /* renamed from: d */
        private final JobInfo f68507d;

        /* renamed from: e */
        private final JobScheduler f68508e;

        public g(Context context, ComponentName componentName, int i14) {
            super(componentName);
            m57776a(i14);
            this.f68507d = new JobInfo.Builder(i14, this.f68509a).setOverrideDeadline(0L).build();
            this.f68508e = (JobScheduler) context.getApplicationContext().getSystemService("jobscheduler");
        }

        @Override // com.salesforce.marketingcloud.AbstractServiceC20115c.h
        /* renamed from: a */
        public void mo57771a(Intent intent) {
            C20144g.m57923a(AbstractServiceC20115c.f68482h, "Enqueueing work: %s", intent);
            try {
                this.f68508e.enqueue(this.f68507d, new JobWorkItem(intent));
            } catch (Exception e14) {
                C20144g.m57928b(AbstractServiceC20115c.f68482h, e14, "Unable to enqueue %s for work %s", Integer.valueOf(this.f68511c), intent);
            }
        }
    }

    /* renamed from: com.salesforce.marketingcloud.c$h */
    public static abstract class h {

        /* renamed from: a */
        final ComponentName f68509a;

        /* renamed from: b */
        boolean f68510b;

        /* renamed from: c */
        int f68511c;

        public h(ComponentName componentName) {
            this.f68509a = componentName;
        }

        /* renamed from: a */
        public void mo57770a() {
        }

        /* renamed from: a */
        public abstract void mo57771a(Intent intent);

        /* renamed from: a */
        public void m57776a(int i14) {
            if (!this.f68510b) {
                this.f68510b = true;
                this.f68511c = i14;
            } else {
                if (this.f68511c == i14) {
                    return;
                }
                throw new IllegalArgumentException("Given job ID " + i14 + " is different than previous " + this.f68511c);
            }
        }

        /* renamed from: b */
        public void mo57772b() {
        }

        /* renamed from: c */
        public void mo57773c() {
        }
    }

    /* renamed from: a */
    public e m57761a() {
        b bVar = this.f68485a;
        if (bVar != null) {
            return bVar.mo57768a();
        }
        synchronized (this.f68491g) {
            try {
                if (this.f68491g.size() <= 0) {
                    return null;
                }
                return this.f68491g.remove(0);
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: a */
    public abstract void mo57540a(@NonNull Intent intent);

    /* renamed from: b */
    public boolean m57763b() {
        a aVar = this.f68487c;
        if (aVar != null) {
            aVar.cancel(this.f68488d);
        }
        this.f68489e = true;
        return mo57543d();
    }

    /* renamed from: c */
    public boolean mo57542c() {
        return this.f68489e;
    }

    /* renamed from: d */
    public boolean mo57543d() {
        return true;
    }

    /* renamed from: e */
    public void m57764e() {
        ArrayList<d> arrayList = this.f68491g;
        if (arrayList != null) {
            synchronized (arrayList) {
                try {
                    this.f68487c = null;
                    ArrayList<d> arrayList2 = this.f68491g;
                    if (arrayList2 != null && arrayList2.size() > 0) {
                        m57762a(false);
                    } else if (!this.f68490f) {
                        this.f68486b.mo57770a();
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    @Override // android.app.Service
    public IBinder onBind(@NonNull Intent intent) {
        b bVar = this.f68485a;
        if (bVar == null) {
            return null;
        }
        IBinder iBinderMo57769b = bVar.mo57769b();
        C20144g.m57923a(f68482h, "Returning engine: %s", iBinderMo57769b);
        return iBinderMo57769b;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        C20144g.m57923a(f68482h, "CREATING: %s", this);
        this.f68485a = new f(this);
        this.f68486b = null;
    }

    @Override // android.app.Service
    public void onDestroy() {
        ArrayList<d> arrayList = this.f68491g;
        if (arrayList != null) {
            synchronized (arrayList) {
                this.f68490f = true;
                this.f68486b.mo57770a();
            }
        }
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i14, int i15) {
        if (this.f68491g == null) {
            C20144g.m57923a(f68482h, "Ignoring start command: %s", intent);
            return 2;
        }
        this.f68486b.mo57773c();
        C20144g.m57923a(f68482h, "Received compat start command #%d: %s", Integer.valueOf(i15), intent);
        synchronized (this.f68491g) {
            ArrayList<d> arrayList = this.f68491g;
            if (intent == null) {
                intent = new Intent();
            }
            arrayList.add(new d(intent, i15));
            m57762a(true);
        }
        return 3;
    }

    /* renamed from: a */
    public static void m57759a(@NonNull Context context, @NonNull ComponentName componentName, int i14, @NonNull Intent intent) {
        if (intent == null) {
            throw new IllegalArgumentException("work must not be null");
        }
        synchronized (f68483i) {
            h hVarM57758a = m57758a(context, componentName, true, i14);
            hVarM57758a.m57776a(i14);
            hVarM57758a.mo57771a(intent);
        }
    }

    /* renamed from: b */
    public void mo57541b(boolean z14) {
        this.f68488d = z14;
    }

    /* renamed from: a */
    public static void m57760a(@NonNull Context context, @NonNull Class cls, int i14, @NonNull Intent intent) {
        m57759a(context, new ComponentName(context, (Class<?>) cls), i14, intent);
    }

    /* renamed from: a */
    public void m57762a(boolean z14) {
        if (this.f68487c == null) {
            this.f68487c = new a();
            h hVar = this.f68486b;
            if (hVar != null && z14) {
                hVar.mo57772b();
            }
            C20144g.m57923a(f68482h, "Starting processor: %s", this.f68487c);
            this.f68487c.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    /* renamed from: a */
    public static h m57758a(Context context, ComponentName componentName, boolean z14, int i14) {
        HashMap<ComponentName, h> map = f68484j;
        h hVar = map.get(componentName);
        if (hVar != null) {
            return hVar;
        }
        if (!z14) {
            throw new IllegalArgumentException("Can't be here without a job id");
        }
        g gVar = new g(context, componentName, i14);
        map.put(componentName, gVar);
        return gVar;
    }
}
