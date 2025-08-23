package com.google.android.gms.internal.measurement;

import android.content.Context;
import mm3.AbstractC52606n;
import mm3.InterfaceC52616x;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* loaded from: classes10.dex */
final class zzhf extends zzie {
    private final Context zza;
    private final InterfaceC52616x<AbstractC52606n<zzhr>> zzb;

    public zzhf(Context context, InterfaceC52616x<AbstractC52606n<zzhr>> interfaceC52616x) {
        if (context == null) {
            throw new NullPointerException("Null context");
        }
        this.zza = context;
        this.zzb = interfaceC52616x;
    }

    public final boolean equals(Object obj) {
        InterfaceC52616x<AbstractC52606n<zzhr>> interfaceC52616x;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzie) {
            zzie zzieVar = (zzie) obj;
            if (this.zza.equals(zzieVar.zza()) && ((interfaceC52616x = this.zzb) != null ? interfaceC52616x.equals(zzieVar.zzb()) : zzieVar.zzb() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.zza.hashCode() ^ 1000003) * 1000003;
        InterfaceC52616x<AbstractC52606n<zzhr>> interfaceC52616x = this.zzb;
        return (interfaceC52616x == null ? 0 : interfaceC52616x.hashCode()) ^ iHashCode;
    }

    public final String toString() {
        return "FlagsContext{context=" + String.valueOf(this.zza) + ", hermeticFileOverrides=" + String.valueOf(this.zzb) + "}";
    }

    @Override // com.google.android.gms.internal.measurement.zzie
    public final Context zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.measurement.zzie
    public final InterfaceC52616x<AbstractC52606n<zzhr>> zzb() {
        return this.zzb;
    }
}
