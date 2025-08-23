package com.google.android.libraries.places.internal;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.android.volley.toolbox.C8661i;
import java.util.Map;
import p376ka.C38990k;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzeo extends C8661i {
    final /* synthetic */ Map zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzeo(zzep zzepVar, String str, C38990k.b bVar, int i14, int i15, ImageView.ScaleType scaleType, Bitmap.Config config, C38990k.a aVar, Map map) {
        super(str, bVar, 0, 0, scaleType, config, aVar);
        this.zza = map;
    }

    @Override // p376ka.AbstractC38988i
    public final Map getHeaders() {
        return this.zza;
    }
}
