package com.google.android.gms.measurement.internal;

import java.util.Map;
import java.util.Set;

/* compiled from: com.google.android.gms:play-services-measurement@@22.2.0 */
/* loaded from: classes10.dex */
final class zzx extends zzot {
    private String zza;
    private Set<Integer> zzb;
    private Map<Integer, zzz> zzc;
    private Long zzd;
    private Long zze;

    public zzx(zzou zzouVar) {
        super(zzouVar);
    }

    private final zzz zza(Integer num) {
        if (this.zzc.containsKey(num)) {
            return this.zzc.get(num);
        }
        zzz zzzVar = new zzz(this, this.zza);
        this.zzc.put(num, zzzVar);
        return zzzVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzot
    public final boolean zzc() {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:204:0x05c7, code lost:
    
        r8 = zzj().zzr();
        r9 = com.google.android.gms.measurement.internal.zzgo.zza(r30.zza);
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x05d9, code lost:
    
        if (r10.zzi() == false) goto L207;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x05db, code lost:
    
        r10 = java.lang.Integer.valueOf(r10.zza());
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x05e4, code lost:
    
        r10 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x05e5, code lost:
    
        r8.zza("Invalid property filter ID. appId, id", r9, java.lang.String.valueOf(r10));
        r10 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.google.android.gms.internal.measurement.zzgf.zzd> zza(java.lang.String r31, java.util.List<com.google.android.gms.internal.measurement.zzgf.zzf> r32, java.util.List<com.google.android.gms.internal.measurement.zzgf.zzp> r33, java.lang.Long r34, java.lang.Long r35, boolean r36) throws java.lang.IllegalStateException {
        /*
            Method dump skipped, instructions count: 1688
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzx.zza(java.lang.String, java.util.List, java.util.List, java.lang.Long, java.lang.Long, boolean):java.util.List");
    }

    private final boolean zza(int i14, int i15) {
        zzz zzzVar = this.zzc.get(Integer.valueOf(i14));
        if (zzzVar == null) {
            return false;
        }
        return zzzVar.zzd.get(i15);
    }
}
