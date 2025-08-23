package com.google.android.libraries.places.internal;

import com.google.common.p155io.BaseEncoding;
import java.nio.charset.Charset;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzavi {
    public static final Charset zza = Charset.forName("US-ASCII");
    public static final BaseEncoding zzb = zzawq.zzb;

    public static zzawm zza(String str, zzavh zzavhVar) {
        boolean z14 = false;
        if (!str.isEmpty() && str.charAt(0) == ':') {
            z14 = true;
        }
        int i14 = zzawm.zza;
        return new zzawo(str, z14, zzavhVar, null);
    }

    public static zzawq zzb(byte[]... bArr) {
        return new zzawq(bArr.length >> 1, bArr);
    }

    public static byte[][] zzc(zzawq zzawqVar) {
        return zzawqVar.zze();
    }

    public static int zzd(zzawq zzawqVar) {
        return zzawqVar.zza();
    }
}
