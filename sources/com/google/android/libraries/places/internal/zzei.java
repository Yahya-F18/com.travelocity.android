package com.google.android.libraries.places.internal;

import com.android.volley.toolbox.C8662j;
import java.util.Map;
import org.json.JSONObject;
import p376ka.C38990k;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzei extends C8662j {
    final /* synthetic */ Map zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzei(zzej zzejVar, int i14, String str, JSONObject jSONObject, C38990k.b bVar, C38990k.a aVar, Map map) {
        super(0, str, null, bVar, aVar);
        this.zza = map;
    }

    @Override // p376ka.AbstractC38988i
    public final Map getHeaders() {
        return this.zza;
    }
}
