package com.google.android.gms.internal.common;

import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import org.jspecify.annotations.NullMarked;

/* compiled from: com.google.android.gms:play-services-basement@@18.5.0 */
@NullMarked
/* loaded from: classes10.dex */
public final class zzv {
    public static int zza(int i14, int i15, String str) {
        String strZza;
        if (i14 >= 0 && i14 < i15) {
            return i14;
        }
        if (i14 < 0) {
            strZza = zzab.zza("%s (%s) must not be negative", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, Integer.valueOf(i14));
        } else {
            if (i15 < 0) {
                throw new IllegalArgumentException("negative size: " + i15);
            }
            strZza = zzab.zza("%s (%s) must be less than size (%s)", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, Integer.valueOf(i14), Integer.valueOf(i15));
        }
        throw new IndexOutOfBoundsException(strZza);
    }

    public static int zzb(int i14, int i15, String str) {
        if (i14 < 0 || i14 > i15) {
            throw new IndexOutOfBoundsException(zzd(i14, i15, LocalStatePropertyMutation.JSON_PROPERTY_INDEX));
        }
        return i14;
    }

    public static void zzc(int i14, int i15, int i16) {
        if (i14 < 0 || i15 < i14 || i15 > i16) {
            throw new IndexOutOfBoundsException((i14 < 0 || i14 > i16) ? zzd(i14, i16, "start index") : (i15 < 0 || i15 > i16) ? zzd(i15, i16, "end index") : zzab.zza("end index (%s) must not be less than start index (%s)", Integer.valueOf(i15), Integer.valueOf(i14)));
        }
    }

    private static String zzd(int i14, int i15, String str) {
        if (i14 < 0) {
            return zzab.zza("%s (%s) must not be negative", str, Integer.valueOf(i14));
        }
        if (i15 >= 0) {
            return zzab.zza("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i14), Integer.valueOf(i15));
        }
        throw new IllegalArgumentException("negative size: " + i15);
    }
}
