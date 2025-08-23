package cl3;

import android.os.Bundle;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.engage.zzb;
import com.google.android.gms.internal.engage.zzc;

/* compiled from: com.google.android.engage:engage-core@@1.5.6 */
/* renamed from: cl3.e */
/* loaded from: classes10.dex */
public interface InterfaceC8381e extends IInterface {

    /* compiled from: com.google.android.engage:engage-core@@1.5.6 */
    /* renamed from: cl3.e$a */
    public static abstract class a extends zzb implements InterfaceC8381e {
        public a() {
            super("com.google.android.engage.protocol.IAppEngageServicePublishStatusCallback");
        }

        @Override // com.google.android.gms.internal.engage.zzb
        public boolean dispatchTransaction(int i14, @NonNull Parcel parcel, @NonNull Parcel parcel2, int i15) throws RemoteException {
            if (i14 != 1) {
                return false;
            }
            Bundle bundle = (Bundle) zzc.zza(parcel, Bundle.CREATOR);
            zzc.zzb(parcel);
            mo34267v(bundle);
            return true;
        }
    }

    /* renamed from: v */
    void mo34267v(@NonNull Bundle bundle) throws RemoteException;
}
