package com.google.android.libraries.places.internal;

import android.content.Context;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.libraries.places.api.net.PlacesClient;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzjy implements zzke {
    private final zzkg zza;
    private final Context zzb;
    private final zzkn zzc;
    private final zzasy zzd = zzasz.zza(zzdl.zza());
    private final zzasy zze = zzasw.zza(zzka.zza);
    private final zzasy zzf;
    private final zzasy zzg;
    private final zzasy zzh;
    private final zzasy zzi;
    private final zzasy zzj;
    private final zzasy zzk;
    private final zzasy zzl;
    private final zzasy zzm;
    private final zzasy zzn;
    private final zzasy zzo;
    private final zzasy zzp;

    public /* synthetic */ zzjy(Context context, zzkg zzkgVar, zzkn zzknVar, byte[] bArr) {
        this.zza = zzkgVar;
        this.zzb = context;
        this.zzc = zzknVar;
        zzasy zzasyVarZza = zzasw.zza(zzgc.zza());
        this.zzf = zzasyVarZza;
        zzasy zzasyVarZza2 = zzasw.zza(new zzhu(zzasyVarZza));
        this.zzg = zzasyVarZza2;
        this.zzh = zzasw.zza(new zzib(zzasyVarZza, zzasyVarZza2));
        this.zzi = zzasw.zza(new zzhz(zzasyVarZza, zzasyVarZza2));
        this.zzj = zzasw.zza(zzgk.zza());
        this.zzk = zzasw.zza(zzgh.zza());
        this.zzl = zzasw.zza(new zzfz(zzasyVarZza));
        zzasy zzasyVarZza3 = zzasw.zza(zzhs.zza());
        this.zzm = zzasyVarZza3;
        this.zzn = zzasw.zza(new zzho(zzasyVarZza3));
        this.zzo = zzasw.zza(zzhx.zza());
        this.zzp = zzasw.zza(new zzid(zzasyVarZza3));
    }

    private final zzee zzb() {
        return zzef.zza(new zzkq(this.zzb), this.zzc, this.zza);
    }

    @Override // com.google.android.libraries.places.internal.zzke
    public final PlacesClient zza() {
        zzku zzkuVar = new zzku(this.zzb);
        zzej zzejVarZza = zzen.zza(zzkc.zza(zzkj.zza(this.zzb)), new zziw());
        zzep zzepVarZza = zzet.zza(zzkc.zza(zzkj.zza(this.zzb)));
        zzasy zzasyVar = this.zzd;
        zziz zzizVarZza = zzji.zza(this.zza, zzkuVar, zzejVarZza, zzepVarZza, zzb(), (zzdj) zzasyVar.zzb(), zzij.zza(), zzin.zza(zzjl.zza()), zzir.zza(), zziv.zza(zzjl.zza()));
        Context context = this.zzb;
        Context contextZza = zzkj.zza(context);
        FusedLocationProviderClient fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient(zzkj.zza(context));
        zzasx.zza(fusedLocationProviderClient);
        zzdx zzdxVarZza = zzdy.zza(contextZza, fusedLocationProviderClient, new zzjt(new zzjs()));
        zzeb zzebVarZza = zzed.zza(zzkj.zza(this.zzb), (zzdj) this.zzd.zzb());
        zzasy zzasyVar2 = this.zzd;
        zzee zzeeVarZzb = zzb();
        zzdj zzdjVar = (zzdj) zzasyVar2.zzb();
        zzawg zzawgVar = (zzawg) this.zze.zzb();
        zzasy zzasyVar3 = this.zzd;
        zzee zzeeVarZzb2 = zzb();
        zzdj zzdjVar2 = (zzdj) zzasyVar3.zzb();
        Context context2 = this.zzb;
        zzasy zzasyVar4 = this.zzp;
        zzasy zzasyVar5 = this.zzo;
        zzasy zzasyVar6 = this.zzn;
        zzasy zzasyVar7 = this.zzl;
        zzasy zzasyVar8 = this.zzk;
        zzasy zzasyVar9 = this.zzj;
        zzasy zzasyVar10 = this.zzi;
        return zzfx.zza(this.zza, zzizVarZza, zzdxVarZza, zzebVarZza, zzeeVarZzb, zzdjVar, zzhh.zza(this.zza, zzawgVar, zzeeVarZzb2, zzdjVar2, this.zzh.zzb(), zzasyVar10.zzb(), zzasyVar9.zzb(), zzasyVar8.zzb(), zzasyVar7.zzb(), zzasyVar6.zzb(), zzasyVar5.zzb(), zzasyVar4.zzb(), new zzhi(zzkj.zza(context2))));
    }
}
