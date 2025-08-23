package com.google.android.libraries.places.internal;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import com.google.android.gms.common.api.Status;
import com.google.android.libraries.places.api.Places;
import com.google.android.libraries.places.api.model.Place;
import java.util.Locale;
import mm3.C52609q;
import p308i3.C33547e;
import p308i3.C33550h;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzlh {
    public static Place zza(Intent intent) {
        try {
            C52609q.m165297r(intent, "Intent must not be null.");
            Place place = (Place) intent.getParcelableExtra("places/selected_place");
            C52609q.m165297r(place, "Intent expected to contain a Place, but doesn't.");
            return place;
        } catch (Error | RuntimeException e14) {
            zzkp.zzb(e14);
            throw e14;
        }
    }

    public static Status zzb(Intent intent) {
        try {
            C52609q.m165297r(intent, "Intent must not be null.");
            Status status = (Status) intent.getParcelableExtra("places/status");
            C52609q.m165297r(status, "Intent expected to contain a Status, but doesn't.");
            return status;
        } catch (Error | RuntimeException e14) {
            zzkp.zzb(e14);
            throw e14;
        }
    }

    public static String zzc(Context context, int i14) {
        Object objM99662c = C33547e.m99652a(context.getResources().getConfiguration()).m99662c(0);
        if (objM99662c == null) {
            objM99662c = Locale.getDefault();
        }
        Locale localeZzg = Places.isInitialized() ? Places.zzc().zzg() : objM99662c;
        if (localeZzg.equals(objM99662c)) {
            return context.getString(i14);
        }
        C33550h c33550hM99659b = C33550h.m99659b(localeZzg.toLanguageTag());
        Configuration configuration = context.getResources().getConfiguration();
        C33547e.m99653b(configuration, c33550hM99659b);
        return context.createConfigurationContext(configuration).getString(i14);
    }
}
