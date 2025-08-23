package com.google.android.libraries.places.internal;

import android.content.Context;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzjx implements zzkd {
    private Context zza;
    private zzkg zzb;
    private zzkn zzc;

    private zzjx() {
        throw null;
    }

    @Override // com.google.android.libraries.places.internal.zzkd
    public final zzke zza() {
        zzasx.zzb(this.zza, Context.class);
        zzasx.zzb(this.zzb, zzkg.class);
        zzasx.zzb(this.zzc, zzkn.class);
        return new zzjy(this.zza, this.zzb, this.zzc, null);
    }

    @Override // com.google.android.libraries.places.internal.zzkd
    public final /* bridge */ /* synthetic */ zzkd zzb(zzkn zzknVar) {
        this.zzc = zzknVar;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzkd
    public final /* bridge */ /* synthetic */ zzkd zzc(zzkg zzkgVar) {
        this.zzb = zzkgVar;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzkd
    public final /* bridge */ /* synthetic */ zzkd zzd(Context context) {
        context.getClass();
        this.zza = context;
        return this;
    }

    public /* synthetic */ zzjx(byte[] bArr) {
    }
}
