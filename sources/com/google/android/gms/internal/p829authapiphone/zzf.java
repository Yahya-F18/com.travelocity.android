package com.google.android.gms.internal.p829authapiphone;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* compiled from: com.google.android.gms:play-services-auth-api-phone@@18.2.0 */
/* loaded from: classes10.dex */
public abstract class zzf extends zzb implements zzg {
    public zzf() {
        super("com.google.android.gms.auth.api.phone.internal.IMissedCallRetrieverCallbacks");
    }

    @Override // com.google.android.gms.internal.p829authapiphone.zzb
    public final boolean zza(int i14, Parcel parcel, Parcel parcel2, int i15) throws RemoteException {
        if (i14 != 1) {
            return false;
        }
        PendingIntent pendingIntent = (PendingIntent) zzc.zza(parcel, PendingIntent.CREATOR);
        Status status = (Status) zzc.zza(parcel, Status.CREATOR);
        zzc.zzb(parcel);
        zzb(pendingIntent, status);
        return true;
    }
}
