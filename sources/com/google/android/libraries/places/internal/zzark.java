package com.google.android.libraries.places.internal;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzark extends zzaro {
    public zzark() {
        super(null);
    }

    @Override // com.google.android.libraries.places.internal.zzaro
    public final void zza() {
        if (!zzb()) {
            for (int i14 = 0; i14 < zzc(); i14++) {
                Map.Entry entryZzd = zzd(i14);
                if (((zzape) ((zzarl) entryZzd).zza()).zzd()) {
                    entryZzd.setValue(Collections.unmodifiableList((List) entryZzd.getValue()));
                }
            }
            for (Map.Entry entry : zze()) {
                if (((zzape) entry.getKey()).zzd()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.zza();
    }
}
