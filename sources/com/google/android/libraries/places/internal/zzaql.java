package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzaql implements zzaqs {
    private final zzaqs[] zza;

    public zzaql(zzaqs... zzaqsVarArr) {
        this.zza = zzaqsVarArr;
    }

    @Override // com.google.android.libraries.places.internal.zzaqs
    public final boolean zzb(Class cls) {
        for (int i14 = 0; i14 < 2; i14++) {
            if (this.zza[i14].zzb(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.places.internal.zzaqs
    public final zzaqr zzc(Class cls) {
        for (int i14 = 0; i14 < 2; i14++) {
            zzaqs zzaqsVar = this.zza[i14];
            if (zzaqsVar.zzb(cls)) {
                return zzaqsVar.zzc(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }
}
