package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public abstract class zzanz implements zzarb {
    static {
        int i14 = zzapa.zzb;
        int i15 = zzard.zza;
    }

    @Override // com.google.android.libraries.places.internal.zzarb
    public final /* bridge */ /* synthetic */ Object zza(zzaon zzaonVar, zzapa zzapaVar) throws zzaqa {
        zzart zzartVar;
        zzaqu zzaquVar = (zzaqu) zzb(zzaonVar, zzapaVar);
        if (zzaquVar == null || zzaquVar.zzbv()) {
            return zzaquVar;
        }
        if (zzaquVar instanceof zzanx) {
            zzartVar = new zzart((zzanx) zzaquVar);
        } else {
            if (zzaquVar instanceof zzany) {
                throw null;
            }
            zzartVar = new zzart(zzaquVar);
        }
        throw zzartVar.zza();
    }
}
