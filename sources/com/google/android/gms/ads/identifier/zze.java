package com.google.android.gms.ads.identifier;

import android.util.Log;
import com.google.android.gms.internal.ads_identifier.zzh;
import com.google.android.gms.internal.ads_identifier.zzk;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* compiled from: com.google.android.gms:play-services-ads-identifier@@18.2.0 */
/* loaded from: classes10.dex */
public final class zze {
    public static final void zza(String str) {
        try {
            zzk.zzb(263);
            URL url = new URL(str);
            int i14 = zzh.zzb;
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            try {
                int responseCode = httpURLConnection.getResponseCode();
                if (responseCode < 200 || responseCode >= 300) {
                    Log.w("HttpUrlPinger", "Received non-success response code " + responseCode + " from pinging URL: " + str);
                }
            } finally {
                httpURLConnection.disconnect();
            }
        } catch (IOException | RuntimeException e14) {
            Log.w("HttpUrlPinger", "Error while pinging URL: " + str + ". " + e14.getMessage(), e14);
        } catch (IndexOutOfBoundsException e15) {
            Log.w("HttpUrlPinger", "Error while parsing ping URL: " + str + ". " + e15.getMessage(), e15);
        } finally {
            zzk.zza();
        }
    }
}
