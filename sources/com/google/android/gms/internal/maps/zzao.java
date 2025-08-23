package com.google.android.gms.internal.maps;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.maps.model.Tile;

/* compiled from: com.google.android.gms:play-services-maps@@18.2.0 */
/* loaded from: classes10.dex */
public abstract class zzao extends zzb implements zzap {
    public zzao() {
        super("com.google.android.gms.maps.model.internal.ITileProviderDelegate");
    }

    public static zzap zzc(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ITileProviderDelegate");
        return iInterfaceQueryLocalInterface instanceof zzap ? (zzap) iInterfaceQueryLocalInterface : new zzan(iBinder);
    }

    @Override // com.google.android.gms.internal.maps.zzb
    public final boolean zza(int i14, Parcel parcel, Parcel parcel2, int i15) throws RemoteException {
        if (i14 != 1) {
            return false;
        }
        int i16 = parcel.readInt();
        int i17 = parcel.readInt();
        int i18 = parcel.readInt();
        zzc.zzc(parcel);
        Tile tileZzb = zzb(i16, i17, i18);
        parcel2.writeNoException();
        if (tileZzb == null) {
            parcel2.writeInt(0);
        } else {
            parcel2.writeInt(1);
            tileZzb.writeToParcel(parcel2, 1);
        }
        return true;
    }
}
