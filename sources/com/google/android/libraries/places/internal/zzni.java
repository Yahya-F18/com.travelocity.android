package com.google.android.libraries.places.internal;

import android.os.Build;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzni extends zznb {
    static final boolean zza;
    static final boolean zzb;
    static final boolean zzc;
    private static final AtomicReference zzd;
    private static final AtomicLong zzf;
    private static final ConcurrentLinkedQueue zzg;
    private volatile zzml zze;

    static {
        String str = Build.FINGERPRINT;
        zza = str == null || "robolectric".equals(str);
        String str2 = Build.HARDWARE;
        zzb = "goldfish".equals(str2) || "ranchu".equals(str2);
        String str3 = Build.TYPE;
        zzc = "eng".equals(str3) || "userdebug".equals(str3);
        zzd = new AtomicReference();
        zzf = new AtomicLong();
        zzg = new ConcurrentLinkedQueue();
    }

    private zzni(String str) {
        super(str);
        if (zza || zzb) {
            this.zze = new zznc().zza(zza());
        } else if (zzc) {
            this.zze = zznm.zzb().zzb(false).zza(zza());
        } else {
            this.zze = null;
        }
    }

    public static zzml zzb(String str) {
        AtomicReference atomicReference = zzd;
        if (atomicReference.get() != null) {
            return ((zznd) atomicReference.get()).zza(str);
        }
        int length = str.length();
        while (true) {
            length--;
            if (length >= 0) {
                char cCharAt = str.charAt(length);
                if (cCharAt != '$') {
                    if (cCharAt == '.') {
                        break;
                    }
                } else {
                    str = str.replace('$', '.');
                    break;
                }
            } else {
                break;
            }
        }
        zzni zzniVar = new zzni(str);
        zzng.zza.offer(zzniVar);
        if (zzd.get() != null) {
            while (true) {
                zzni zzniVar2 = (zzni) zzng.zza.poll();
                if (zzniVar2 == null) {
                    break;
                }
                zzniVar2.zze = ((zznd) zzd.get()).zza(zzniVar2.zza());
            }
            if (((zznh) zzg.poll()) != null) {
                zzf.getAndDecrement();
                throw null;
            }
        }
        return zzniVar;
    }
}
