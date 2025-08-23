package com.google.android.play.core.appupdate.internal;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.core.appupdate.C19162p;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* renamed from: com.google.android.play.core.appupdate.internal.b0 */
/* loaded from: classes10.dex */
public final class C19130b0 {

    /* renamed from: o */
    public static final Map f63249o = new HashMap();

    /* renamed from: a */
    public final Context f63250a;

    /* renamed from: b */
    public final C19146q f63251b;

    /* renamed from: g */
    public boolean f63256g;

    /* renamed from: h */
    public final Intent f63257h;

    /* renamed from: l */
    public ServiceConnection f63261l;

    /* renamed from: m */
    public IInterface f63262m;

    /* renamed from: n */
    public final C19162p f63263n;

    /* renamed from: d */
    public final List f63253d = new ArrayList();

    /* renamed from: e */
    public final Set f63254e = new HashSet();

    /* renamed from: f */
    public final Object f63255f = new Object();

    /* renamed from: j */
    public final IBinder.DeathRecipient f63259j = new IBinder.DeathRecipient() { // from class: com.google.android.play.core.appupdate.internal.t
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            C19130b0.m52149j(this.f63283a);
        }
    };

    /* renamed from: k */
    public final AtomicInteger f63260k = new AtomicInteger(0);

    /* renamed from: c */
    public final String f63252c = "AppUpdateService";

    /* renamed from: i */
    public final WeakReference f63258i = new WeakReference(null);

    public C19130b0(Context context, C19146q c19146q, String str, Intent intent, C19162p c19162p, InterfaceC19152w interfaceC19152w) {
        this.f63250a = context;
        this.f63251b = c19146q;
        this.f63257h = intent;
        this.f63263n = c19162p;
    }

    /* renamed from: j */
    public static /* synthetic */ void m52149j(C19130b0 c19130b0) {
        c19130b0.f63251b.m52183d("reportBinderDeath", new Object[0]);
        InterfaceC19152w interfaceC19152w = (InterfaceC19152w) c19130b0.f63258i.get();
        if (interfaceC19152w != null) {
            c19130b0.f63251b.m52183d("calling onBinderDied", new Object[0]);
            interfaceC19152w.zza();
        } else {
            c19130b0.f63251b.m52183d("%s : Binder has died.", c19130b0.f63252c);
            Iterator it = c19130b0.f63253d.iterator();
            while (it.hasNext()) {
                ((AbstractRunnableC19147r) it.next()).m52187c(c19130b0.m52163v());
            }
            c19130b0.f63253d.clear();
        }
        synchronized (c19130b0.f63255f) {
            c19130b0.m52164w();
        }
    }

    /* renamed from: n */
    public static /* bridge */ /* synthetic */ void m52153n(final C19130b0 c19130b0, final TaskCompletionSource taskCompletionSource) {
        c19130b0.f63254e.add(taskCompletionSource);
        taskCompletionSource.getTask().addOnCompleteListener(new OnCompleteListener() { // from class: com.google.android.play.core.appupdate.internal.s
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                this.f63281a.m52161t(taskCompletionSource, task);
            }
        });
    }

    /* renamed from: p */
    public static /* bridge */ /* synthetic */ void m52155p(C19130b0 c19130b0, AbstractRunnableC19147r abstractRunnableC19147r) {
        if (c19130b0.f63262m != null || c19130b0.f63256g) {
            if (!c19130b0.f63256g) {
                abstractRunnableC19147r.run();
                return;
            } else {
                c19130b0.f63251b.m52183d("Waiting to bind to the service.", new Object[0]);
                c19130b0.f63253d.add(abstractRunnableC19147r);
                return;
            }
        }
        c19130b0.f63251b.m52183d("Initiate binding to the service.", new Object[0]);
        c19130b0.f63253d.add(abstractRunnableC19147r);
        ServiceConnectionC19128a0 serviceConnectionC19128a0 = new ServiceConnectionC19128a0(c19130b0, null);
        c19130b0.f63261l = serviceConnectionC19128a0;
        c19130b0.f63256g = true;
        if (c19130b0.f63250a.bindService(c19130b0.f63257h, serviceConnectionC19128a0, 1)) {
            return;
        }
        c19130b0.f63251b.m52183d("Failed to bind to the service.", new Object[0]);
        c19130b0.f63256g = false;
        Iterator it = c19130b0.f63253d.iterator();
        while (it.hasNext()) {
            ((AbstractRunnableC19147r) it.next()).m52187c(new zzy());
        }
        c19130b0.f63253d.clear();
    }

    /* renamed from: q */
    public static /* bridge */ /* synthetic */ void m52156q(C19130b0 c19130b0) throws RemoteException {
        c19130b0.f63251b.m52183d("linkToDeath", new Object[0]);
        try {
            c19130b0.f63262m.asBinder().linkToDeath(c19130b0.f63259j, 0);
        } catch (RemoteException e14) {
            c19130b0.f63251b.m52182c(e14, "linkToDeath failed", new Object[0]);
        }
    }

    /* renamed from: r */
    public static /* bridge */ /* synthetic */ void m52157r(C19130b0 c19130b0) {
        c19130b0.f63251b.m52183d("unlinkToDeath", new Object[0]);
        c19130b0.f63262m.asBinder().unlinkToDeath(c19130b0.f63259j, 0);
    }

    /* renamed from: c */
    public final Handler m52158c() {
        Handler handler;
        Map map = f63249o;
        synchronized (map) {
            try {
                if (!map.containsKey(this.f63252c)) {
                    HandlerThread handlerThread = new HandlerThread(this.f63252c, 10);
                    handlerThread.start();
                    map.put(this.f63252c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(this.f63252c);
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return handler;
    }

    /* renamed from: e */
    public final IInterface m52159e() {
        return this.f63262m;
    }

    /* renamed from: s */
    public final void m52160s(AbstractRunnableC19147r abstractRunnableC19147r, TaskCompletionSource taskCompletionSource) {
        m52158c().post(new C19150u(this, abstractRunnableC19147r.m52186b(), taskCompletionSource, abstractRunnableC19147r));
    }

    /* renamed from: t */
    public final /* synthetic */ void m52161t(TaskCompletionSource taskCompletionSource, Task task) {
        synchronized (this.f63255f) {
            this.f63254e.remove(taskCompletionSource);
        }
    }

    /* renamed from: u */
    public final void m52162u(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f63255f) {
            this.f63254e.remove(taskCompletionSource);
        }
        m52158c().post(new C19151v(this));
    }

    /* renamed from: v */
    public final RemoteException m52163v() {
        return new RemoteException(String.valueOf(this.f63252c).concat(" : Binder has died."));
    }

    /* renamed from: w */
    public final void m52164w() {
        Iterator it = this.f63254e.iterator();
        while (it.hasNext()) {
            ((TaskCompletionSource) it.next()).trySetException(m52163v());
        }
        this.f63254e.clear();
    }
}
