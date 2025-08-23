package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.api.model.PhotoMetadata;
import com.google.android.libraries.places.api.net.FetchPhotoRequest;
import java.util.HashMap;
import java.util.Map;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzif extends zzix {
    public zzif(FetchPhotoRequest fetchPhotoRequest, String str, zzku zzkuVar) {
        super(fetchPhotoRequest, null, str, zzkuVar);
    }

    @Override // com.google.android.libraries.places.internal.zzix
    public final Map zze() {
        FetchPhotoRequest fetchPhotoRequest = (FetchPhotoRequest) zza();
        PhotoMetadata photoMetadata = fetchPhotoRequest.getPhotoMetadata();
        HashMap map = new HashMap();
        zzix.zzg(map, "maxheight", fetchPhotoRequest.getMaxHeight(), null);
        zzix.zzg(map, "maxwidth", fetchPhotoRequest.getMaxWidth(), null);
        map.put("photoreference", photoMetadata.zza());
        return map;
    }

    @Override // com.google.android.libraries.places.internal.zzix
    public final String zzf() {
        return "photo";
    }
}
