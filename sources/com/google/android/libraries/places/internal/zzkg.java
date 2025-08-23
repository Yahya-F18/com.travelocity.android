package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.api.auth.PlacesAppCheckTokenProvider;
import java.util.Locale;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzkg {
    private volatile String zza;
    private volatile Locale zzb;
    private volatile boolean zzc;
    private PlacesAppCheckTokenProvider zzd;

    public final synchronized void zza(String str, Locale locale) {
        C52609q.m165297r(str, "API Key must not be null.");
        C52609q.m165284e(!str.isEmpty(), "API Key must not be empty.");
        this.zza = str;
        this.zzb = locale;
        this.zzc = false;
    }

    public final synchronized void zzb(String str, Locale locale) {
        zza(str, locale);
        this.zzc = true;
    }

    public final synchronized boolean zzc() {
        return this.zza != null;
    }

    public final void zzd(PlacesAppCheckTokenProvider placesAppCheckTokenProvider) {
        if (this.zzd == null) {
            this.zzd = placesAppCheckTokenProvider;
        }
    }

    public final synchronized void zze() {
        this.zza = null;
        this.zzb = null;
        this.zzc = false;
        this.zzd = null;
    }

    public final synchronized String zzf() {
        C52609q.m165303x(zzc(), "ApiConfig must be initialized.");
        C52609q.m165296q(this.zza);
        return this.zza;
    }

    public final synchronized Locale zzg() {
        try {
            C52609q.m165303x(zzc(), "ApiConfig must be initialized.");
        } catch (Throwable th4) {
            throw th4;
        }
        return this.zzb == null ? Locale.getDefault() : this.zzb;
    }

    public final boolean zzh() {
        return this.zzc;
    }

    public final PlacesAppCheckTokenProvider zzi() {
        C52609q.m165303x(zzc(), "ApiConfig must be initialized.");
        return this.zzd;
    }
}
