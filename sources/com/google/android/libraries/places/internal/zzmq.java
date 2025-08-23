package com.google.android.libraries.places.internal;

import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.HashMap;
import java.util.Map;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzmq {
    private static final zzmt zza = new zzmo();
    private static final zzms zzb = new zzmp();
    private final Map zzc = new HashMap();
    private final Map zzd = new HashMap();

    public /* synthetic */ zzmq(zzmt zzmtVar, byte[] bArr) {
    }

    public final void zza(zzmh zzmhVar) {
        zzoa.zza(zzmhVar, Element.JSON_PROPERTY_KEY);
        if (!zzmhVar.zzb()) {
            zzmt zzmtVar = zza;
            zzoa.zza(zzmhVar, Element.JSON_PROPERTY_KEY);
            this.zzd.remove(zzmhVar);
            this.zzc.put(zzmhVar, zzmtVar);
            return;
        }
        zzms zzmsVar = zzb;
        zzoa.zza(zzmhVar, Element.JSON_PROPERTY_KEY);
        if (!zzmhVar.zzb()) {
            throw new IllegalArgumentException("key must be repeating");
        }
        this.zzc.remove(zzmhVar);
        this.zzd.put(zzmhVar, zzmsVar);
    }

    public final zzmu zzb() {
        return new zzmr(this, null);
    }

    public final /* synthetic */ Map zzc() {
        return this.zzc;
    }

    public final /* synthetic */ Map zzd() {
        return this.zzd;
    }
}
