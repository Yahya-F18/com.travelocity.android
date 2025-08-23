package com.google.android.libraries.places.internal;

import android.location.Location;
import com.google.android.libraries.places.api.net.FindCurrentPlaceRequest;
import java.util.Locale;
import nm3.AbstractC55507l0;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzis extends zzix {
    private final Location zza;
    private final AbstractC55507l0 zzb;

    public zzis(FindCurrentPlaceRequest findCurrentPlaceRequest, Location location, AbstractC55507l0 abstractC55507l0, Locale locale, String str, zzku zzkuVar) {
        super(findCurrentPlaceRequest, locale, str, zzkuVar);
        this.zza = location;
        this.zzb = abstractC55507l0;
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0028  */
    @Override // com.google.android.libraries.places.internal.zzix
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map zze() {
        /*
            r5 = this;
            com.google.android.libraries.places.internal.zzkh r0 = r5.zza()
            com.google.android.libraries.places.api.net.FindCurrentPlaceRequest r0 = (com.google.android.libraries.places.api.net.FindCurrentPlaceRequest) r0
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            android.location.Location r2 = r5.zza
            java.lang.String r2 = com.google.android.libraries.places.internal.zzjp.zzb(r2)
            java.lang.String r3 = "location"
            r4 = 0
            com.google.android.libraries.places.internal.zzix.zzg(r1, r3, r2, r4)
            nm3.l0 r2 = r5.zzb
            r3 = 4000(0xfa0, float:5.605E-42)
            java.lang.String r2 = com.google.android.libraries.places.internal.zzjp.zza(r2, r3)
            java.lang.String r3 = "wifiaccesspoints"
            com.google.android.libraries.places.internal.zzix.zzg(r1, r3, r2, r4)
            android.location.Location r2 = r5.zza
            if (r2 != 0) goto L2a
        L28:
            r2 = r4
            goto L44
        L2a:
            float r3 = r2.getAccuracy()
            boolean r2 = r2.hasAccuracy()
            if (r2 == 0) goto L28
            r2 = 0
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 <= 0) goto L28
            r2 = 1120403456(0x42c80000, float:100.0)
            float r3 = r3 * r2
            int r2 = java.lang.Math.round(r3)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
        L44:
            java.lang.String r3 = "precision"
            com.google.android.libraries.places.internal.zzix.zzg(r1, r3, r2, r4)
            android.location.Location r5 = r5.zza
            long r2 = r5.getTime()
            java.lang.Long r5 = java.lang.Long.valueOf(r2)
            java.lang.String r2 = "timestamp"
            com.google.android.libraries.places.internal.zzix.zzg(r1, r2, r5, r4)
            java.util.List r5 = r0.getPlaceFields()
            java.lang.String r5 = com.google.android.libraries.places.internal.zzjq.zzb(r5)
            java.lang.String r0 = "fields"
            com.google.android.libraries.places.internal.zzix.zzg(r1, r0, r5, r4)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.places.internal.zzis.zze():java.util.Map");
    }

    @Override // com.google.android.libraries.places.internal.zzix
    public final String zzf() {
        return "findplacefromuserlocation/json";
    }
}
