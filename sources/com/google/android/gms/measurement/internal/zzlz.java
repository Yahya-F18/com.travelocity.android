package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.salesforce.marketingcloud.sfmcsdk.components.behaviors.Behavior;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* loaded from: classes10.dex */
public final class zzlz extends zzf {
    protected zzlw zza;
    private volatile zzlw zzb;
    private volatile zzlw zzc;
    private final Map<Integer, zzlw> zzd;
    private com.google.android.gms.internal.measurement.zzeb zze;
    private volatile boolean zzf;
    private volatile zzlw zzg;
    private zzlw zzh;
    private boolean zzi;
    private final Object zzj;

    public zzlz(zzic zzicVar) {
        super(zzicVar);
        this.zzj = new Object();
        this.zzd = new ConcurrentHashMap();
    }

    @Override // com.google.android.gms.measurement.internal.zzf
    public final boolean zzab() {
        return false;
    }

    public final zzlw zzac() {
        return this.zzb;
    }

    @Override // com.google.android.gms.measurement.internal.zzjf, com.google.android.gms.measurement.internal.zzjh
    public final /* bridge */ /* synthetic */ Clock zzb() {
        return super.zzb();
    }

    @Override // com.google.android.gms.measurement.internal.zzg
    public final /* bridge */ /* synthetic */ zza zzc() {
        return super.zzc();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf, com.google.android.gms.measurement.internal.zzjh
    public final /* bridge */ /* synthetic */ zzaf zzd() {
        return super.zzd();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ zzai zze() {
        return super.zze();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ zzbf zzf() {
        return super.zzf();
    }

    @Override // com.google.android.gms.measurement.internal.zzg
    public final /* bridge */ /* synthetic */ zzgg zzg() {
        return super.zzg();
    }

    @Override // com.google.android.gms.measurement.internal.zzg
    public final /* bridge */ /* synthetic */ zzgj zzh() {
        return super.zzh();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ zzgl zzi() {
        return super.zzi();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf, com.google.android.gms.measurement.internal.zzjh
    public final /* bridge */ /* synthetic */ zzgo zzj() {
        return super.zzj();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ zzha zzk() {
        return super.zzk();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf, com.google.android.gms.measurement.internal.zzjh
    public final /* bridge */ /* synthetic */ zzhv zzl() {
        return super.zzl();
    }

    @Override // com.google.android.gms.measurement.internal.zzg
    public final /* bridge */ /* synthetic */ zzju zzm() {
        return super.zzm();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ zzlp zzn() {
        return super.zzn();
    }

    @Override // com.google.android.gms.measurement.internal.zzg
    public final /* bridge */ /* synthetic */ zzls zzo() {
        return super.zzo();
    }

    @Override // com.google.android.gms.measurement.internal.zzg
    public final /* bridge */ /* synthetic */ zzlz zzp() {
        return super.zzp();
    }

    @Override // com.google.android.gms.measurement.internal.zzg
    public final /* bridge */ /* synthetic */ zzme zzq() {
        return super.zzq();
    }

    @Override // com.google.android.gms.measurement.internal.zzg
    public final /* bridge */ /* synthetic */ zznx zzr() {
        return super.zzr();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ zzpn zzs() {
        return super.zzs();
    }

    @Override // com.google.android.gms.measurement.internal.zzg, com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ void zzt() {
        super.zzt();
    }

    @Override // com.google.android.gms.measurement.internal.zzg, com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ void zzu() {
        super.zzu();
    }

    @Override // com.google.android.gms.measurement.internal.zzg, com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ void zzv() {
        super.zzv();
    }

    private final zzlw zzd(@NonNull com.google.android.gms.internal.measurement.zzeb zzebVar) {
        Preconditions.checkNotNull(zzebVar);
        zzlw zzlwVar = this.zzd.get(Integer.valueOf(zzebVar.zza));
        if (zzlwVar == null) {
            zzlw zzlwVar2 = new zzlw(null, zza(zzebVar.zzb, "Activity"), zzs().zzo());
            this.zzd.put(Integer.valueOf(zzebVar.zza), zzlwVar2);
            zzlwVar = zzlwVar2;
        }
        return this.zzg != null ? this.zzg : zzlwVar;
    }

    public final void zzb(com.google.android.gms.internal.measurement.zzeb zzebVar) throws IllegalStateException {
        synchronized (this.zzj) {
            this.zzi = false;
            this.zzf = true;
        }
        long jElapsedRealtime = zzb().elapsedRealtime();
        if (!zze().zzx()) {
            this.zzb = null;
            zzl().zzb(new zzmd(this, jElapsedRealtime));
        } else {
            zzlw zzlwVarZzd = zzd(zzebVar);
            this.zzc = this.zzb;
            this.zzb = null;
            zzl().zzb(new zzmc(this, zzlwVarZzd, jElapsedRealtime));
        }
    }

    public final void zzc(com.google.android.gms.internal.measurement.zzeb zzebVar) throws IllegalStateException {
        synchronized (this.zzj) {
            this.zzi = true;
            if (!Objects.equals(zzebVar, this.zze)) {
                synchronized (this.zzj) {
                    this.zze = zzebVar;
                    this.zzf = false;
                }
                if (zze().zzx()) {
                    this.zzg = null;
                    zzl().zzb(new zzmf(this));
                }
            }
        }
        if (!zze().zzx()) {
            this.zzb = this.zzg;
            zzl().zzb(new zzma(this));
            return;
        }
        zza(zzebVar.zzb, zzd(zzebVar), false);
        zza zzaVarZzc = zzc();
        zzaVarZzc.zzl().zzb(new zze(zzaVarZzc, zzaVarZzc.zzb().elapsedRealtime()));
    }

    @Override // com.google.android.gms.measurement.internal.zzjf, com.google.android.gms.measurement.internal.zzjh
    public final /* bridge */ /* synthetic */ Context zza() {
        return super.zza();
    }

    public final zzlw zza(boolean z14) {
        zzw();
        zzv();
        if (!z14) {
            return this.zza;
        }
        zzlw zzlwVar = this.zza;
        return zzlwVar != null ? zzlwVar : this.zzh;
    }

    private final String zza(String str, String str2) {
        String str3;
        if (str == null) {
            return str2;
        }
        String[] strArrSplit = str.split("\\.");
        if (strArrSplit.length > 0) {
            str3 = strArrSplit[strArrSplit.length - 1];
        } else {
            str3 = "";
        }
        return str3.length() > zze().zza((String) null, false) ? str3.substring(0, zze().zza((String) null, false)) : str3;
    }

    public static /* synthetic */ void zza(zzlz zzlzVar, Bundle bundle, zzlw zzlwVar, zzlw zzlwVar2, long j14) throws IllegalStateException, IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        if (bundle != null) {
            bundle.remove(Behavior.ScreenEntry.KEY_NAME);
            bundle.remove("screen_class");
        }
        zzlzVar.zza(zzlwVar, zzlwVar2, j14, true, zzlzVar.zzs().zza((String) null, "screen_view", bundle, (List<String>) null, false));
    }

    public final void zzb(com.google.android.gms.internal.measurement.zzeb zzebVar, Bundle bundle) {
        zzlw zzlwVar;
        if (!zze().zzx() || bundle == null || (zzlwVar = this.zzd.get(Integer.valueOf(zzebVar.zza))) == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putLong("id", zzlwVar.zzc);
        bundle2.putString("name", zzlwVar.zza);
        bundle2.putString("referrer_name", zzlwVar.zzb);
        bundle.putBundle("com.google.app_measurement.screen_service", bundle2);
    }

    private final void zza(String str, zzlw zzlwVar, boolean z14) throws IllegalStateException {
        zzlw zzlwVar2;
        zzlw zzlwVar3 = this.zzb == null ? this.zzc : this.zzb;
        if (zzlwVar.zzb == null) {
            zzlwVar2 = new zzlw(zzlwVar.zza, str != null ? zza(str, "Activity") : null, zzlwVar.zzc, zzlwVar.zze, zzlwVar.zzf);
        } else {
            zzlwVar2 = zzlwVar;
        }
        this.zzc = this.zzb;
        this.zzb = zzlwVar2;
        zzl().zzb(new zzmb(this, zzlwVar2, zzlwVar3, zzb().elapsedRealtime(), z14));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zza(com.google.android.gms.measurement.internal.zzlw r16, com.google.android.gms.measurement.internal.zzlw r17, long r18, boolean r20, android.os.Bundle r21) throws java.lang.IllegalStateException, java.lang.IllegalAccessException, java.lang.ClassNotFoundException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            r15 = this;
            r1 = r16
            r2 = r17
            r3 = r18
            r5 = r21
            r15.zzv()
            r6 = 0
            r7 = 1
            if (r2 == 0) goto L2e
            long r8 = r2.zzc
            long r10 = r1.zzc
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 != 0) goto L2e
            java.lang.String r8 = r2.zzb
            java.lang.String r9 = r1.zzb
            boolean r8 = java.util.Objects.equals(r8, r9)
            if (r8 == 0) goto L2e
            java.lang.String r8 = r2.zza
            java.lang.String r9 = r1.zza
            boolean r8 = java.util.Objects.equals(r8, r9)
            if (r8 != 0) goto L2c
            goto L2e
        L2c:
            r8 = r6
            goto L2f
        L2e:
            r8 = r7
        L2f:
            if (r20 == 0) goto L36
            com.google.android.gms.measurement.internal.zzlw r9 = r15.zza
            if (r9 == 0) goto L36
            r6 = r7
        L36:
            if (r8 == 0) goto Lb8
            android.os.Bundle r8 = new android.os.Bundle
            if (r5 == 0) goto L41
            r8.<init>(r5)
        L3f:
            r14 = r8
            goto L45
        L41:
            r8.<init>()
            goto L3f
        L45:
            com.google.android.gms.measurement.internal.zzpn.zza(r1, r14, r7)
            if (r2 == 0) goto L63
            java.lang.String r5 = r2.zza
            if (r5 == 0) goto L53
            java.lang.String r8 = "_pn"
            r14.putString(r8, r5)
        L53:
            java.lang.String r5 = r2.zzb
            if (r5 == 0) goto L5c
            java.lang.String r8 = "_pc"
            r14.putString(r8, r5)
        L5c:
            java.lang.String r5 = "_pi"
            long r8 = r2.zzc
            r14.putLong(r5, r8)
        L63:
            r8 = 0
            if (r6 == 0) goto L7c
            com.google.android.gms.measurement.internal.zznx r2 = r15.zzr()
            com.google.android.gms.measurement.internal.zzod r2 = r2.zzb
            long r10 = r2.zza(r3)
            int r2 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r2 <= 0) goto L7c
            com.google.android.gms.measurement.internal.zzpn r2 = r15.zzs()
            r2.zza(r14, r10)
        L7c:
            com.google.android.gms.measurement.internal.zzai r2 = r15.zze()
            boolean r2 = r2.zzx()
            if (r2 != 0) goto L8d
            java.lang.String r2 = "_mst"
            r10 = 1
            r14.putLong(r2, r10)
        L8d:
            boolean r2 = r1.zze
            if (r2 == 0) goto L95
            java.lang.String r2 = "app"
        L93:
            r10 = r2
            goto L98
        L95:
            java.lang.String r2 = "auto"
            goto L93
        L98:
            com.google.android.gms.common.util.Clock r2 = r15.zzb()
            long r11 = r2.currentTimeMillis()
            boolean r2 = r1.zze
            if (r2 == 0) goto Lae
            r20 = r8
            long r8 = r1.zzf
            int r2 = (r8 > r20 ? 1 : (r8 == r20 ? 0 : -1))
            if (r2 == 0) goto Lae
            r12 = r8
            goto Laf
        Lae:
            r12 = r11
        Laf:
            com.google.android.gms.measurement.internal.zzju r9 = r15.zzm()
            java.lang.String r11 = "_vs"
            r9.zza(r10, r11, r12, r14)
        Lb8:
            if (r6 == 0) goto Lbf
            com.google.android.gms.measurement.internal.zzlw r2 = r15.zza
            r15.zza(r2, r7, r3)
        Lbf:
            r15.zza = r1
            boolean r2 = r1.zze
            if (r2 == 0) goto Lc7
            r15.zzh = r1
        Lc7:
            com.google.android.gms.measurement.internal.zzme r0 = r15.zzq()
            r0.zza(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlz.zza(com.google.android.gms.measurement.internal.zzlw, com.google.android.gms.measurement.internal.zzlw, long, boolean, android.os.Bundle):void");
    }

    public final void zza(com.google.android.gms.internal.measurement.zzeb zzebVar, Bundle bundle) {
        Bundle bundle2;
        if (!zze().zzx() || bundle == null || (bundle2 = bundle.getBundle("com.google.app_measurement.screen_service")) == null) {
            return;
        }
        this.zzd.put(Integer.valueOf(zzebVar.zza), new zzlw(bundle2.getString("name"), bundle2.getString("referrer_name"), bundle2.getLong("id")));
    }

    public final void zza(com.google.android.gms.internal.measurement.zzeb zzebVar) {
        synchronized (this.zzj) {
            try {
                if (Objects.equals(this.zze, zzebVar)) {
                    this.zze = null;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        if (zze().zzx()) {
            this.zzd.remove(Integer.valueOf(zzebVar.zza));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(zzlw zzlwVar, boolean z14, long j14) {
        zzc().zza(zzb().elapsedRealtime());
        if (!zzr().zza(zzlwVar != null && zzlwVar.zzd, z14, j14) || zzlwVar == null) {
            return;
        }
        zzlwVar.zzd = false;
    }

    @Deprecated
    public final void zza(@NonNull com.google.android.gms.internal.measurement.zzeb zzebVar, String str, String str2) throws IllegalStateException {
        if (!zze().zzx()) {
            zzj().zzw().zza("setCurrentScreen cannot be called while screen reporting is disabled.");
            return;
        }
        zzlw zzlwVar = this.zzb;
        if (zzlwVar == null) {
            zzj().zzw().zza("setCurrentScreen cannot be called while no activity active");
            return;
        }
        if (this.zzd.get(Integer.valueOf(zzebVar.zza)) == null) {
            zzj().zzw().zza("setCurrentScreen must be called with an activity in the activity lifecycle");
            return;
        }
        if (str2 == null) {
            str2 = zza(zzebVar.zzb, "Activity");
        }
        boolean zEquals = Objects.equals(zzlwVar.zzb, str2);
        boolean zEquals2 = Objects.equals(zzlwVar.zza, str);
        if (zEquals && zEquals2) {
            zzj().zzw().zza("setCurrentScreen cannot be called with the same class and name");
            return;
        }
        if (str != null && (str.length() <= 0 || str.length() > zze().zza((String) null, false))) {
            zzj().zzw().zza("Invalid screen name length in setCurrentScreen. Length", Integer.valueOf(str.length()));
            return;
        }
        if (str2 != null && (str2.length() <= 0 || str2.length() > zze().zza((String) null, false))) {
            zzj().zzw().zza("Invalid class name length in setCurrentScreen. Length", Integer.valueOf(str2.length()));
            return;
        }
        zzj().zzq().zza("Setting current screen to name, class", str == null ? "null" : str, str2);
        zzlw zzlwVar2 = new zzlw(str, str2, zzs().zzo());
        this.zzd.put(Integer.valueOf(zzebVar.zza), zzlwVar2);
        zza(zzebVar.zzb, zzlwVar2, true);
    }

    public final void zza(Bundle bundle, long j14) {
        String str;
        synchronized (this.zzj) {
            try {
                if (!this.zzi) {
                    zzj().zzw().zza("Cannot log screen view event when the app is in the background.");
                    return;
                }
                String strZza = null;
                if (bundle != null) {
                    String string = bundle.getString(Behavior.ScreenEntry.KEY_NAME);
                    if (string != null && (string.length() <= 0 || string.length() > zze().zza((String) null, false))) {
                        zzj().zzw().zza("Invalid screen name length for screen view. Length", Integer.valueOf(string.length()));
                        return;
                    }
                    String string2 = bundle.getString("screen_class");
                    if (string2 != null && (string2.length() <= 0 || string2.length() > zze().zza((String) null, false))) {
                        zzj().zzw().zza("Invalid screen class length for screen view. Length", Integer.valueOf(string2.length()));
                        return;
                    } else {
                        strZza = string2;
                        str = string;
                    }
                } else {
                    str = null;
                }
                if (strZza == null) {
                    com.google.android.gms.internal.measurement.zzeb zzebVar = this.zze;
                    if (zzebVar != null) {
                        strZza = zza(zzebVar.zzb, "Activity");
                    } else {
                        strZza = "Activity";
                    }
                }
                String str2 = strZza;
                zzlw zzlwVar = this.zzb;
                if (this.zzf && zzlwVar != null) {
                    this.zzf = false;
                    boolean zEquals = Objects.equals(zzlwVar.zzb, str2);
                    boolean zEquals2 = Objects.equals(zzlwVar.zza, str);
                    if (zEquals && zEquals2) {
                        zzj().zzw().zza("Ignoring call to log screen view event with duplicate parameters.");
                        return;
                    }
                }
                zzj().zzq().zza("Logging screen view with name, class", str == null ? "null" : str, str2 == null ? "null" : str2);
                zzlw zzlwVar2 = this.zzb == null ? this.zzc : this.zzb;
                zzlw zzlwVar3 = new zzlw(str, str2, zzs().zzo(), true, j14);
                this.zzb = zzlwVar3;
                this.zzc = zzlwVar2;
                this.zzg = zzlwVar3;
                zzl().zzb(new zzly(this, bundle, zzlwVar3, zzlwVar2, zzb().elapsedRealtime()));
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }
}
