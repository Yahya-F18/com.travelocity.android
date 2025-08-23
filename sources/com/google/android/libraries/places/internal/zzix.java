package com.google.android.libraries.places.internal;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
abstract class zzix extends zzeu {
    private final Locale zza;
    private final String zzb;
    private final zzku zzc;

    public zzix(zzkh zzkhVar, Locale locale, String str, zzku zzkuVar) {
        super(zzkhVar);
        this.zza = locale;
        this.zzb = str;
        this.zzc = zzkuVar;
    }

    public static void zzg(Map map, String str, Object obj, Object obj2) {
        String string = obj != null ? obj.toString() : null;
        if (TextUtils.isEmpty(string)) {
            return;
        }
        map.put(str, string);
    }

    @Override // com.google.android.libraries.places.internal.zzeu
    public final Map zzc() {
        HashMap map = new HashMap();
        map.putAll(this.zzc.zza());
        map.put("X-Places-Android-Sdk", "4.1.0");
        return map;
    }

    @Override // com.google.android.libraries.places.internal.zzeu
    public final String zzd() {
        zzjj zzjjVar = new zzjj(zzf(), this.zzb);
        zzjjVar.zza(this.zza);
        zzjjVar.zzb(zze());
        return zzjjVar.zzc();
    }

    public abstract Map zze();

    public abstract String zzf();
}
