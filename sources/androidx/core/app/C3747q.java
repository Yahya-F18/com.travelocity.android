package androidx.core.app;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.util.Log;
import androidx.annotation.NonNull;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p048c.InterfaceC7288a;

/* compiled from: NotificationManagerCompat.java */
/* renamed from: androidx.core.app.q */
/* loaded from: classes.dex */
public final class C3747q {

    /* renamed from: d */
    public static String f21153d;

    /* renamed from: g */
    public static d f21156g;

    /* renamed from: a */
    public final Context f21157a;

    /* renamed from: b */
    public final NotificationManager f21158b;

    /* renamed from: c */
    public static final Object f21152c = new Object();

    /* renamed from: e */
    public static Set<String> f21154e = new HashSet();

    /* renamed from: f */
    public static final Object f21155f = new Object();

    /* compiled from: NotificationManagerCompat.java */
    /* renamed from: androidx.core.app.q$a */
    public static class a {
        /* renamed from: a */
        public static boolean m16425a(NotificationManager notificationManager) {
            return notificationManager.areNotificationsEnabled();
        }

        /* renamed from: b */
        public static int m16426b(NotificationManager notificationManager) {
            return notificationManager.getImportance();
        }
    }

    /* compiled from: NotificationManagerCompat.java */
    /* renamed from: androidx.core.app.q$b */
    public static class b implements e {

        /* renamed from: a */
        public final String f21159a;

        /* renamed from: b */
        public final int f21160b;

        /* renamed from: c */
        public final String f21161c;

        /* renamed from: d */
        public final Notification f21162d;

        public b(String str, int i14, String str2, Notification notification) {
            this.f21159a = str;
            this.f21160b = i14;
            this.f21161c = str2;
            this.f21162d = notification;
        }

        @Override // androidx.core.app.C3747q.e
        /* renamed from: a */
        public void mo16427a(InterfaceC7288a interfaceC7288a) throws RemoteException {
            interfaceC7288a.mo30703t(this.f21159a, this.f21160b, this.f21161c, this.f21162d);
        }

        @NonNull
        public String toString() {
            return "NotifyTask[packageName:" + this.f21159a + ", id:" + this.f21160b + ", tag:" + this.f21161c + "]";
        }
    }

    /* compiled from: NotificationManagerCompat.java */
    /* renamed from: androidx.core.app.q$c */
    public static class c {

        /* renamed from: a */
        public final ComponentName f21163a;

        /* renamed from: b */
        public final IBinder f21164b;

        public c(ComponentName componentName, IBinder iBinder) {
            this.f21163a = componentName;
            this.f21164b = iBinder;
        }
    }

    /* compiled from: NotificationManagerCompat.java */
    /* renamed from: androidx.core.app.q$d */
    public static class d implements Handler.Callback, ServiceConnection {

        /* renamed from: d */
        public final Context f21165d;

        /* renamed from: e */
        public final HandlerThread f21166e;

        /* renamed from: f */
        public final Handler f21167f;

        /* renamed from: g */
        public final Map<ComponentName, a> f21168g = new HashMap();

        /* renamed from: h */
        public Set<String> f21169h = new HashSet();

        /* compiled from: NotificationManagerCompat.java */
        /* renamed from: androidx.core.app.q$d$a */
        public static class a {

            /* renamed from: a */
            public final ComponentName f21170a;

            /* renamed from: c */
            public InterfaceC7288a f21172c;

            /* renamed from: b */
            public boolean f21171b = false;

            /* renamed from: d */
            public ArrayDeque<e> f21173d = new ArrayDeque<>();

            /* renamed from: e */
            public int f21174e = 0;

            public a(ComponentName componentName) {
                this.f21170a = componentName;
            }
        }

        public d(Context context) {
            this.f21165d = context;
            HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
            this.f21166e = handlerThread;
            handlerThread.start();
            this.f21167f = new Handler(handlerThread.getLooper(), this);
        }

        /* renamed from: a */
        public final boolean m16428a(a aVar) {
            if (aVar.f21171b) {
                return true;
            }
            boolean zBindService = this.f21165d.bindService(new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(aVar.f21170a), this, 33);
            aVar.f21171b = zBindService;
            if (zBindService) {
                aVar.f21174e = 0;
            } else {
                Log.w("NotifManCompat", "Unable to bind to listener " + aVar.f21170a);
                this.f21165d.unbindService(this);
            }
            return aVar.f21171b;
        }

        /* renamed from: b */
        public final void m16429b(a aVar) {
            if (aVar.f21171b) {
                this.f21165d.unbindService(this);
                aVar.f21171b = false;
            }
            aVar.f21172c = null;
        }

        /* renamed from: c */
        public final void m16430c(e eVar) {
            m16437j();
            for (a aVar : this.f21168g.values()) {
                aVar.f21173d.add(eVar);
                m16434g(aVar);
            }
        }

        /* renamed from: d */
        public final void m16431d(ComponentName componentName) {
            a aVar = this.f21168g.get(componentName);
            if (aVar != null) {
                m16434g(aVar);
            }
        }

        /* renamed from: e */
        public final void m16432e(ComponentName componentName, IBinder iBinder) {
            a aVar = this.f21168g.get(componentName);
            if (aVar != null) {
                aVar.f21172c = InterfaceC7288a.a.m30704S(iBinder);
                aVar.f21174e = 0;
                m16434g(aVar);
            }
        }

        /* renamed from: f */
        public final void m16433f(ComponentName componentName) {
            a aVar = this.f21168g.get(componentName);
            if (aVar != null) {
                m16429b(aVar);
            }
        }

        /* renamed from: g */
        public final void m16434g(a aVar) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Processing component " + aVar.f21170a + ", " + aVar.f21173d.size() + " queued tasks");
            }
            if (aVar.f21173d.isEmpty()) {
                return;
            }
            if (!m16428a(aVar) || aVar.f21172c == null) {
                m16436i(aVar);
                return;
            }
            while (true) {
                e eVarPeek = aVar.f21173d.peek();
                if (eVarPeek == null) {
                    break;
                }
                try {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Sending task " + eVarPeek);
                    }
                    eVarPeek.mo16427a(aVar.f21172c);
                    aVar.f21173d.remove();
                } catch (DeadObjectException unused) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Remote service has died: " + aVar.f21170a);
                    }
                } catch (RemoteException e14) {
                    Log.w("NotifManCompat", "RemoteException communicating with " + aVar.f21170a, e14);
                }
            }
            if (aVar.f21173d.isEmpty()) {
                return;
            }
            m16436i(aVar);
        }

        /* renamed from: h */
        public void m16435h(e eVar) {
            this.f21167f.obtainMessage(0, eVar).sendToTarget();
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i14 = message.what;
            if (i14 == 0) {
                m16430c((e) message.obj);
                return true;
            }
            if (i14 == 1) {
                c cVar = (c) message.obj;
                m16432e(cVar.f21163a, cVar.f21164b);
                return true;
            }
            if (i14 == 2) {
                m16433f((ComponentName) message.obj);
                return true;
            }
            if (i14 != 3) {
                return false;
            }
            m16431d((ComponentName) message.obj);
            return true;
        }

        /* renamed from: i */
        public final void m16436i(a aVar) {
            if (this.f21167f.hasMessages(3, aVar.f21170a)) {
                return;
            }
            int i14 = aVar.f21174e;
            int i15 = i14 + 1;
            aVar.f21174e = i15;
            if (i15 <= 6) {
                int i16 = (1 << i14) * 1000;
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Log.d("NotifManCompat", "Scheduling retry for " + i16 + " ms");
                }
                this.f21167f.sendMessageDelayed(this.f21167f.obtainMessage(3, aVar.f21170a), i16);
                return;
            }
            Log.w("NotifManCompat", "Giving up on delivering " + aVar.f21173d.size() + " tasks to " + aVar.f21170a + " after " + aVar.f21174e + " retries");
            aVar.f21173d.clear();
        }

        /* renamed from: j */
        public final void m16437j() {
            Set<String> setM16419d = C3747q.m16419d(this.f21165d);
            if (setM16419d.equals(this.f21169h)) {
                return;
            }
            this.f21169h = setM16419d;
            List<ResolveInfo> listQueryIntentServices = this.f21165d.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
            HashSet<ComponentName> hashSet = new HashSet();
            for (ResolveInfo resolveInfo : listQueryIntentServices) {
                if (setM16419d.contains(resolveInfo.serviceInfo.packageName)) {
                    ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                    ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                    if (resolveInfo.serviceInfo.permission != null) {
                        Log.w("NotifManCompat", "Permission present on component " + componentName + ", not adding listener record.");
                    } else {
                        hashSet.add(componentName);
                    }
                }
            }
            for (ComponentName componentName2 : hashSet) {
                if (!this.f21168g.containsKey(componentName2)) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Adding listener record for " + componentName2);
                    }
                    this.f21168g.put(componentName2, new a(componentName2));
                }
            }
            Iterator<Map.Entry<ComponentName, a>> it = this.f21168g.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<ComponentName, a> next = it.next();
                if (!hashSet.contains(next.getKey())) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Removing listener record for " + next.getKey());
                    }
                    m16429b(next.getValue());
                    it.remove();
                }
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Connected to service " + componentName);
            }
            this.f21167f.obtainMessage(1, new c(componentName, iBinder)).sendToTarget();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Disconnected from service " + componentName);
            }
            this.f21167f.obtainMessage(2, componentName).sendToTarget();
        }
    }

    /* compiled from: NotificationManagerCompat.java */
    /* renamed from: androidx.core.app.q$e */
    public interface e {
        /* renamed from: a */
        void mo16427a(InterfaceC7288a interfaceC7288a) throws RemoteException;
    }

    public C3747q(Context context) {
        this.f21157a = context;
        this.f21158b = (NotificationManager) context.getSystemService("notification");
    }

    @NonNull
    /* renamed from: c */
    public static C3747q m16418c(@NonNull Context context) {
        return new C3747q(context);
    }

    @NonNull
    /* renamed from: d */
    public static Set<String> m16419d(@NonNull Context context) {
        Set<String> set;
        String string = Settings.Secure.getString(context.getContentResolver(), "enabled_notification_listeners");
        synchronized (f21152c) {
            if (string != null) {
                try {
                    if (!string.equals(f21153d)) {
                        String[] strArrSplit = string.split(":", -1);
                        HashSet hashSet = new HashSet(strArrSplit.length);
                        for (String str : strArrSplit) {
                            ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
                            if (componentNameUnflattenFromString != null) {
                                hashSet.add(componentNameUnflattenFromString.getPackageName());
                            }
                        }
                        f21154e = hashSet;
                        f21153d = string;
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            set = f21154e;
        }
        return set;
    }

    /* renamed from: g */
    public static boolean m16420g(Notification notification) {
        Bundle bundleM16282a = C3743m.m16282a(notification);
        return bundleM16282a != null && bundleM16282a.getBoolean("android.support.useSideChannel");
    }

    /* renamed from: a */
    public boolean m16421a() {
        return a.m16425a(this.f21158b);
    }

    /* renamed from: b */
    public void m16422b(String str, int i14) {
        this.f21158b.cancel(str, i14);
    }

    /* renamed from: e */
    public void m16423e(String str, int i14, @NonNull Notification notification) {
        if (!m16420g(notification)) {
            this.f21158b.notify(str, i14, notification);
        } else {
            m16424f(new b(this.f21157a.getPackageName(), i14, str, notification));
            this.f21158b.cancel(str, i14);
        }
    }

    /* renamed from: f */
    public final void m16424f(e eVar) {
        synchronized (f21155f) {
            try {
                if (f21156g == null) {
                    f21156g = new d(this.f21157a.getApplicationContext());
                }
                f21156g.m16435h(eVar);
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }
}
