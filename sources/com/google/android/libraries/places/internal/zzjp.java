package com.google.android.libraries.places.internal;

import android.location.Location;
import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.libraries.places.api.model.LocationBias;
import com.google.android.libraries.places.api.model.LocationRestriction;
import com.google.android.libraries.places.api.model.RectangularBounds;
import java.util.Locale;
import mm3.C52602j;
import mm3.C52609q;
import nm3.AbstractC55507l0;
import nm3.AbstractC55510m0;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzjp {
    private static final AbstractC55510m0 zza = AbstractC55510m0.m172914a().m172937f(zzdz.NONE, ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE).m172937f(zzdz.PSK, "WPA_PSK").m172937f(zzdz.EAP, "WPA_EAP").m172937f(zzdz.OTHER, "SECURED_NONE").m172934c();

    /* JADX WARN: Multi-variable type inference failed */
    public static String zza(AbstractC55507l0 abstractC55507l0, int i14) {
        C52609q.m165284e(true, "maxLength must not be negative");
        StringBuilder sb4 = new StringBuilder();
        int size = abstractC55507l0.size();
        for (int i15 = 0; i15 < size; i15++) {
            zzea zzeaVar = (zzea) abstractC55507l0.get(i15);
            int length = sb4.length();
            String strValueOf = String.valueOf(C52602j.m165240h(",").mo165248k("=").m165253e(AbstractC55510m0.m172914a().m172937f("mac", zzeaVar.zza()).m172937f("strength_dbm", Integer.valueOf(zzeaVar.zzb())).m172937f("wifi_auth_type", zza.get(zzeaVar.zzc())).m172937f("is_connected", Boolean.valueOf(zzeaVar.zzd())).m172937f("frequency_mhz", Integer.valueOf(zzeaVar.zze())).m172934c()));
            int length2 = sb4.length();
            String strConcat = (length > 0 ? "|" : "").concat(strValueOf);
            if (length2 + strConcat.length() > 4000) {
                break;
            }
            sb4.append(strConcat);
        }
        return sb4.toString();
    }

    public static String zzb(Location location) {
        if (location == null) {
            return null;
        }
        return zzf(location.getLatitude(), location.getLongitude());
    }

    public static String zzc(LatLng latLng) {
        if (latLng == null) {
            return null;
        }
        return zzf(latLng.latitude, latLng.longitude);
    }

    public static String zzd(LocationBias locationBias) {
        if (locationBias == null) {
            return null;
        }
        if (locationBias instanceof RectangularBounds) {
            return zzg((RectangularBounds) locationBias);
        }
        throw new AssertionError("Unknown LocationBias type.");
    }

    public static String zze(LocationRestriction locationRestriction) {
        if (locationRestriction == null) {
            return null;
        }
        if (locationRestriction instanceof RectangularBounds) {
            return zzg((RectangularBounds) locationRestriction);
        }
        throw new AssertionError("Unknown LocationRestriction type.");
    }

    private static String zzf(double d14, double d15) {
        return String.format(Locale.US, "%.15f,%.15f", Double.valueOf(d14), Double.valueOf(d15));
    }

    private static String zzg(RectangularBounds rectangularBounds) {
        LatLng southwest = rectangularBounds.getSouthwest();
        double d14 = southwest.latitude;
        double d15 = southwest.longitude;
        LatLng northeast = rectangularBounds.getNortheast();
        return String.format(Locale.US, "rectangle:%.15f,%.15f|%.15f,%.15f", Double.valueOf(d14), Double.valueOf(d15), Double.valueOf(northeast.latitude), Double.valueOf(northeast.longitude));
    }
}
