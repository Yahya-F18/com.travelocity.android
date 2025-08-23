package com.bumptech.glide.manager;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.Network;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.manager.InterfaceC8821c;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import xe0.C82582f;
import xe0.C82588l;

/* loaded from: classes17.dex */
public final class SingletonConnectivityReceiver {

    /* renamed from: d */
    public static volatile SingletonConnectivityReceiver f44158d;

    /* renamed from: a */
    public final InterfaceC8817c f44159a;

    /* renamed from: b */
    public final Set<InterfaceC8821c.a> f44160b = new HashSet();

    /* renamed from: c */
    public boolean f44161c;

    public static final class FrameworkConnectivityMonitorPreApi24 implements InterfaceC8817c {

        /* renamed from: com.bumptech.glide.manager.SingletonConnectivityReceiver$FrameworkConnectivityMonitorPreApi24$1 */
        public class C88141 extends BroadcastReceiver {
            public C88141() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(@NonNull Context context, Intent intent) {
                FrameworkConnectivityMonitorPreApi24.this.m35372c();
            }
        }

        /* renamed from: c */
        public void m35372c() {
            throw null;
        }
    }

    /* renamed from: com.bumptech.glide.manager.SingletonConnectivityReceiver$a */
    public class C8815a implements C82582f.b<ConnectivityManager> {

        /* renamed from: a */
        public final /* synthetic */ Context f44162a;

        public C8815a(Context context) {
            this.f44162a = context;
        }

        @Override // xe0.C82582f.b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ConnectivityManager get() {
            return (ConnectivityManager) this.f44162a.getSystemService("connectivity");
        }
    }

    /* renamed from: com.bumptech.glide.manager.SingletonConnectivityReceiver$b */
    public class C8816b implements InterfaceC8821c.a {
        public C8816b() {
        }

        @Override // com.bumptech.glide.manager.InterfaceC8821c.a
        /* renamed from: a */
        public void mo35236a(boolean z14) {
            ArrayList arrayList;
            C82588l.m260878a();
            synchronized (SingletonConnectivityReceiver.this) {
                arrayList = new ArrayList(SingletonConnectivityReceiver.this.f44160b);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceC8821c.a) it.next()).mo35236a(z14);
            }
        }
    }

    /* renamed from: com.bumptech.glide.manager.SingletonConnectivityReceiver$c */
    public interface InterfaceC8817c {
        /* renamed from: a */
        void mo35374a();

        /* renamed from: b */
        boolean mo35375b();
    }

    /* renamed from: com.bumptech.glide.manager.SingletonConnectivityReceiver$d */
    public static final class C8818d implements InterfaceC8817c {

        /* renamed from: a */
        public boolean f44165a;

        /* renamed from: b */
        public final InterfaceC8821c.a f44166b;

        /* renamed from: c */
        public final C82582f.b<ConnectivityManager> f44167c;

        /* renamed from: d */
        public final ConnectivityManager.NetworkCallback f44168d = new a();

        /* renamed from: com.bumptech.glide.manager.SingletonConnectivityReceiver$d$a */
        public class a extends ConnectivityManager.NetworkCallback {

            /* renamed from: com.bumptech.glide.manager.SingletonConnectivityReceiver$d$a$a, reason: collision with other inner class name */
            public class RunnableC89365a implements Runnable {

                /* renamed from: d */
                public final /* synthetic */ boolean f44170d;

                public RunnableC89365a(boolean z14) {
                    this.f44170d = z14;
                }

                @Override // java.lang.Runnable
                public void run() {
                    a.this.m35376a(this.f44170d);
                }
            }

            public a() {
            }

            /* renamed from: a */
            public void m35376a(boolean z14) {
                C82588l.m260878a();
                C8818d c8818d = C8818d.this;
                boolean z15 = c8818d.f44165a;
                c8818d.f44165a = z14;
                if (z15 != z14) {
                    c8818d.f44166b.mo35236a(z14);
                }
            }

            /* renamed from: b */
            public final void m35377b(boolean z14) {
                C82588l.m260897t(new RunnableC89365a(z14));
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(@NonNull Network network) {
                m35377b(true);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(@NonNull Network network) {
                m35377b(false);
            }
        }

        public C8818d(C82582f.b<ConnectivityManager> bVar, InterfaceC8821c.a aVar) {
            this.f44167c = bVar;
            this.f44166b = aVar;
        }

        @Override // com.bumptech.glide.manager.SingletonConnectivityReceiver.InterfaceC8817c
        /* renamed from: a */
        public void mo35374a() {
            this.f44167c.get().unregisterNetworkCallback(this.f44168d);
        }

        @Override // com.bumptech.glide.manager.SingletonConnectivityReceiver.InterfaceC8817c
        @SuppressLint({"MissingPermission"})
        /* renamed from: b */
        public boolean mo35375b() {
            this.f44165a = this.f44167c.get().getActiveNetwork() != null;
            try {
                this.f44167c.get().registerDefaultNetworkCallback(this.f44168d);
                return true;
            } catch (RuntimeException e14) {
                if (Log.isLoggable("ConnectivityMonitor", 5)) {
                    Log.w("ConnectivityMonitor", "Failed to register callback", e14);
                }
                return false;
            }
        }
    }

    public SingletonConnectivityReceiver(@NonNull Context context) {
        this.f44159a = new C8818d(C82582f.m260860a(new C8815a(context)), new C8816b());
    }

    /* renamed from: a */
    public static SingletonConnectivityReceiver m35367a(@NonNull Context context) {
        if (f44158d == null) {
            synchronized (SingletonConnectivityReceiver.class) {
                try {
                    if (f44158d == null) {
                        f44158d = new SingletonConnectivityReceiver(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return f44158d;
    }

    /* renamed from: b */
    public final void m35368b() {
        if (this.f44161c || this.f44160b.isEmpty()) {
            return;
        }
        this.f44161c = this.f44159a.mo35375b();
    }

    /* renamed from: c */
    public final void m35369c() {
        if (this.f44161c && this.f44160b.isEmpty()) {
            this.f44159a.mo35374a();
            this.f44161c = false;
        }
    }

    /* renamed from: d */
    public synchronized void m35370d(InterfaceC8821c.a aVar) {
        this.f44160b.add(aVar);
        m35368b();
    }

    /* renamed from: e */
    public synchronized void m35371e(InterfaceC8821c.a aVar) {
        this.f44160b.remove(aVar);
        m35369c();
    }
}
