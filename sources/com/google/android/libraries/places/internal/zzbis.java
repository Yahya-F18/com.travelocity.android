package com.google.android.libraries.places.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbis {
    final boolean zza;
    final List zzb;
    final Collection zzc;
    final Collection zzd;
    final int zze;
    final zzbjb zzf;
    final boolean zzg;
    final boolean zzh;

    public zzbis(List list, Collection collection, Collection collection2, zzbjb zzbjbVar, boolean z14, boolean z15, boolean z16, int i14) {
        this.zzb = list;
        this.zzc = (Collection) C52609q.m165297r(collection, "drainedSubstreams");
        this.zzf = zzbjbVar;
        this.zzd = collection2;
        this.zzg = z14;
        this.zza = z15;
        this.zzh = z16;
        this.zze = i14;
        C52609q.m165303x(!z15 || list == null, "passThrough should imply buffer is null");
        C52609q.m165303x((z15 && zzbjbVar == null) ? false : true, "passThrough should imply winningSubstream != null");
        C52609q.m165303x(!z15 || (collection.size() == 1 && collection.contains(zzbjbVar)) || (collection.size() == 0 && zzbjbVar.zzb), "passThrough should imply winningSubstream is drained");
        C52609q.m165303x((z14 && zzbjbVar == null) ? false : true, "cancelled should imply committed");
    }

    public final zzbis zza(zzbjb zzbjbVar) {
        Collection collectionUnmodifiableCollection;
        C52609q.m165303x(!this.zza, "Already passThrough");
        if (zzbjbVar.zzb) {
            collectionUnmodifiableCollection = this.zzc;
        } else if (this.zzc.isEmpty()) {
            collectionUnmodifiableCollection = Collections.singletonList(zzbjbVar);
        } else {
            ArrayList arrayList = new ArrayList(this.zzc);
            arrayList.add(zzbjbVar);
            collectionUnmodifiableCollection = Collections.unmodifiableCollection(arrayList);
        }
        Collection collection = collectionUnmodifiableCollection;
        zzbjb zzbjbVar2 = this.zzf;
        boolean z14 = zzbjbVar2 != null;
        List list = this.zzb;
        if (z14) {
            C52609q.m165303x(zzbjbVar2 == zzbjbVar, "Another RPC attempt has already committed");
            list = null;
        }
        return new zzbis(list, collection, this.zzd, this.zzf, this.zzg, z14, this.zzh, this.zze);
    }

    public final zzbis zzb() {
        return this.zzh ? this : new zzbis(this.zzb, this.zzc, this.zzd, this.zzf, this.zzg, this.zza, true, this.zze);
    }

    public final zzbis zzc(zzbjb zzbjbVar) {
        Collection collectionUnmodifiableCollection;
        C52609q.m165303x(!this.zzh, "hedging frozen");
        C52609q.m165303x(this.zzf == null, "already committed");
        Collection collection = this.zzd;
        if (collection == null) {
            collectionUnmodifiableCollection = Collections.singleton(zzbjbVar);
        } else {
            ArrayList arrayList = new ArrayList(collection);
            arrayList.add(zzbjbVar);
            collectionUnmodifiableCollection = Collections.unmodifiableCollection(arrayList);
        }
        return new zzbis(this.zzb, this.zzc, collectionUnmodifiableCollection, this.zzf, this.zzg, this.zza, this.zzh, this.zze + 1);
    }
}
