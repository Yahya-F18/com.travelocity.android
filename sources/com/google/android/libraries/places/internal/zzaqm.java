package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzaqm implements zzari {
    private static final zzaqs zzb = new zzaqk();
    private final zzaqs zza;

    public zzaqm() {
        zzapi zzapiVarZza = zzapi.zza();
        int i14 = zzard.zza;
        zzaql zzaqlVar = new zzaql(zzapiVarZza, zzb);
        byte[] bArr = zzapy.zzb;
        this.zza = zzaqlVar;
    }

    @Override // com.google.android.libraries.places.internal.zzari
    public final zzarh zza(Class cls) {
        int i14 = zzarj.zza;
        if (!zzapo.class.isAssignableFrom(cls)) {
            int i15 = zzard.zza;
        }
        zzaqr zzaqrVarZzc = this.zza.zzc(cls);
        if (zzaqrVarZzc.zza()) {
            int i16 = zzard.zza;
            return zzaqy.zzj(zzarj.zzA(), zzapd.zza(), zzaqrVarZzc.zzb());
        }
        int i17 = zzard.zza;
        return zzaqx.zzj(cls, zzaqrVarZzc, zzara.zza(), zzaqi.zza(), zzarj.zzA(), zzaqrVarZzc.zzc() + (-1) != 1 ? zzapd.zza() : null, zzaqq.zza());
    }
}
