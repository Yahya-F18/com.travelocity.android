package gm3;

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
import com.google.android.play.core.review.C19177e;
import com.google.android.play.core.review.internal.zzu;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: com.google.android.play:review@@2.0.1 */
/* renamed from: gm3.t */
/* loaded from: classes10.dex */
public final class C30387t {

    /* renamed from: o */
    public static final Map f113657o = new HashMap();

    /* renamed from: a */
    public final Context f113658a;

    /* renamed from: b */
    public final C30376i f113659b;

    /* renamed from: g */
    public boolean f113664g;

    /* renamed from: h */
    public final Intent f113665h;

    /* renamed from: l */
    public ServiceConnection f113669l;

    /* renamed from: m */
    public IInterface f113670m;

    /* renamed from: n */
    public final C19177e f113671n;

    /* renamed from: d */
    public final List f113661d = new ArrayList();

    /* renamed from: e */
    public final Set f113662e = new HashSet();

    /* renamed from: f */
    public final Object f113663f = new Object();

    /* renamed from: j */
    public final IBinder.DeathRecipient f113667j = new IBinder.DeathRecipient() { // from class: gm3.l
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            C30387t.m90749h(this.f113649a);
        }
    };

    /* renamed from: k */
    public final AtomicInteger f113668k = new AtomicInteger(0);

    /* renamed from: c */
    public final String f113660c = "com.google.android.finsky.inappreviewservice.InAppReviewService";

    /* renamed from: i */
    public final WeakReference f113666i = new WeakReference(null);

    public C30387t(Context context, C30376i c30376i, String str, Intent intent, C19177e c19177e, InterfaceC30382o interfaceC30382o, byte[] bArr) {
        this.f113658a = context;
        this.f113659b = c30376i;
        this.f113665h = intent;
        this.f113671n = c19177e;
    }

    /* renamed from: h */
    public static /* synthetic */ void m90749h(C30387t c30387t) {
        c30387t.f113659b.m90740d("reportBinderDeath", new Object[0]);
        InterfaceC30382o interfaceC30382o = (InterfaceC30382o) c30387t.f113666i.get();
        if (interfaceC30382o != null) {
            c30387t.f113659b.m90740d("calling onBinderDied", new Object[0]);
            interfaceC30382o.zza();
        } else {
            c30387t.f113659b.m90740d("%s : Binder has died.", c30387t.f113660c);
            Iterator it = c30387t.f113661d.iterator();
            while (it.hasNext()) {
                ((AbstractRunnableC30377j) it.next()).m90743c(c30387t.m90762s());
            }
            c30387t.f113661d.clear();
        }
        c30387t.m90763t();
    }

    /* renamed from: m */
    public static /* bridge */ /* synthetic */ void m90754m(C30387t c30387t, AbstractRunnableC30377j abstractRunnableC30377j) {
        if (c30387t.f113670m != null || c30387t.f113664g) {
            if (!c30387t.f113664g) {
                abstractRunnableC30377j.run();
                return;
            } else {
                c30387t.f113659b.m90740d("Waiting to bind to the service.", new Object[0]);
                c30387t.f113661d.add(abstractRunnableC30377j);
                return;
            }
        }
        c30387t.f113659b.m90740d("Initiate binding to the service.", new Object[0]);
        c30387t.f113661d.add(abstractRunnableC30377j);
        ServiceConnectionC30386s serviceConnectionC30386s = new ServiceConnectionC30386s(c30387t, null);
        c30387t.f113669l = serviceConnectionC30386s;
        c30387t.f113664g = true;
        if (c30387t.f113658a.bindService(c30387t.f113665h, serviceConnectionC30386s, 1)) {
            return;
        }
        c30387t.f113659b.m90740d("Failed to bind to the service.", new Object[0]);
        c30387t.f113664g = false;
        Iterator it = c30387t.f113661d.iterator();
        while (it.hasNext()) {
            ((AbstractRunnableC30377j) it.next()).m90743c(new zzu());
        }
        c30387t.f113661d.clear();
    }

    /* renamed from: n */
    public static /* bridge */ /* synthetic */ void m90755n(C30387t c30387t) throws RemoteException {
        c30387t.f113659b.m90740d("linkToDeath", new Object[0]);
        try {
            c30387t.f113670m.asBinder().linkToDeath(c30387t.f113667j, 0);
        } catch (RemoteException e14) {
            c30387t.f113659b.m90739c(e14, "linkToDeath failed", new Object[0]);
        }
    }

    /* renamed from: o */
    public static /* bridge */ /* synthetic */ void m90756o(C30387t c30387t) {
        c30387t.f113659b.m90740d("unlinkToDeath", new Object[0]);
        c30387t.f113670m.asBinder().unlinkToDeath(c30387t.f113667j, 0);
    }

    /* renamed from: c */
    public final Handler m90757c() {
        Handler handler;
        Map map = f113657o;
        synchronized (map) {
            try {
                if (!map.containsKey(this.f113660c)) {
                    HandlerThread handlerThread = new HandlerThread(this.f113660c, 10);
                    handlerThread.start();
                    map.put(this.f113660c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(this.f113660c);
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return handler;
    }

    /* renamed from: e */
    public final IInterface m90758e() {
        return this.f113670m;
    }

    /* renamed from: p */
    public final void m90759p(AbstractRunnableC30377j abstractRunnableC30377j, final TaskCompletionSource taskCompletionSource) {
        synchronized (this.f113663f) {
            this.f113662e.add(taskCompletionSource);
            taskCompletionSource.getTask().addOnCompleteListener(new OnCompleteListener() { // from class: gm3.k
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    this.f113647a.m90760q(taskCompletionSource, task);
                }
            });
        }
        synchronized (this.f113663f) {
            try {
                if (this.f113668k.getAndIncrement() > 0) {
                    this.f113659b.m90737a("Already connected to the service.", new Object[0]);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        m90757c().post(new C30380m(this, abstractRunnableC30377j.m90742b(), abstractRunnableC30377j));
    }

    /* renamed from: q */
    public final /* synthetic */ void m90760q(TaskCompletionSource taskCompletionSource, Task task) {
        synchronized (this.f113663f) {
            this.f113662e.remove(taskCompletionSource);
        }
    }

    /* renamed from: r */
    public final void m90761r(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f113663f) {
            this.f113662e.remove(taskCompletionSource);
        }
        synchronized (this.f113663f) {
            try {
                if (this.f113668k.get() > 0 && this.f113668k.decrementAndGet() > 0) {
                    this.f113659b.m90740d("Leaving the connection open for other ongoing calls.", new Object[0]);
                } else {
                    m90757c().post(new C30381n(this));
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: s */
    public final RemoteException m90762s() {
        return new RemoteException(String.valueOf(this.f113660c).concat(" : Binder has died."));
    }

    /* renamed from: t */
    public final void m90763t() {
        synchronized (this.f113663f) {
            try {
                Iterator it = this.f113662e.iterator();
                while (it.hasNext()) {
                    ((TaskCompletionSource) it.next()).trySetException(m90762s());
                }
                this.f113662e.clear();
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }
}
