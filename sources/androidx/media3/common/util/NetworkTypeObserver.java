package androidx.media3.common.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.Looper;
import android.telephony.TelephonyCallback;
import android.telephony.TelephonyDisplayInfo;
import android.telephony.TelephonyManager;
import com.expedia.universalloginv2.navigation.ULScreensKt;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public final class NetworkTypeObserver {

    /* renamed from: e */
    public static NetworkTypeObserver f22961e;

    /* renamed from: a */
    public final Handler f22962a = new Handler(Looper.getMainLooper());

    /* renamed from: b */
    public final CopyOnWriteArrayList<WeakReference<InterfaceC4175c>> f22963b = new CopyOnWriteArrayList<>();

    /* renamed from: c */
    public final Object f22964c = new Object();

    /* renamed from: d */
    public int f22965d = 0;

    public final class Receiver extends BroadcastReceiver {
        private Receiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int iM19063g = NetworkTypeObserver.m19063g(context);
            if (C4197k0.f23020a < 31 || iM19063g != 5) {
                NetworkTypeObserver.this.m19067j(iM19063g);
            } else {
                C4174b.m19068a(context, NetworkTypeObserver.this);
            }
        }
    }

    /* renamed from: androidx.media3.common.util.NetworkTypeObserver$b */
    public static final class C4174b {

        /* renamed from: androidx.media3.common.util.NetworkTypeObserver$b$a */
        public static final class a extends TelephonyCallback implements TelephonyCallback.DisplayInfoListener {

            /* renamed from: a */
            public final NetworkTypeObserver f22966a;

            public a(NetworkTypeObserver networkTypeObserver) {
                this.f22966a = networkTypeObserver;
            }

            public void onDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) {
                int overrideNetworkType = telephonyDisplayInfo.getOverrideNetworkType();
                this.f22966a.m19067j(overrideNetworkType == 3 || overrideNetworkType == 4 || overrideNetworkType == 5 ? 10 : 5);
            }
        }

        /* renamed from: a */
        public static void m19068a(Context context, NetworkTypeObserver networkTypeObserver) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) C4176a.m19074e((TelephonyManager) context.getSystemService(ULScreensKt.PHONE));
                a aVar = new a(networkTypeObserver);
                telephonyManager.registerTelephonyCallback(context.getMainExecutor(), aVar);
                telephonyManager.unregisterTelephonyCallback(aVar);
            } catch (RuntimeException unused) {
                networkTypeObserver.m19067j(5);
            }
        }
    }

    /* renamed from: androidx.media3.common.util.NetworkTypeObserver$c */
    public interface InterfaceC4175c {
        /* renamed from: a */
        void mo19069a(int i14);
    }

    public NetworkTypeObserver(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        context.registerReceiver(new Receiver(), intentFilter);
    }

    /* renamed from: d */
    public static synchronized NetworkTypeObserver m19061d(Context context) {
        try {
            if (f22961e == null) {
                f22961e = new NetworkTypeObserver(context);
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return f22961e;
    }

    /* renamed from: e */
    public static int m19062e(NetworkInfo networkInfo) {
        switch (networkInfo.getSubtype()) {
            case 1:
            case 2:
                return 3;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 14:
            case 15:
            case 17:
                return 4;
            case 13:
                return 5;
            case 16:
            case 19:
            default:
                return 6;
            case 18:
                return 2;
            case 20:
                return C4197k0.f23020a >= 29 ? 9 : 0;
        }
    }

    /* renamed from: g */
    public static int m19063g(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        int i14 = 0;
        if (connectivityManager == null) {
            return 0;
        }
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            i14 = 1;
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                int type = activeNetworkInfo.getType();
                if (type != 0) {
                    if (type == 1) {
                        return 2;
                    }
                    if (type != 4 && type != 5) {
                        if (type != 6) {
                            return type != 9 ? 8 : 7;
                        }
                        return 5;
                    }
                }
                return m19062e(activeNetworkInfo);
            }
        } catch (SecurityException unused) {
        }
        return i14;
    }

    /* renamed from: f */
    public int m19064f() {
        int i14;
        synchronized (this.f22964c) {
            i14 = this.f22965d;
        }
        return i14;
    }

    /* renamed from: h */
    public void m19065h(final InterfaceC4175c interfaceC4175c) {
        m19066i();
        this.f22963b.add(new WeakReference<>(interfaceC4175c));
        this.f22962a.post(new Runnable() { // from class: androidx.media3.common.util.t
            @Override // java.lang.Runnable
            public final void run() {
                interfaceC4175c.mo19069a(this.f23066d.m19064f());
            }
        });
    }

    /* renamed from: i */
    public final void m19066i() {
        Iterator<WeakReference<InterfaceC4175c>> it = this.f22963b.iterator();
        while (it.hasNext()) {
            WeakReference<InterfaceC4175c> next = it.next();
            if (next.get() == null) {
                this.f22963b.remove(next);
            }
        }
    }

    /* renamed from: j */
    public final void m19067j(int i14) {
        synchronized (this.f22964c) {
            try {
                if (this.f22965d == i14) {
                    return;
                }
                this.f22965d = i14;
                Iterator<WeakReference<InterfaceC4175c>> it = this.f22963b.iterator();
                while (it.hasNext()) {
                    WeakReference<InterfaceC4175c> next = it.next();
                    InterfaceC4175c interfaceC4175c = next.get();
                    if (interfaceC4175c != null) {
                        interfaceC4175c.mo19069a(i14);
                    } else {
                        this.f22963b.remove(next);
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }
}
