package com.google.android.gms.internal.common;

import java.io.IOException;
import java.util.Iterator;

/* compiled from: com.google.android.gms:play-services-basement@@18.5.0 */
/* loaded from: classes10.dex */
final class zzy implements Iterable {
    final /* synthetic */ CharSequence zza;
    final /* synthetic */ zzaa zzb;

    public zzy(zzaa zzaaVar, CharSequence charSequence) {
        this.zza = charSequence;
        this.zzb = zzaaVar;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.zzb.zzh(this.zza);
    }

    public final String toString() throws IOException {
        StringBuilder sb4 = new StringBuilder();
        sb4.append('[');
        Iterator it = iterator();
        try {
            if (it.hasNext()) {
                sb4.append(zzt.zza(it.next(), ", "));
                while (it.hasNext()) {
                    sb4.append((CharSequence) ", ");
                    sb4.append(zzt.zza(it.next(), ", "));
                }
            }
            sb4.append(']');
            return sb4.toString();
        } catch (IOException e14) {
            throw new AssertionError(e14);
        }
    }
}
