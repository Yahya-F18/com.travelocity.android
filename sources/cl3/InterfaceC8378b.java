package cl3;

import android.os.Bundle;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.engage.zzb;
import com.google.android.gms.internal.engage.zzc;

/* compiled from: com.google.android.engage:engage-core@@1.5.6 */
/* renamed from: cl3.b */
/* loaded from: classes10.dex */
public interface InterfaceC8378b extends IInterface {

    /* compiled from: com.google.android.engage:engage-core@@1.5.6 */
    /* renamed from: cl3.b$a */
    public static abstract class a extends zzb implements InterfaceC8378b {
        public a() {
            super("com.google.android.engage.protocol.IAppEngageServiceAvailableCallback");
        }

        @Override // com.google.android.gms.internal.engage.zzb
        public boolean dispatchTransaction(int i14, @NonNull Parcel parcel, @NonNull Parcel parcel2, int i15) throws RemoteException {
            if (i14 != 1) {
                return false;
            }
            Bundle bundle = (Bundle) zzc.zza(parcel, Bundle.CREATOR);
            zzc.zzb(parcel);
            mo34264h(bundle);
            return true;
        }
    }

    /* renamed from: h */
    void mo34264h(@NonNull Bundle bundle) throws RemoteException;
}
