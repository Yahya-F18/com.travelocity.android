package ii3;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.facebook.C18749v;
import gi3.C30160g;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import oi3.C57566j;
import oi3.C57569k0;
import org.jetbrains.annotations.NotNull;
import ti3.C72602a;
import yh3.C85457d;
import yi3.InterfaceC85574a;

/* compiled from: RemoteServiceWrapper.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001:\u0003\u0018\u0005\u000fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u000f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001c\u001a\n \u001a*\u0004\u0018\u00010\u00070\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001d¨\u0006\u001f"}, m122960d2 = {"Lii3/e;", "", "<init>", "()V", "", "b", "()Z", "", "applicationId", "Lii3/e$c;", "e", "(Ljava/lang/String;)Lii3/e$c;", "", "Lyh3/d;", "appEvents", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Ljava/util/List;)Lii3/e$c;", "Lii3/e$a;", ProductTemplateFailureEventKeys.EVENT_TYPE, "d", "(Lii3/e$a;Ljava/lang/String;Ljava/util/List;)Lii3/e$c;", "Landroid/content/Context;", "context", "Landroid/content/Intent;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;)Landroid/content/Intent;", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "TAG", "Ljava/lang/Boolean;", "isServiceAvailable", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: ii3.e */
/* loaded from: classes7.dex */
public final class C34704e {

    /* renamed from: a */
    @NotNull
    public static final C34704e f132002a = new C34704e();

    /* renamed from: b, reason: from kotlin metadata */
    public static final String TAG = C34704e.class.getSimpleName();

    /* renamed from: c, reason: from kotlin metadata */
    public static Boolean isServiceAvailable;

    /* compiled from: RemoteServiceWrapper.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m122960d2 = {"Lii3/e$a;", "", "", ProductTemplateFailureEventKeys.EVENT_TYPE, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "d", "Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: ii3.e$a */
    public enum a {
        MOBILE_APP_INSTALL("MOBILE_APP_INSTALL"),
        CUSTOM_APP_EVENTS("CUSTOM_APP_EVENTS");


        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final String eventType;

        a(String str) {
            this.eventType = str;
        }

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static a[] valuesCustom() {
            a[] aVarArrValuesCustom = values();
            return (a[]) Arrays.copyOf(aVarArrValuesCustom, aVarArrValuesCustom.length);
        }

        @Override // java.lang.Enum
        @NotNull
        public String toString() {
            return this.eventType;
        }
    }

    /* compiled from: RemoteServiceWrapper.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lii3/e$b;", "Landroid/content/ServiceConnection;", "<init>", "()V", "Landroid/content/ComponentName;", "name", "Landroid/os/IBinder;", "serviceBinder", "", "onServiceConnected", "(Landroid/content/ComponentName;Landroid/os/IBinder;)V", "onNullBinding", "(Landroid/content/ComponentName;)V", "onServiceDisconnected", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Landroid/os/IBinder;", "Ljava/util/concurrent/CountDownLatch;", "d", "Ljava/util/concurrent/CountDownLatch;", "latch", "e", "Landroid/os/IBinder;", "binder", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: ii3.e$b */
    public static final class b implements ServiceConnection {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final CountDownLatch latch = new CountDownLatch(1);

        /* renamed from: e, reason: from kotlin metadata */
        public IBinder binder;

        /* renamed from: a */
        public final IBinder m103435a() throws InterruptedException {
            this.latch.await(5L, TimeUnit.SECONDS);
            return this.binder;
        }

        @Override // android.content.ServiceConnection
        public void onNullBinding(@NotNull ComponentName name) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.latch.countDown();
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(@NotNull ComponentName name, @NotNull IBinder serviceBinder) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(serviceBinder, "serviceBinder");
            this.binder = serviceBinder;
            this.latch.countDown();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(@NotNull ComponentName name) {
            Intrinsics.checkNotNullParameter(name, "name");
        }
    }

    /* compiled from: RemoteServiceWrapper.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lii3/e$c;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: ii3.e$c */
    public enum c {
        OPERATION_SUCCESS,
        SERVICE_NOT_AVAILABLE,
        SERVICE_ERROR;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static c[] valuesCustom() {
            c[] cVarArrValuesCustom = values();
            return (c[]) Arrays.copyOf(cVarArrValuesCustom, cVarArrValuesCustom.length);
        }
    }

    @JvmStatic
    /* renamed from: b */
    public static final boolean m103429b() {
        if (C72602a.m228783d(C34704e.class)) {
            return false;
        }
        try {
            if (isServiceAvailable == null) {
                isServiceAvailable = Boolean.valueOf(f132002a.m103432a(C18749v.m49442l()) != null);
            }
            Boolean bool = isServiceAvailable;
            if (bool == null) {
                return false;
            }
            return bool.booleanValue();
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C34704e.class);
            return false;
        }
    }

    @JvmStatic
    @NotNull
    /* renamed from: c */
    public static final c m103430c(@NotNull String applicationId, @NotNull List<C85457d> appEvents) {
        if (C72602a.m228783d(C34704e.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(applicationId, "applicationId");
            Intrinsics.checkNotNullParameter(appEvents, "appEvents");
            return f132002a.m103433d(a.CUSTOM_APP_EVENTS, applicationId, appEvents);
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C34704e.class);
            return null;
        }
    }

    @JvmStatic
    @NotNull
    /* renamed from: e */
    public static final c m103431e(@NotNull String applicationId) {
        if (C72602a.m228783d(C34704e.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(applicationId, "applicationId");
            return f132002a.m103433d(a.MOBILE_APP_INSTALL, applicationId, C41063f.m123527n());
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C34704e.class);
            return null;
        }
    }

    /* renamed from: a */
    public final Intent m103432a(Context context) {
        if (C72602a.m228783d(this)) {
            return null;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                Intent intent = new Intent("ReceiverService");
                intent.setPackage("com.facebook.katana");
                if (packageManager.resolveService(intent, 0) != null && C57566j.m179897a(context, "com.facebook.katana")) {
                    return intent;
                }
                Intent intent2 = new Intent("ReceiverService");
                intent2.setPackage("com.facebook.wakizashi");
                if (packageManager.resolveService(intent2, 0) != null) {
                    if (C57566j.m179897a(context, "com.facebook.wakizashi")) {
                        return intent2;
                    }
                }
            }
            return null;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return null;
        }
    }

    /* renamed from: d */
    public final c m103433d(a eventType, String applicationId, List<C85457d> appEvents) {
        c cVar;
        String str;
        if (C72602a.m228783d(this)) {
            return null;
        }
        try {
            c cVar2 = c.SERVICE_NOT_AVAILABLE;
            C30160g.m90010b();
            Context contextM49442l = C18749v.m49442l();
            Intent intentM103432a = m103432a(contextM49442l);
            if (intentM103432a == null) {
                return cVar2;
            }
            b bVar = new b();
            try {
                if (!contextM49442l.bindService(intentM103432a, bVar, 1)) {
                    return c.SERVICE_ERROR;
                }
                try {
                    try {
                        IBinder iBinderM103435a = bVar.m103435a();
                        if (iBinderM103435a != null) {
                            InterfaceC85574a interfaceC85574aM268847S = InterfaceC85574a.a.m268847S(iBinderM103435a);
                            Bundle bundleM103426a = C34703d.m103426a(eventType, applicationId, appEvents);
                            if (bundleM103426a != null) {
                                interfaceC85574aM268847S.mo268846y(bundleM103426a);
                                C57569k0 c57569k0 = C57569k0.f228819a;
                                C57569k0.m179928e0(TAG, Intrinsics.m123821p("Successfully sent events to the remote service: ", bundleM103426a));
                            }
                            cVar2 = c.OPERATION_SUCCESS;
                        }
                        contextM49442l.unbindService(bVar);
                        C57569k0 c57569k02 = C57569k0.f228819a;
                        C57569k0.m179928e0(TAG, "Unbound from the remote service");
                        return cVar2;
                    } catch (RemoteException e14) {
                        cVar = c.SERVICE_ERROR;
                        C57569k0 c57569k03 = C57569k0.f228819a;
                        str = TAG;
                        C57569k0.m179926d0(str, e14);
                        contextM49442l.unbindService(bVar);
                        C57569k0.m179928e0(str, "Unbound from the remote service");
                        return cVar;
                    }
                } catch (InterruptedException e15) {
                    cVar = c.SERVICE_ERROR;
                    C57569k0 c57569k04 = C57569k0.f228819a;
                    str = TAG;
                    C57569k0.m179926d0(str, e15);
                    contextM49442l.unbindService(bVar);
                    C57569k0.m179928e0(str, "Unbound from the remote service");
                    return cVar;
                }
            } catch (Throwable th4) {
                contextM49442l.unbindService(bVar);
                C57569k0 c57569k05 = C57569k0.f228819a;
                C57569k0.m179928e0(TAG, "Unbound from the remote service");
                throw th4;
            }
        } catch (Throwable th5) {
            C72602a.m228781b(th5, this);
            return null;
        }
    }
}
