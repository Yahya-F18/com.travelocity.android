package com.google.android.gms.internal.common;

import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;

/* compiled from: com.google.android.gms:play-services-basement@@18.5.0 */
/* loaded from: classes10.dex */
final class zzw extends zzz {
    final /* synthetic */ zzr zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzw(zzx zzxVar, zzaa zzaaVar, CharSequence charSequence, zzr zzrVar) {
        super(zzaaVar, charSequence);
        this.zza = zzrVar;
    }

    @Override // com.google.android.gms.internal.common.zzz
    public final int zzc(int i14) {
        return i14 + 1;
    }

    @Override // com.google.android.gms.internal.common.zzz
    public final int zzd(int i14) {
        CharSequence charSequence = ((zzz) this).zzb;
        int length = charSequence.length();
        zzv.zzb(i14, length, LocalStatePropertyMutation.JSON_PROPERTY_INDEX);
        while (i14 < length) {
            if (this.zza.zza(charSequence.charAt(i14))) {
                return i14;
            }
            i14++;
        }
        return -1;
    }
}
