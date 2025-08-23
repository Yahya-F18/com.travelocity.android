package com.google.android.libraries.places.internal;

import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.TypeAheadRepository;
import io.ably.lib.transport.Defaults;
import mm3.C52615w;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzkb implements zzasy {
    @Override // com.google.android.libraries.places.internal.zzbop, com.google.android.libraries.places.internal.zzboo
    public final /* synthetic */ Object zzb() {
        zzbla zzblaVarZzd = zzbla.zzd("places.googleapis.com", Defaults.TLS_PORT);
        zzblaVarZzd.zze();
        zzblaVarZzd.zzb(C52615w.m165337e(System.getProperty(TypeAheadRepository.OS_AGENT_KEY)));
        return zzblaVarZzd.zzc();
    }
}
