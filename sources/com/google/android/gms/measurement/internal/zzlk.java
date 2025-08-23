package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.app.Application;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* loaded from: classes10.dex */
final class zzlk implements Application.ActivityLifecycleCallbacks, zzll {
    private final /* synthetic */ zzju zza;

    public zzlk(zzju zzjuVar) {
        this.zza = zzjuVar;
    }

    public static /* synthetic */ void zza(zzlk zzlkVar, boolean z14, Uri uri, String str, String str2) throws IllegalStateException {
        Bundle bundleZza;
        Bundle bundleZza2;
        zzlkVar.zza.zzv();
        try {
            zzpn zzpnVarZzs = zzlkVar.zza.zzs();
            if (TextUtils.isEmpty(str2)) {
                bundleZza = null;
            } else if (str2.contains("gclid") || str2.contains("gbraid") || str2.contains("utm_campaign") || str2.contains("utm_source") || str2.contains("utm_medium") || str2.contains("utm_id") || str2.contains("dclid") || str2.contains("srsltid") || str2.contains("sfmc_id")) {
                bundleZza = zzpnVarZzs.zza(Uri.parse("https://google.com/search?" + str2));
                if (bundleZza != null) {
                    bundleZza.putString("_cis", "referrer");
                }
            } else {
                zzpnVarZzs.zzj().zzc().zza("Activity created with data 'referrer' without required params");
                bundleZza = null;
            }
            if (z14 && (bundleZza2 = zzlkVar.zza.zzs().zza(uri)) != null) {
                bundleZza2.putString("_cis", CancelUrlParams.intent);
                if (!bundleZza2.containsKey("gclid") && bundleZza != null && bundleZza.containsKey("gclid")) {
                    bundleZza2.putString("_cer", String.format("gclid=%s", bundleZza.getString("gclid")));
                }
                zzlkVar.zza.zzc(str, "_cmp", bundleZza2);
                zzlkVar.zza.zza.zza(str, bundleZza2);
            }
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            zzlkVar.zza.zzj().zzc().zza("Activity created with referrer", str2);
            if (zzlkVar.zza.zze().zza(zzbn.zzca)) {
                if (bundleZza != null) {
                    zzlkVar.zza.zzc(str, "_cmp", bundleZza);
                    zzlkVar.zza.zza.zza(str, bundleZza);
                } else {
                    zzlkVar.zza.zzj().zzc().zza("Referrer does not contain valid parameters", str2);
                }
                zzlkVar.zza.zza("auto", "_ldl", (Object) null, true);
                return;
            }
            if (!str2.contains("gclid") || (!str2.contains("utm_campaign") && !str2.contains("utm_source") && !str2.contains("utm_medium") && !str2.contains("utm_term") && !str2.contains("utm_content"))) {
                zzlkVar.zza.zzj().zzc().zza("Activity created with data 'referrer' without required params");
            } else {
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                zzlkVar.zza.zza("auto", "_ldl", (Object) str2, true);
            }
        } catch (RuntimeException e14) {
            zzlkVar.zza.zzj().zzg().zza("Throwable caught in handleReferrerForOnActivityCreated", e14);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) throws Throwable {
        zza(com.google.android.gms.internal.measurement.zzeb.zza(activity), bundle);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        zza(com.google.android.gms.internal.measurement.zzeb.zza(activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) throws IllegalStateException {
        zzb(com.google.android.gms.internal.measurement.zzeb.zza(activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) throws IllegalStateException {
        zzc(com.google.android.gms.internal.measurement.zzeb.zza(activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        zzb(com.google.android.gms.internal.measurement.zzeb.zza(activity), bundle);
    }

    @Override // com.google.android.gms.measurement.internal.zzll
    public final void zzb(com.google.android.gms.internal.measurement.zzeb zzebVar) throws IllegalStateException {
        this.zza.zzp().zzb(zzebVar);
        zznx zznxVarZzr = this.zza.zzr();
        zznxVarZzr.zzl().zzb(new zznz(zznxVarZzr, zznxVarZzr.zzb().elapsedRealtime()));
    }

    @Override // com.google.android.gms.measurement.internal.zzll
    public final void zzc(com.google.android.gms.internal.measurement.zzeb zzebVar) throws IllegalStateException {
        zznx zznxVarZzr = this.zza.zzr();
        zznxVarZzr.zzl().zzb(new zznw(zznxVarZzr, zznxVarZzr.zzb().elapsedRealtime()));
        this.zza.zzp().zzc(zzebVar);
    }

    @Override // com.google.android.gms.measurement.internal.zzll
    public final void zzb(com.google.android.gms.internal.measurement.zzeb zzebVar, Bundle bundle) {
        this.zza.zzp().zzb(zzebVar, bundle);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004a  */
    @Override // com.google.android.gms.measurement.internal.zzll
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zza(com.google.android.gms.internal.measurement.zzeb r9, android.os.Bundle r10) throws java.lang.Throwable {
        /*
            r8 = this;
            com.google.android.gms.measurement.internal.zzju r0 = r8.zza     // Catch: java.lang.Throwable -> L2b java.lang.RuntimeException -> L2f
            com.google.android.gms.measurement.internal.zzgo r0 = r0.zzj()     // Catch: java.lang.Throwable -> L2b java.lang.RuntimeException -> L2f
            com.google.android.gms.measurement.internal.zzgq r0 = r0.zzq()     // Catch: java.lang.Throwable -> L2b java.lang.RuntimeException -> L2f
            java.lang.String r1 = "onActivityCreated"
            r0.zza(r1)     // Catch: java.lang.Throwable -> L2b java.lang.RuntimeException -> L2f
            android.content.Intent r0 = r9.zzc     // Catch: java.lang.Throwable -> L2b java.lang.RuntimeException -> L2f
            if (r0 != 0) goto L1d
            com.google.android.gms.measurement.internal.zzju r8 = r8.zza
            com.google.android.gms.measurement.internal.zzlz r8 = r8.zzp()
            r8.zza(r9, r10)
            return
        L1d:
            android.net.Uri r1 = r0.getData()     // Catch: java.lang.Throwable -> L2b java.lang.RuntimeException -> L2f
            if (r1 == 0) goto L33
            boolean r2 = r1.isHierarchical()     // Catch: java.lang.Throwable -> L2b java.lang.RuntimeException -> L2f
            if (r2 == 0) goto L33
        L29:
            r5 = r1
            goto L4c
        L2b:
            r0 = move-exception
            r3 = r8
            goto Lb5
        L2f:
            r0 = move-exception
            r3 = r8
            goto L9c
        L33:
            android.os.Bundle r1 = r0.getExtras()     // Catch: java.lang.Throwable -> L2b java.lang.RuntimeException -> L2f
            if (r1 == 0) goto L4a
            java.lang.String r2 = "com.android.vending.referral_url"
            java.lang.String r1 = r1.getString(r2)     // Catch: java.lang.Throwable -> L2b java.lang.RuntimeException -> L2f
            boolean r2 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> L2b java.lang.RuntimeException -> L2f
            if (r2 != 0) goto L4a
            android.net.Uri r1 = android.net.Uri.parse(r1)     // Catch: java.lang.Throwable -> L2b java.lang.RuntimeException -> L2f
            goto L29
        L4a:
            r1 = 0
            goto L29
        L4c:
            if (r5 == 0) goto L54
            boolean r1 = r5.isHierarchical()     // Catch: java.lang.Throwable -> L2b java.lang.RuntimeException -> L2f
            if (r1 != 0) goto L56
        L54:
            r3 = r8
            goto L92
        L56:
            com.google.android.gms.measurement.internal.zzju r1 = r8.zza     // Catch: java.lang.Throwable -> L2b java.lang.RuntimeException -> L2f
            r1.zzs()     // Catch: java.lang.Throwable -> L2b java.lang.RuntimeException -> L2f
            boolean r0 = com.google.android.gms.measurement.internal.zzpn.zza(r0)     // Catch: java.lang.Throwable -> L2b java.lang.RuntimeException -> L2f
            if (r0 == 0) goto L65
            java.lang.String r0 = "gs"
        L63:
            r6 = r0
            goto L68
        L65:
            java.lang.String r0 = "auto"
            goto L63
        L68:
            java.lang.String r0 = "referrer"
            java.lang.String r7 = r5.getQueryParameter(r0)     // Catch: java.lang.Throwable -> L2b java.lang.RuntimeException -> L2f
            if (r10 != 0) goto L73
            r0 = 1
        L71:
            r4 = r0
            goto L75
        L73:
            r0 = 0
            goto L71
        L75:
            com.google.android.gms.measurement.internal.zzju r0 = r8.zza     // Catch: java.lang.Throwable -> L2b java.lang.RuntimeException -> L2f
            com.google.android.gms.measurement.internal.zzhv r0 = r0.zzl()     // Catch: java.lang.Throwable -> L2b java.lang.RuntimeException -> L2f
            com.google.android.gms.measurement.internal.zzln r2 = new com.google.android.gms.measurement.internal.zzln     // Catch: java.lang.Throwable -> L2b java.lang.RuntimeException -> L2f
            r3 = r8
            r2.<init>(r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L8e java.lang.RuntimeException -> L90
            r0.zzb(r2)     // Catch: java.lang.Throwable -> L8e java.lang.RuntimeException -> L90
            com.google.android.gms.measurement.internal.zzju r8 = r3.zza
            com.google.android.gms.measurement.internal.zzlz r8 = r8.zzp()
            r8.zza(r9, r10)
            return
        L8e:
            r0 = move-exception
            goto Lb5
        L90:
            r0 = move-exception
            goto L9c
        L92:
            com.google.android.gms.measurement.internal.zzju r8 = r3.zza
            com.google.android.gms.measurement.internal.zzlz r8 = r8.zzp()
            r8.zza(r9, r10)
            return
        L9c:
            com.google.android.gms.measurement.internal.zzju r8 = r3.zza     // Catch: java.lang.Throwable -> L8e
            com.google.android.gms.measurement.internal.zzgo r8 = r8.zzj()     // Catch: java.lang.Throwable -> L8e
            com.google.android.gms.measurement.internal.zzgq r8 = r8.zzg()     // Catch: java.lang.Throwable -> L8e
            java.lang.String r1 = "Throwable caught in onActivityCreated"
            r8.zza(r1, r0)     // Catch: java.lang.Throwable -> L8e
            com.google.android.gms.measurement.internal.zzju r8 = r3.zza
            com.google.android.gms.measurement.internal.zzlz r8 = r8.zzp()
            r8.zza(r9, r10)
            return
        Lb5:
            com.google.android.gms.measurement.internal.zzju r8 = r3.zza
            com.google.android.gms.measurement.internal.zzlz r8 = r8.zzp()
            r8.zza(r9, r10)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlk.zza(com.google.android.gms.internal.measurement.zzeb, android.os.Bundle):void");
    }

    @Override // com.google.android.gms.measurement.internal.zzll
    public final void zza(com.google.android.gms.internal.measurement.zzeb zzebVar) {
        this.zza.zzp().zza(zzebVar);
    }
}
