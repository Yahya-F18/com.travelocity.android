package com.google.firebase.analytics;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzed;
import com.google.android.gms.measurement.internal.zzlm;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.installations.C19323a;
import dn3.C22829b;
import dn3.C22830c;
import dn3.CallableC22828a;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: com.google.android.gms:play-services-measurement-api@@22.2.0 */
/* loaded from: classes10.dex */
public final class FirebaseAnalytics {

    /* renamed from: c */
    public static volatile FirebaseAnalytics f63812c;

    /* renamed from: a */
    public final zzed f63813a;

    /* renamed from: b */
    public ExecutorService f63814b;

    /* compiled from: com.google.android.gms:play-services-measurement-api@@22.2.0 */
    /* renamed from: com.google.firebase.analytics.FirebaseAnalytics$a */
    public enum EnumC19301a {
        GRANTED,
        DENIED
    }

    /* compiled from: com.google.android.gms:play-services-measurement-api@@22.2.0 */
    /* renamed from: com.google.firebase.analytics.FirebaseAnalytics$b */
    public enum EnumC19302b {
        AD_STORAGE,
        ANALYTICS_STORAGE,
        AD_USER_DATA,
        AD_PERSONALIZATION
    }

    public FirebaseAnalytics(zzed zzedVar) {
        Preconditions.checkNotNull(zzedVar);
        this.f63813a = zzedVar;
    }

    @NonNull
    @Keep
    public static FirebaseAnalytics getInstance(@NonNull Context context) {
        if (f63812c == null) {
            synchronized (FirebaseAnalytics.class) {
                try {
                    if (f63812c == null) {
                        f63812c = new FirebaseAnalytics(zzed.zza(context));
                    }
                } finally {
                }
            }
        }
        return f63812c;
    }

    @Keep
    public static zzlm getScionFrontendApiImplementation(Context context, Bundle bundle) {
        zzed zzedVarZza = zzed.zza(context, (String) null, (String) null, (String) null, bundle);
        if (zzedVarZza == null) {
            return null;
        }
        return new C22830c(zzedVarZza);
    }

    @NonNull
    /* renamed from: a */
    public final Task<String> m53287a() {
        try {
            return Tasks.call(m53289d(), new CallableC22828a(this));
        } catch (RuntimeException e14) {
            this.f63813a.zza(5, "Failed to schedule task for getAppInstanceId", (Object) null, (Object) null, (Object) null);
            return Tasks.forException(e14);
        }
    }

    /* renamed from: b */
    public final void m53288b(@NonNull Map<EnumC19302b, EnumC19301a> map) {
        Bundle bundle = new Bundle();
        EnumC19301a enumC19301a = map.get(EnumC19302b.AD_STORAGE);
        if (enumC19301a != null) {
            int iOrdinal = enumC19301a.ordinal();
            if (iOrdinal == 0) {
                bundle.putString("ad_storage", "granted");
            } else if (iOrdinal == 1) {
                bundle.putString("ad_storage", "denied");
            }
        }
        EnumC19301a enumC19301a2 = map.get(EnumC19302b.ANALYTICS_STORAGE);
        if (enumC19301a2 != null) {
            int iOrdinal2 = enumC19301a2.ordinal();
            if (iOrdinal2 == 0) {
                bundle.putString("analytics_storage", "granted");
            } else if (iOrdinal2 == 1) {
                bundle.putString("analytics_storage", "denied");
            }
        }
        EnumC19301a enumC19301a3 = map.get(EnumC19302b.AD_USER_DATA);
        if (enumC19301a3 != null) {
            int iOrdinal3 = enumC19301a3.ordinal();
            if (iOrdinal3 == 0) {
                bundle.putString("ad_user_data", "granted");
            } else if (iOrdinal3 == 1) {
                bundle.putString("ad_user_data", "denied");
            }
        }
        EnumC19301a enumC19301a4 = map.get(EnumC19302b.AD_PERSONALIZATION);
        if (enumC19301a4 != null) {
            int iOrdinal4 = enumC19301a4.ordinal();
            if (iOrdinal4 == 0) {
                bundle.putString("ad_personalization", "granted");
            } else if (iOrdinal4 == 1) {
                bundle.putString("ad_personalization", "denied");
            }
        }
        this.f63813a.zzc(bundle);
    }

    /* renamed from: d */
    public final ExecutorService m53289d() {
        FirebaseAnalytics firebaseAnalytics;
        ExecutorService executorService;
        synchronized (FirebaseAnalytics.class) {
            try {
                if (this.f63814b == null) {
                    firebaseAnalytics = this;
                    firebaseAnalytics.f63814b = new C22829b(firebaseAnalytics, 0, 1, 30L, TimeUnit.SECONDS, new ArrayBlockingQueue(100));
                } else {
                    firebaseAnalytics = this;
                }
                executorService = firebaseAnalytics.f63814b;
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return executorService;
    }

    @NonNull
    @Keep
    public final String getFirebaseInstanceId() {
        try {
            return (String) Tasks.await(C19323a.m53320p().getId(), 30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e14) {
            throw new IllegalStateException(e14);
        } catch (ExecutionException e15) {
            throw new IllegalStateException(e15.getCause());
        } catch (TimeoutException unused) {
            throw new IllegalThreadStateException("Firebase Installations getId Task has timed out.");
        }
    }

    @Keep
    @Deprecated
    public final void setCurrentScreen(@NonNull Activity activity, String str, String str2) {
        this.f63813a.zza(activity, str, str2);
    }
}
