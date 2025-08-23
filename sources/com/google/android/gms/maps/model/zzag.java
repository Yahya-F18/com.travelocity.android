package com.google.android.gms.maps.model;

import com.google.android.gms.internal.maps.zzao;

/* compiled from: com.google.android.gms:play-services-maps@@18.2.0 */
/* loaded from: classes10.dex */
final class zzag extends zzao {
    final /* synthetic */ TileProvider zza;

    public zzag(TileOverlayOptions tileOverlayOptions, TileProvider tileProvider) {
        this.zza = tileProvider;
    }

    @Override // com.google.android.gms.internal.maps.zzap
    public final Tile zzb(int i14, int i15, int i16) {
        return this.zza.getTile(i14, i15, i16);
    }
}
