package com.google.android.libraries.places.internal;

import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzli {
    public static int zza(int i14, int i15, int i16) {
        return zzb(i14, i15, i16) ? i16 : i15;
    }

    public static boolean zzb(int i14, int i15, int i16) {
        double dZze = zze(i14);
        double dZzd = zzd(zze(i15), dZze);
        return dZzd <= 3.0d && dZzd <= zzd(zze(i16), dZze);
    }

    public static void zzc(ImageView imageView, int i14) {
        Drawable drawable = imageView.getDrawable();
        int iRgb = Color.rgb(Color.red(i14), Color.green(i14), Color.blue(i14));
        Drawable drawableMutate = drawable.mutate();
        drawableMutate.setColorFilter(iRgb, PorterDuff.Mode.SRC_ATOP);
        drawableMutate.setAlpha(Color.alpha(i14));
    }

    private static double zzd(double d14, double d15) {
        return Math.round(((Math.max(d14, d15) + 0.05d) / (Math.min(d14, d15) + 0.05d)) * 100.0d) / 100.0d;
    }

    private static double zze(int i14) {
        return (zzf(Color.red(i14) / 255.0d) * 0.2126d) + (zzf(Color.green(i14) / 255.0d) * 0.7152d) + (zzf(Color.blue(i14) / 255.0d) * 0.0722d);
    }

    private static double zzf(double d14) {
        return d14 <= 0.03928d ? d14 / 12.92d : Math.pow((d14 + 0.055d) / 1.055d, 2.4d);
    }
}
