package com.google.android.libraries.places.api;

import android.content.Context;
import androidx.annotation.RecentlyNonNull;
import com.google.android.libraries.places.api.auth.PlacesAppCheckTokenProvider;
import com.google.android.libraries.places.api.net.PlacesClient;
import com.google.android.libraries.places.internal.zzjz;
import com.google.android.libraries.places.internal.zzkd;
import com.google.android.libraries.places.internal.zzke;
import com.google.android.libraries.places.internal.zzkg;
import com.google.android.libraries.places.internal.zzkn;
import com.google.android.libraries.places.internal.zzkp;
import java.util.Locale;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class Places {
    private static final zzkg zza = new zzkg();
    private static volatile zzke zzb;

    private Places() {
    }

    @RecentlyNonNull
    public static synchronized PlacesClient createClient(@RecentlyNonNull Context context) {
        try {
            C52609q.m165297r(context, "Context must not be null.");
        } catch (Error | RuntimeException e14) {
            zzkp.zzb(e14);
            throw e14;
        }
        return zzb(context, zzkn.zzd(context).zze());
    }

    public static synchronized void deinitialize() {
        zza.zze();
    }

    public static void initialize(@RecentlyNonNull Context context, @RecentlyNonNull String str) {
        try {
            zza(context, str, null, false);
        } catch (Error | RuntimeException e14) {
            zzkp.zzb(e14);
            throw e14;
        }
    }

    public static void initializeWithNewPlacesApiEnabled(@RecentlyNonNull Context context, @RecentlyNonNull String str) {
        try {
            zza(context, str, null, true);
        } catch (Error | RuntimeException e14) {
            zzkp.zzb(e14);
            throw e14;
        }
    }

    public static synchronized boolean isInitialized() {
        try {
        } catch (Error | RuntimeException e14) {
            zzkp.zzb(e14);
            throw e14;
        }
        return zza.zzc();
    }

    public static void setPlacesAppCheckTokenProvider(@RecentlyNonNull PlacesAppCheckTokenProvider placesAppCheckTokenProvider) {
        zza.zzd(placesAppCheckTokenProvider);
    }

    public static synchronized void zza(@RecentlyNonNull Context context, @RecentlyNonNull String str, Locale locale, boolean z14) {
        try {
            C52609q.m165297r(context, "Application context must not be null.");
            C52609q.m165297r(str, "API Key must not be null.");
            C52609q.m165284e(!str.isEmpty(), "API Key must not be empty.");
            zzkp.zza(context.getApplicationContext());
            if (z14) {
                zza.zzb(str, locale);
            } else {
                zza.zza(str, locale);
            }
        } catch (Error | RuntimeException e14) {
            zzkp.zzb(e14);
            throw e14;
        }
    }

    public static synchronized PlacesClient zzb(Context context, zzkn zzknVar) {
        zzkd zzkdVarZza;
        try {
            C52609q.m165297r(context, "Context must not be null.");
            C52609q.m165297r(zzknVar, "ClientProfile must not be null.");
            C52609q.m165303x(isInitialized(), "Places must be initialized first.");
            zzkdVarZza = zzjz.zza();
            zzkdVarZza.zzd(context);
            zzkdVarZza.zzc(zza);
            zzkdVarZza.zzb(zzknVar);
        } catch (Error | RuntimeException e14) {
            zzkp.zzb(e14);
            throw e14;
        }
        return zzkdVarZza.zza().zza();
    }

    public static synchronized zzkg zzc() {
        return zza;
    }

    public static void initialize(@RecentlyNonNull Context context, @RecentlyNonNull String str, Locale locale) {
        try {
            zza(context, str, locale, false);
        } catch (Error | RuntimeException e14) {
            zzkp.zzb(e14);
            throw e14;
        }
    }

    public static void initializeWithNewPlacesApiEnabled(@RecentlyNonNull Context context, @RecentlyNonNull String str, Locale locale) {
        try {
            zza(context, str, locale, true);
        } catch (Error | RuntimeException e14) {
            zzkp.zzb(e14);
            throw e14;
        }
    }
}
