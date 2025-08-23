package com.google.android.libraries.places.internal;

import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.text.TextUtils;
import java.util.Locale;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzea {
    private final String zza;
    private final int zzb;
    private final zzdz zzc;
    private final boolean zzd;
    private final int zze;

    public zzea(WifiInfo wifiInfo, ScanResult scanResult) {
        zzdz zzdzVar;
        String str = scanResult.BSSID;
        String str2 = scanResult.capabilities;
        int i14 = scanResult.level;
        int i15 = scanResult.frequency;
        if (TextUtils.isEmpty(str2)) {
            zzdzVar = zzdz.OTHER;
        } else {
            String upperCase = str2.toUpperCase(Locale.getDefault());
            zzdzVar = (upperCase.equals("[ESS]") || upperCase.equals("[IBSS]")) ? zzdz.NONE : upperCase.matches(".*WPA[0-9]*-PSK.*") ? zzdz.PSK : upperCase.matches(".*WPA[0-9]*-EAP.*") ? zzdz.EAP : zzdz.OTHER;
        }
        boolean z14 = false;
        if (wifiInfo != null && !TextUtils.isEmpty(str) && str.equalsIgnoreCase(wifiInfo.getBSSID())) {
            z14 = true;
        }
        this.zza = str;
        this.zzb = i14;
        this.zzc = zzdzVar;
        this.zzd = z14;
        this.zze = i15;
    }

    public final String zza() {
        return this.zza;
    }

    public final int zzb() {
        return this.zzb;
    }

    public final zzdz zzc() {
        return this.zzc;
    }

    public final boolean zzd() {
        return this.zzd;
    }

    public final int zze() {
        return this.zze;
    }
}
