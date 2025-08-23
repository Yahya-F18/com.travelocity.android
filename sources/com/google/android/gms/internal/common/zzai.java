package com.google.android.gms.internal.common;

/* compiled from: com.google.android.gms:play-services-basement@@18.5.0 */
/* loaded from: classes10.dex */
final class zzai extends zzad {
    private final zzak zza;

    public zzai(zzak zzakVar, int i14) {
        super(zzakVar.size(), i14);
        this.zza = zzakVar;
    }

    @Override // com.google.android.gms.internal.common.zzad
    public final Object zza(int i14) {
        return this.zza.get(i14);
    }
}
