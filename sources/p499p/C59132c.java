package p499p;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import p030b.InterfaceC5802a;
import p030b.InterfaceC5803b;

/* compiled from: CustomTabsClient.java */
/* renamed from: p.c */
/* loaded from: classes.dex */
public class C59132c {

    /* renamed from: a */
    public final InterfaceC5803b f235124a;

    /* renamed from: b */
    public final ComponentName f235125b;

    /* renamed from: c */
    public final Context f235126c;

    public C59132c(InterfaceC5803b interfaceC5803b, ComponentName componentName, Context context) {
        this.f235124a = interfaceC5803b;
        this.f235125b = componentName;
        this.f235126c = context;
    }

    /* renamed from: a */
    public static boolean m185034a(@NonNull Context context, String str, @NonNull AbstractServiceConnectionC59134e abstractServiceConnectionC59134e) {
        abstractServiceConnectionC59134e.m185049b(context.getApplicationContext());
        Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
        if (!TextUtils.isEmpty(str)) {
            intent.setPackage(str);
        }
        return context.bindService(intent, abstractServiceConnectionC59134e, 33);
    }

    /* renamed from: b */
    public static boolean m185035b(@NonNull Context context, @NonNull String str) {
        if (str == null) {
            return false;
        }
        Context applicationContext = context.getApplicationContext();
        try {
            return m185034a(applicationContext, str, new a(applicationContext));
        } catch (SecurityException unused) {
            return false;
        }
    }

    /* renamed from: c */
    public final InterfaceC5802a.a m185036c(C59131b c59131b) {
        return new b(c59131b);
    }

    /* renamed from: d */
    public C59135f m185037d(C59131b c59131b) {
        return m185038e(c59131b, null);
    }

    /* renamed from: e */
    public final C59135f m185038e(C59131b c59131b, PendingIntent pendingIntent) {
        boolean zMo26260n;
        InterfaceC5802a.a aVarM185036c = m185036c(c59131b);
        try {
            if (pendingIntent != null) {
                Bundle bundle = new Bundle();
                bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
                zMo26260n = this.f235124a.mo26257B(aVarM185036c, bundle);
            } else {
                zMo26260n = this.f235124a.mo26260n(aVarM185036c);
            }
            if (zMo26260n) {
                return new C59135f(this.f235124a, aVarM185036c, this.f235125b, pendingIntent);
            }
            return null;
        } catch (RemoteException unused) {
            return null;
        }
    }

    /* renamed from: f */
    public boolean m185039f(long j14) {
        try {
            return this.f235124a.mo26259m(j14);
        } catch (RemoteException unused) {
            return false;
        }
    }

    /* compiled from: CustomTabsClient.java */
    /* renamed from: p.c$a */
    public class a extends AbstractServiceConnectionC59134e {

        /* renamed from: e */
        public final /* synthetic */ Context f235127e;

        public a(Context context) {
            this.f235127e = context;
        }

        @Override // p499p.AbstractServiceConnectionC59134e
        /* renamed from: a */
        public final void mo49209a(@NonNull ComponentName componentName, @NonNull C59132c c59132c) {
            c59132c.m185039f(0L);
            this.f235127e.unbindService(this);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    /* compiled from: CustomTabsClient.java */
    /* renamed from: p.c$b */
    public class b extends InterfaceC5802a.a {

        /* renamed from: e */
        public Handler f235128e = new Handler(Looper.getMainLooper());

        public b(C59131b c59131b) {
        }

        @Override // p030b.InterfaceC5802a
        /* renamed from: g */
        public Bundle mo26250g(@NonNull String str, Bundle bundle) throws RemoteException {
            return null;
        }

        @Override // p030b.InterfaceC5802a
        /* renamed from: O */
        public void mo26248O(Bundle bundle) throws RemoteException {
        }

        @Override // p030b.InterfaceC5802a
        /* renamed from: A */
        public void mo26246A(String str, Bundle bundle) throws RemoteException {
        }

        @Override // p030b.InterfaceC5802a
        /* renamed from: N */
        public void mo26247N(String str, Bundle bundle) throws RemoteException {
        }

        @Override // p030b.InterfaceC5802a
        /* renamed from: r */
        public void mo26252r(int i14, Bundle bundle) {
        }

        @Override // p030b.InterfaceC5802a
        /* renamed from: p */
        public void mo26251p(int i14, int i15, Bundle bundle) throws RemoteException {
        }

        @Override // p030b.InterfaceC5802a
        /* renamed from: P */
        public void mo26249P(int i14, Uri uri, boolean z14, Bundle bundle) throws RemoteException {
        }
    }
}
