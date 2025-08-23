package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.expedia.flights.shared.FlightsConstants;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* loaded from: classes10.dex */
public final class zzgo extends zzji {
    private char zza;
    private long zzb;
    private String zzc;
    private final zzgq zzd;
    private final zzgq zze;
    private final zzgq zzf;
    private final zzgq zzg;
    private final zzgq zzh;
    private final zzgq zzi;
    private final zzgq zzj;
    private final zzgq zzk;
    private final zzgq zzl;

    public zzgo(zzic zzicVar) {
        super(zzicVar);
        this.zza = (char) 0;
        this.zzb = -1L;
        this.zzd = new zzgq(this, 6, false, false);
        this.zze = new zzgq(this, 6, true, false);
        this.zzf = new zzgq(this, 6, false, true);
        this.zzg = new zzgq(this, 5, false, false);
        this.zzh = new zzgq(this, 5, true, false);
        this.zzi = new zzgq(this, 5, false, true);
        this.zzj = new zzgq(this, 4, false, false);
        this.zzk = new zzgq(this, 3, false, false);
        this.zzl = new zzgq(this, 2, false, false);
    }

    private final String zzz() {
        String str;
        synchronized (this) {
            try {
                if (this.zzc == null) {
                    this.zzc = this.zzu.zzy() != null ? this.zzu.zzy() : "FA";
                }
                Preconditions.checkNotNull(this.zzc);
                str = this.zzc;
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return str;
    }

    public final zzgq zzc() {
        return this.zzk;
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

    public final zzgq zzg() {
        return this.zzd;
    }

    @Override // com.google.android.gms.measurement.internal.zzji
    public final boolean zzh() {
        return false;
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

    public final zzgq zzm() {
        return this.zzf;
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ zzlp zzn() {
        return super.zzn();
    }

    public final zzgq zzo() {
        return this.zze;
    }

    public final zzgq zzp() {
        return this.zzj;
    }

    public final zzgq zzq() {
        return this.zzl;
    }

    public final zzgq zzr() {
        return this.zzg;
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ zzpn zzs() {
        return super.zzs();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ void zzt() {
        super.zzt();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ void zzu() {
        super.zzu();
    }

    @Override // com.google.android.gms.measurement.internal.zzjf
    public final /* bridge */ /* synthetic */ void zzv() {
        super.zzv();
    }

    public final zzgq zzw() {
        return this.zzi;
    }

    public final zzgq zzx() {
        return this.zzh;
    }

    public final String zzy() {
        Pair<String, Long> pairZza;
        if (zzk().zzb == null || (pairZza = zzk().zzb.zza()) == null || pairZza == zzha.zza) {
            return null;
        }
        return String.valueOf(pairZza.second) + ":" + ((String) pairZza.first);
    }

    @Override // com.google.android.gms.measurement.internal.zzjf, com.google.android.gms.measurement.internal.zzjh
    public final /* bridge */ /* synthetic */ Clock zzb() {
        return super.zzb();
    }

    private static String zzb(String str) {
        int iLastIndexOf;
        return (TextUtils.isEmpty(str) || (iLastIndexOf = str.lastIndexOf(46)) == -1) ? "" : str.substring(0, iLastIndexOf);
    }

    @Override // com.google.android.gms.measurement.internal.zzjf, com.google.android.gms.measurement.internal.zzjh
    public final /* bridge */ /* synthetic */ Context zza() {
        return super.zza();
    }

    public static Object zza(String str) {
        if (str == null) {
            return null;
        }
        return new zzgt(str);
    }

    public static String zza(boolean z14, String str, Object obj, Object obj2, Object obj3) {
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String strZza = zza(z14, obj);
        String strZza2 = zza(z14, obj2);
        String strZza3 = zza(z14, obj3);
        StringBuilder sb4 = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            sb4.append(str);
            str2 = ": ";
        }
        String str3 = ", ";
        if (!TextUtils.isEmpty(strZza)) {
            sb4.append(str2);
            sb4.append(strZza);
            str2 = ", ";
        }
        if (TextUtils.isEmpty(strZza2)) {
            str3 = str2;
        } else {
            sb4.append(str2);
            sb4.append(strZza2);
        }
        if (!TextUtils.isEmpty(strZza3)) {
            sb4.append(str3);
            sb4.append(strZza3);
        }
        return sb4.toString();
    }

    private static String zza(boolean z14, Object obj) {
        String className;
        if (obj == null) {
            return "";
        }
        if (obj instanceof Integer) {
            obj = Long.valueOf(((Integer) obj).intValue());
        }
        int i14 = 0;
        if (obj instanceof Long) {
            if (!z14) {
                return String.valueOf(obj);
            }
            Long l14 = (Long) obj;
            if (Math.abs(l14.longValue()) >= 100) {
                String str = String.valueOf(obj).charAt(0) == '-' ? FlightsConstants.MINUS_OPERATOR : "";
                String strValueOf = String.valueOf(Math.abs(l14.longValue()));
                return str + Math.round(Math.pow(10.0d, strValueOf.length() - 1)) + "..." + str + Math.round(Math.pow(10.0d, strValueOf.length()) - 1.0d);
            }
            return String.valueOf(obj);
        }
        if (obj instanceof Boolean) {
            return String.valueOf(obj);
        }
        if (obj instanceof Throwable) {
            Throwable th4 = (Throwable) obj;
            StringBuilder sb4 = new StringBuilder(z14 ? th4.getClass().getName() : th4.toString());
            String strZzb = zzb(zzic.class.getCanonicalName());
            StackTraceElement[] stackTrace = th4.getStackTrace();
            int length = stackTrace.length;
            while (true) {
                if (i14 >= length) {
                    break;
                }
                StackTraceElement stackTraceElement = stackTrace[i14];
                if (!stackTraceElement.isNativeMethod() && (className = stackTraceElement.getClassName()) != null && zzb(className).equals(strZzb)) {
                    sb4.append(": ");
                    sb4.append(stackTraceElement);
                    break;
                }
                i14++;
            }
            return sb4.toString();
        }
        if (obj instanceof zzgt) {
            return ((zzgt) obj).zza;
        }
        return z14 ? FlightsConstants.MINUS_OPERATOR : String.valueOf(obj);
    }

    public final void zza(int i14, boolean z14, boolean z15, String str, Object obj, Object obj2, Object obj3) throws IllegalStateException {
        if (!z14 && zza(i14)) {
            zza(i14, zza(false, str, obj, obj2, obj3));
        }
        if (z15 || i14 < 5) {
            return;
        }
        Preconditions.checkNotNull(str);
        zzhv zzhvVarZzo = this.zzu.zzo();
        if (zzhvVarZzo == null) {
            zza(6, "Scheduler not set. Not logging error/warn");
            return;
        }
        if (!zzhvVarZzo.zzag()) {
            zza(6, "Scheduler not initialized. Not logging error/warn");
            return;
        }
        if (i14 < 0) {
            i14 = 0;
        }
        if (i14 >= 9) {
            i14 = 8;
        }
        zzhvVarZzo.zzb(new zzgr(this, i14, str, obj, obj2, obj3));
    }

    public final void zza(int i14, String str) {
        Log.println(i14, zzz(), str);
    }

    public final boolean zza(int i14) {
        return Log.isLoggable(zzz(), i14);
    }
}
